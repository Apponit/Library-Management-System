package com.su.book.servlet;

import com.su.book.bean.Book;
import com.su.book.bean.BookType;
import com.su.book.service.IBookService;
import com.su.book.service.IBookTypeService;
import com.su.book.service.impl.BookServiceImpl;
import com.su.book.service.impl.BookTypeServiceImpl;
import com.su.sys.servlet.BaseServlet;
import com.su.sys.utils.Constant;
import com.su.sys.utils.StringUtils;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name="bookServlet",urlPatterns = {"/book/bookServlet"})
public class BookServlet extends BaseServlet {

    private IBookService service=new BookServiceImpl();

    private IBookTypeService typeService=new BookTypeServiceImpl();


    @Override
    public void list(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        super.list(req, resp);//完成分页处理
        service.listPage(pageUtils);
        req.setAttribute(Constant.LIST_PAGE_UTILS,pageUtils);
        req.getRequestDispatcher("/book/book/list.jsp").forward(req,resp);

    }

    @Override
    public void saveOrUpdatePage(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String id = req.getParameter(Constant.PARAMETEER_ID);
        if(StringUtils.isNotEmpty(id)){
            //说明是更新操作
            Book entity = service.findById(Integer.parseInt(id));
            req.setAttribute(Constant.UPDATE_ENTITY,entity);
        }
        //查询出所有的图书类别信息
        List<BookType> list = typeService.list();
        req.setAttribute("types",list);
        //进入到更新页面
        req.getRequestDispatcher("/book/book/addOrUpdate.jsp").forward(req,resp);
    }

    @Override
    public void saveOrUpdate(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        //获取表单提交的数据
        String id = req.getParameter(Constant.PARAMETEER_ID);
        String name = req.getParameter("name");
        String notes = req.getParameter("notes");
        String author = req.getParameter("author");
        String publish = req.getParameter("publish");
        String img = req.getParameter("img");
        String isbn = req.getParameter("isbn");
        String price = req.getParameter("price");
        String typeId = req.getParameter("typeId");
        String state = req.getParameter("state");


        Book book=new Book();
        book.setName(name);
        book.setNotes(notes);
        book.setAuthor(author);
        book.setPublish(publish);
        book.setImg(img);
        book.setIsbn(isbn);
        if(StringUtils.isNotEmpty(price)){
            book.setPrice(Integer.parseInt(price));
        }
        if(StringUtils.isNotEmpty(typeId)){
            BookType type = typeService.findById(Integer.parseInt(typeId));
            book.setTypeid(Integer.parseInt(typeId));
            book.setTypename(type.getName());
        }

        if(StringUtils.isNotEmpty(id)){
            Book entity = service.findById(Integer.parseInt(id));
            book.setState(entity.getState());
            book.setId(Integer.parseInt(id));
            service.updateById(book);
        }else{
            book.setState(0);
            service.save(book);
        }
        //重构定向，重新查询处理
        resp.sendRedirect("/book/bookServlet?action=list");
    }

    @Override
    public void remove(HttpServletRequest req, HttpServletResponse resp) throws Exception {


        String id = req.getParameter(Constant.PARAMETEER_ID);
        int i = service.deleteById(Integer.parseInt(id));
        PrintWriter writer = resp.getWriter();
        if(i!=0) {
            writer.write("ok");
            writer.flush();
        }else{
            writer.write("error");
            writer.flush();
        }
    }

    @Override
    public void findById(HttpServletRequest req, HttpServletResponse resp) throws Exception {

    }
}

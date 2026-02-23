package com.su.book.servlet;

import com.su.book.bean.BookType;
import com.su.book.service.IBookTypeService;
import com.su.book.service.impl.BookTypeServiceImpl;
import com.su.sys.servlet.BaseServlet;
import com.su.sys.utils.Constant;
import com.su.sys.utils.StringUtils;

import javax.servlet.RequestDispatcher;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;

@WebServlet(name="bookTypeServlet",urlPatterns = {"/book/bookTypeServlet"})
public class BookTypeServlet extends BaseServlet {

    private IBookTypeService service=new BookTypeServiceImpl();


    @Override
    public void list(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        super.list(req, resp);//完成分页处理
        service.listPage(pageUtils);
        req.setAttribute(Constant.LIST_PAGE_UTILS,pageUtils);
        req.getRequestDispatcher("/book/bookType/list.jsp").forward(req,resp);

    }

    @Override
    public void saveOrUpdatePage(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String id = req.getParameter(Constant.PARAMETEER_ID);
        if(StringUtils.isNotEmpty(id)){
            //说明是更新操作
            BookType entity = service.findById(Integer.parseInt(id));
            req.setAttribute(Constant.UPDATE_ENTITY,entity);
        }
        //进入到更新页面
        req.getRequestDispatcher("/book/bookType/addOrUpdate.jsp").forward(req,resp);
    }

    @Override
    public void saveOrUpdate(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        //获取表单提交的数据
        String id = req.getParameter(Constant.PARAMETEER_ID);
        String name = req.getParameter("name");
        String notes = req.getParameter("notes");
        BookType type=new BookType();
        type.setName(name);
        type.setNotes(notes);
        if(StringUtils.isNotEmpty(id)){
            type.setId(Integer.parseInt(id));
            service.updateById(type);
        }else{
            service.save(type);
        }
        //重构定向，重新查询处理
        resp.sendRedirect("/book/bookTypeServlet?action=list");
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

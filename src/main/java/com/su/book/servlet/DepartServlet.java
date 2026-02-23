package com.su.book.servlet;

import com.su.book.bean.Depart;
import com.su.book.service.IDepartService;
import com.su.book.service.impl.DepartServiceImpl;
import com.su.sys.servlet.BaseServlet;
import com.su.sys.utils.Constant;
import com.su.sys.utils.StringUtils;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;

@WebServlet(name="departServlet",urlPatterns = {"/book/departServlet"})
public class DepartServlet extends BaseServlet {

    private IDepartService service= new DepartServiceImpl();


    @Override
    public void list(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        super.list(req, resp);
        //TODO写我们自己的查询方法
        service.listPage(pageUtils);
        req.setAttribute(Constant.LIST_PAGE_UTILS,pageUtils);
        //页面跳转
        req.getRequestDispatcher("/book/depart/list.jsp").forward(req,resp);
    }

    @Override
    public void saveOrUpdatePage(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String id = req.getParameter("id");
        if(StringUtils.isNotEmpty(id)){
            //说明是更新操作
            Depart entity = service.findById(Integer.parseInt(id));
            req.setAttribute("entity",entity);
        }
        req.getRequestDispatcher("/book/depart/addOrUpdate.jsp").forward(req,resp);
    }

    @Override
    public void saveOrUpdate(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        //接受表单提交的数据
        String id=req.getParameter("id");
        String name = req.getParameter("name");
        String notes = req.getParameter("notes");
        Depart depart=new Depart();
        depart.setName(name);
        depart.setNotes(notes);
        if(StringUtils.isNotEmpty(id)){
            //更新
            depart.setId(Integer.parseInt(id));
            service.updateById(depart);
        }
        else {
            //保存数据
            service.save(depart);
        }
        //更新或添加后需重新查询相关的数据
        resp.sendRedirect("/book/departServlet?action=list");
    }

    @Override
    public void remove(HttpServletRequest req, HttpServletResponse resp) throws Exception {

        String id = req.getParameter("id");
        //可以增加一个院系的检查操作，就是如果id存在就不让删除的操作
        service.deleteById(Integer.parseInt(id));
        PrintWriter writer = resp.getWriter();
        writer.write("ok");
        writer.flush();
    }

    @Override
    public void findById(HttpServletRequest req, HttpServletResponse resp) throws Exception {

    }
}

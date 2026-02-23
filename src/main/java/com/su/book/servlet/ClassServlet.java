package com.su.book.servlet;

import com.alibaba.fastjson.JSONArray;
import com.su.book.bean.Classes;
import com.su.book.bean.Depart;
import com.su.book.service.IClassService;
import com.su.book.service.IDepartService;
import com.su.book.service.impl.ClassesServiceImpl;
import com.su.book.service.impl.DepartServiceImpl;
import com.su.sys.servlet.BaseServlet;
import com.su.sys.utils.Constant;
import com.su.sys.utils.StringUtils;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name="ClassServlet",urlPatterns = {"/book/classesServlet"})
public class ClassServlet extends BaseServlet {

    private IClassService service=new ClassesServiceImpl();
    private IDepartService departService=new DepartServiceImpl();

    @Override
    public void list(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        super.list(req, resp);
        service.listPage(pageUtils);
        req.setAttribute(Constant.LIST_PAGE_UTILS,pageUtils);
        req.getRequestDispatcher("/book/classes/list.jsp").forward(req,resp);

    }

    @Override
    public void saveOrUpdatePage(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String id = req.getParameter("id");
        if(StringUtils.isNotEmpty(id)){
            //更新
            Classes entity = service.findById(Integer.parseInt(id));
            req.setAttribute(Constant.UPDATE_ENTITY,entity);
        }
        //需要分配院系。所以此处院系需要查询出所有的院系信息
        List<Depart> departs = departService.list();
        req.setAttribute(Constant.DEPARTS,departs);
        req.getRequestDispatcher("/book/classes/addOrUpdate.jsp").forward(req,resp);

    }

    @Override
    public void saveOrUpdate(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        //接受表单的数据
        String id = req.getParameter("id");
        String name = req.getParameter("name");
        String notes = req.getParameter("notes");
        String departId = req.getParameter("departId");
        Classes cls=new Classes();
        cls.setName(name);
        cls.setNotes(notes);
        if(StringUtils.isNotEmpty(departId)){
            //说明有分配院系 那么需要查询名称
            Depart depart = departService.findById(Integer.parseInt(departId));
            cls.setDepartId(Integer.parseInt(departId));
            cls.setDepartName(depart.getName());
        }
        if(StringUtils.isNotEmpty(id)){
            //更新
            cls.setId(Integer.parseInt(id));
            service.updateById(cls);
        }
        else{
            //添加
            service.save(cls);
        }
        resp.sendRedirect("/book/classesServlet?action=list");
    }

    @Override
    public void remove(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String id = req.getParameter("id");
        service.deleteById(Integer.parseInt(id));
        //ajax异步相应
        PrintWriter writer = resp.getWriter();
        writer.write("ok");
        writer.flush();
    }

    @Override
    public void findById(HttpServletRequest req, HttpServletResponse resp) throws Exception {

    }
    //根据院系办好查询班级信息
    public void findByDepartId(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        //获取传递的部门编号
        String departId = req.getParameter("departId");
        Classes cls=new Classes();
        cls.setDepartId(Integer.parseInt(departId));
        List<Classes> list = service.list(cls);
        //我们需要把这个集合对象转化为josn字符串，传递给前端的客户端
        String json = JSONArray.toJSONString(list);
        //设置字符编码方式
        resp.setContentType("application/json;charset=utf-8");
        PrintWriter writer = resp.getWriter();
        writer.write(json);
        writer.flush();
    }
}

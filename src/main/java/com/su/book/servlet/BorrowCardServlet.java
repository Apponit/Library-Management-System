package com.su.book.servlet;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.su.book.bean.BorrowCard;
import com.su.book.bean.Student;
import com.su.book.service.IBookTypeService;
import com.su.book.service.IBorrowCardService;
import com.su.book.service.IStudentService;
import com.su.book.service.impl.BookTypeServiceImpl;
import com.su.book.service.impl.BorrowCardServiceImpl;
import com.su.book.service.impl.StudentServiceImpl;
import com.su.sys.bean.SysUser;
import com.su.sys.servlet.BaseServlet;
import com.su.sys.utils.Constant;
import com.su.sys.utils.DateUtils;
import com.su.sys.utils.StringUtils;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet(name="borrowCardServlet",urlPatterns = {"/book/borrowCardServlet"})
public class BorrowCardServlet extends BaseServlet {

    private IBorrowCardService service=new BorrowCardServiceImpl();

    private IStudentService studentService=new StudentServiceImpl();
    @Override
    public void list(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        super.list(req, resp);//处理分页操作
        //获取当前登录的用户信息

        service.listPage(pageUtils,getCurrentLoginUser(req,resp));
        req.setAttribute(Constant.LIST_PAGE_UTILS,pageUtils);
        req.getRequestDispatcher("/book/borrowCard/list.jsp").forward(req,resp);
    }

    @Override
    public void saveOrUpdatePage(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        //需要查询出所有的学生信息
        List<Student> list = studentService.list();
        req.setAttribute("stus",list);
        String id = req.getParameter(Constant.PARAMETEER_ID);
        if(StringUtils.isNotEmpty(id)){
            //更新
            BorrowCard entity = service.findById(Integer.parseInt(id));
            req.setAttribute(Constant.UPDATE_ENTITY,entity);
        }
        //进入添加或更新页面
        req.getRequestDispatcher("/book/borrowCard/addOrUpdate.jsp").forward(req,resp);
    }

    @Override
    public void saveOrUpdate(HttpServletRequest req, HttpServletResponse resp) throws Exception {
    //获取表单提交的数据
        String id = req.getParameter(Constant.PARAMETEER_ID);
        String stuid = req.getParameter("stuid");
        String starttime = req.getParameter("starttime");
        String endtime = req.getParameter("endtime");
        String state = req.getParameter("state");

        BorrowCard card=new BorrowCard();

        if(StringUtils.isNotEmpty(state)){
            card.setState(Integer.parseInt(state));
        }else{
            //为空,设置状态为空弦
            card.setState(0);
        }

        if(StringUtils.isNotEmpty(stuid)){
            Integer stuId=Integer.parseInt(stuid);
            Student stu = studentService.findById(stuId);
            card.setStuid(stuId);
            card.setStuname(stu.getName());
            card.setUserId(stu.getAccount());
        }
        if(StringUtils.isNotEmpty(starttime)){
            //做日期格式的字符串的转化
            card.setStarttime(DateUtils.stringToDate(starttime,DateUtils.DATE_PARTTERN1));
        }
        if(StringUtils.isNotEmpty(endtime)){
            //做日期格式的字符串的转化
            card.setEndtime(DateUtils.stringToDate(endtime,DateUtils.DATE_PARTTERN1));
        }

        if(StringUtils.isNotEmpty(id)){
            //更新操作
            card.setId(Integer.parseInt(id));
            service.updateById(card);
        }else{
            //设置对应的状态
            service.save(card);
        }

        resp.sendRedirect("/book/borrowCardServlet?action=list");
    }

    @Override
    public void remove(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String id = req.getParameter(Constant.PARAMETEER_ID);
        //删除操作，本质上是下架操作，更新状态为3
        BorrowCard entity = service.findById(Integer.parseInt(id));
        entity.setState(3);
        service.updateById(entity);
        PrintWriter writer = resp.getWriter();
        writer.write("ok");
        writer.flush();
    }

    @Override
    public void findById(HttpServletRequest req, HttpServletResponse resp) throws Exception {

    }
    //检查当前登录的用户是否右可用的借书卡
    public void checkHaveCard(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        //根据当前登录的用户查询对应的借书卡信息
        List<BorrowCard>list = service.listCanUseCard(getCurrentLoginUser(req,resp).getId());
        Map<String,Object> map=new HashMap<>();

        String msg="error";
        if(list!=null&&list.size()>0){
            msg="ok";
        }
        map.put("msg",msg);
        map.put("cards",list);
        //把MAP转化为JSON数据
        String s = JSONObject.toJSONString(map);
        resp.setContentType("application/json;charset=utf-8");
        PrintWriter writer = resp.getWriter();
        writer.write(s);
        writer.flush();
    }
}

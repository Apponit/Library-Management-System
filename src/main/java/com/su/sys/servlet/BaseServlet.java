package com.su.sys.servlet;

import com.su.sys.bean.SysUser;
import com.su.sys.utils.Constant;
import com.su.sys.utils.PageUtils;
import com.su.sys.utils.StringUtils;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.lang.reflect.Method;

//系统公共的Servlet，约定客户端提交的请求的action就是在Servl要处理的方法的名称

public abstract class BaseServlet extends HttpServlet {

    protected PageUtils pageUtils;

    //通过反射的方法调用对象中的Action方法
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取传递的参数action
        String action = req.getParameter("action");
        try {
            //获取当前对象对应的method对象
            Method method = this.getClass().getDeclaredMethod(action, HttpServletRequest.class, HttpServletResponse.class);
            //调用方法
            method.invoke(this,req,resp);
        } catch (Exception e) {
            //调用方法执行的时候出现了异常；
            e.printStackTrace();
            //直接查询
        }
    }
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }
    //定义增删改查的基础方法
    public  void list(HttpServletRequest req, HttpServletResponse resp) throws Exception{
        pageUtils=new PageUtils();
        //查询分页相关的参数
        String ps = req.getParameter("pageSize");
        String pn = req.getParameter("pageNum");
        String key=req.getParameter("key");
        //声明默认的分页参数
        int pageSize=5;//默认每页显示5条
        int pageNum=1;//默认显示第一页
        if(StringUtils.isNotEmpty(ps)){
            pageSize=Integer.parseInt(ps);
        }
        if(StringUtils.isNotEmpty(pn)){
            pageNum=Integer.parseInt(pn);
        }

        if(StringUtils.isNotEmpty(key)){
            //如果查询条件补为空，这只当前页唯一
            pageNum=1;

        }
        pageUtils.setPageNum(pageNum);
        pageUtils.setPageSize(pageSize);
        pageUtils.setKey(key);
    };
    public abstract void saveOrUpdatePage(HttpServletRequest req, HttpServletResponse resp) throws Exception;
    public abstract void saveOrUpdate(HttpServletRequest req, HttpServletResponse resp) throws Exception;
    public abstract void remove(HttpServletRequest req, HttpServletResponse resp) throws Exception;
    public abstract void findById(HttpServletRequest req, HttpServletResponse resp) throws Exception;
    public SysUser getCurrentLoginUser(HttpServletRequest req, HttpServletResponse resp){
        HttpSession session = req.getSession();
        Object obj = session.getAttribute(Constant.LOGIN_USER);
        SysUser loginUser=null;//当前登录的用户信息
        if(obj!=null){
            loginUser=(SysUser)obj;
            String rolename = loginUser.getRolename();
            if(rolename.contains("管理员")){
                //当前登录用户是管理员
                loginUser.setIsAdmin(true);
            }else{
                //当前登录用户是普通用户
                loginUser.setIsAdmin(false);
            }
        }
        return loginUser;
    }
}

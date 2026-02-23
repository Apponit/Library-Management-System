package com.su.sys.servlet;

import com.su.sys.bean.SysMenu;
import com.su.sys.bean.SysUser;
import com.su.sys.service.IMenuService;
import com.su.sys.service.IUserService;
import com.su.sys.service.impl.MenuServiceImpl;
import com.su.sys.service.impl.UserServiceImpl;
import com.su.sys.utils.Constant;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

import static com.su.sys.utils.Constant.LOGIN_MENUS;

@WebServlet(name="loginServlet",urlPatterns = {"/sys/loginServlet"})
public class LoginServlet extends HttpServlet {

    private IUserService service=new UserServiceImpl();
    private IMenuService menuService=new MenuServiceImpl();


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //做登录认证的操作
        String userName = req.getParameter("userName");
        String password = req.getParameter("password");
        //根据账号去数据库查询记录
        SysUser user =service.findByName(userName);
        if(user==null){
            //说明账号不存在
            req.setAttribute("msg","登录失败！账号不存在！");
            req.getRequestDispatcher("/login.jsp").forward(req,resp);

        }else if(!password.equals(user.getPassword())){
            //说明密码不正确
            req.setAttribute("msg","登录失败！密码错误！");
            req.getRequestDispatcher("/login.jsp").forward(req,resp);
        }else{
            //说明登陆成功
            //我们需要记录当前登录的用户
            HttpSession session = req.getSession();
            user.setPassword(null);//记录的账号的密码置空，安全考虑
            session.setAttribute(Constant.LOGIN_USER,user);


            //登陆成功后需要获取当前用户的菜单信息
            Integer roleId = user.getRoleId();
            if(roleId!=null){
                //查询对应的菜单信息
                List<SysMenu>menus=menuService.findByRoleId(roleId);
                session.setAttribute(Constant.LOGIN_MENUS,menus);
            }
            resp.sendRedirect("/main.jsp");

        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doGet(req,resp);
    }
}

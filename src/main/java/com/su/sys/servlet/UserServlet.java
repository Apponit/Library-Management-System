package com.su.sys.servlet;

import com.su.sys.bean.SysRole;
import com.su.sys.bean.SysUser;
import com.su.sys.service.IRoleService;
import com.su.sys.service.IUserService;
import com.su.sys.service.impl.RoleServiceImpl;
import com.su.sys.service.impl.UserServiceImpl;
import com.su.sys.utils.Constant;
import com.su.sys.utils.PageUtils;
import com.su.sys.utils.StringUtils;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name = "userServlet",urlPatterns = {"/sys/userServlet"})
public class UserServlet extends BaseServlet{
    private IUserService service=new UserServiceImpl();
    private IRoleService roleService=new RoleServiceImpl();

    @Override
    public void list(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        super.list(req, resp);//调用父类中的list方法万层分页数据的处理
        //做分页的查询
      service.listPage(pageUtils);
        //把查询的用户数据存储在request作用域中
        req.setAttribute(Constant.LIST_PAGE_UTILS,pageUtils);
        //通过服务端转发的方式跳转页面
        req.getRequestDispatcher("/sys/user/list.jsp").forward(req, resp);
        //resp.sendRedirect("/main.jsp");
    }

    @Override
    public void saveOrUpdatePage(HttpServletRequest req, HttpServletResponse resp) throws Exception {

        //查询出所有的角色信息

        List<SysRole> roles = roleService.list(null);
        req.setAttribute("roles",roles);

        //表示需要进入到addorupdata.jsp界面
        //需要获取客户提交的ID
        String id = req.getParameter("id");
        if(StringUtils.isNotEmpty(id)){
            //说明是更新操作，那么我们需要根据ID查询出用户的具体的信息
            SysUser user = service.findById(Integer.parseInt(id));
            req.setAttribute("entity",user);
        }
        req.getRequestDispatcher("/sys/user/addOrUpdate.jsp").forward(req,resp);

    }

    @Override
    public void saveOrUpdate(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        //添加数据
        //获取客户端提交的数据
        String id=req.getParameter("id");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String nickname = req.getParameter("nickname");
        String img= req.getParameter("img");
        String roleId=req.getParameter("roleId");
        SysUser user = new SysUser();

        if(StringUtils.isNotEmpty(roleId)){
            //根据角色Id查询出对应信息
            SysRole role = roleService.findById(Integer.parseInt(roleId));
            user.setRoleId(Integer.parseInt(roleId));
            user.setRolename(role.getName());
        }
        user.setUsername(username);
        user.setPassword(password);
        user.setNickname(nickname);
        user.setImg(img);
        //调用service的方法完成数据的存储
        if(StringUtils.isNotEmpty(id)){
            //表示是更新操作
            user.setId(Integer.parseInt(id));
            service.updateById(user);//更新用户信息

        }else{
            //表示是添加操作
            service.save(user);
            //System.out.println(user);
            //数据的展示
        }

        resp.sendRedirect("/sys/userServlet?action="+ Constant.BASE_ACTION_LIST);
    }

    @Override
    public void remove(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String id = req.getParameter("id");
        int count=service.deleteById(Integer.parseInt(id));
        PrintWriter writer=resp.getWriter();
        writer.write(count+"");
        writer.flush();
        writer.close();
    }

    @Override
    public void findById(HttpServletRequest req, HttpServletResponse resp) throws Exception {

    }




}

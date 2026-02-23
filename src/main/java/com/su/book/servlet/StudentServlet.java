package com.su.book.servlet;

import com.su.book.bean.Classes;
import com.su.book.bean.Depart;
import com.su.book.bean.Student;
import com.su.book.service.IClassService;
import com.su.book.service.IDepartService;
import com.su.book.service.IStudentService;
import com.su.book.service.impl.ClassesServiceImpl;
import com.su.book.service.impl.DepartServiceImpl;
import com.su.book.service.impl.StudentServiceImpl;
import com.su.sys.bean.SysRole;
import com.su.sys.bean.SysUser;
import com.su.sys.service.IRoleService;
import com.su.sys.service.IUserService;
import com.su.sys.service.impl.RoleServiceImpl;
import com.su.sys.service.impl.UserServiceImpl;
import com.su.sys.servlet.BaseServlet;
import com.su.sys.utils.Constant;
import com.su.sys.utils.StringUtils;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.util.List;


@WebServlet(name="studentServlet",urlPatterns = {"/book/studentServlet"})
public class StudentServlet extends BaseServlet {

    private IStudentService service=new StudentServiceImpl();

    private IDepartService departService=new DepartServiceImpl();

    private IClassService classService=new ClassesServiceImpl();

    private IUserService userService =new UserServiceImpl();

    private IRoleService roleService=new RoleServiceImpl();

    @Override
    public void list(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        super.list(req, resp);
        service.listPage(pageUtils);
        //存储数据到作用域
        req.setAttribute(Constant.LIST_PAGE_UTILS,pageUtils);
        req.getRequestDispatcher("/book/student/list.jsp").forward(req,resp);
    }

    @Override
    public void saveOrUpdatePage(HttpServletRequest req, HttpServletResponse resp) throws Exception {

        //查询出所以的院系信息
        List<Depart> departs = departService.list();
        req.setAttribute(Constant.DEPARTS,departs);
        String id = req.getParameter("id");
        if(StringUtils.isNotEmpty(id)){
            //更新
            Student entity = service.findById(Integer.parseInt(id));
            //需要根据班级找到院系
            Classes cls = classService.findById(entity.getClassid());
            entity.setDepartId(cls.getDepartId());
            req.setAttribute(Constant.UPDATE_ENTITY,entity);
        }
        req.getRequestDispatcher("/book/student/addOrUpdate.jsp").forward(req,resp);
    }

    @Override
    public void saveOrUpdate(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String id = req.getParameter("id");
        String name = req.getParameter("name");
        String stuno = req.getParameter("stuno");
        String age = req.getParameter("age");
        String gender = req.getParameter("gender");
        String talephone = req.getParameter("talephone");
        String email = req.getParameter("email");
        String wechat = req.getParameter("wechat");
        String address = req.getParameter("address");
        String classid = req.getParameter("classid");

        Student student=new Student();
        student.setName(name);
        student.setStuno(stuno);
        student.setGender(gender);
        student.setEmail(email);
        student.setTalephone(talephone);
        student.setWechat(wechat);
        student.setAddress(address);
        if(StringUtils.isNotEmpty(age)){
            student.setAge(Integer.parseInt(age));
        }
        if(StringUtils.isNotEmpty(classid)){
            Integer classId = Integer.parseInt(classid);
            //根据班级信息查询出对应的班级信息
            Classes classes = classService.findById(classId);
            //根据班级信息找到对应的院系信息
            Depart depart = departService.findById(classes.getDepartId());
            student.setClassname(classes.getName());
            student.setDepartname(depart.getName());
            student.setClassid(classId);
        }
        if(StringUtils.isNotEmpty(id)){
            //更新数据
            student.setId(Integer.parseInt(id));
            Student stu = service.findById(Integer.parseInt(id));
            SysUser user = userService.findById(stu.getAccount());
            //更新为当前表单提交的数据
            user.setUsername(student.getName());
            user.setNickname(student.getName());
            user.setId(stu.getAccount());
            userService.updateById(user);//同步更新账号信息中的信息
            student.setAccount(stu.getAccount());
            service.updateById(student);//工薪学生信息
        }else{
            //insert
            //warn create student need create the information of username in the meanwhile
            SysUser user=new SysUser();
            user.setUsername(student.getName());
            user.setNickname(student.getName());
            user.setPassword("123");//default password
            //create student need be given default role (student)
            SysRole role=new SysRole();
            role.setName(Constant.ROLE_STUDENT);
            List<SysRole> roles = roleService.list(role);
            if(roles!=null&&roles.size()>0){
                role = roles.get(0);
                user.setRoleId(role.getId());
                user.setRolename(role.getName());
            }
            //create username
            userService.save(user);
            //list the new username
            user=userService.findByName(user.getUsername());
            student.setAccount(user.getId());//trap the username
            //user.setRoleId();
            service.save(student);
        }
        //list the student information again
        resp.sendRedirect("/book/studentServlet?action=list");
    }

    @Override
    public void remove(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String id = req.getParameter(Constant.PARAMETEER_ID);
        service.deleteById(Integer.parseInt(id));
        PrintWriter writer = resp.getWriter();
        writer.write("ok");
        writer.flush();
    }

    @Override
    public void findById(HttpServletRequest req, HttpServletResponse resp) throws Exception {

    }
}

package com.su.sys.dao.impl;

import com.su.sys.bean.SysUser;
import com.su.sys.dao.IUserDao;
import com.su.sys.utils.MyDbUtils;
import com.su.sys.utils.PageUtils;
import com.su.sys.utils.StringUtils;
import jdk.internal.cmm.SystemResourcePressureImpl;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.ResultSetHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/*
* 系统用户Dao的实现类
* */
public class UserDaoImpl implements IUserDao {

    @Override
    public List<SysUser> list(SysUser user) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from sys_user where 1 = 1";
        if(user.getRoleId()!=null&&user.getRoleId()>0){
            //添加查询的条件
            sql=sql+" and role_id="+user.getRoleId();

        }
        try {
            //BeanLisrHandle会自动帮助我们玩车是哪个字段和属性的映射，前提是属性和字段完全一致，此处不会通过驼峰命名法转换；
            //List<SysUser> list = queryRunner.query(sql, new BeanListHandler<SysUser>(SysUser.class));
            List<SysUser> list = queryRunner.query(sql, new ResultSetHandler<List<SysUser>>() {
                @Override
                public List<SysUser> handle(ResultSet resultSet) throws SQLException {
                    //存储返回结果的容器
                    List<SysUser> list =new ArrayList<>();
                    while(resultSet.next()){
                        //每次循环一次user存储一条数据
                        SysUser user =new SysUser();
                        user.setId(resultSet.getInt("id"));
                        user.setUsername(resultSet.getString("username"));
                        user.setPassword(resultSet.getString("password"));
                        user.setNickname(resultSet.getString("nickname"));
                        user.setRoleId(resultSet.getInt("role_id"));
                        user.setRolename(resultSet.getString("rolename"));
                        user.setImg(resultSet.getString("img"));
                        user.setCreateTime(resultSet.getDate("create_time"));
                        list.add(user);//把查询的记录封装到容器中；
                    }
                    return list;
                }
            });
            return list;//返回查询的结果
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }
    //分页查询
    /**
     *分页查询
     * @param pageUtils 页数 前端传递过来从一开始
     *
     */
    @Override
    public List<SysUser> listPage(PageUtils pageUtils) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from sys_user limit ?,?";
        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            //需要带条件查询
            sql="select * from sys_user where username like '%"+pageUtils.getKey()+"%' or nickName like '%"+pageUtils.getKey()+"%' limit ?,?";
        }

        //计算分页开始的位置
        int startNum=pageUtils.getStart();
        try {
            //BeanLisrHandle会自动帮助我们玩车是哪个字段和属性的映射，前提是属性和字段完全一致，此处不会通过驼峰命名法转换；
            //List<SysUser> list = queryRunner.query(sql, new BeanListHandler<SysUser>(SysUser.class));
            List<SysUser> list = queryRunner.query(sql, new ResultSetHandler<List<SysUser>>() {
                @Override
                public List<SysUser> handle(ResultSet resultSet) throws SQLException {
                    //存储返回结果的容器
                    List<SysUser> list =new ArrayList<>();
                    while(resultSet.next()){
                        //每次循环一次user存储一条数据
                        SysUser user =new SysUser();
                        user.setId(resultSet.getInt("id"));
                        user.setUsername(resultSet.getString("username"));
                        user.setPassword(resultSet.getString("password"));
                        user.setNickname(resultSet.getString("nickname"));
                        user.setRoleId(resultSet.getInt("role_id"));
                        user.setRolename(resultSet.getString("rolename"));
                        user.setImg(resultSet.getString("img"));
                        user.setCreateTime(resultSet.getDate("create_time"));
                        list.add(user);//把查询的记录封装到容器中；
                    }
                    return list;
                }
            },startNum,pageUtils.getPageSize());
            return list;//返回查询的结果
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }

    @Override
    public int save(SysUser user) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "insert into sys_user(username,password,nickname,img,role_id,rolename)values(?,?,?,?,?,?)";
        try {
            return queryRunner.update(sql,user.getUsername(),user.getPassword(),user.getNickname(),user.getImg(),user.getRoleId(),user.getRolename());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return -1;
    }

    @Override
    public SysUser findById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from sys_user where id=?";
        try {
            //BeanLisrHandle会自动帮助我们玩车是哪个字段和属性的映射，前提是属性和字段完全一致，此处不会通过驼峰命名法转换；
            //List<SysUser> list = queryRunner.query(sql, new BeanListHandler<SysUser>(SysUser.class));
            SysUser user = queryRunner.query(sql, new ResultSetHandler<SysUser>() {
                @Override
                public SysUser handle(ResultSet resultSet) throws SQLException {
                    //存储返回结果的容器
                    //List<SysUser> list =new ArrayList<>();
                    if(resultSet.next()){
                        //每次循环一次user存储一条数据
                        SysUser user =new SysUser();
                        user.setId(resultSet.getInt("id"));
                        user.setUsername(resultSet.getString("username"));
                        user.setPassword(resultSet.getString("password"));
                        user.setNickname(resultSet.getString("nickname"));
                        user.setRoleId(resultSet.getInt("role_id"));
                        user.setRolename(resultSet.getString("rolename"));
                        user.setImg(resultSet.getString("img"));
                        user.setCreateTime(resultSet.getDate("create_time"));
                        //list.add(user);//把查询的记录封装到容器中；
                        return user;
                    }
                    return null;
                }
            },id);
            return user;//返回查询的结果
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }

    @Override
    public int updateById(SysUser user) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "update sys_user set username=?,password=?,nickname=?,img=?,role_id=?,rolename=? where id=?";
        try {
            return queryRunner.update(sql,user.getUsername(),user.getPassword(),user.getNickname(),user.getImg(),user.getRoleId(),user.getRolename(),user.getId());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return -1;
    }

    @Override
    public int delateById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql="delete from sys_user where id=?";

        try {
            return queryRunner.update(sql,id);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return -1;
    }

    @Override
    public int count(PageUtils pageUtils) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select count(1) from sys_user ";
        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            sql = "select count(1) from sys_user where username like '%"+pageUtils.getKey()+"%' or nickName like '%"+pageUtils.getKey()+"%'";
        }
        try {
            return queryRunner.query(sql, new ResultSetHandler<Integer>() {
                @Override
                public Integer handle(ResultSet resultSet) throws SQLException {
                    resultSet.next();
                    return resultSet.getInt(1);
                }
            });
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public List<SysUser> findByName(String userName) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from sys_user where username = ?";
        try {
            //BeanLisrHandle会自动帮助我们玩车是哪个字段和属性的映射，前提是属性和字段完全一致，此处不会通过驼峰命名法转换；
            //List<SysUser> list = queryRunner.query(sql, new BeanListHandler<SysUser>(SysUser.class));
            return queryRunner.query(sql, new ResultSetHandler<List<SysUser>>() {
                @Override
                public List<SysUser> handle(ResultSet resultSet) throws SQLException {
                    //存储返回结果的容器
                    List<SysUser> list =new ArrayList<>();
                    while(resultSet.next()){
                        //每次循环一次user存储一条数据
                        SysUser user =new SysUser();
                        user.setId(resultSet.getInt("id"));
                        user.setUsername(resultSet.getString("username"));
                        user.setPassword(resultSet.getString("password"));
                        user.setNickname(resultSet.getString("nickname"));
                        user.setRoleId(resultSet.getInt("role_id"));
                        user.setRolename(resultSet.getString("rolename"));
                        user.setImg(resultSet.getString("img"));
                        user.setCreateTime(resultSet.getDate("create_time"));
                        //list.add(user);//把查询的记录封装到容器中；
                        list.add(user);
                    }
                    return list;
                }
            },userName);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }


    public static void main(String[] args){
        IUserDao dao = new UserDaoImpl();

    }
}

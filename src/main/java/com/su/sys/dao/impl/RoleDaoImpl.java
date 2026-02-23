package com.su.sys.dao.impl;

import com.su.sys.bean.SysRole;
import com.su.sys.bean.SysRoleMenu;
import com.su.sys.bean.SysUser;
import com.su.sys.dao.IRoleDao;
import com.su.sys.utils.MyDbUtils;
import com.su.sys.utils.PageUtils;
import com.su.sys.utils.StringUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.ResultSetHandler;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RoleDaoImpl implements IRoleDao {
    @Override
    public List<SysRole> list(SysRole entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from sys_role where 1=1";
        if(entity!=null){
            if(StringUtils.isNotEmpty(entity.getName())){
                sql+=" and name ='"+entity.getName()+"'";
            }
        }

        try {
            //BeanLisrHandle会自动帮助我们玩车是哪个字段和属性的映射，前提是属性和字段完全一致，此处不会通过驼峰命名法转换；
            //List<SysUser> list = queryRunner.query(sql, new BeanListHandler<SysUser>(SysUser.class));
            List<SysRole> list = queryRunner.query(sql, new ResultSetHandler<List<SysRole>>() {
                @Override
                public List<SysRole> handle(ResultSet resultSet) throws SQLException {
                    //存储返回结果的容器
                    List<SysRole> list =new ArrayList<>();
                    while(resultSet.next()){
                        //每次循环一次user存储一条数据
                        SysRole entity =new SysRole();
                        entity.setId(resultSet.getInt("id"));
                        entity.setName(resultSet.getString("name"));
                        entity.setNotes(resultSet.getString("notes"));
                        entity.setCreateTime(resultSet.getDate("create_time"));
                        list.add(entity);//把查询的记录封装到容器中；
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

    @Override
    public List<SysRole> listPage(PageUtils pageUtils) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from sys_role limit ?,?";
        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            //需要带条件查询
            sql="select * from sys_role where name like '%"+pageUtils.getKey()+"%' or notes like '%"+pageUtils.getKey()+"%' limit ?,?";
        }

        //计算分页开始的位置
        int startNum=pageUtils.getStart();
        try {
            //BeanLisrHandle会自动帮助我们玩车是哪个字段和属性的映射，前提是属性和字段完全一致，此处不会通过驼峰命名法转换；
            //List<SysUser> list = queryRunner.query(sql, new BeanListHandler<SysUser>(SysUser.class));
            List<SysRole> list = queryRunner.query(sql, new ResultSetHandler<List<SysRole>>() {
                @Override
                public List<SysRole> handle(ResultSet resultSet) throws SQLException {
                    //存储返回结果的容器
                    List<SysRole> list =new ArrayList<>();
                    while(resultSet.next()){
                        //每次循环一次user存储一条数据
                        SysRole entity =new SysRole();
                        entity.setId(resultSet.getInt("id"));
                        entity.setName(resultSet.getString("name"));
                        entity.setNotes(resultSet.getString("notes"));
                        entity.setCreateTime(resultSet.getDate("create_time"));
                        list.add(entity);//把查询的记录封装到容器中；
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
    public int save(SysRole entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql="insert into sys_role(name,notes) values(?,?)";
        try {
            return queryRunner.update(sql,entity.getName(),entity.getNotes());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public SysRole findById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from sys_role where id=?";
        try {
            //BeanLisrHandle会自动帮助我们玩车是哪个字段和属性的映射，前提是属性和字段完全一致，此处不会通过驼峰命名法转换；
            //List<SysUser> list = queryRunner.query(sql, new BeanListHandler<SysUser>(SysUser.class));
            return  queryRunner.query(sql, new ResultSetHandler<SysRole>() {
                @Override
                public SysRole handle(ResultSet resultSet) throws SQLException {
                    //存储返回结果的容器
                    //List<SysRole> list =new ArrayList<>();
                    if (resultSet.next()){
                        //每次循环一次user存储一条数据
                        SysRole entity =new SysRole();
                        entity.setId(resultSet.getInt("id"));
                        entity.setName(resultSet.getString("name"));
                        entity.setNotes(resultSet.getString("notes"));
                        entity.setCreateTime(resultSet.getDate("create_time"));
                        //list.add(entity);//把查询的记录封装到容器中；
                        return entity;
                    }
                    return null;
                }
            },id);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }

    @Override
    public int updateById(SysRole entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql="update  sys_role set name=?,notes=? where id=?";
        try {
            return queryRunner.update(sql,entity.getName(),entity.getNotes(),entity.getId());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public int delateById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql="delete from sys_role where id=?";
        try {
            return queryRunner.update(sql,id);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public int count(PageUtils pageUtils) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select count(1) from sys_role ";
        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            sql = "select count(1) from sys_role where username like '%"+pageUtils.getKey()+"%' or nickName like '%"+pageUtils.getKey()+"%'";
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
    public void deleteMenuByRoleId(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql="delete from sys_role_menu where role_id=?";
        try {
             queryRunner.update(sql,id);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }

    @Override
    public void saveDispatcherMenu(int roleId, String menuId) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql="insert into sys_role_menu(role_id,menu_id) values(?,?)";
        try {
            queryRunner.update(sql,roleId,menuId);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }

    @Override
    public List<SysRoleMenu> queryByRoleId(int roleId) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from sys_role_menu where role_id=?";
        try {
            //BeanLisrHandle会自动帮助我们玩车是哪个字段和属性的映射，前提是属性和字段完全一致，此处不会通过驼峰命名法转换；
            //List<SysUser> list = queryRunner.query(sql, new BeanListHandler<SysUser>(SysUser.class));
            List<SysRoleMenu> list = queryRunner.query(sql, new ResultSetHandler<List<SysRoleMenu>>() {
                @Override
                public List<SysRoleMenu> handle(ResultSet resultSet) throws SQLException {
                    //存储返回结果的容器
                    List<SysRoleMenu> list =new ArrayList<>();
                    while(resultSet.next()){
                        //每次循环一次user存储一条数据
                        SysRoleMenu entity =new SysRoleMenu();
                        entity.setId(resultSet.getInt("id"));
                        entity.setRoleId(resultSet.getInt("role_id"));
                        entity.setMenuId(resultSet.getInt("menu_id"));
                        list.add(entity);//把查询的记录封装到容器中；
                    }
                    return list;
                }
            },roleId);
            return list;//返回查询的结果
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }
}

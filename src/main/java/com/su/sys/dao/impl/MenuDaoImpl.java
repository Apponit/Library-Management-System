package com.su.sys.dao.impl;

import com.su.sys.bean.SysMenu;
import com.su.sys.bean.SysRole;
import com.su.sys.dao.IMenuDao;
import com.su.sys.utils.MyDbUtils;
import com.su.sys.utils.PageUtils;
import com.su.sys.utils.StringUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.ResultSetHandler;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MenuDaoImpl implements IMenuDao {
    @Override
    public List<SysMenu> list(SysMenu entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from sys_menu order by seq asc";
        try {
            //BeanLisrHandle会自动帮助我们玩车是哪个字段和属性的映射，前提是属性和字段完全一致，此处不会通过驼峰命名法转换；
            //List<SysUser> list = queryRunner.query(sql, new BeanListHandler<SysUser>(SysUser.class));
            List<SysMenu> list = queryRunner.query(sql, new ResultSetHandler<List<SysMenu>>() {
                @Override
                public List<SysMenu> handle(ResultSet resultSet) throws SQLException {
                    //存储返回结果的容器
                    List<SysMenu> list =new ArrayList<>();
                    while(resultSet.next()){
                        //每次循环一次user存储一条数据
                        SysMenu entity =new SysMenu();
                        entity.setId(resultSet.getInt("id"));
                        entity.setName(resultSet.getString("name"));
                        entity.setUrl(resultSet.getString("url"));
                        entity.setParentId(resultSet.getInt("parent_id"));
                        entity.setSeq(resultSet.getInt("seq"));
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
    public List<SysMenu> listPage(PageUtils pageUtils) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from sys_menu where parent_id==-1 limit ?,?";
        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            //需要带条件查询
            sql="select * from sys_menu where parent_id==-1 and name like '%"+pageUtils.getKey()+"%' limit ?,?";
        }

        //计算分页开始的位置
        int startNum=pageUtils.getStart();
        try {
            //BeanLisrHandle会自动帮助我们玩车是哪个字段和属性的映射，前提是属性和字段完全一致，此处不会通过驼峰命名法转换；
            //List<SysUser> list = queryRunner.query(sql, new BeanListHandler<SysUser>(SysUser.class));
            List<SysMenu> list = queryRunner.query(sql, new ResultSetHandler<List<SysMenu>>() {
                @Override
                public List<SysMenu> handle(ResultSet resultSet) throws SQLException {
                    //存储返回结果的容器
                    List<SysMenu> list =new ArrayList<>();
                    while(resultSet.next()){
                        //每次循环一次user存储一条数据
                        SysMenu entity =new SysMenu();
                        entity.setId(resultSet.getInt("id"));
                        entity.setName(resultSet.getString("name"));
                        entity.setUrl(resultSet.getString("url"));
                        entity.setParentId(resultSet.getInt("parent_id"));
                        entity.setSeq(resultSet.getInt("seq"));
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
    public int save(SysMenu entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql="insert into sys_menu(name,url,parent_id,seq) values(?,?,?,?)";
        try {
            return queryRunner.update(sql,entity.getName(),entity.getUrl(),entity.getParentId(),entity.getSeq());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public SysMenu findById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from sys_menu where id=?";
        try {
            //BeanLisrHandle会自动帮助我们玩车是哪个字段和属性的映射，前提是属性和字段完全一致，此处不会通过驼峰命名法转换；
            //List<SysUser> list = queryRunner.query(sql, new BeanListHandler<SysUser>(SysUser.class));
            return  queryRunner.query(sql, new ResultSetHandler<SysMenu>() {
                @Override
                public SysMenu handle(ResultSet resultSet) throws SQLException {
                    //存储返回结果的容器
                    //List<SysMenu> list =new ArrayList<>();
                    if (resultSet.next()){
                        //每次循环一次user存储一条数据
                        SysMenu entity =new SysMenu();
                        entity.setId(resultSet.getInt("id"));
                        entity.setName(resultSet.getString("name"));
                        entity.setUrl(resultSet.getString("url"));
                        entity.setParentId(resultSet.getInt("parent_id"));
                        entity.setSeq(resultSet.getInt("seq"));
                        entity.setCreateTime(resultSet.getDate("create_time"));
                        return entity;
                    }
                    return null;
                }
            },id);
            //return list;//返回查询的结果
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }

    @Override
    public int updateById(SysMenu entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "update sys_menu set name=?,url=?,parent_id=?,seq=? where id=?";
        try {
            return queryRunner.update(sql,entity.getName(),entity.getUrl(),entity.getParentId(),entity.getSeq(),entity.getId());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public int delateById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "delete from sys_menu where id=?";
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
        String sql = "select count(1) from sys_menu ";
        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            sql = "select count(1) from sys_menu where username like '%"+pageUtils.getKey()+"%' or nickName like '%"+pageUtils.getKey()+"%'";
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
    public List<SysMenu> getAllParent() {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from sys_menu where parent_id = -1";
        try {
            //BeanLisrHandle会自动帮助我们玩车是哪个字段和属性的映射，前提是属性和字段完全一致，此处不会通过驼峰命名法转换；
            //List<SysUser> list = queryRunner.query(sql, new BeanListHandler<SysUser>(SysUser.class));
            List<SysMenu> list = queryRunner.query(sql, new ResultSetHandler<List<SysMenu>>() {
                @Override
                public List<SysMenu> handle(ResultSet resultSet) throws SQLException {
                    //存储返回结果的容器
                    List<SysMenu> list =new ArrayList<>();
                    while(resultSet.next()){
                        //每次循环一次user存储一条数据
                        SysMenu entity =new SysMenu();
                        entity.setId(resultSet.getInt("id"));
                        entity.setName(resultSet.getString("name"));
                        entity.setUrl(resultSet.getString("url"));
                        entity.setParentId(resultSet.getInt("parent_id"));
                        entity.setSeq(resultSet.getInt("seq"));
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
    public boolean isDispatcher(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String  sql="select count(1) from sys_role_menu where menu_id=?";
        try {
             return queryRunner.query(sql, new ResultSetHandler<Boolean>() {
                @Override
                public Boolean handle(ResultSet resultSet) throws SQLException {
                    resultSet.next();
                    int count = resultSet.getInt(1);
                    return count>0?true:false;
                }
            },id);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean haveSubMenu(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String  sql="select count(1) from sys_menu where parent_id=?";
        try {
            return queryRunner.query(sql, new ResultSetHandler<Boolean>() {
                @Override
                public Boolean handle(ResultSet resultSet) throws SQLException {
                    resultSet.next();
                    int count = resultSet.getInt(1);
                    return count>0?true:false;
                }
            },id);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return false;
    }

    @Override
    public List<SysMenu> findByRoleId(Integer roleId) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from sys_menu where id in (select menu_id from sys_role_menu where  role_id=?) order by seq asc";
        try {
            //BeanLisrHandle会自动帮助我们玩车是哪个字段和属性的映射，前提是属性和字段完全一致，此处不会通过驼峰命名法转换；
            //List<SysUser> list = queryRunner.query(sql, new BeanListHandler<SysUser>(SysUser.class));
            List<SysMenu> list = queryRunner.query(sql, new ResultSetHandler<List<SysMenu>>() {
                @Override
                public List<SysMenu> handle(ResultSet resultSet) throws SQLException {
                    //存储返回结果的容器
                    List<SysMenu> list =new ArrayList<>();
                    while(resultSet.next()){
                        //每次循环一次user存储一条数据
                        SysMenu entity =new SysMenu();
                        entity.setId(resultSet.getInt("id"));
                        entity.setName(resultSet.getString("name"));
                        entity.setUrl(resultSet.getString("url"));
                        entity.setParentId(resultSet.getInt("parent_id"));
                        entity.setSeq(resultSet.getInt("seq"));
                        entity.setCreateTime(resultSet.getDate("create_time"));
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

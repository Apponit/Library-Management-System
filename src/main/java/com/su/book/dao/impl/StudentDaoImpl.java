package com.su.book.dao.impl;

import com.su.book.bean.Classes;
import com.su.book.bean.Depart;
import com.su.book.bean.Student;
import com.su.book.dao.IStudentDao;
import com.su.sys.utils.MyDbUtils;
import com.su.sys.utils.PageUtils;
import com.su.sys.utils.StringUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.ResultSetHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDaoImpl implements IStudentDao {
    @Override
    public List<Student> listPage(PageUtils pageUtils) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from t_student limit ?,?";

        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            sql = "select * from t_student where name like '%"+pageUtils.getKey()+"%' limit ?,?";
        }

        //计算分页开始的位置
        int startNum=pageUtils.getStart();
        try {
            //BeanLisrHandle会自动帮助我们玩车是哪个字段和属性的映射，前提是属性和字段完全一致，此处不会通过驼峰命名法转换；

            List<Student> list = queryRunner.query(sql, new BeanListHandler<Student>(Student.class),startNum,pageUtils.getPageSize());

            return list;//返回查询的结果
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }

    @Override
    public int count(PageUtils pageUtils) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select count(1) from t_student ";

        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            sql = "select count(1) from t_student where name like '%"+pageUtils.getKey()+"%'";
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
    public int save(Student entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql="insert into t_student (account,name,stuno,age,gender,email,talephone,wechat,address,classid,classname,departname) values(?,?,?,?,?,?,?,?,?,?,?,?)";
        try {
            return queryRunner.update(sql,entity.getAccount(),entity.getName(),entity.getStuno(),entity.getAge(),entity.getGender(),entity.getEmail(),
                    entity.getTalephone(),entity.getWechat(),entity.getAddress(),entity.getClassid(),entity.getClassname(),entity.getDepartname());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public Student findById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from t_student where id=?";

        try {
            //BeanLisrHandle会自动帮助我们玩车是哪个字段和属性的映射，前提是属性和字段完全一致，此处不会通过驼峰命名法转换；

            List<Student> list = queryRunner.query(sql, new BeanListHandler<Student>(Student.class),id);
            if(list!=null&&list.size()>0){
                return list.get(0);
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }

    @Override
    public int updateById(Student entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql="update t_student set account=?,name=?,stuno=?,age=?,gender=?,email=? ,talephone=? ,wechat=?,address=?,classid=?,classname=?,departname=? where id=?";
        try {
            return queryRunner.update(sql,entity.getAccount(),entity.getName(),entity.getStuno(),entity.getAge(),entity.getGender(),entity.getEmail(),
                    entity.getTalephone(),entity.getWechat(),entity.getAddress(),entity.getClassid(),entity.getClassname(),entity.getDepartname(),entity.getId());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public int deleteById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql="delete from t_student where id=?";
        try {
            return queryRunner.update(sql,id);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public List<Student> list() {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from t_student ";
        try {
            //BeanLisrHandle会自动帮助我们玩车是哪个字段和属性的映射，前提是属性和字段完全一致，此处不会通过驼峰命名法转换；

            List<Student> list = queryRunner.query(sql, new BeanListHandler<Student>(Student.class));

            return list;//返回查询的结果
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }
}

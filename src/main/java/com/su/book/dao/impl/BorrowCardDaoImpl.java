package com.su.book.dao.impl;

import com.su.book.bean.Book;
import com.su.book.bean.BorrowCard;
import com.su.book.dao.IBorrowCardDao;
import com.su.sys.bean.SysUser;
import com.su.sys.utils.MyDbUtils;
import com.su.sys.utils.PageUtils;
import com.su.sys.utils.StringUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.ResultSetHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class BorrowCardDaoImpl implements IBorrowCardDao {
    @Override
    public List<BorrowCard> listPage(PageUtils pageUtils,SysUser user) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from t_borrow_card where 1=1";

        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            sql += " and stuname like '%"+pageUtils.getKey()+"%'";
        }

        if(user!=null&&user.getIsAdmin()==false){
            //不是管理员
            sql += " and userid="+user.getId();
        }
        sql+=" limit ?,?";
        //计算分页开始的位置
        int startNum=pageUtils.getStart();
        try {
            //BeanLisrHandle会自动帮助我们玩车是哪个字段和属性的映射，前提是属性和字段完全一致，此处不会通过驼峰命名法转换；

            List<BorrowCard> list = queryRunner.query(sql, new BeanListHandler<BorrowCard>(BorrowCard.class),startNum,pageUtils.getPageSize());

            return list;//返回查询的结果
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }

    @Override
    public int count(PageUtils pageUtils, SysUser user) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select count(1) from t_borrow_card where 1=1";

        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            sql += " and stuname like '%"+pageUtils.getKey()+"%'";
        }

        if(user!=null&&user.getIsAdmin()==false){
            //不是管理员
            sql += " and userid="+user.getId();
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
    public List<BorrowCard> list() {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from t_borrow_card";
        try {
            //BeanLisrHandle会自动帮助我们玩车是哪个字段和属性的映射，前提是属性和字段完全一致，此处不会通过驼峰命名法转换；

            List<BorrowCard> list = queryRunner.query(sql, new BeanListHandler<BorrowCard>(BorrowCard.class));

            return list;//返回查询的结果
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }

    @Override
    public BorrowCard findById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from t_borrow_card where id=?";
        try {
            //BeanLisrHandle会自动帮助我们玩车是哪个字段和属性的映射，前提是属性和字段完全一致，此处不会通过驼峰命名法转换；

            List<BorrowCard> list = queryRunner.query(sql, new BeanListHandler<BorrowCard>(BorrowCard.class),id);
            if(list!=null&&list.size()>0){
                return list.get(0);//返回查询的结果
            }

        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }

    @Override
    public int save(BorrowCard entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "insert into t_borrow_card(stuid,userid,stuname,state,starttime,endtime)values(?,?,?,?,?,?)";
        try {
            return queryRunner.update(sql,entity.getStuid(),entity.getUserId(),entity.getStuname(),entity.getState(),entity.getStarttime(),entity.getEndtime());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public int updateById(BorrowCard entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "update t_borrow_card set stuid=?,stuname=?,userid=? ,state=?,starttime=?,endtime=? where id = ?";
        try {
            return queryRunner.update(sql,entity.getStuid(),entity.getStuname(),entity.getUserId(),entity.getState(),entity.getStarttime(),entity.getEndtime(),entity.getId());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public int deleteById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql="delete from t_borrow_card where id=?";
        try {
            return queryRunner.update(sql,id);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public List<BorrowCard> listCanUseCard(Integer userId) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from t_borrow_card where userid=? and state = 0";
        try {
            //BeanLisrHandle会自动帮助我们玩车是哪个字段和属性的映射，前提是属性和字段完全一致，此处不会通过驼峰命名法转换；

            List<BorrowCard> list = queryRunner.query(sql, new BeanListHandler<BorrowCard>(BorrowCard.class),userId);

            return list;//返回查询的结果
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }
}

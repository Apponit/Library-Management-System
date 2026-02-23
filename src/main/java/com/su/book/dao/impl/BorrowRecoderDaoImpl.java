package com.su.book.dao.impl;

import com.su.book.bean.BorrowCard;
import com.su.book.bean.BorrowRecorder;
import com.su.book.dao.IBorrowRecoderDao;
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

public class BorrowRecoderDaoImpl implements IBorrowRecoderDao {




    @Override
    public List<BorrowRecorder> listPage(PageUtils pageUtils, SysUser user) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from t_borrow_recoder where 1=1";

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

            List<BorrowRecorder> list = queryRunner.query(sql, new BeanListHandler<BorrowRecorder>(BorrowRecorder.class),startNum,pageUtils.getPageSize());

            return list;//返回查询的结果
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }

    @Override
    public int count(PageUtils pageUtils, SysUser user) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select count(1) from t_borrow_recoder where 1=1";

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
    public List<BorrowRecorder> list() {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from t_borrow_recoder where 1=1";
        try {
            //BeanLisrHandle会自动帮助我们玩车是哪个字段和属性的映射，前提是属性和字段完全一致，此处不会通过驼峰命名法转换；

            List<BorrowRecorder> list = queryRunner.query(sql, new BeanListHandler<BorrowRecorder>(BorrowRecorder.class));

            return list;//返回查询的结果
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }

    @Override
    public BorrowRecorder findById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from t_borrow_recoder where id=?";
        try {
            //BeanLisrHandle会自动帮助我们玩车是哪个字段和属性的映射，前提是属性和字段完全一致，此处不会通过驼峰命名法转换；

            List<BorrowRecorder> list = queryRunner.query(sql, new BeanListHandler<BorrowRecorder>(BorrowRecorder.class),id);
            if(list!=null && list.size()>0){
                return list.get(0);//返回查询的结果
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }

    @Override
    public int save(BorrowRecorder entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql="insert into t_borrow_recoder(cardid,bookid,bookname,userid,stuname)values(?,?,?,?,?)";
        try {
            return queryRunner.update(sql,entity.getCardid(),entity.getBookid(),entity.getBookname(),entity.getUserid(),entity.getStuname());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public int updateById(BorrowRecorder entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "update t_borrow_recoder set endtime = now() where id=?";
        try {
            return queryRunner.update(sql,entity.getId());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public int deleteById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql="delete from t_borrow_recoder where id=?";
        try {
            return queryRunner.update(sql,id);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }
}

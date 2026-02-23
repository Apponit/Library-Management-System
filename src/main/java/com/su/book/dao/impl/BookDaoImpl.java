package com.su.book.dao.impl;

import com.su.book.bean.Book;
import com.su.book.bean.BookType;
import com.su.book.dao.IBookDao;
import com.su.book.dao.IBookTypeDao;
import com.su.sys.utils.MyDbUtils;
import com.su.sys.utils.PageUtils;
import com.su.sys.utils.StringUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.ResultSetHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class BookDaoImpl implements IBookDao {
    @Override
    public List<Book> listPage(PageUtils pageUtils) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from t_books limit ?,?";

        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            sql = "select * from t_books where name like '%"+pageUtils.getKey()+"%' limit ?,?";
        }

        //计算分页开始的位置
        int startNum=pageUtils.getStart();
        try {
            //BeanLisrHandle会自动帮助我们玩车是哪个字段和属性的映射，前提是属性和字段完全一致，此处不会通过驼峰命名法转换；

            List<Book> list = queryRunner.query(sql, new BeanListHandler<Book>(Book.class),startNum,pageUtils.getPageSize());

            return list;//返回查询的结果
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }

    @Override
    public int count(PageUtils pageUtils) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select count(1) from t_books ";

        if(StringUtils.isNotEmpty(pageUtils.getKey())){
            sql = "select count(1) from t_books where name like '%"+pageUtils.getKey()+"%'";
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
    public List<Book> list(Book book) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from t_books where 1=1";

        if(book!=null){
            if(book.getTypeid()!=null&&book.getTypeid()>0){
                sql+=" and typeid="+book.getTypeid();
            }

        }

        try {
            //BeanLisrHandle会自动帮助我们玩车是哪个字段和属性的映射，前提是属性和字段完全一致，此处不会通过驼峰命名法转换；

            List<Book> list = queryRunner.query(sql, new BeanListHandler<Book>(Book.class));

            return list;//返回查询的结果
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }

    @Override
    public int save(Book entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql="insert into t_books( name,notes,author,publish,img, state,isbn,price,typeid,typename)values(?,?,?,?,?,?,?,?,?,?)";
        try {
             return queryRunner.update(sql,entity.getName(),entity.getNotes(),entity.getAuthor(),entity.getPublish(),
                     entity.getImg(),entity.getState(),entity.getIsbn(),entity.getPrice(),entity.getTypeid(),entity.getTypename());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public int updateById(Book entity) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql="update t_books set name=?,notes=?,author=?,publish=?,img=?,state=?,isbn=?,price=?,typeid=?,typename=? where id=?";
        try {
            return queryRunner.update(sql,entity.getName(),entity.getNotes(),entity.getAuthor(),entity.getPublish(),
                    entity.getImg(),entity.getState(),entity.getIsbn(),entity.getPrice(),entity.getTypeid(),entity.getTypename(),entity.getId());
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }

    @Override
    public Book findById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql = "select * from t_books where id =?";
        try {
            List<Book> list = queryRunner.query(sql, new BeanListHandler<Book>(Book.class), id);
            if(list!=null&&list.size()>0){
                return list.get(0);
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return null;
    }

    @Override
    public int deleteById(int id) {
        QueryRunner queryRunner = MyDbUtils.getQueryRummer();
        String sql="delete from t_books where id=?";
        try {
            return queryRunner.update(sql,id);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return 0;
    }
}

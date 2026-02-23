package com.su.book.dao;

import com.su.book.bean.BookType;
import com.su.book.bean.Depart;
import com.su.sys.utils.PageUtils;

import java.util.List;

public interface IBookTypeDao {
    /**
     * 分页查询的方法
     * @param pageUtils 分页数据
     * @return
     */
    List<BookType> listPage(PageUtils pageUtils);

    int count(PageUtils pageUtils);

    List<BookType> list();

    int save(BookType entity);

    BookType findById(int id);

    int updateById(BookType entity);

    int deleteById(int id);

}

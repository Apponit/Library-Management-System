package com.su.book.service;

import com.su.book.bean.BookType;
import com.su.book.bean.Depart;
import com.su.sys.utils.PageUtils;

import java.util.List;

public interface IBookTypeService {

    void listPage(PageUtils pageUtils);

    int count(PageUtils pageUtils);

    List<BookType> list();

    int save(BookType entity);

    BookType findById(int id);

    int updateById(BookType entity);

    int deleteById(int id);


}

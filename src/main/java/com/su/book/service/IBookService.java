package com.su.book.service;

import com.su.book.bean.Book;
import com.su.book.bean.BookType;
import com.su.sys.utils.PageUtils;

import java.util.List;

public interface IBookService {

    void listPage(PageUtils pageUtils);

    int count(PageUtils pageUtils);

    List<Book> list(Book book);

    int save(Book entity);

    Book findById(int id);

    int updateById(Book entity);

    int deleteById(int id);


}

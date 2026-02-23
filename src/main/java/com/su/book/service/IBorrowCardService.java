package com.su.book.service;

import com.su.book.bean.Book;
import com.su.book.bean.BorrowCard;
import com.su.sys.bean.SysUser;
import com.su.sys.utils.PageUtils;

import java.util.List;

public interface IBorrowCardService {

    void listPage(PageUtils pageUtils, SysUser user);

    int count(PageUtils pageUtils,SysUser user);

    List<BorrowCard> list();

    int save(BorrowCard entity);

    BorrowCard findById(int id);

    int updateById(BorrowCard entity);

    int deleteById(int id);


    List<BorrowCard> listCanUseCard(Integer id);
}

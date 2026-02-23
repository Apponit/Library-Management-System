package com.su.book.dao;

import com.su.book.bean.Book;
import com.su.book.bean.BorrowCard;
import com.su.sys.bean.SysUser;
import com.su.sys.utils.PageUtils;

import java.util.List;

public interface IBorrowCardDao {
    /**
     * 分页查询的方法
     * @param pageUtils 分页数据
     * @return
     */
    List<BorrowCard> listPage(PageUtils pageUtils, SysUser user);

    int count(PageUtils pageUtils,SysUser user);

    List<BorrowCard> list();

    BorrowCard findById(int id);

    int save(BorrowCard entity);


    int updateById(BorrowCard entity);

    int deleteById(int id);

    List<BorrowCard> listCanUseCard(Integer userId);
}

package com.su.book.dao;

import com.su.book.bean.BorrowCard;
import com.su.book.bean.BorrowRecorder;
import com.su.sys.bean.SysUser;
import com.su.sys.utils.PageUtils;

import java.util.List;

public interface IBorrowRecoderDao {
    /**
     * 分页查询的方法
     * @param pageUtils 分页数据
     * @return
     */
    List<BorrowRecorder> listPage(PageUtils pageUtils, SysUser user);

    int count(PageUtils pageUtils,SysUser user);

    List<BorrowRecorder> list();

    BorrowRecorder findById(int id);

    int save(BorrowRecorder entity);


    int updateById(BorrowRecorder entity);

    int deleteById(int id);

}

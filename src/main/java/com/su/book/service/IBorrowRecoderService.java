package com.su.book.service;

import com.su.book.bean.BorrowCard;
import com.su.book.bean.BorrowRecorder;
import com.su.sys.bean.SysUser;
import com.su.sys.utils.PageUtils;

import java.util.List;

public interface IBorrowRecoderService {

    void listPage(PageUtils pageUtils, SysUser user);

    int count(PageUtils pageUtils,SysUser user);

    List<BorrowRecorder> list();

    int save(BorrowRecorder entity);

    BorrowRecorder findById(int id);

    int updateById(BorrowRecorder entity);

    int deleteById(int id);


}

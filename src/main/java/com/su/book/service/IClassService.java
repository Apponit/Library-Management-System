package com.su.book.service;

import com.su.book.bean.Classes;
import com.su.book.bean.Depart;
import com.su.sys.utils.PageUtils;

import java.util.List;

public interface IClassService {

    void listPage(PageUtils pageUtils);

    int count(PageUtils pageUtils);

    int save(Classes entity);

    Classes findById(int id);

    int updateById(Classes entity);

    int deleteById(int id);

    List<Classes> list(Classes cls);
}

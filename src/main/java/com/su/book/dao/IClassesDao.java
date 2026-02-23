package com.su.book.dao;

import com.su.book.bean.Classes;
import com.su.book.bean.Depart;
import com.su.sys.utils.PageUtils;

import java.util.List;

public interface IClassesDao {

    public List<Classes> listPage(PageUtils pageUtils);

    int count(PageUtils pageUtils);

    public Classes findById(int id);

    public int save(Classes entity);

    public int updateById(Classes entity);

    int deleteById(int id);

    List<Classes> list(Classes cls);
}

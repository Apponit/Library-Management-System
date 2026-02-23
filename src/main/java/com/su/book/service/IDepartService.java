package com.su.book.service;

import com.su.book.bean.Depart;
import com.su.sys.utils.PageUtils;

import java.util.List;

public interface IDepartService {

    public void listPage(PageUtils pageUtils);

    int count(PageUtils pageUtils);

    public int save(Depart entity);

    public Depart findById(int id);

    public int updateById(Depart entity);

    int deleteById(int id);

    List<Depart> list();
}

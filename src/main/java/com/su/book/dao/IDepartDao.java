package com.su.book.dao;

import com.su.book.bean.Depart;
import com.su.sys.bean.SysUser;
import com.su.sys.utils.PageUtils;

import java.util.List;

public interface IDepartDao {
    /**
     * 分页查询的方法
     * @param pageUtils 分页数据
     * @return
     */
    public List<Depart> listPage(PageUtils pageUtils);

    int count(PageUtils pageUtils);

    public int save(Depart entity);

    public Depart findById(int id);

    public int updateById(Depart entity);

    int deleteById(int id);


    List<Depart> list();
}

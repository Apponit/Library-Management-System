package com.su.book.service.impl;

import com.su.book.bean.Depart;
import com.su.book.dao.IDepartDao;
import com.su.book.dao.impl.DepartDaoImpl;
import com.su.book.service.IDepartService;
import com.su.sys.bean.SysRole;
import com.su.sys.utils.PageUtils;

import java.util.List;

public class DepartServiceImpl implements IDepartService {

    private IDepartDao dao=new DepartDaoImpl();



    @Override
    public void listPage(PageUtils pageUtils) {
        //查询分页的数据
        List<Depart> list = dao.listPage(pageUtils);
        //查询满足条件的记录数
        int count = dao.count(pageUtils);
        //封装分页的数据
        pageUtils.setList(list);
        pageUtils.setTotalCount(count);
    }

    @Override
    public int count(PageUtils pageUtils) {
        return dao.count(pageUtils);
    }

    @Override
    public int save(Depart entity) {
        return dao.save(entity);
    }

    @Override
    public Depart findById(int id) {
        return dao.findById(id);
    }

    @Override
    public int updateById(Depart entity) {
        return dao.updateById(entity);
    }

    @Override
    public int deleteById(int id) {
        return dao.deleteById(id);
    }

    @Override
    public List<Depart> list() {
        return dao.list();
    }
}

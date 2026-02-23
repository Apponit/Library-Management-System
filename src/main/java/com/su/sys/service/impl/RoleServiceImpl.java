package com.su.sys.service.impl;

import com.su.sys.bean.SysRole;
import com.su.sys.bean.SysRoleMenu;
import com.su.sys.bean.SysUser;
import com.su.sys.dao.IRoleDao;
import com.su.sys.dao.impl.RoleDaoImpl;
import com.su.sys.service.IRoleService;
import com.su.sys.service.IUserService;
import com.su.sys.utils.PageUtils;

import java.util.List;

public class RoleServiceImpl implements IRoleService {

    private IRoleDao dao=new RoleDaoImpl();

    private IUserService userService=new UserServiceImpl();

    @Override
    public List<SysRole> list(SysRole entity) {
        return dao.list(entity);
    }

    @Override
    public int save(SysRole entity) {
        return dao.save(entity);
    }

    @Override
    public SysRole findById(int id) {
        return dao.findById(id);
    }

    @Override
    public int updateById(SysRole entity) {
        return dao.updateById(entity);
    }

    @Override
    public int deleteById(int id) {
        return dao.delateById(id);
    }

    @Override
    public void listPage(PageUtils pageUtils) {
        //查询分页的数据
        List<SysRole> list = dao.listPage(pageUtils);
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
    public boolean checkRoleDispatch(int roleId) {
        SysUser entity=new SysUser();
        entity.setRoleId(roleId);
        return userService.list(entity).size() == 0 ? true:false;
    }

    @Override
    public void deleteMenuByRoleId(int id) {
        dao.deleteMenuByRoleId(id);
    }

    @Override
    public void saveDispatcherMenu(int roleId, String menuId) {
        dao.saveDispatcherMenu(roleId,menuId);
    }

    @Override
    public List<SysRoleMenu> queryByRoleId(int roleId) {
        return dao.queryByRoleId(roleId);
    }
}

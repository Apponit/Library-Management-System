package com.su.sys.service;

import com.su.sys.bean.SysRole;
import com.su.sys.bean.SysRoleMenu;
import com.su.sys.bean.SysUser;
import com.su.sys.utils.PageUtils;

import java.util.List;

public interface IRoleService {

    public List<SysRole> list(SysRole entity);

    public int save(SysRole entity);

    public SysRole findById(int id);

    public int updateById(SysRole entity);

    int deleteById(int id);

    void listPage(PageUtils pageUtils);

    int count(PageUtils pageUtils);

    boolean checkRoleDispatch(int id);

    void deleteMenuByRoleId(int id);

    void saveDispatcherMenu(int roleId, String menuId);

    List<SysRoleMenu> queryByRoleId(int roleId);
}

package com.su.sys.dao;

import com.su.sys.bean.SysRole;
import com.su.sys.bean.SysRoleMenu;
import com.su.sys.utils.PageUtils;

import java.util.List;

public interface IRoleDao {
    /*
     *查询所有的用户信息
     * @return
     */
    public List<SysRole> list(SysRole entity);

    /**
     * 分页查询的方法
     * @param pageUtils 分页数据
     * @return
     */
    public List<SysRole> listPage(PageUtils pageUtils);

    public int save(SysRole entity);

    public SysRole findById(int id);

    public int updateById(SysRole entity);

    int delateById(int id);

    int count(PageUtils pageUtils);

    void deleteMenuByRoleId(int id);

    void saveDispatcherMenu(int roleId, String menuId);

    List<SysRoleMenu> queryByRoleId(int roleId);
}

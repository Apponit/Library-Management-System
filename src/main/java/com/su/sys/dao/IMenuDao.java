package com.su.sys.dao;

import com.su.sys.bean.SysMenu;
import com.su.sys.utils.PageUtils;
import java.util.List;

public interface IMenuDao {
    /*
     *查询所有的用户信息
     * @return
     */
    public List<SysMenu> list(SysMenu entity);

    /**
     * 分页查询的方法
     * @param pageUtils 分页数据
     * @return
     */
    public List<SysMenu> listPage(PageUtils pageUtils);

    public int save(SysMenu entity);

    public SysMenu findById(int id);

    public int updateById(SysMenu entity);

    int delateById(int id);

    int count(PageUtils pageUtils);

    List<SysMenu> getAllParent();

    boolean isDispatcher(int id);

    boolean haveSubMenu(int id);

    List<SysMenu> findByRoleId(Integer roleId);
}

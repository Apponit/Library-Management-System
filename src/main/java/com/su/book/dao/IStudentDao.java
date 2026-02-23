package com.su.book.dao;

import com.su.book.bean.Depart;
import com.su.book.bean.Student;
import com.su.sys.utils.PageUtils;

import java.util.List;

public interface IStudentDao {
    /**
     * 分页查询的方法
     * @param pageUtils 分页数据
     * @return
     */
    public List<Student> listPage(PageUtils pageUtils);

    int count(PageUtils pageUtils);

    public int save(Student entity);

    public Student findById(int id);

    public int updateById(Student entity);

    int deleteById(int id);

    List<Student> list();
}

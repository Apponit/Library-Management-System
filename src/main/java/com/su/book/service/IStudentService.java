package com.su.book.service;

import com.su.book.bean.Depart;
import com.su.book.bean.Student;
import com.su.sys.utils.PageUtils;

import java.util.List;

public interface IStudentService {

    public void listPage(PageUtils pageUtils);

    int count(PageUtils pageUtils);

    public int save(Student entity);

    public Student findById(int id);

    public int updateById(Student entity);

    int deleteById(int id);

    List<Student> list();
}

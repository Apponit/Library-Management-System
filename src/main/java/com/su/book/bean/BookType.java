package com.su.book.bean;

import com.su.sys.utils.PageUtils;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class BookType {

    private Integer id;
    private String name;
    private String notes;
    private Date createtime;


    private List<Book> books;//当前类型对应的图书信息



}

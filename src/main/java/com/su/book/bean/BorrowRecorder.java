package com.su.book.bean;

import lombok.Data;

import java.util.Date;

@Data
public class BorrowRecorder {

    private Integer id;
    private Integer cardid;
    private Integer bookid;
    private String bookname;
    private String img;
    private Date starttime;
    private Date endtime;
    private String stuname;
    private int userid;

}

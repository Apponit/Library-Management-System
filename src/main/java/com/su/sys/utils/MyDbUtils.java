package com.su.sys.utils;

import com.mysql.cj.jdbc.MysqlDataSource;
import org.apache.commons.dbutils.QueryRunner;

import javax.sql.DataSource;

/*
* 操作数据库的工具对象
* */
public class MyDbUtils {

    //定义的数据源
    private static MysqlDataSource dataSource;
    static {
        //完成数据源的初始化
        dataSource = new MysqlDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3307/book?serverTimezone=Asia/Shanghai");
        dataSource.setUser("root");
        dataSource.setPassword("Syh104539_s");
    }

    public static QueryRunner getQueryRummer(){
        return new QueryRunner(dataSource);
    }
}

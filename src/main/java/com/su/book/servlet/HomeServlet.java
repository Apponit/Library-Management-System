package com.su.book.servlet;

import com.alibaba.fastjson.JSONObject;
import com.su.book.bean.Book;
import com.su.book.bean.BookType;
import com.su.book.service.IBookService;
import com.su.book.service.IBookTypeService;
import com.su.book.service.impl.BookServiceImpl;
import com.su.book.service.impl.BookTypeServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet(name="homeServlet",urlPatterns = {"/homeServlet"})
public class HomeServlet extends HttpServlet {

    private IBookTypeService typeService=new BookTypeServiceImpl();

    private IBookService bookService=new BookServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //super.doGet(req, resp);
        //查询出统计相关的数据 查询出所有的类别信息，以及对应的类别的书籍图书数量
        List<BookType> types = typeService.list();
        //需要返回的统计的数据
        List<String> typeNames=new ArrayList<>();
        List<Integer> bookNums=new ArrayList<>();

        //为饼图生成相关的数据
        List<Map<String,Object>> charts2=new ArrayList<>();


        if(types!=null&&types.size()>0){
            for (BookType type : types) {
                //根据type编号查询图书的数量
                Book book= new Book();
                book.setTypeid(type.getId());
                List<Book> list = bookService.list(book);
                typeNames.add(type.getName());
                bookNums.add(list.size());

                Map<String,Object>map=new HashMap<>();
                map.put("name",type.getName());
                map.put("value",list.size());
                charts2.add(map);

            }
        }
        //返回的统计的数据通过MAP统一处理
        Map<String,Object> map = new HashMap<>();
        map.put("typeNames",typeNames);
        map.put("bookNums",bookNums);
        map.put("charts2",charts2);
        //map转换为对应的JSON数据
        resp.setContentType("application/json;charset=utf-8");
        String json = JSONObject.toJSONString(map);
        PrintWriter writer = resp.getWriter();
        writer.write(json);
        writer.flush();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doGet(req, resp);
    }
}

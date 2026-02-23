package com.su.sys.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import java.io.IOException;

//统一设置Post方式提交的编码方式
@WebFilter(filterName = "encodingFilter",urlPatterns = "/*")

public class EncodingFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        //
    }

    //@Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws IOException, ServletException {
        req.setCharacterEncoding("utf-8");//设置编码
        chain.doFilter(req,res);//放过请求
    }


}

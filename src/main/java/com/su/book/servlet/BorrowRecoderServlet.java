package com.su.book.servlet;

import com.su.book.bean.Book;
import com.su.book.bean.BorrowCard;
import com.su.book.bean.BorrowRecorder;
import com.su.book.service.IBookService;
import com.su.book.service.IBorrowCardService;
import com.su.book.service.IBorrowRecoderService;
import com.su.book.service.impl.BookServiceImpl;
import com.su.book.service.impl.BorrowCardServiceImpl;
import com.su.book.service.impl.BorrowRecoderServiceImpl;
import com.su.sys.bean.SysUser;
import com.su.sys.servlet.BaseServlet;
import com.su.sys.utils.Constant;
import com.su.sys.utils.StringUtils;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.util.Date;

@WebServlet(name="borrowRecoderServlet",urlPatterns = {"/book/borrowRecoderServlet"})
public class BorrowRecoderServlet extends BaseServlet {


    private IBorrowRecoderService service=new BorrowRecoderServiceImpl();

    private IBorrowCardService cardService=new BorrowCardServiceImpl();

    private IBookService bookService=new BookServiceImpl();

    @Override
    public void list(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        super.list(req, resp);
        service.listPage(pageUtils,getCurrentLoginUser(req,resp));
        req.setAttribute(Constant.LIST_PAGE_UTILS,pageUtils);
        req.getRequestDispatcher("/book/bookRecoder/list.jsp").forward(req,resp);
    }

    @Override
    public void saveOrUpdatePage(HttpServletRequest req, HttpServletResponse resp) throws Exception {

    }

    public void backBook(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String id = req.getParameter(Constant.PARAMETEER_ID);
        //根据ID查询出对应的借阅记录信息
        BorrowRecorder entity = service.findById(Integer.parseInt(id));
        entity.setEndtime(new Date());//设置归还的时间
        service.updateById(entity);
        //还需要更新数据的信息和借书卡的状态
        Book book = bookService.findById(entity.getBookid());
        book.setState(0);
        bookService.updateById(book);

        BorrowCard card = cardService.findById(entity.getCardid());
        card.setState(0);
        cardService.updateById(card);

        PrintWriter writer = resp.getWriter();
        writer.write("ok");
        writer.flush();

    }

    @Override
    public void saveOrUpdate(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String bookId = req.getParameter("bookId");
        String cardId = req.getParameter("cardId");
        String id = req.getParameter(Constant.PARAMETEER_ID);
        SysUser currentLoginUser = this.getCurrentLoginUser(req, resp);
        BorrowRecorder entity=new BorrowRecorder();
        if(StringUtils.isNotEmpty(cardId)){
            //借书卡补为空
            BorrowCard card = cardService.findById(Integer.parseInt(cardId));
            entity.setCardid(card.getId());
            entity.setStuname(card.getStuname());
            entity.setUserid(card.getUserId());
            if(StringUtils.isEmpty(id)){
                //是添加借书记录，那么我们需要同步更新借书卡的状态
                card.setState(1);
                cardService.updateById(card);
            }
        }
        if(StringUtils.isNotEmpty(bookId)){
            Book book = bookService.findById(Integer.parseInt(bookId));
            entity.setBookid(book.getId());
            entity.setBookname(book.getName());
            if(StringUtils.isEmpty(id)){
                //更新图书的状态
                book.setState(1);
                bookService.updateById(book);
            }
        }

        if(StringUtils.isNotEmpty(id)){
            //update
        }else{
            //还得同步更新书籍和借书卡的状态信息

            //save
            service.save(entity);
        }
        PrintWriter writer = resp.getWriter();
        writer.write("ok");
        writer.flush();
    }

    @Override
    public void remove(HttpServletRequest req, HttpServletResponse resp) throws Exception {

    }

    @Override
    public void findById(HttpServletRequest req, HttpServletResponse resp) throws Exception {

    }
}

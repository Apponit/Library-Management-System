package com.su.book.service.impl;

import com.su.book.bean.Book;
import com.su.book.bean.BorrowRecorder;
import com.su.book.dao.IBorrowRecoderDao;
import com.su.book.dao.impl.BorrowRecoderDaoImpl;
import com.su.book.service.IBookService;
import com.su.book.service.IBorrowRecoderService;
import com.su.sys.bean.SysUser;
import com.su.sys.utils.PageUtils;

import java.util.List;

public class BorrowRecoderServiceImpl implements IBorrowRecoderService {

    private IBorrowRecoderDao dao=new BorrowRecoderDaoImpl();

    private IBookService bookService=new BookServiceImpl();

    @Override
    public void listPage(PageUtils pageUtils, SysUser user) {
        List<BorrowRecorder> list = dao.listPage(pageUtils, user);
        //需要根据bookId查询出对应的图片的img
        for(BorrowRecorder borrowRecorder:list){
            if (borrowRecorder.getBookid()!=null) {
                Book book = bookService.findById(borrowRecorder.getBookid());
                borrowRecorder.setImg(book.getImg());
            }
        }
        int count = dao.count(pageUtils, user);
        pageUtils.setList(list);
        pageUtils.setTotalCount(count);
    }

    @Override
    public int count(PageUtils pageUtils, SysUser user) {
        return dao.count(pageUtils,user);
    }

    @Override
    public List<BorrowRecorder> list() {
        return dao.list();
    }

    @Override
    public int save(BorrowRecorder entity) {
        return dao.save(entity);
    }

    @Override
    public BorrowRecorder findById(int id) {
        return dao.findById(id);
    }

    @Override
    public int updateById(BorrowRecorder entity) {
        return dao.updateById(entity);
    }

    @Override
    public int deleteById(int id) {
        return dao.deleteById(id);
    }
}

package com.shaoyi.bookdemo.service;

import com.shaoyi.bookdemo.enums.BookStatus;
import com.shaoyi.bookdemo.mapper.BookInfoMapper;
import com.shaoyi.bookdemo.model.BookInfo;
import com.shaoyi.bookdemo.model.PageRequest;
import com.shaoyi.bookdemo.model.PageResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookInfoMapper bookInfoMapper;
    @RequestMapping("/getlist")
//    public List<BookInfo> getList(){
//
//        List<BookInfo> books = bookDao.mockData();
//        for(BookInfo book : books){
//            if(book.getStatus() == 1)
//                book.setStatusCN("可借");
//            else
//                book.setStatusCN("不可借");
//        }
//        return books;
//    }

    public void addBook(BookInfo bookInfo) {
        bookInfoMapper.addBook(bookInfo);
    }

    public PageResponse<BookInfo> getListByPage(PageRequest pageRequest) {
        Integer count = bookInfoMapper.count();
        List<BookInfo> books = bookInfoMapper.queryBookListByPage(pageRequest);
        for(BookInfo book:books){
            book.setStatusCN(BookStatus.getNameByCode(book.getStatus()).getName());
        }

        return new PageResponse<>(count,books);
    }

    public BookInfo queryBookById(Integer bookId) {
        return bookInfoMapper.queryBookById(bookId);
    }

    public Integer updateBook(BookInfo bookInfo) {
        return bookInfoMapper.updateBook(bookInfo);
    }

    public void batchDeleteBook(List<Integer> ids) {
        bookInfoMapper.batchDeleteBook(ids);
    }
}

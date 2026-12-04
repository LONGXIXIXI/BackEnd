package com.shaoyi.bookdemo.controller;

import com.shaoyi.bookdemo.enums.ResultStatus;
import com.shaoyi.bookdemo.model.*;
import com.shaoyi.bookdemo.service.BookService;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/book")
public class BookController {
    @Autowired
    private BookService bookService;
//    @RequestMapping("/getlist")
//    public List<BookInfo> getList(){
//        List<BookInfo> books = bookService.getList();
//        return books;
//    }

    @PostMapping("/addbook")
    public String addBook(BookInfo bookInfo){
        if(!StringUtils.hasText(bookInfo.getBookName())
                || !StringUtils.hasText(bookInfo.getAuthor())
                || bookInfo.getCount()==null
                || bookInfo.getPrice()==null
                || !StringUtils.hasText(bookInfo.getPublish())
                || bookInfo.getStatus()==null
        ){
            return "参数输入不合法，请检查参数";
        }

        bookService.addBook(bookInfo);
        return "";
    }

    @RequestMapping("/getlistbypage")
    public Result getListByPage(PageRequest pageRequest, HttpSession session){
        log.info("查询图书列表：pageRequest={}", pageRequest);
//        if(session.getAttribute("session_user_key") == null){
//            return Result.unlogin();
//        }
//
//        UserInfo userInfo = (UserInfo) session.getAttribute("session_user_key");
//        if(userInfo == null || userInfo.getId() < 0 || "".equals(userInfo.getUsername())){
//            return Result.unlogin();
//        }

        PageResponse<BookInfo> pageResponse = bookService.getListByPage(pageRequest);
        return Result.success(pageResponse);
    }

    @RequestMapping("/querybookbyid")
    public BookInfo queryBookById(Integer bookId){
        if(bookId == null || bookId < 1){
            return new BookInfo();
        }

        BookInfo bookInfo = bookService.queryBookById(bookId);
        return bookInfo;
    }

    @RequestMapping("/updatebook")
    public String updateBook(BookInfo bookInfo){
        try {
            Integer result = bookService.updateBook(bookInfo);
            return result==1?"":"图书更新失败";
        } catch (Exception e) {
            return "图书更新失败";
        }
    }

    @RequestMapping("/batchdeletebook")
    public boolean batchDeleteBook(@RequestParam List<Integer> ids){
        try{
            bookService.batchDeleteBook(ids);
        } catch (Exception e) {
            log.error("批量删除异常,e:",e);
            return false;
        }
        return true;
    }


}

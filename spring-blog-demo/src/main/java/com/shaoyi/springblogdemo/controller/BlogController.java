package com.shaoyi.springblogdemo.controller;

import com.shaoyi.springblogdemo.pojo.request.AddBlogInfoRequest;
import com.shaoyi.springblogdemo.pojo.request.UpBlogRequest;
import com.shaoyi.springblogdemo.pojo.response.BlogInfoResponse;
import com.shaoyi.springblogdemo.pojo.response.Result;
import com.shaoyi.springblogdemo.service.BlogInfoService;
import jakarta.annotation.Resource;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RequestMapping("/blog")
@RestController
public class BlogController {
    @Resource(name = "blogInfoServiceImpl")
    private BlogInfoService blogInfoService;

    @RequestMapping("/getlist")
    public List<BlogInfoResponse> getList(){
        return blogInfoService.getListByDesc();
    }

    @RequestMapping("/getblogdetail")
    public BlogInfoResponse getBlogDetail(Integer blogId){
        log.info("getBlogDetail, blogId: {}", blogId);
        return blogInfoService.getBlogDetail(blogId);
    }

    @RequestMapping("/addblog")
    public boolean addBlog(@Validated @RequestBody AddBlogInfoRequest addBlogInfoRequest){
        log.info("发布博客，blogInfoRequest: {}", addBlogInfoRequest);
        return blogInfoService.addBlog(addBlogInfoRequest);
    }

    @RequestMapping("/updateblog")
    public boolean updateBlog(@Validated @RequestBody UpBlogRequest upBlogRequest){
        log.info("更新博客，upBlogRequest: {}", upBlogRequest);
        return blogInfoService.updateBlog(upBlogRequest);
    }

    @RequestMapping("/deleteblog")
    public boolean deleteBlog(@NotNull Integer blogId){
        log.info("删除博客，blogId: {}", blogId);
        return blogInfoService.deleteBlog(blogId);
    }
}

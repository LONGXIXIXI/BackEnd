package com.shaoyi.springblogdemo.service;

import com.shaoyi.springblogdemo.pojo.dataobject.BlogInfo;
import com.baomidou.mybatisplus.extension.service.IService;
import com.shaoyi.springblogdemo.pojo.request.AddBlogInfoRequest;
import com.shaoyi.springblogdemo.pojo.request.UpBlogRequest;
import com.shaoyi.springblogdemo.pojo.response.BlogInfoResponse;

import java.util.List;

/**
* @author 14151
* @description 针对表【blog_info(博客表)】的数据库操作Service
* @createDate 2026-12-05 14:42:53
*/
public interface BlogInfoService extends IService<BlogInfo> {

    List<BlogInfoResponse> getListByDesc();

    BlogInfoResponse getBlogDetail(Integer blogId);

    boolean addBlog(AddBlogInfoRequest addBlogInfoRequest);

    boolean updateBlog(UpBlogRequest upBlogRequest);

    boolean deleteBlog(Integer blogId);
}

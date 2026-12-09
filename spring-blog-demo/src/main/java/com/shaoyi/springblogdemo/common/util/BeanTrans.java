package com.shaoyi.springblogdemo.common.util;

import com.shaoyi.springblogdemo.common.exception.BlogException;
import com.shaoyi.springblogdemo.pojo.dataobject.BlogInfo;
import com.shaoyi.springblogdemo.pojo.dataobject.UserInfo;
import com.shaoyi.springblogdemo.pojo.request.AddBlogInfoRequest;
import com.shaoyi.springblogdemo.pojo.request.UpBlogRequest;
import com.shaoyi.springblogdemo.pojo.response.BlogInfoResponse;
import com.shaoyi.springblogdemo.pojo.response.UserInfoResponse;
import org.springframework.beans.BeanUtils;

public class BeanTrans {
    public static BlogInfoResponse trans(BlogInfo blogInfo){
        if(blogInfo == null){
            throw  new BlogException("博客信息不能为空");
        }
        BlogInfoResponse blogInfoResponse = new BlogInfoResponse();
        BeanUtils.copyProperties(blogInfo, blogInfoResponse);
        return blogInfoResponse;
    }

    public static UserInfoResponse trans(UserInfo userInfo){
        if(userInfo == null){
            return null;
        }
        UserInfoResponse userInfoResponse = new UserInfoResponse();
        BeanUtils.copyProperties(userInfo, userInfoResponse);
        return userInfoResponse;
    }

    public static BlogInfo trans(AddBlogInfoRequest addBlogInfoRequest){
        if (addBlogInfoRequest==null){
            return null;
        }
        BlogInfo blogInfo = new BlogInfo();
        BeanUtils.copyProperties(addBlogInfoRequest, blogInfo);
        return blogInfo;
    }

    public static BlogInfo trans(UpBlogRequest upBlogRequest){
        if (upBlogRequest==null){
            return null;
        }
        BlogInfo blogInfo = new BlogInfo();
        BeanUtils.copyProperties(upBlogRequest, blogInfo);
        return blogInfo;
    }
}

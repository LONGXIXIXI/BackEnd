package com.shaoyi.springblogdemo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shaoyi.springblogdemo.common.Constants;
import com.shaoyi.springblogdemo.common.exception.BlogException;
import com.shaoyi.springblogdemo.common.util.BeanTrans;
import com.shaoyi.springblogdemo.pojo.dataobject.BlogInfo;
import com.shaoyi.springblogdemo.pojo.request.AddBlogInfoRequest;
import com.shaoyi.springblogdemo.pojo.request.UpBlogRequest;
import com.shaoyi.springblogdemo.pojo.response.BlogInfoResponse;
import com.shaoyi.springblogdemo.service.BlogInfoService;
import com.shaoyi.springblogdemo.mapper.BlogInfoMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
* @author 14151
* @description 针对表【blog_info(博客表)】的数据库操作Service实现
* @createDate 2026-12-05 14:42:53
*/
@Service
public class BlogInfoServiceImpl extends ServiceImpl<BlogInfoMapper, BlogInfo>
    implements BlogInfoService{
    @Autowired
    private BlogInfoMapper blogInfoMapper;

    @Override
    public List<BlogInfoResponse> getListByDesc() {
        //从数据库查询数据
        List<BlogInfo> blogInfos = blogInfoMapper.selectList(new LambdaQueryWrapper<BlogInfo>()
                .eq(BlogInfo::getDeleteFlag, Constants.NOT_DELETE).orderByDesc(BlogInfo::getId));

        //转换数据格式
        List<BlogInfoResponse> blogInfoResponses = blogInfos.stream().map(
                blogInfo -> BeanTrans.trans(blogInfo)).toList();
        return blogInfoResponses;
    }

    @Override
    public BlogInfoResponse getBlogDetail(Integer blogId) {
        BlogInfo blogInfo = blogInfoMapper.selectOne(new LambdaQueryWrapper<BlogInfo>()
                .eq(BlogInfo::getId, blogId).eq(BlogInfo::getDeleteFlag, Constants.NOT_DELETE));
        if(blogInfo == null){
            throw new BlogException("博客不存在");
        }
        return BeanTrans.trans(blogInfo);
    }

    @Override
    public boolean addBlog(AddBlogInfoRequest addBlogInfoRequest) {
        BlogInfo blogInfo = BeanTrans.trans(addBlogInfoRequest);
        try {
            blogInfoMapper.insert(blogInfo);
            return true;
        }catch (Exception e){
            log.error("发布博客失败, e:{}", e);
            return false;
        }
    }

    @Override
    public boolean deleteBlog(Integer blogId) {
        BlogInfo blogInfo = new BlogInfo();
        blogInfo.setId(blogId);
        blogInfo.setDeleteFlag(Constants.IS_DELETE);

        try {
            Integer result = blogInfoMapper.updateById(blogInfo);
            return result==1?true:false;
        } catch (Exception e) {
            log.error("删除博客失败, e:{}", e);
            return false;
        }
    }

    @Override
    public boolean updateBlog(UpBlogRequest upBlogRequest) {
        BlogInfo blogInfo = BeanTrans.trans(upBlogRequest);

        try {
            Integer result = blogInfoMapper.updateById(blogInfo);
            return result==1?true:false;
        } catch (Exception e) {
            log.error("更新博客失败, e:{}", e);
            return false;
        }
    }
}





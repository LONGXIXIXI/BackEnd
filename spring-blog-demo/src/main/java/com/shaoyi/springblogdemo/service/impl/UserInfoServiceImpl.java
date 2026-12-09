package com.shaoyi.springblogdemo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shaoyi.springblogdemo.common.Constants;
import com.shaoyi.springblogdemo.common.exception.BlogException;
import com.shaoyi.springblogdemo.common.util.BeanTrans;
import com.shaoyi.springblogdemo.common.util.JWTUtils;
import com.shaoyi.springblogdemo.common.util.SecurityUtils;
import com.shaoyi.springblogdemo.mapper.BlogInfoMapper;
import com.shaoyi.springblogdemo.pojo.dataobject.BlogInfo;
import com.shaoyi.springblogdemo.pojo.dataobject.UserInfo;
import com.shaoyi.springblogdemo.pojo.request.UserLoginRequest;
import com.shaoyi.springblogdemo.pojo.response.UserInfoResponse;
import com.shaoyi.springblogdemo.pojo.response.UserLoginResponse;
import com.shaoyi.springblogdemo.service.UserInfoService;
import com.shaoyi.springblogdemo.mapper.UserInfoMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
* @author 14151
* @description 针对表【user_info(用户表)】的数据库操作Service实现
* @createDate 2026-12-05 14:42:53
*/
@Service
public class UserInfoServiceImpl extends ServiceImpl<UserInfoMapper, UserInfo>
    implements UserInfoService{
    @Autowired
    private UserInfoMapper userInfoMapper;
    @Autowired
    private BlogInfoMapper blogInfoMapper;

    @Override
    public UserLoginResponse login(UserLoginRequest userLoginRequest) {
        //1.验证密码是否正确
        //2.如果正确，生成token并返回
        //3.如果不正确，返回错误信息
        UserInfo userInfo = selectUserInfoByName(userLoginRequest.getUserName());
        if(userInfo == null || userInfo.getId() == null){
            throw  new BlogException("用户不存在");
        }

//        if(!userInfo.getPassword().equals(userLoginRequest.getPassword())){
//            throw new BlogException("用户密码错误");
//        }
        if(!SecurityUtils.verify(userLoginRequest.getPassword(),userInfo.getPassword())){
            throw new BlogException("用户密码不正确");
        }

        //账号密码正确的逻辑
        Map<String, Object> claim = new HashMap<>();
        claim.put("userId", userInfo.getId());
        claim.put("userName", userInfo.getUserName());

        String token = JWTUtils.genJwt(claim);
        return new UserLoginResponse(userInfo.getId(),token);
    }

    private UserInfo selectUserInfoByName(String userName) {
        return userInfoMapper.selectOne(new LambdaQueryWrapper<UserInfo>()
                .eq(UserInfo::getUserName,userName)
                .eq(UserInfo::getDeleteFlag, Constants.NOT_DELETE));
    }

    @Override
    public UserInfoResponse getAuthorInfo(Integer blogId) {
        //根据博客id获取作者id
        BlogInfo blogInfo = getBlogInfoById(blogId);
        if(blogInfo == null){
            throw new BlogException("博客不存在");
        }
        return getUserInfo(blogInfo.getUserId());
    }

    private BlogInfo getBlogInfoById(Integer blogId) {
        return blogInfoMapper.selectOne(new LambdaQueryWrapper<BlogInfo>()
                .eq(BlogInfo::getId, blogId)
                .eq(BlogInfo::getDeleteFlag, Constants.NOT_DELETE));
    }

    @Override
    public UserInfoResponse getUserInfo(Integer userId) {
        UserInfo userInfo = getUserInfoById(userId);
        if(userInfo == null){
            throw new BlogException("用户不存在");
        }

        return BeanTrans.trans(userInfo);
    }

    private UserInfo getUserInfoById(Integer userId) {
        return userInfoMapper.selectOne(new LambdaQueryWrapper<UserInfo>()
                .eq(UserInfo::getId, userId)
                .eq(UserInfo::getDeleteFlag, Constants.NOT_DELETE));
    }
}





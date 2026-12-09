package com.shaoyi.springblogdemo.service;

import com.shaoyi.springblogdemo.pojo.dataobject.UserInfo;
import com.baomidou.mybatisplus.extension.service.IService;
import com.shaoyi.springblogdemo.pojo.request.UserLoginRequest;
import com.shaoyi.springblogdemo.pojo.response.UserInfoResponse;
import com.shaoyi.springblogdemo.pojo.response.UserLoginResponse;
import jakarta.validation.constraints.NotNull;

/**
* @author 14151
* @description 针对表【user_info(用户表)】的数据库操作Service
* @createDate 2026-12-05 14:42:53
*/
public interface UserInfoService extends IService<UserInfo> {

    UserLoginResponse login(UserLoginRequest userLoginRequest);

    UserInfoResponse getUserInfo(Integer userId);

    UserInfoResponse getAuthorInfo(Integer blogId);
}

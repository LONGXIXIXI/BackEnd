package com.shaoyi.mybatisdemo.mapper;

import com.shaoyi.mybatisdemo.model.UserInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserInfoMapperXML {
    List<UserInfo> getList();

    Integer insertUser(UserInfo userInfo);

    Integer deleteUserById(Integer id);

    Integer insertUserInfoByCondition(UserInfo userInfo);

    List<UserInfo> queryByCondition(UserInfo userInfo);

    Integer updateUserByCondition(UserInfo userInfo);

    void deleteByIds(List<Integer> ids);
}

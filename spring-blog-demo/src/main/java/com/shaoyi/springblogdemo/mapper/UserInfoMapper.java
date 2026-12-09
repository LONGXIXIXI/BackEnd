package com.shaoyi.springblogdemo.mapper;

import com.shaoyi.springblogdemo.pojo.dataobject.UserInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* @author 14151
* @description 针对表【user_info(用户表)】的数据库操作Mapper
* @createDate 2026-12-05 14:42:53
* @Entity com.shaoyi.springblogdemo.pojo.dataobject.UserInfo
*/

@Mapper
public interface UserInfoMapper extends BaseMapper<UserInfo> {

}





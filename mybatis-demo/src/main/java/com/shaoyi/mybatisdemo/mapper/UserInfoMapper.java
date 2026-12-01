package com.shaoyi.mybatisdemo.mapper;

import com.shaoyi.mybatisdemo.model.UserInfo;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserInfoMapper {


    //@Select("select id, username, `password`, age, gender, phone, delete_flag as deleteFlag, create_time as createTime, update_time as updateTime from user_info")
    @Select("select * from user_info")
//    @Results({
//            @Result(column = "delete_flag", property = "deleteFlag"),
//            @Result(column = "create_time", property = "createTime"),
//            @Result(column = "update_time", property = "updateTime")
//    })//可以使用id属性给Results定义别名，使用#ResultMap注解来复用其他定义的ResultMap
    List<UserInfo> getList();

    @Select("select * from user_info where id = #{id}")
    UserInfo getUserInfoById(Integer id);

    @Select("select * from user_info where username = #{userName}")
    List<UserInfo> getUserInfoByName(String userName);

    //使用Options注解可以拿到插入数据后的id
    @Options(useGeneratedKeys = true, keyProperty = "id")
    @Insert("insert into user_info (`username`, `password`, `age`) values(#{username},#{password}, #{age})")
    Integer insertUser(UserInfo userInfo);

    @Delete("delete from user_info where id = #{id}")
    Integer deleteUserById(Integer id);

    @Update("update user_info set  username=#{username} where id=#{id}")
    Integer updateUserById(UserInfo userInfo);

}

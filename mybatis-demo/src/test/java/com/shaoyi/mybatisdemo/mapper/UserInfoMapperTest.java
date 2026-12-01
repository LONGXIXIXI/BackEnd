package com.shaoyi.mybatisdemo.mapper;

import com.shaoyi.mybatisdemo.model.UserInfo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class UserInfoMapperTest {
    @Autowired
    private UserInfoMapper userInfoMapper;

    @Test
    public void getList() {
        System.out.println(userInfoMapper.getList());
    }

    @Test
    void getUserInfoById() {
        UserInfo userInfo = userInfoMapper.getUserInfoById(7);
        System.out.println(userInfo);
    }

    @Test
    void insertUser() {
        UserInfo userInfo = new UserInfo("zhaoliu","zhaoliu",11);
        Integer i = userInfoMapper.insertUser(userInfo);
        System.out.println("插入行数：" + i + ",自增Id：" + userInfo.getId());
    }

    @Test
    void deleteUserById() {
        System.out.println(userInfoMapper.deleteUserById(6));
    }

    @Test
    void updateUserById() {
        UserInfo userInfo = new UserInfo();
        userInfo.setId(5);
        userInfo.setUsername("Java118");
        System.out.println(userInfoMapper.updateUserById(userInfo));
    }

    @Test
    void getUserInfoByName() {
        System.out.println(userInfoMapper.getUserInfoByName("zhaoliu"));
    }
}

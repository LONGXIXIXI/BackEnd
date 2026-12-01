package com.shaoyi.mybatisdemo.mapper;

import com.shaoyi.mybatisdemo.model.UserInfo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UserInfoMapperXMLTest {
    @Autowired
    private UserInfoMapperXML userInfoMapperXML;
    @Test
    void getList() {
        System.out.println(userInfoMapperXML.getList());
    }

    @Test
    void insertUser(){
        UserInfo userInfo = new UserInfo("aaaa", "bbbbb", 12);
        System.out.println(userInfoMapperXML.insertUser(userInfo));
        System.out.println("自增Id:"+ userInfo.getId());
    }

    @Test
    void deleteUserById() {
        System.out.println(userInfoMapperXML.deleteUserById(8));
    }

    @Test
    void insertUserInfoByCondition() {
        UserInfo userInfo = new UserInfo();
        userInfo.setUsername("nihao");
        userInfo.setPassword("dasdfsa");
        userInfo.setAge(30);
        //userInfo.setGender(1);
        //userInfo.setPhone("");
        userInfoMapperXML.insertUserInfoByCondition(userInfo);
    }

    @Test
    void queryByCondition() {
        UserInfo userInfo = new UserInfo();
        //userInfo.setAge(18);
        //userInfo.setGender(1);
        //userInfo.setDeleteFlag(0);
        System.out.println(userInfoMapperXML.queryByCondition(userInfo));
    }

    @Test
    void updateUserByCondition() {
        UserInfo userInfo = new UserInfo();
        userInfo.setUsername("say");
        userInfo.setAge(12);
        userInfo.setGender(1);
        //userInfo.setDeleteFlag(1);
        userInfo.setId(5);
        userInfoMapperXML.updateUserByCondition(userInfo);
    }

    @Test
    void deleteByIds() {
        List<Integer> ids = new ArrayList<>();
        ids.add(11);
        ids.add(12);
        ids.add(13);
        userInfoMapperXML.deleteByIds(ids);
    }
}
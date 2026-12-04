package com.shaoyi.mybatisplusdemo.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.shaoyi.mybatisplusdemo.model.UserInfo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class UserInfoMapperTest {
    @Autowired
    private UserInfoMapper userInfoMapper;

    @Test
    void selectById(){
        System.out.println(userInfoMapper.selectById(2));
    }

    @Test
    void selectByIds(){
        System.out.println(userInfoMapper.selectByIds(List.of(1,2)));
    }

    @Test
    void insertUser(){
        UserInfo userInfo = new UserInfo();
        userInfo.setUsername("plus");
        userInfo.setPassword("plus");
        userInfo.setAge(12);
        userInfoMapper.insert(userInfo);
    }

    @Test
    void updateUser(){
        UserInfo userInfo = new UserInfo();
        //userInfo.setId(6);
        userInfo.setUsername("shaoyi");
        userInfo.setPassword("1731");
        userInfo.setAge(24);
        userInfoMapper.updateById(userInfo);
    }

    @Test
    void deleteUser(){
        System.out.println(userInfoMapper.deleteById(5));
    }

    @Test
    void testQueryWrapper(){
        QueryWrapper<UserInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("id","username","password","age")
                .eq("age",24).like("username","oy");
        System.out.println(userInfoMapper.selectList(queryWrapper));
    }

    @Test
    void testQueryWrapper2(){
        QueryWrapper<UserInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.le("age",20);
        System.out.println();
        UserInfo userInfo = new UserInfo();
        userInfo.setDeleteFlag(1);
        userInfoMapper.update(userInfo, queryWrapper);
    }

    @Test
    void testQueryWrapper3(){
        QueryWrapper<UserInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("age",18);
        userInfoMapper.delete(queryWrapper);
    }

    @Test
    void testUpdateWrapper1(){
        UpdateWrapper<UserInfo> updateWrapper = new UpdateWrapper<>();
        updateWrapper.set("delete_flag",0).set("age",5).in("id",List.of(12,13));
        userInfoMapper.update(updateWrapper);
    }

    @Test
    void testLambdaQueryWrapper(){

    }
}

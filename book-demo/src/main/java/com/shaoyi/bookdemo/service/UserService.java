package com.shaoyi.bookdemo.service;

import com.shaoyi.bookdemo.constant.Constants;
import com.shaoyi.bookdemo.mapper.UserInfoMapper;
import com.shaoyi.bookdemo.model.UserInfo;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class UserService {
    @Autowired
    private UserInfoMapper userInfoMapper;
    public boolean checkPassword(String userName, String password, HttpSession session) {
        UserInfo userInfo = userInfoMapper.queryUserByName(userName);
        if(userInfo == null || userInfo.getId() < 1){
            log.warn("用户不存在，name：" + userName);
            return false;
        }

        boolean checked = userInfo.getPassword().equals(password);
        if(checked){
            userInfo.setPassword("");
            session.setAttribute(Constants.SESSION_USER_KEY, userInfo);
        }
        return checked;

    }
}

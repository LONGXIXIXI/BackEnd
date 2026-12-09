package com.shaoyi.springblogdemo.common.util;

import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import java.util.UUID;

public class SecurityUtils {
    public static String encrypt(String password){
        //盐值
        String salt = UUID.randomUUID().toString().replace("-", "");
       //密文
        String finalPassword = DigestUtils.md5DigestAsHex((salt + password).getBytes()).toString();
        //数据库中存储：盐值+密文
        return finalPassword + salt;
    }

    public static boolean verify(String inputPassword,String sqlPassword){
        if(!StringUtils.hasText(inputPassword) || !StringUtils.hasText(sqlPassword)){
            return false;
        }

        if(sqlPassword.length() != 64){
            return false;
        }

        //截取盐值
        String salt = sqlPassword.substring(32,64);
        String finalPassword = DigestUtils.md5DigestAsHex((salt + inputPassword).getBytes()).toString();
        return sqlPassword.equals(finalPassword + salt);

    }
}

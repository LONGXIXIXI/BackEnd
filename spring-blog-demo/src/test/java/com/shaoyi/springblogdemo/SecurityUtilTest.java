package com.shaoyi.springblogdemo;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.DigestUtils;

import java.nio.charset.StandardCharsets;
import java.util.UUID;


public class SecurityUtilTest {
    public static void main(String[] args) {
        String password = "123456";  //明文密码
        String s = DigestUtils.md5DigestAsHex(password.getBytes(StandardCharsets.UTF_8));
        System.out.println(s);  //32位16进制

        //盐值
        String salt = UUID.randomUUID().toString().replace("-", "");
        System.out.println(salt);

        //数据可中存储的值
        //md5(盐值+明文) -> 密文
        //数据库中存储：密文+盐值
        String s1 = DigestUtils.md5DigestAsHex((salt + password).getBytes(StandardCharsets.UTF_8));  //密文
        String sqlPassword = s1 + salt ;

        System.out.println(s1);
        System.out.println(sqlPassword);

    }
}

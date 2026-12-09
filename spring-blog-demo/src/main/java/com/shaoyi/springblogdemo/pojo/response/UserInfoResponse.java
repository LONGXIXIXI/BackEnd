package com.shaoyi.springblogdemo.pojo.response;


import lombok.Data;

@Data
public class UserInfoResponse {
    private Integer Id;
    private String userName;
    private String githubUrl;
}

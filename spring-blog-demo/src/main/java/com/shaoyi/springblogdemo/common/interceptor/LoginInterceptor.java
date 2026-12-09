package com.shaoyi.springblogdemo.common.interceptor;

import com.shaoyi.springblogdemo.common.util.JWTUtils;
import com.shaoyi.springblogdemo.pojo.response.Result;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import tools.jackson.databind.ObjectMapper;

import java.nio.charset.StandardCharsets;

@Slf4j
@Component
public class LoginInterceptor implements HandlerInterceptor {
    @Autowired
    private ObjectMapper objectMapper;
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //使用response 设置http body 内容时, 需要设置编码
        response.setContentType("application/json;charset=utf-8");
        //从header中获取token
        String jwtToken = request.getHeader("user_token");
        log.info("从header中获取token:{}",jwtToken);
        //验证用户token
        Claims claims = JWTUtils.parseJWT(jwtToken);
        if (claims == null) {
            log.error("令牌校验失败, token:{}", jwtToken);
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            response.getOutputStream().write(objectMapper.writeValueAsString(Result.unlogin()).getBytes(StandardCharsets.UTF_8));
            return false;
        }

        log.info("令牌校验通过");
        return true;

    }
}

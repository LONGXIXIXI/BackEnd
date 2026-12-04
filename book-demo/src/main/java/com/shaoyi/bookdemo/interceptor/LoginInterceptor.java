package com.shaoyi.bookdemo.interceptor;

import com.shaoyi.bookdemo.constant.Constants;
import com.shaoyi.bookdemo.model.Result;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@Component
public class LoginInterceptor implements HandlerInterceptor {
    @Autowired
    private ObjectMapper objectMapper;
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        log.info("执行preHandle方法");
        response.setContentType("application/json; charset=utf-8");

        HttpSession session = request.getSession(false);
        if(session != null && session.getAttribute(Constants.SESSION_USER_KEY) != null){
            log.info("用户已登录");
            return true;
        }

        log.info("用户未登录");
        Result result = Result.unlogin();

        response.getOutputStream().write(objectMapper.writeValueAsBytes(result));
        response.setStatus(401);
        return false;
    }

//    @Override
//    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable ModelAndView modelAndView) throws Exception {
//        log.info("LoginInterceptor⽬标⽅法执⾏后执⾏");
//    }
//
//    @Override
//    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable Exception ex) throws Exception {
//        log.info("LoginInterceptor视图渲染完毕后执⾏，最后执⾏");
//    }
}

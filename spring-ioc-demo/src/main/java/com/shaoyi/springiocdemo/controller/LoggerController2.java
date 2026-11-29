package com.shaoyi.springiocdemo.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/logger2")
public class LoggerController2 {
    @RequestMapping("logprint")
    public String logprint() {
        log.info("info");
        log.debug("debug");
        log.error("error");
        return "log print";
    }
}

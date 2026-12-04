package com.shaoyi.bookdemo.adaptet;

public class Log4jAdapter implements Slf4j {
    private Log4j log4j;

    public Log4jAdapter(Log4j log4j) {
        this.log4j = log4j;
    }

    @Override
    public void logger(String content) {
        log4j.log(content);
    }
}

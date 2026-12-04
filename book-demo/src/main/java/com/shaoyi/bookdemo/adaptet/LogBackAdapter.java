package com.shaoyi.bookdemo.adaptet;

public class LogBackAdapter implements Slf4j{
    private LogBack logBack;

    public LogBackAdapter(LogBack logBack) {
        this.logBack = logBack;
    }

    @Override
    public void logger(String content) {
        logBack.print(content);
    }
}

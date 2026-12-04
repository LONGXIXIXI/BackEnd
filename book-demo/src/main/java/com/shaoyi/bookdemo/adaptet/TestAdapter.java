package com.shaoyi.bookdemo.adaptet;

public class TestAdapter {
    public static void main(String[] args) {
        Slf4j slf4j = new LogBackAdapter(new LogBack());
        slf4j.logger("This is a test");
    }
}

package com.shaoyi.bookdemo.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

@Getter
@AllArgsConstructor
public enum BookStatus {
    DELETED(0,"无效"),
    NORMAL(1,"可借阅"),
    FORBIDDEN(2,"不可借阅");

    private int code;
    private String name;

    private static final Map<Integer,BookStatus> map;

    static{
        map = new HashMap<>();
        for(BookStatus bookStatus : BookStatus.values()){
            map.put(bookStatus.code,bookStatus);
        }
    }

    public static BookStatus getNameByCode(int code){
        switch (code){
            case 0: return DELETED;
            case 1: return NORMAL;
            case 2: return FORBIDDEN;
        }
        return null;
//        return map.get(code);
    }
}

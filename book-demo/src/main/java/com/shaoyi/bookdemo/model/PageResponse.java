package com.shaoyi.bookdemo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
@AllArgsConstructor
@Data
public class PageResponse<T> {
    private final Integer total;
    private List<T> records;
}

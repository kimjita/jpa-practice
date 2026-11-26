package com.codeit.codeitspringjpaexample.global.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@AllArgsConstructor
@Getter
public class SliceResponseDto<T> {
    private List<T> data;
    boolean hasNext;
}

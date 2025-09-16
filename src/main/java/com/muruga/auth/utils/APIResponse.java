package com.muruga.auth.utils;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class APIResponse {
    private String message;
    private Object data;
    private List<ErrorData> errorData;


    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ErrorData{
        private int code;
        private String field;
        private String description;
    }
}

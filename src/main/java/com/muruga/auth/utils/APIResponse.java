package com.muruga.auth.utils;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class APIResponse {
    private String message;
    private Object data;
    private List<ErrorData> errorData;


    @Getter
    @Setter
    @NoArgsConstructor
    private static class ErrorData{
        private String column;
        private String description;
    }
}

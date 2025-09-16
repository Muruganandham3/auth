package com.muruga.auth.exception;

import com.muruga.auth.utils.APIResponse;
import com.muruga.auth.utils.Constants;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public interface APIExceptionHandler {

    @ExceptionHandler(UserException.class)
    default ResponseEntity<APIResponse> handleUserException(UserException userException){
        APIResponse apiResponse=new APIResponse(Constants.FAILURE_MESSAGE,null, List.of(new APIResponse.ErrorData(userException.detail.getCode(),null,userException.detail.getDescription())));
        return new ResponseEntity<>(apiResponse, HttpStatus.BAD_GATEWAY);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    default ResponseEntity<APIResponse> handleUserException(MethodArgumentNotValidException MethodArgumentNotValidException){

        List<ObjectError> allErrors= MethodArgumentNotValidException.getAllErrors();
        List<APIResponse.ErrorData> errorData=new ArrayList<>();
        MethodArgumentNotValidException.getBindingResult().getFieldErrors().forEach(fieldError -> {
            APIResponse.ErrorData errorDetail=new APIResponse.ErrorData();
            errorDetail.setField(fieldError.getField());
            errorDetail.setDescription(fieldError.getDefaultMessage());
            errorData.add(errorDetail);
        });
        APIResponse apiResponse=new APIResponse(Constants.FAILURE_MESSAGE,null, errorData);
        return new ResponseEntity<>(apiResponse, HttpStatus.BAD_GATEWAY);
    }

    @ExceptionHandler(RuntimeException.class)
    default ResponseEntity<APIResponse> handleUserException(RuntimeException runtimeException){
        APIResponse apiResponse=new APIResponse(Constants.FAILURE_MESSAGE,null, List.of(new APIResponse.ErrorData(500,null, runtimeException.getMessage())));
        return new ResponseEntity<>(apiResponse, HttpStatus.BAD_GATEWAY);
    }


}

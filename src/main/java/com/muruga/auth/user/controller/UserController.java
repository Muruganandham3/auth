package com.muruga.auth.user.controller;

import com.muruga.auth.exception.APIExceptionHandler;
import com.muruga.auth.user.dto.request.CreateUser;
import com.muruga.auth.user.dto.request.GetUser;
import com.muruga.auth.user.dto.response.CreateUserResponse;
import com.muruga.auth.user.dto.response.UserResponse;
import com.muruga.auth.user.service.UserService;
import com.muruga.auth.utils.APIResponse;
import com.muruga.auth.utils.Constants;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController implements APIExceptionHandler {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<APIResponse> createUser(@Valid @RequestBody CreateUser createUser){
        CreateUserResponse createUserResponse= userService.createUser(createUser);
        return ResponseEntity.ok().body(new APIResponse(Constants.SUCCESS_MESSAGE,createUserResponse,null));
    }

    @PostMapping("/user-data")
    public ResponseEntity<APIResponse> getUserById(@Valid @RequestBody GetUser getUser){
        UserResponse userResponse= userService.getUserById(getUser);
        return ResponseEntity.ok().body(new APIResponse(Constants.SUCCESS_MESSAGE,userResponse,null));
    }

}

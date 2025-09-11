package com.muruga.auth.user.mapper;

import com.muruga.auth.user.dto.response.CreateUserResponse;
import com.muruga.auth.user.dto.response.UserResponse;
import com.muruga.auth.user.entity.User;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    private final ModelMapper modelMapper;

    public UserMapper(@Qualifier("modelMapper") ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public UserResponse entityToUserResponse(User user){
        return modelMapper.map(user,UserResponse.class);
    }

    public CreateUserResponse entityToCreateUserResponse(User user){
        return modelMapper.map(user,CreateUserResponse.class);
    }
}

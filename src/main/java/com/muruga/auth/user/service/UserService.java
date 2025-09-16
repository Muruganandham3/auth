package com.muruga.auth.user.service;

import com.muruga.auth.exception.UserException;
import com.muruga.auth.user.dto.request.CreateUser;
import com.muruga.auth.user.dto.request.GetUser;
import com.muruga.auth.user.dto.response.CreateUserResponse;
import com.muruga.auth.user.dto.response.UserResponse;
import com.muruga.auth.user.entity.User;
import com.muruga.auth.user.enums.EUserStatus;
import com.muruga.auth.user.mapper.UserMapper;
import com.muruga.auth.user.repository.UserRepository;
import com.muruga.auth.utils.ErrorCodes;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public CreateUserResponse createUser(CreateUser createUser) {
        User user=new User();
        user.setFirstName(createUser.getFirstName());
        user.setLastName(createUser.getLastName());
        user.setEmail(createUser.getEmail());
        user.setPassword(createUser.getPassword());
        user.setUserName(createUser.getEmail());
        user.setUserType(createUser.getUserType());
        user.setDialCode(createUser.getDialCode());
        user.setPhoneNumber(createUser.getPhoneNumber());
        user.setStatus(EUserStatus.ACTIVE);
        user= userRepository.save(user);
        return userMapper.entityToCreateUserResponse(user);
    }

    public UserResponse getUserById(GetUser getUser) {
        User user= userRepository.findById(getUser.getUserId()).orElseThrow(() -> new UserException(ErrorCodes.USER_NOT_FOUND));
        return userMapper.entityToUserResponse(user);
    }
}

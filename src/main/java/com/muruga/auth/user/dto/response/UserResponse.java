package com.muruga.auth.user.dto.response;

import com.muruga.auth.user.enums.EUserStatus;
import com.muruga.auth.user.enums.EUserType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserResponse {
    private Integer id;

    private String firstName;

    private String lastName;

    private String dialCode;

    private String phoneNumber;

    private String email;

    private String userName;

    private String password;

    private EUserType userType;

    private EUserStatus status;

}

package com.muruga.auth.user.dto.request;

import com.muruga.auth.user.enums.EUserType;
import com.muruga.auth.utils.ErrorConstant;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CreateUser {

    @NotBlank(message = ErrorConstant.FIRST_NAME_REQUIRED)
    private String firstName;

    private String lastName;

    @NotBlank(message = ErrorConstant.DAIL_CODE_REQUIRED)
    private String dialCode;

    @NotBlank(message = ErrorConstant.PHONE_NUMBER_REQUIRED)
    private String phoneNumber;

    @NotBlank(message = ErrorConstant.DAIL_CODE_REQUIRED)
    @Email(message = ErrorConstant.INVALID_EMAIL)
    private String email;

    @NotBlank(message = ErrorConstant.PASSWORD_REQUIRED)
    @Size(message = ErrorConstant.PASSWORD_MIN_LENGTH, min = 6)
    private String password;

    @NotNull(message = ErrorConstant.USER_TYPE_REQUIRED)
    private EUserType userType;

}

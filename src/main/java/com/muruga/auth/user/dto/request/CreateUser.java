package com.muruga.auth.user.dto.request;

import com.muruga.auth.user.enums.EUserType;
import com.muruga.auth.utils.ErrorConstant;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CreateUser {

    @NotNull(message = ErrorConstant.FIRST_NAME_REQUIRED)
    private String firstName;

    private String lastName;

    @NotNull(message = ErrorConstant.DAIL_CODE_REQUIRED)
    private String dialCode;

    @NotNull(message = ErrorConstant.PHONE_NUMBER_REQUIRED)
    private String phoneNumber;

    @NotNull(message = ErrorConstant.DAIL_CODE_REQUIRED)
    @Email(message = ErrorConstant.INVALID_EMAIL)
    private String email;

    @NotNull(message = ErrorConstant.PASSWORD_REQUIRED)
    @Min(message = ErrorConstant.PASSWORD_MIN_LENGTH, value = 6)
    private String password;

    @NotNull(message = ErrorConstant.USER_TYPE_REQUIRED)
    private EUserType userType;

}

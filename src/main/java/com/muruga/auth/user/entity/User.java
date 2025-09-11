package com.muruga.auth.user.entity;

import com.muruga.auth.user.enums.EUserStatus;
import com.muruga.auth.user.enums.EUserType;
import com.muruga.auth.utils.ErrorConstant;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "users")
@NoArgsConstructor
public class User {
    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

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

    private String userName;

    @NotNull(message = ErrorConstant.PASSWORD_REQUIRED)
//    @Size(message = ErrorConstant.PASSWORD_MIN_LENGTH, min = 6,max = 8)
    private String password;

    @NotNull(message = ErrorConstant.USER_TYPE_REQUIRED)
    @Enumerated(EnumType.STRING)
    private EUserType userType;

    @Enumerated(EnumType.STRING)
    private EUserStatus status;

    @Column(columnDefinition = "BOOLEAN DEFAULT FALSE")
    private boolean emailVerified;

    @Column(columnDefinition = "BOOLEAN DEFAULT FALSE")
    private boolean phoneNumberVerified;
}
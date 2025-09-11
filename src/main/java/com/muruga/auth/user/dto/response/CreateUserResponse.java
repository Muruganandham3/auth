package com.muruga.auth.user.dto.response;

import com.muruga.auth.user.enums.EUserStatus;
import com.muruga.auth.user.enums.EUserType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CreateUserResponse {
    private Integer id;

    private EUserStatus status;

}

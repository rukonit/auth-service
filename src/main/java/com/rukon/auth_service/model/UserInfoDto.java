package com.rukon.auth_service.model;


import com.rukon.auth_service.entities.UserInfo;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserInfoDto extends UserInfo
{
    @NotBlank
    private String userName;

    private String lastName;
    private Long phoneNumber;


    @Email
    private String email;
}
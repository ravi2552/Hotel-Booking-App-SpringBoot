package com.ravi.projects.AirBnbApp.dto;

import com.ravi.projects.AirBnbApp.entity.enums.Role;
import lombok.Data;

@Data
public class SignUpRequestDto {
    private String email;
    private String password;
    private String name;
    private Role role;
}

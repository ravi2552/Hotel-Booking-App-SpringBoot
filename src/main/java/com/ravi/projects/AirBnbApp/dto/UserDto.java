package com.ravi.projects.AirBnbApp.dto;

import com.ravi.projects.AirBnbApp.entity.enums.Gender;
import lombok.Data;
import java.time.LocalDate;

@Data
public class UserDto {
    private Long id;
    private String email;
    private String name;
    private Gender gender;
    private LocalDate dateOfBirth;
}

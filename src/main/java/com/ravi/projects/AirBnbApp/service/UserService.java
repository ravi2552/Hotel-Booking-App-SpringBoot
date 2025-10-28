package com.ravi.projects.AirBnbApp.service;

import com.ravi.projects.AirBnbApp.dto.ProfileUpdateRequestDto;
import com.ravi.projects.AirBnbApp.dto.UserDto;
import com.ravi.projects.AirBnbApp.entity.User;

public interface UserService {

    User getUserById(Long id);

    void updateProfile(ProfileUpdateRequestDto profileUpdateRequestDto);

    UserDto getMyProfile();
}

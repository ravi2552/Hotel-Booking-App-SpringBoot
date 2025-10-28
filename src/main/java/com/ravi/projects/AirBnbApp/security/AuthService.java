package com.ravi.projects.AirBnbApp.security;

import com.ravi.projects.AirBnbApp.dto.LoginDto;
import com.ravi.projects.AirBnbApp.dto.SignUpRequestDto;
import com.ravi.projects.AirBnbApp.dto.UserDto;
import com.ravi.projects.AirBnbApp.entity.User;
import com.ravi.projects.AirBnbApp.entity.enums.Role;
import com.ravi.projects.AirBnbApp.exception.ResourceNotFoundException;
import com.ravi.projects.AirBnbApp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JWTService jwtService;

//    public UserDto signUp(SignUpRequestDto signUpRequestDto) {
//
//        User user = userRepository.findByEmail(signUpRequestDto.getEmail()).orElse(null);
//
//        if (user != null) {
//            throw new RuntimeException("User is already present with same email id");
//        }
//
//        User newUser = modelMapper.map(signUpRequestDto, User.class);
//        newUser.setRoles(Set.of(Role.GUEST));
//        newUser.setPassword(passwordEncoder.encode(signUpRequestDto.getPassword()));
//        newUser = userRepository.save(newUser);
//
//        return modelMapper.map(newUser, UserDto.class);
//    }

    public UserDto signUp(SignUpRequestDto signUpRequestDto) {

        userRepository.findByEmail(signUpRequestDto.getEmail())
                .ifPresent(u -> { throw new RuntimeException("User is already present with same email id"); });

        User newUser = modelMapper.map(signUpRequestDto, User.class);

        // 👇 Default to GUEST if no role is provided
        Role userRole = signUpRequestDto.getRole() != null ? signUpRequestDto.getRole() : Role.GUEST;
        newUser.setRoles(Set.of(userRole));

        newUser.setPassword(passwordEncoder.encode(signUpRequestDto.getPassword()));
        newUser = userRepository.save(newUser);

        return modelMapper.map(newUser, UserDto.class);
    }

    public String[] login(LoginDto loginDto) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                loginDto.getEmail(), loginDto.getPassword()
        ));

        User user = (User) authentication.getPrincipal();

        String[] arr = new String[2];
        arr[0] = jwtService.generateAccessToken(user);
        arr[1] = jwtService.generateRefreshToken(user);

        return arr;
    }

    public String refreshToken(String refreshToken) {
        Long id = jwtService.getUserIdFromToken(refreshToken);

        User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found with id: "+id));
        return jwtService.generateAccessToken(user);
    }

}
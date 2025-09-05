package com.security.jwt_auth.controller;

import com.security.jwt_auth.dto.LoginRequestDto;
import com.security.jwt_auth.dto.LoginResponseDto;
import com.security.jwt_auth.dto.SignUpResponseDto;
import com.security.jwt_auth.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

//    @Autowired
//    private UserService userService;

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto){
        LoginResponseDto loginResponseDto = authService.login(loginRequestDto);
        return ResponseEntity.ok(loginResponseDto);
    }

    @PostMapping("/sign-up")
    public ResponseEntity<SignUpResponseDto> signUp(@RequestBody LoginRequestDto signUpRequestDto){
        SignUpResponseDto signUpResponseDto = authService.signUpUser(signUpRequestDto);
        return ResponseEntity.ok(signUpResponseDto);
    }
}

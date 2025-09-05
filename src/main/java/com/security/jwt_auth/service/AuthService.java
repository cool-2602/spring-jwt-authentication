package com.security.jwt_auth.service;

import com.security.jwt_auth.dto.LoginRequestDto;
import com.security.jwt_auth.dto.LoginResponseDto;
import com.security.jwt_auth.dto.SignUpResponseDto;
import com.security.jwt_auth.entity.User;
import com.security.jwt_auth.repository.UserRepository;
import com.security.jwt_auth.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public LoginResponseDto login(LoginRequestDto loginRequestDto){
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(),loginRequestDto.getPassword()
                ));
        User user = (User) authentication.getPrincipal();
        String jwtToken = jwtUtil.generateAccessToken(user);
        return new LoginResponseDto(user.getUserId(),jwtToken);
    }

    public SignUpResponseDto signUpUser(LoginRequestDto signUpRequestDto){
        User user = userRepository.findByUsername(signUpRequestDto.getUsername()).orElse(null);

        if(user != null){
            throw new IllegalArgumentException("User Already Exist...");
        }

        user = userRepository.save(User.builder()
                .username(signUpRequestDto.getUsername())
                .password(passwordEncoder.encode(signUpRequestDto.getPassword()))
                .role("USER")
                .build());

        return new SignUpResponseDto(user.getUserId(),user.getUsername());
    }


}

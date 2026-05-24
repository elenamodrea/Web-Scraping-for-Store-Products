package com.project.product.service;

import com.project.product.dto.LoginDto;
import com.project.product.dto.LoginResponseDto;
import com.project.product.dto.RegisterDto;

public interface IUserService {

    LoginResponseDto login(LoginDto loginDto);
    void register(RegisterDto registerDto);
}

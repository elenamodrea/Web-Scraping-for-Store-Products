package com.project.product.controller;

import com.project.product.constants.UserConstants;
import com.project.product.dto.LoginDto;
import com.project.product.dto.LoginResponseDto;
import com.project.product.dto.RegisterDto;
import com.project.product.dto.ResponseDto;
import com.project.product.service.IUserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping(path = "/product", produces = {MediaType.APPLICATION_JSON_VALUE})
@Validated
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {
    private final IUserService userService;

    @PostMapping("/register")
    public ResponseEntity<ResponseDto> registerUser(@RequestBody @Valid RegisterDto registerDto) {
        userService.register(registerDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto(UserConstants.STATUS_201, UserConstants.MESSAGE_201));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> loginUser(@RequestBody LoginDto loginDto) {
        LoginResponseDto loginResponseDto = userService.login(loginDto);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(loginResponseDto);
    }
}

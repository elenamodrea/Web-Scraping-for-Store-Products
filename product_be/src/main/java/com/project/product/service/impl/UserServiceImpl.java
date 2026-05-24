package com.project.product.service.impl;

import com.project.product.constants.UserConstants;
import com.project.product.dto.LoginDto;
import com.project.product.dto.LoginResponseDto;
import com.project.product.dto.RegisterDto;
import com.project.product.entity.User;
import com.project.product.exception.BadRequestException;
import com.project.product.exception.ResourceNotFoundException;
import com.project.product.repository.UserRepository;
import com.project.product.service.IUserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

import static com.project.product.util.UtilFunctions.*;

@Service
@AllArgsConstructor
public class UserServiceImpl implements IUserService {
    private final UserRepository userRepository;

    @Override
    public LoginResponseDto login(LoginDto loginDto) {
        User user = userRepository.findByEmail(loginDto.getEmail()).orElseThrow(
                () -> new ResourceNotFoundException(UserConstants.PERSON_NOT_FOUND)
        );

        verifyPassword(user.getPassword(), encodePassword(loginDto.getPassword()));
        Long id =user.getId();

        String token = returnToken(id,loginDto.getEmail(), loginDto.getPassword());
        return new LoginResponseDto(token, user.getId(), user.getName());
    }

    @Override
    public void register(RegisterDto registerDto) {
        validateEmail(registerDto.getEmail());
        validatePassword(registerDto.getPassword());
        Optional<User> user = userRepository.findByEmail(registerDto.getEmail());
        if(user.isPresent()){
            throw  new BadRequestException(UserConstants.PERSON_ALREADY_EXISTS);
        }
        else{
            User registeredUser = new User();
            registeredUser.setEmail(registerDto.getEmail());
            registeredUser.setName(registerDto.getName());
            registeredUser.setPassword(encodePassword(registerDto.getPassword()));

            userRepository.save(registeredUser);
        }
    }

}

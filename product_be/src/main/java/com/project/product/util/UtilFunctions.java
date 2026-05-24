package com.project.product.util;

import com.project.product.constants.UserConstants;
import com.project.product.exception.BadRequestException;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;

import java.util.Base64;
import java.util.regex.Pattern;

@UtilityClass
@Slf4j
public class UtilFunctions {

    public static String encodePassword(String password) {
        return Base64.getEncoder().encodeToString(password.getBytes());
    }

    public static String decodePassword(String token) {
        byte[] decodedBytes = Base64.getDecoder().decode(token);
        return new String(decodedBytes);
    }
    public static void verifyPassword(String passwordFormDatabase, String passwordGiven) {
        if (!passwordFormDatabase.equals(passwordGiven))
            throw new BadRequestException(UserConstants.PASSWORD_INCORRECT);
    }

    public static String returnToken(Long id, String email, String password) {
        return "Basic " + encodePassword(id +":"+":"+email + ":" + password);
    }

    public static void validateEmail(String email) {
        if (email == null || !UserConstants.EMAIL_PATTERN.matcher(email).matches()) {
            throw new BadRequestException(UserConstants.WRONG_EMAIL_FORMAT);
        }
    }

    public static void validatePassword(String password) {

        if (password == null || !UserConstants.PASSWORD_PATTERN.matcher(password).matches()) {
            throw new BadRequestException(UserConstants.WRONG_PASSWORD_FORMAT);
        }
    }
}

package com.project.product.constants;

import java.util.regex.Pattern;

public class UserConstants {
    private UserConstants(){

    }
    public final static String PERSON_NOT_FOUND = "There is no user with the email provided!";
    public static final String STATUS_201 = "201";
    public static final String MESSAGE_201 = "Account created successfully";
    public static final String PERSON_ALREADY_EXISTS = "There is already an user with this email!";
    public static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    public static final Pattern PASSWORD_PATTERN = Pattern.compile("^(?=.*[A-Za-z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$");
    public static final String PASSWORD_INCORRECT = "Password incorrect!";
    public static final String WRONG_EMAIL_FORMAT = "Email format not good!";
    public static final String WRONG_PASSWORD_FORMAT = "Password format not good!";

}

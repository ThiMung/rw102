package org.example.backend.common;

import java.util.regex.Pattern;

// Kiểm tra độ hợp lệ của Password (Câu 7)

public class StringCommon {
    // Regex: 8-20 ký tự, ít nhất 1 chữ hoa, 1 chữ thường, 1 số, 1 ký tự đặc biệt, không chứa khoảng trắng
    private static final String PASSWORD_REGEX = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+!])(?=\\S+$).{8,20}$";
    private static final Pattern PATTERN = Pattern.compile(PASSWORD_REGEX);

    public static boolean isPasswordValid(String password) {
        if (password == null) return false;
        return PATTERN.matcher(password).matches();
    }
}
package org.example.utils;

import java.util.Scanner;
import java.util.regex.Pattern;

public class ScannerUtils {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final String EMAIL_REGEX = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$";

    public static String inputString() {
        return SCANNER.nextLine().trim();
    }

    public static String inputText(String errorMessage) {
        while (true) {
            String input = SCANNER.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.print(errorMessage);
        }
    }

    public static int inputInt(String errorMessage) {
        while (true) {
            try {
                String input = SCANNER.nextLine().trim();
                return Integer.parseInt(input);
            } catch (Exception e) {
                System.out.print(errorMessage);
            }
        }
    }

    public static int inputInt() {
        return inputInt("Vui lòng nhập một số nguyên hợp lệ: ");
    }

    public static String inputEmail(String errorMessage) {
        while (true) {
            String email = SCANNER.nextLine().trim();
            if (Pattern.matches(EMAIL_REGEX, email)) {
                return email;
            }
            System.out.print(errorMessage);
        }
    }
}
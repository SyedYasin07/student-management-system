package com.pst.smms.Common;

/**
 * Stateless input-validation helpers for student data.
 * Controllers and services call these before touching the database.
 */
public class StudentValidator {

    private StudentValidator() {}

    /** Roll number must be a positive integer. */
    public static boolean isValidRollNumber(int roll) {
        return roll > 0;
    }

    /** Name must be non-null, non-blank, and at most 100 characters. */
    public static boolean isValidName(String name) {
        return name != null && !name.isBlank() && name.length() <= 100;
    }

    /** Mobile must be exactly 10 digits starting with 6-9 (Indian format). */
    public static boolean isValidMobile(String mobile) {
        return mobile != null && mobile.matches("^[6-9]\\d{9}$");
    }

    /** Basic e-mail format check. */
    public static boolean isValidEmail(String email) {
        return email != null && email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
    }

    /** Password must be at least 8 characters. */
    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 8;
    }

    /** Subject marks must be between 0 and 100 inclusive. */
    public static boolean isValidMarks(int marks) {
        return marks >= 0 && marks <= 100;
    }
}

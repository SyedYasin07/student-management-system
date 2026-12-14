package com.pst.smms.Common;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudentValidatorTest {

    @Test
    void rollNumber_positive_isValid() { assertTrue(StudentValidator.isValidRollNumber(1)); }
    @Test
    void rollNumber_zero_isInvalid()   { assertFalse(StudentValidator.isValidRollNumber(0)); }
    @Test
    void rollNumber_negative_isInvalid(){ assertFalse(StudentValidator.isValidRollNumber(-1)); }
    @Test
    void name_normal_isValid()   { assertTrue(StudentValidator.isValidName("Syed")); }
    @Test
    void name_blank_isInvalid()  { assertFalse(StudentValidator.isValidName("  ")); }
    @Test
    void name_null_isInvalid()   { assertFalse(StudentValidator.isValidName(null)); }
    @Test
    void name_tooLong_isInvalid(){ assertFalse(StudentValidator.isValidName("A".repeat(101))); }
    @Test
    void mobile_valid_isValid()   { assertTrue(StudentValidator.isValidMobile("9876543210")); }
    @Test
    void mobile_bad_isInvalid()   { assertFalse(StudentValidator.isValidMobile("12345")); }
    @Test
    void email_valid_isValid()    { assertTrue(StudentValidator.isValidEmail("a@b.com")); }
    @Test
    void email_noAt_isInvalid()   { assertFalse(StudentValidator.isValidEmail("abc.com")); }
    @Test
    void password_ok_isValid()    { assertTrue(StudentValidator.isValidPassword("pass1234")); }
    @Test
    void password_short_isInvalid(){ assertFalse(StudentValidator.isValidPassword("abc")); }
    @Test
    void marks_valid_isValid()    { assertTrue(StudentValidator.isValidMarks(75)); }
    @Test
    void marks_above100_isInvalid(){ assertFalse(StudentValidator.isValidMarks(101)); }
    @Test
    void marks_negative_isInvalid(){ assertFalse(StudentValidator.isValidMarks(-1)); }
}

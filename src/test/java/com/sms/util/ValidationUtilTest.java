package com.sms.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for ValidationUtil — part of the SDLC "Testing" phase,
 * verifying input validation rules independent of the database.
 */
class ValidationUtilTest {

    @Test
    void validEmail_shouldReturnTrue() {
        assertTrue(ValidationUtil.isValidEmail("student@example.com"));
    }

    @Test
    void invalidEmail_shouldReturnFalse() {
        assertFalse(ValidationUtil.isValidEmail("not-an-email"));
        assertFalse(ValidationUtil.isValidEmail(""));
        assertFalse(ValidationUtil.isValidEmail(null));
    }

    @Test
    void validAge_shouldReturnTrue() {
        assertTrue(ValidationUtil.isValidAge(20));
    }

    @Test
    void invalidAge_shouldReturnFalse() {
        assertFalse(ValidationUtil.isValidAge(0));
        assertFalse(ValidationUtil.isValidAge(-5));
        assertFalse(ValidationUtil.isValidAge(150));
    }

    @Test
    void validMarks_shouldReturnTrue() {
        assertTrue(ValidationUtil.isValidMarks(0));
        assertTrue(ValidationUtil.isValidMarks(100));
        assertTrue(ValidationUtil.isValidMarks(75.5));
    }

    @Test
    void invalidMarks_shouldReturnFalse() {
        assertFalse(ValidationUtil.isValidMarks(-1));
        assertFalse(ValidationUtil.isValidMarks(100.1));
    }

    @Test
    void parseIntSafe_shouldReturnMinusOneOnInvalidInput() {
        assertEquals(-1, ValidationUtil.parseIntSafe("abc"));
        assertEquals(21, ValidationUtil.parseIntSafe("21"));
    }

    @Test
    void isNullOrBlank_shouldDetectBlankStrings() {
        assertTrue(ValidationUtil.isNullOrBlank(null));
        assertTrue(ValidationUtil.isNullOrBlank("   "));
        assertFalse(ValidationUtil.isNullOrBlank("Aarav"));
    }
}

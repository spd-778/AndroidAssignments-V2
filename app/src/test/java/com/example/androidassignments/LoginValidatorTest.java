package com.example.androidassignments;

import org.junit.Test;

import static org.junit.Assert.*;

public class LoginValidatorTest {

    @Test
    public void validEmailTest() {
        assertTrue(
                LoginValidator.isValidEmail(
                        "test@gmail.com"));
    }

    @Test
    public void invalidEmailTest() {
        assertFalse(
                LoginValidator.isValidEmail(
                        "testgmail.com"));
    }

    @Test
    public void emptyEmailTest() {
        assertFalse(
                LoginValidator.isValidEmail(
                        ""));
    }

    @Test
    public void nullEmailTest() {
        assertFalse(
                LoginValidator.isValidEmail(
                        null));
    }

    @Test
    public void validPasswordTest() {
        assertTrue(
                LoginValidator.isValidPassword(
                        "password123"));
    }

    @Test
    public void emptyPasswordTest() {
        assertFalse(
                LoginValidator.isValidPassword(
                        ""));
    }

    @Test
    public void blankPasswordTest() {
        assertFalse(
                LoginValidator.isValidPassword(
                        "    "));
    }

    @Test
    public void nullPasswordTest() {
        assertFalse(
                LoginValidator.isValidPassword(
                        null));
    }
}
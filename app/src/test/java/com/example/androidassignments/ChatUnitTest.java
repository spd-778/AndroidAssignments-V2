package com.example.androidassignments;

import static org.junit.Assert.*;
import org.junit.Test;

public class ChatUnitTest {

    @Test
    public void testAddition() {
        assertEquals(4, 2 + 2);
    }

    @Test
    public void testChatHistory() {
        ChatHistory history = new ChatHistory();
        
        // Initial state
        assertEquals(0, history.getSize());
        
        // Add valid message
        history.addMessage("Hello");
        assertEquals(1, history.getSize());
        assertEquals("Hello", history.getMessage(0));
        
        // Add invalid messages
        history.addMessage(null);
        assertEquals(1, history.getSize());
        history.addMessage("");
        assertEquals(1, history.getSize());
        history.addMessage("   ");
        assertEquals(1, history.getSize());
        
        // Add another valid message
        history.addMessage("World");
        assertEquals(2, history.getSize());
        assertEquals("World", history.getMessage(1));
        
        // Out of bounds
        assertNull(history.getMessage(-1));
        assertNull(history.getMessage(5));
        
        // Clear
        history.clear();
        assertEquals(0, history.getSize());
    }

    @Test
    public void testLoginValidator() {
        // Email testing
        assertTrue(LoginValidator.isValidEmail("test@domain.com"));
        assertFalse(LoginValidator.isValidEmail("testdomain.com"));
        assertFalse(LoginValidator.isValidEmail(""));
        assertFalse(LoginValidator.isValidEmail(null));
        assertFalse(LoginValidator.isValidEmail("   "));

        // Password testing
        assertTrue(LoginValidator.isValidPassword("password123"));
        assertFalse(LoginValidator.isValidPassword(""));
        assertFalse(LoginValidator.isValidPassword(null));
        assertFalse(LoginValidator.isValidPassword("   "));
    }

    @Test
    public void testStringContains() {
        String msg = "Hello Android";
        assertTrue(msg.contains("Android"));
    }
}
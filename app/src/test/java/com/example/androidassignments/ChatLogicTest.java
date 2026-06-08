package com.example.androidassignments;

import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.*;

public class ChatLogicTest {

    @Test
    public void evenNumberTest() {
        assertTrue(ChatLogic.isEven(2));
    }

    @Test
    public void oddNumberTest() {
        assertFalse(ChatLogic.isEven(3));
    }

    @Test
    public void zeroIsEvenTest() {
        assertTrue(ChatLogic.isEven(0));
    }

    @Test
    public void formatMessageNormal() {
        assertEquals("hello",
                ChatLogic.formatMessage(" hello "));
    }

    @Test
    public void formatMessageNull() {
        assertEquals("",
                ChatLogic.formatMessage(null));
    }

    @Test
    public void formatMessageEmpty() {
        assertEquals("",
                ChatLogic.formatMessage("   "));
    }

    @Test
    public void addMessageSuccess() {
        ArrayList<String> list = new ArrayList<>();

        ChatLogic.addMessage(list, "hello");

        assertEquals(1, list.size());
        assertEquals("hello", list.get(0));
    }

    @Test
    public void addMessageTrimmed() {
        ArrayList<String> list = new ArrayList<>();

        ChatLogic.addMessage(list, "  hello  ");

        assertEquals(1, list.size());
        assertEquals("hello", list.get(0));
    }

    @Test
    public void addMessageEmpty() {
        ArrayList<String> list = new ArrayList<>();

        ChatLogic.addMessage(list, "    ");

        assertEquals(0, list.size());
    }

    @Test
    public void addMessageNull() {
        ArrayList<String> list = new ArrayList<>();

        ChatLogic.addMessage(list, null);

        assertEquals(0, list.size());
    }
}
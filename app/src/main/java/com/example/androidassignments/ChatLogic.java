package com.example.androidassignments;

import java.util.ArrayList;

public class ChatLogic {
    public static boolean isEven(int position) {
        return position % 2 == 0;
    }

    public static String formatMessage(String raw) {
        if (raw == null) return "";
        return raw.trim();
    }

    public static void addMessage(ArrayList<String> list, String msg) {
        String formatted = formatMessage(msg);
        if (!formatted.isEmpty()) {
            list.add(formatted);
        }
    }
}
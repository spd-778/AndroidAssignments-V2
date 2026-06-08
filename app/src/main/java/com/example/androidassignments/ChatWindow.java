package com.example.androidassignments;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ChatWindow extends AppCompatActivity {

    private final String TAG = "ChatWindow";

    private ListView listView;
    private EditText textInput;
    private Button sendButton;

    private ArrayList<String> messages = new ArrayList<>();

    private ChatAdapter messageAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.i(TAG, "inside onCreate");

        setContentView(R.layout.activity_chat_window);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        listView = findViewById(R.id.listView);
        textInput = findViewById(R.id.textInput);
        sendButton = findViewById(R.id.sendButton);

        messageAdapter = new ChatAdapter(this);
        listView.setAdapter(messageAdapter);

        sendButton.setOnClickListener(v -> {

            String message = textInput.getText().toString();
            ChatLogic.addMessage(messages, message);
            messageAdapter.notifyDataSetChanged();
            textInput.setText("");
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.i(TAG, "inside onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.i(TAG, "inside onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.i(TAG, "inside onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.i(TAG, "inside onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "inside onDestroy");
    }

    private class ChatAdapter extends ArrayAdapter<String> {

        public ChatAdapter(Context ctx) {
            super(ctx, 0);
        }

        @Override
        public int getCount() {
            return messages.size();
        }

        @Override
        public String getItem(int position) {
            return messages.get(position);
        }

        @Override
        public View getView(int position,
                            View convertView,
                            ViewGroup parent) {

            LayoutInflater inflater =
                    ChatWindow.this.getLayoutInflater();

            View result = null;

            if (ChatLogic.isEven(position)) {
                result = inflater.inflate(
                        R.layout.chat_row_outgoing,
                        null);
            } else {
                result = inflater.inflate(
                        R.layout.chat_row_incoming,
                        null);
            }

            TextView message =
                    result.findViewById(R.id.message_text);

            message.setText(getItem(position));

            return result;
        }
    }
}
package com.example.androidassignments;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private final String TAG = "MainActivity";

    private Button button;
    private Button startChatButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Log.i(TAG, "inside onCreate");

        setContentView(R.layout.activity_main);

        button = findViewById(R.id.button);
        startChatButton = findViewById(R.id.startChatButton);

        button.setOnClickListener(view -> {

            Intent intent =
                    new Intent(MainActivity.this,
                            ListItemsActivity.class);

            startActivityForResult(intent, 10);
        });

        startChatButton.setOnClickListener(v -> {
            Log.i(TAG, "User clicked Start Chat");
            Intent nextPage =
                    new Intent(MainActivity.this,
                            ChatWindow.class);
            startActivity(nextPage);
        });
    }

    @Override
    protected void onActivityResult(
            int requestCode,
            int resultCode,
            Intent data) {

        super.onActivityResult(
                requestCode,
                resultCode,
                data);

        if(requestCode == 10) {

            Log.i(TAG, "Returned to MainActivity.onActivityResult");

            if(resultCode == Activity.RESULT_OK) {

                String messagePassed =
                        data.getStringExtra("Response");

                Toast.makeText(
                        this,
                        getString(R.string.main_activity_toast, messagePassed),
                        Toast.LENGTH_LONG).show();
            }
        }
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
}
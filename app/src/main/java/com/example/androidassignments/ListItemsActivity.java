package com.example.androidassignments;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.Switch;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class ListItemsActivity extends AppCompatActivity {

    String TAG = "ListItemsActivity";

    Switch switch1;
    CheckBox checkBox;
    ImageButton imageButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Log.i(TAG, "inside onCreate");

        setContentView(R.layout.activity_list_items);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        switch1 = findViewById(R.id.switch1);
        checkBox = findViewById(R.id.checkBox);
        imageButton = findViewById(R.id.imageButton);

        switch1.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                Toast.makeText(getApplicationContext(),
                        "Switch is On",
                        Toast.LENGTH_SHORT).show();

                Log.i(TAG, "Switch is On");

            } else {

                Toast.makeText(getApplicationContext(),
                        "Switch is Off",
                        Toast.LENGTH_LONG).show();

                Log.i(TAG, "Switch is Off");
            }
        });

        checkBox.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {

                    @Override
                    public void onCheckedChanged(
                            CompoundButton compoundButton,
                            boolean isChecked) {

                        if (isChecked) {

                            AlertDialog.Builder builder =
                                    new AlertDialog.Builder(
                                            ListItemsActivity.this);

                            builder.setTitle(R.string.dialog_title)
                                    .setMessage(R.string.dialog_message)

                                    .setPositiveButton(
                                            R.string.yes,
                                            (dialog, id) -> {

                                                Intent resultIntent =
                                                        new Intent();

                                                resultIntent.putExtra(
                                                        "Response",
                                                        "My information to share");

                                                setResult(
                                                        Activity.RESULT_OK,
                                                        resultIntent);

                                                Log.i(TAG, "onFinish");

                                                finish();
                                            })

                                    .setNegativeButton(
                                            R.string.no,
                                            (dialog, id) ->
                                                    dialog.dismiss())

                                    .show();
                        }
                    }
                });

        imageButton.setOnClickListener(view -> {

            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.CAMERA)
                    != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(
                        this,
                        new String[]{Manifest.permission.CAMERA},
                        100);

            } else {

                launchCamera();
            }
        });
    }

    private void launchCamera() {

        try {

            Intent cameraIntent =
                    new Intent(MediaStore.ACTION_IMAGE_CAPTURE);

            Toast.makeText(
                    ListItemsActivity.this,
                    "Camera Intent Started",
                    Toast.LENGTH_LONG).show();

            Log.i(TAG, "Camera Intent Started");

            startActivityForResult(cameraIntent, 200);

        } catch (Exception e) {

            Log.e(TAG, "Error starting camera", e);

            Toast.makeText(
                    ListItemsActivity.this,
                    getString(R.string.no_camera_app),
                    Toast.LENGTH_LONG).show();

            Log.i(TAG, getString(R.string.no_camera_app));
        }
    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            @NonNull String[] permissions,
            @NonNull int[] grantResults) {

        super.onRequestPermissionsResult(
                requestCode,
                permissions,
                grantResults);

        if (requestCode == 100) {

            if (grantResults.length > 0 &&
                    grantResults[0] ==
                            PackageManager.PERMISSION_GRANTED) {

                launchCamera();

            } else {

                Toast.makeText(
                        this,
                        "Camera permission denied",
                        Toast.LENGTH_LONG).show();

                Log.i(TAG, "Camera permission denied");
            }
        }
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

        if (requestCode == 200 &&
                resultCode == RESULT_OK &&
                data != null &&
                data.getExtras() != null) {

            Bitmap photo =
                    (Bitmap) data.getExtras().get("data");

            imageButton.setImageBitmap(photo);
        }
    }

    public void print(String message) {

        Log.i(TAG, message);

        Toast.makeText(
                this,
                message,
                Toast.LENGTH_SHORT).show();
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
}
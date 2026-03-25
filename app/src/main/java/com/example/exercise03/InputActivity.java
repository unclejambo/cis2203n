package com.example.exercise03;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class InputActivity extends AppCompatActivity {

    private static final String TAG = "InputActivityLog";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input);

        Log.d(TAG, "InputActivity onCreate started");

        EditText editMessage = findViewById(R.id.editMessage);
        Button btnSend = findViewById(R.id.btnSend);
        Button btnShare = findViewById(R.id.btnShare);

        btnSend.setOnClickListener(v -> {
            String message = editMessage.getText().toString();

            Log.d(TAG, "Send button clicked. Message: " + message);

            Intent intent = new Intent(InputActivity.this, EchoActivity.class);
            intent.putExtra("MESSAGE_KEY", message);
            startActivity(intent);
        });

        btnShare.setOnClickListener(v -> {
            String message = editMessage.getText().toString();

            Log.d(TAG, "Share button clicked. Message: " + message);

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, message);
            startActivity(Intent.createChooser(shareIntent, "Share message via"));
        });
    }
}
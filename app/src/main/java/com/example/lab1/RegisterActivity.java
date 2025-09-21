package com.example.lab1;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;


public class RegisterActivity extends AppCompatActivity {
    SharedPreferences sharedPreferences;
    public static final String PREF_NAME = "loginData";
    public static final String KEY_USERNAME = "username";
    public static final String KEY_PASSWORD = "password";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);

        // UI Elements
        EditText username = findViewById(R.id.etUsername);
        EditText password = findViewById(R.id.etPassword);
        Button btnCancel = findViewById(R.id.btnCancel);
        Button btnRegister = findViewById(R.id.btnRegister);
        Button btnLogin = findViewById(R.id.btnLogin);
        TextView tvMessage = findViewById(R.id.tvMessage);

        // Clear fields
        btnCancel.setOnClickListener(v -> {
            username.setText("");
            password.setText("");
            tvMessage.setVisibility(View.GONE);
        });

        // Begin registration
        btnRegister.setOnClickListener(v -> {
            String inputUser = username.getText().toString();
            String inputPass = password.getText().toString();

            // Basic validation
            if (inputUser.isEmpty() || inputPass.isEmpty()) {
                tvMessage.setText("Please fill in all fields");
                tvMessage.setVisibility(View.VISIBLE);
            } else {
                registerUser(inputUser, inputPass);
            }
        });

        // Switch to login page
        btnLogin.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

    }

    // Store user information in local memory with unique id and redirect to login page
    public void registerUser(String username, String password) {
        String userId = "user-";
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(userId + KEY_USERNAME, username);
        editor.putString(userId + KEY_PASSWORD, password);
        editor.apply();

        // Switch to login screen (MainActivity)
        Intent intent = new Intent(RegisterActivity.this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}


package com.example.lab1;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Button;
import android.widget.TextView;
import android.os.Bundle;
import android.content.SharedPreferences;
import java.util.Map;

public class MainActivity extends AppCompatActivity {
    SharedPreferences sharedPreferences;
    SharedPreferences sharedLoginPreferences;
    CheckBox cbRememberMe;
    public static final String PREF_NAME = "loginPrefs";

    public static final String LOGIN_PREF_NAME = "loginData";
    public static final String KEY_REMEMBER = "rememberMe";
    public static final String KEY_USERNAME = "username";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        sharedLoginPreferences = getSharedPreferences(LOGIN_PREF_NAME, MODE_PRIVATE);
        // Check if user is remembered
        boolean isRemembered = sharedPreferences.getBoolean(KEY_REMEMBER, false);
        if (isRemembered) {
            // User is remembered, go to WelcomeActivity directly
            String savedUsername = sharedPreferences.getString(KEY_USERNAME, "User");
            Intent intent = new Intent(MainActivity.this, WelcomeActivity.class);
            intent.putExtra("username", savedUsername);
            startActivity(intent);
            finish();
            return;
        }

        // UI elements
        EditText username = findViewById(R.id.etUsername);
        EditText password = findViewById(R.id.etPassword);
        cbRememberMe = findViewById(R.id.cbRememberMe);
        Button btnCancel = findViewById(R.id.btnCancel);
        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnRegister = findViewById(R.id.btnRegister);
        TextView tvMessage = findViewById(R.id.tvMessage);


        btnCancel.setOnClickListener(v -> {
            username.setText("");
            password.setText("");
            cbRememberMe.setChecked(false);
            tvMessage.setVisibility(View.GONE);
        });


        btnLogin.setOnClickListener(v -> {
            String inputUser = username.getText().toString();
            String inputPass = password.getText().toString();

            // Basic validation
            if (inputUser.isEmpty() || inputPass.isEmpty()) {
                tvMessage.setText("Please fill in all fields");
                tvMessage.setVisibility(View.VISIBLE);
            } else {
                checkCredentials(inputUser, inputPass, tvMessage);
            }
        });

        btnRegister.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
            startActivity(intent);
            finish();
        });
    }
    // Verifies username and password inputs, switches to welcome activity if valid
    public void checkCredentials(String username, String password, TextView tvMessage) {
        Map<String, ?> allEntries = sharedLoginPreferences.getAll(); // Store all local memory user data in a map

        // Iterate through user data and find matching username and password if applicable
        for (Map.Entry<String, ?> entry : allEntries.entrySet()) {
            String key = entry.getKey();
            if (key.endsWith("username")){
                String user = entry.getValue().toString();

                // Compare username to input and find corresponding password
                if (user.equals(username)) {
                    String userId = key.replace("username", "");
                    String pass = sharedLoginPreferences.getString(userId + "password", null); // Search for corresponding password

                    // Compare password to input
                    if (pass.equals(password)){
                        tvMessage.setText("Login Successful!");
                        tvMessage.setVisibility(View.VISIBLE);

                        // Save login status if Remember Me is checked
                        if (cbRememberMe.isChecked()) {
                            SharedPreferences.Editor editor = sharedPreferences.edit();
                            editor.putBoolean(KEY_REMEMBER, true);
                            editor.putString(KEY_USERNAME, username);
                            editor.apply();
                        }

                        // Switch to WelcomeActivity
                        Intent intent = new Intent(MainActivity.this, WelcomeActivity.class);
                        intent.putExtra("username", username);
                        startActivity(intent);
                        finish();
                    }
                    else {
                        tvMessage.setText("Invalid password");
                        tvMessage.setVisibility(View.VISIBLE);
                    }
                }
                else {
                    tvMessage.setText("Invalid username");
                    tvMessage.setVisibility(View.VISIBLE);
                }
            }
        }

    }
}

package com.example.d424softwareengineeringcapstone.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.d424softwareengineeringcapstone.R;
import com.example.d424softwareengineeringcapstone.database.Repository;
import com.example.d424softwareengineeringcapstone.entities.User;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.regex.Pattern;

public class LoginActivity extends AppCompatActivity {

    private EditText edtUsername, edtPassword, edtConfirmPassword;
    private TextView txtSwitchMode;
    private Button btnSubmit;
    private boolean isLoginMode = true;
    private Repository repository;

    private static final Pattern USERNAME_PATTERN = Pattern.compile("^[A-Za-z0-9_]{3,20}$");
    private static final int PASSWORD_MIN_LENGTH = 6;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        edtConfirmPassword = findViewById(R.id.edtConfirmPassword);
        txtSwitchMode = findViewById(R.id.txtSwitchMode);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(v -> {
            if (isLoginMode) {
                attemptLogin();
            } else {
                attemptRegister();
            }
        });

        txtSwitchMode.setOnClickListener(v -> {
            isLoginMode = !isLoginMode;
            updateUI();
        });

        repository = Repository.getInstance(getApplication());
    }

    private void updateUI() {
        if (isLoginMode) {
            btnSubmit.setText("Login");
            edtConfirmPassword.setVisibility(View.GONE);
            txtSwitchMode.setText("Register");
        } else {
            btnSubmit.setText("Register");
            edtConfirmPassword.setVisibility(View.VISIBLE);
            txtSwitchMode.setText("Login");
        }
    }

    private void attemptLogin() {
        String username = edtUsername.getText().toString().trim();
        String password = edtPassword.getText().toString().trim();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Username and password required", Toast.LENGTH_SHORT).show();
            return;
        }

        User user = repository.getUserDao().getUserByUsername(username);
        if (user == null) {
            Toast.makeText(this, "Invalid username or password", Toast.LENGTH_SHORT).show();
            return;
        }

        if (hash(password).equals(user.getPasswordHash())) {
            Toast.makeText(this, "Login successful", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, MainActivity.class));
            finish();
        } else {
            Toast.makeText(this, "Invalid username or password", Toast.LENGTH_SHORT).show();
        }
    }

    private void attemptRegister() {
        String username = edtUsername.getText().toString().trim();
        String password = edtPassword.getText().toString().trim();
        String confirmPassword = edtConfirmPassword.getText().toString().trim();

        if (username.isEmpty()) {
            edtUsername.setError("Required");
            edtUsername.requestFocus();
            return;
        }

        if (!USERNAME_PATTERN.matcher(username).matches()) {
            edtUsername.setError("3-20 chars: letters, numbers or underscore only");
            edtUsername.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            edtPassword.setError("Required");
            edtPassword.requestFocus();
            return;
        }

        if (password.length() < PASSWORD_MIN_LENGTH) {
            edtPassword.setError("At least 6 characters");
            edtPassword.requestFocus();
            return;
        }

        if (confirmPassword.isEmpty()) {
            edtConfirmPassword.setError("Required");
            edtConfirmPassword.requestFocus();
            return;
        }

        if (!password.equals(confirmPassword)) {
            Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            return;
        }

        User existingUser = repository.getUserDao().getUserByUsername(username);
        if (existingUser != null) {
            edtUsername.setError("Username already taken");
            edtUsername.requestFocus();
            return;
        }

        User newUser = new User(username, hash(password));
        repository.getUserDao().insert(newUser);
        Toast.makeText(this, "Registration successful! Please login.", Toast.LENGTH_SHORT).show();
        isLoginMode = true;
        updateUI();
        edtPassword.setText("");
        edtConfirmPassword.setText("");
    }

    private String hash(String input) {
        try {
            String salt = "d424capstonesalt2024";
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = md.digest((salt + input).getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            return "";
        }
    }
}
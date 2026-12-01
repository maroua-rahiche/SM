package com.example.SM_Network;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;


public class RegisterActivity extends AppCompatActivity {

    EditText username, email, password;
    Button registerBtn;
    TextView loginTxt;
    ProgressBar progressBar;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.register_activity);

        db = new DatabaseHelper(this);

        // Initialize views
        username = findViewById(R.id.username);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        registerBtn = findViewById(R.id.registerBtn);
        loginTxt = findViewById(R.id.loginTxt);
        progressBar = findViewById(R.id.progressBar); // Add a ProgressBar in your XML

        registerBtn.setOnClickListener(v -> registerUser());

        loginTxt.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
        });

    }

    private void registerUser() {

        String user = username.getText().toString();
        String mail = email.getText().toString();
        String pass = password.getText().toString();

        boolean inserted = db.insertUser(user, mail, pass);

        if(inserted){

            Toast.makeText(this,
                    "Registered Successfully",
                    Toast.LENGTH_SHORT).show();

            startActivity(new Intent(this, LoginActivity.class));

        } else {

            Toast.makeText(this,
                    "Registration Failed",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
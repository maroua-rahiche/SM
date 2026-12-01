package com.example.SM_Network;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText email, password;
    Button loginBtn;
    TextView registerTxt;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login_activity);

        db = new DatabaseHelper(this);

        email       = findViewById(R.id.email);
        password    = findViewById(R.id.password);
        loginBtn    = findViewById(R.id.loginBtn);
        registerTxt = findViewById(R.id.registerTxt);

        loginBtn.setOnClickListener(v -> loginUser());
        registerTxt.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
    }

    private void loginUser() {
        String mail = email.getText().toString();
        String pass = password.getText().toString();

        boolean exists = db.checkUser(mail, pass);

        if (exists) {

            // Get username from DB
            DatabaseHelper dbHelper2 = new DatabaseHelper(this);
            android.database.sqlite.SQLiteDatabase sqlDb = dbHelper2.getReadableDatabase();
            android.database.Cursor cur = sqlDb.rawQuery(
                "SELECT username FROM users WHERE email=?", new String[]{mail});
            String uname = "";
            if (cur != null && cur.moveToFirst()) {
                uname = cur.getString(0);
                cur.close();
            }

            SharedPreferences prefs = getSharedPreferences("session", MODE_PRIVATE);
            prefs.edit().putString("email", mail).putString("username", uname).apply();

            Toast.makeText(this, "Login Success", Toast.LENGTH_SHORT).show();

            Intent i = new Intent(LoginActivity.this, DashboardActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(i);
        } else {
            Toast.makeText(this, "Login Failed", Toast.LENGTH_SHORT).show();
        }
    }
}
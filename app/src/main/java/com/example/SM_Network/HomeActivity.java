package com.example.SM_Network;
import android.content.SharedPreferences;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    TextView skipBtn;
    Button startBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.home_activity);

        SharedPreferences prefs = getSharedPreferences("session", MODE_PRIVATE);
        String savedEmail = prefs.getString("email", null);

        if (savedEmail != null) {
            Intent i = new Intent(HomeActivity.this, DashboardActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP); // ✅ هنا التغيير
            startActivity(i);
            return;
        }

        skipBtn = findViewById(R.id.skipBtn);
        startBtn = findViewById(R.id.startBtn);

        skipBtn.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, LoginActivity.class)));

        startBtn.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, LoginActivity.class)));
    }
}
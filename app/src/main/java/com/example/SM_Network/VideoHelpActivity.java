package com.example.SM_Network;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class VideoHelpActivity extends AppCompatActivity {

    LinearLayout vid1, vid2, vid3, vid4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_help);

        vid1 = findViewById(R.id.vid1);
        vid2 = findViewById(R.id.vid2);
        vid3 = findViewById(R.id.vid3);
        vid4 = findViewById(R.id.vid4);

        vid1.setOnClickListener(v -> {

            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://youtu.be/q6tUCEUqxTQ?si=p4RW4oLu895WzZIj"));

            startActivity(intent);
        });

        vid2.setOnClickListener(v -> {

            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://youtu.be/s-9143t3cHA?si=edUpexNcw1VsVSOS"));

            startActivity(intent);
        });

        vid3.setOnClickListener(v -> {

            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://youtu.be/hLnJHHzWaFI?si=iYjBJ68zkUwaxdD1"));

            startActivity(intent);
        });

        vid4.setOnClickListener(v -> {

            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://youtu.be/CGmTvukObOw?si=JQTCbc7Eh4vIV7LX"));

            startActivity(intent);
        });
        Button btnHome = findViewById(R.id.btnHome);

        btnHome.setOnClickListener(v -> {
            Intent intent = new Intent(VideoHelpActivity.this, DashboardActivity.class);
            intent.putExtra("navigateTo", "cours");
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });
    }
}
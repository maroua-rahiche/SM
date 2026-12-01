package com.example.SM_Network;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class QuizDomainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_domain);

        LinearLayout cardNetwork = findViewById(R.id.cardNetwork);
        LinearLayout cardHTTP    = findViewById(R.id.cardHTTP);
        LinearLayout cardDNS     = findViewById(R.id.cardDNS);

        cardNetwork.setOnClickListener(v -> startQuiz("network"));
        cardHTTP.setOnClickListener(v -> startQuiz("http"));
        cardDNS.setOnClickListener(v -> startQuiz("dns"));
    }

    private void startQuiz(String domain) {
        Intent intent = new Intent(this, QuizActivity.class);
        intent.putExtra("domain", domain);
        startActivity(intent);
    }
}
package com.example.SM_Network;

import android.content.Intent;
import android.os.Bundle;
import android.app.AlertDialog;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import org.json.*;
import java.io.*;
import java.util.*;

public class QuizActivity extends AppCompatActivity {

    TextView question, tvLoading;
    RadioGroup answersGroup;
    RadioButton ans1, ans2, ans3, ans4;
    Button nextBtn, btnHome;
    LinearLayout quizLayout;

    List<String> questions = new ArrayList<>();
    List<String[]> answers = new ArrayList<>();
    List<Integer> correctAnswers = new ArrayList<>();

    int currentQuestion = 0;
    int score = 0;
    String domain = "network";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        domain = getIntent().getStringExtra("domain");
        if (domain == null) domain = "network";

        question     = findViewById(R.id.question);
        answersGroup = findViewById(R.id.answersGroup);
        ans1         = findViewById(R.id.ans1);
        ans2         = findViewById(R.id.ans2);
        ans3         = findViewById(R.id.ans3);
        ans4         = findViewById(R.id.ans4);
        nextBtn      = findViewById(R.id.nextBtn);
        btnHome      = findViewById(R.id.btnHome);
        tvLoading    = findViewById(R.id.tvLoading);
        quizLayout   = findViewById(R.id.quizLayout);

        quizLayout.setVisibility(View.GONE);
        tvLoading.setVisibility(View.VISIBLE);

        loadQuestionsFromAssets(domain);

        nextBtn.setOnClickListener(v -> {
            int selectedId = answersGroup.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(this, "Choisissez une réponse", Toast.LENGTH_SHORT).show();
                return;
            }

            int selected = 0;
            if (selectedId == R.id.ans2) selected = 1;
            if (selectedId == R.id.ans3) selected = 2;
            if (selectedId == R.id.ans4) selected = 3;

            if (selected == correctAnswers.get(currentQuestion)) score++;

            currentQuestion++;
            if (currentQuestion < questions.size()) loadQuestion();
            else showResultDialog();
        });

        btnHome.setOnClickListener(v -> {
            Intent intent = new Intent(QuizActivity.this, DashboardActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });
    }

    private void loadQuestionsFromAssets(String domain) {
        try {
            InputStream is = getAssets().open("quiz_questions.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();

            String json = new String(buffer, "UTF-8");
            JSONObject root = new JSONObject(json);
            JSONArray arr = root.getJSONArray(domain);

            List<Integer> indices = new ArrayList<>();
            for (int i = 0; i < arr.length(); i++) indices.add(i);
            Collections.shuffle(indices);

            for (int idx : indices) {
                JSONObject q = arr.getJSONObject(idx);
                questions.add(q.getString("question"));
                JSONArray ans = q.getJSONArray("answers");
                String[] ansArr = {
                        ans.getString(0),
                        ans.getString(1),
                        ans.getString(2),
                        ans.getString(3)
                };
                answers.add(ansArr);
                correctAnswers.add(q.getInt("correct"));
            }

            tvLoading.setVisibility(View.GONE);
            quizLayout.setVisibility(View.VISIBLE);
            loadQuestion();

        } catch (Exception e) {
            tvLoading.setText("❌ Erreur de chargement des questions");
        }
    }

    private void loadQuestion() {
        answersGroup.clearCheck();
        question.setText(questions.get(currentQuestion));
        ans1.setText(answers.get(currentQuestion)[0]);
        ans2.setText(answers.get(currentQuestion)[1]);
        ans3.setText(answers.get(currentQuestion)[2]);
        ans4.setText(answers.get(currentQuestion)[3]);
    }

    private void showResultDialog() {
        String message = "🎯 Score: " + score + " / " + questions.size() + "\n\n";
        if (score >= 4)      message += "Excellent! 🌟";
        else if (score >= 3) message += "Bien! 👍";
        else                 message += "Révisez et réessayez 💪";

        new AlertDialog.Builder(this)
                .setTitle("Quiz Terminé")
                .setMessage(message)
                .setCancelable(false)
                .setPositiveButton("🔁 Retry", (d, w) -> {
                    currentQuestion = 0;
                    score = 0;
                    questions.clear();
                    answers.clear();
                    correctAnswers.clear();
                    loadQuestionsFromAssets(domain);
                })
                .setNegativeButton("🏠 Home", (d, w) -> {
                    Intent intent = new Intent(QuizActivity.this, DashboardActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                    startActivity(intent);
                    finish();
                })
                .show();
    }
}
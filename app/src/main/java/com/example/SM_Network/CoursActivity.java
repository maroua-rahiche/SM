package com.example.SM_Network;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.github.barteksc.pdfviewer.PDFView;
import com.github.barteksc.pdfviewer.listener.OnErrorListener;
import com.github.barteksc.pdfviewer.listener.OnLoadCompleteListener;

public class CoursActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cours);

        String chapitre = getIntent().getStringExtra("chapitre");
        String titre    = getIntent().getStringExtra("titre");

        // Load PDF
        PDFView pdfView = findViewById(R.id.pdfView);
        if (chapitre != null && !chapitre.isEmpty()) {
            try {
                pdfView.fromAsset(chapitre)
                        .enableSwipe(true)
                        .swipeHorizontal(false)
                        .enableDoubletap(true)
                        .defaultPage(0)
                        .spacing(8)
                        .autoSpacing(true)
                        .onLoad(nbPages -> {})
                        .onError(t -> runOnUiThread(() ->
                            Toast.makeText(this, "Erreur chargement PDF: " + t.getMessage(),
                                    Toast.LENGTH_LONG).show()))
                        .load();
            } catch (Exception e) {
                Toast.makeText(this, "PDF introuvable: " + chapitre, Toast.LENGTH_LONG).show();
            }
        }

        Button btnStartQuiz = findViewById(R.id.btnStartQuiz);
        btnStartQuiz.setOnClickListener(v -> {
            String domain = "network";
            if (chapitre != null && chapitre.contains("2")) domain = "http";
            if (chapitre != null && chapitre.contains("3")) domain = "dns";

            Intent i = new Intent(this, QuizActivity.class);
            i.putExtra("domain", domain);
            startActivity(i);
        });
    }
}
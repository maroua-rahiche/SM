package com.example.SM_Network;

import android.content.Intent;
import android.os.Bundle;
import android.view.*;
import android.widget.LinearLayout;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;

public class CoursFragment extends Fragment {

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cours, container, false);

        // Chapitre 1 — AppReseau
        LinearLayout card1 = view.findViewById(R.id.cardChapitre1);
        card1.setOnClickListener(v -> {
            Intent i = new Intent(getActivity(), CoursActivity.class);
            i.putExtra("chapitre", "chapitre1.pdf");
            i.putExtra("titre", "App Réseau");
            startActivity(i);
        });

        // Chapitre 2 — HTTPCours
        LinearLayout card2 = view.findViewById(R.id.cardChapitre2);
        card2.setOnClickListener(v -> {
            Intent i = new Intent(getActivity(), CoursActivity.class);
            i.putExtra("chapitre", "chapitre2.pdf");
            i.putExtra("titre", "HTTP Cours");
            startActivity(i);
        });

        // Chapitre 3 — DNSCours
        LinearLayout card3 = view.findViewById(R.id.cardChapitre3);
        card3.setOnClickListener(v -> {
            Intent i = new Intent(getActivity(), CoursActivity.class);
            i.putExtra("chapitre", "chapitre3.pdf");
            i.putExtra("titre", "DNS Cours");
            startActivity(i);
        });
        // Vidéos d'aide
        LinearLayout cardVideo = view.findViewById(R.id.cardVideoHelp);
        cardVideo.setOnClickListener(v -> {
            Intent i = new Intent(getActivity(), VideoHelpActivity.class);
            startActivity(i);
        });

        return view;
    }
}
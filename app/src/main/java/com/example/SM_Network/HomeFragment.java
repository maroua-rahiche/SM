package com.example.SM_Network;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.*;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // Load username from SharedPreferences
        SharedPreferences prefs = requireActivity()
                .getSharedPreferences("session", Context.MODE_PRIVATE);
        String username = prefs.getString("username", "Étudiant");
        TextView nameTxt = view.findViewById(R.id.nameTxt);
        nameTxt.setText(username);

        view.findViewById(R.id.btnGoCours).setOnClickListener(v ->
                requireActivity().getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragmentContainer, new CoursFragment())
                        .commit()
        );

        view.findViewById(R.id.btnGoQuiz).setOnClickListener(v ->
                requireActivity().getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragmentContainer, new QuizDomainFragment())
                        .commit()
        );

        return view;
    }
}
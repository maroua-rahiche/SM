package com.example.SM_Network;

import android.content.Intent;
import android.os.Bundle;
import android.view.*;
import android.widget.LinearLayout;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;

public class QuizDomainFragment extends Fragment {

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.activity_quiz_domain, container, false);

        view.findViewById(R.id.cardNetwork).setOnClickListener(v -> startQuiz("network"));
        view.findViewById(R.id.cardHTTP).setOnClickListener(v -> startQuiz("http"));
        view.findViewById(R.id.cardDNS).setOnClickListener(v -> startQuiz("dns"));

        return view;
    }

    private void startQuiz(String domain) {
        Intent intent = new Intent(getActivity(), QuizActivity.class);
        intent.putExtra("domain", domain);
        startActivity(intent);
    }
}
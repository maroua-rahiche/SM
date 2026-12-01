package com.example.SM_Network;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class DashboardActivity extends AppCompatActivity {

    BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        bottomNav = findViewById(R.id.bottomNav);

        loadFragment(new HomeFragment());

        String nav = getIntent().getStringExtra("navigateTo");
        if ("cours".equals(nav)) {
            bottomNav.setSelectedItemId(R.id.nav_cours);
        }

        bottomNav.setSelectedItemId(R.id.nav_home);

        bottomNav.setOnItemSelectedListener(item -> {
            Fragment f = null;
            int id = item.getItemId();
            if      (id == R.id.nav_home)  f = new HomeFragment();
            else if (id == R.id.nav_cours) f = new CoursFragment();
            else if (id == R.id.nav_quiz)  f = new QuizFragment();
            else if (id == R.id.nav_me)    f = new MeFragment();
            if (f != null) { loadFragment(f); return true; }
            return false;
        });
    }

    private void loadFragment(Fragment f) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, f)
                .commit();
    }
}

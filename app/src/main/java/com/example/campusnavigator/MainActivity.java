package com.example.campusnavigator;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.os.Bundle;

import com.example.campusnavigator.ui.BuildingsFragment;
import com.example.campusnavigator.ui.DepartmentsFragment;
import com.example.campusnavigator.ui.HomeFragment;
import com.example.campusnavigator.ui.MapFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_nav);

        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;

            int id = item.getItemId();

            if (id == R.id.nav_home)
                selectedFragment = new HomeFragment();
//            else if (id == R.id.nav_buildings)
              //  selectedFragment = new BuildingsFragment();
            else if (id == R.id.nav_departments)
                selectedFragment = new DepartmentsFragment();
            else if (id == R.id.nav_map)
                selectedFragment = new MapFragment();

            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.main_container, selectedFragment)
                    .commit();

            return true;
        });

        // default fragment
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.main_container, new HomeFragment())
                .commit();
    }
}

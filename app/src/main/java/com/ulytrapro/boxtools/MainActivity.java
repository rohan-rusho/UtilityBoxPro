package com.ulytrapro.boxtools;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import android.view.MenuItem;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);

        // default fragment
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, new DistanceFragment())
                .commit();

        bottomNav.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                Fragment selected = null;
                int id = item.getItemId();
                if (id == R.id.nav_distance) selected = new DistanceFragment();
                else if (id == R.id.nav_time) selected = new TimeFragment();
                else if (id == R.id.nav_temp) selected = new TemperatureFragment();
                else if (id == R.id.nav_speed) selected = new SpeedFragment();

                if (selected != null) {
                    getSupportFragmentManager().beginTransaction()
                            .replace(R.id.fragmentContainer, selected)
                            .commit();
                    return true;
                }
                return false;
            }
        });
    }
}

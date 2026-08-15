package com.mountreach.signbridge;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeActivity extends AppCompatActivity {

    BottomNavigationView homeBottomNav;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Connect XML
        setContentView(R.layout.activity_home);


        // Initialization
        homeBottomNav = findViewById(R.id.homeBottomNav);


        // Open Home Fragment by default
        if (savedInstanceState == null) {

            loadFragment(new HomeFragment());

            homeBottomNav.setSelectedItemId(R.id.nav_home);
        }


        // Bottom Navigation Click
        homeBottomNav.setOnItemSelectedListener(
                new BottomNavigationView.OnItemSelectedListener() {

                    @Override
                    public boolean onNavigationItemSelected(
                            @NonNull android.view.MenuItem item) {

                        int itemId = item.getItemId();


                        // HOME
                        if (itemId == R.id.nav_home) {

                            loadFragment(new HomeFragment());

                            return true;
                        }


                        // CATEGORIES
                        else if (itemId == R.id.nav_categories) {

                            loadFragment(new CategoriesFragment());

                            return true;
                        }


                        // FAVORITES
                        else if (itemId == R.id.nav_favorites) {

                            loadFragment(new FavoritesFragment());

                            return true;
                        }


                        // PROFILE
                        else if (itemId == R.id.nav_profile) {

                            loadFragment(new ProfileFragment());

                            return true;
                        }


                        return false;
                    }
                });
    }


    // Method to load Fragment
    private void loadFragment(Fragment fragment) {

        getSupportFragmentManager()
                .beginTransaction()
                .replace(
                        R.id.homeFramelayout,
                        fragment
                )
                .commit();
    }
}
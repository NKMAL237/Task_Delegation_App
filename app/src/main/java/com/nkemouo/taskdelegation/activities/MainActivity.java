package com.nkemouo.taskdelegation.activities;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.nkemouo.taskdelegation.R;
import com.nkemouo.taskdelegation.utils.UserManager;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNav;
    private UserManager userManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        userManager = new UserManager(this);

        // Security check - if not logged in, redirect to login
        if (!userManager.isLoggedIn()) {
            goToLogin();
            return;
        }

        bottomNav = findViewById(R.id.bottom_navigation);

        if (savedInstanceState == null) {
            loadFragment(new DashboardFragment());
        }

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_dashboard) {
                loadFragment(new DashboardFragment());
                return true;
            } else if (id == R.id.nav_tasks) {
                startActivity(new Intent(this, TaskAssignmentActivity.class));
                return true;
            } else if (id == R.id.nav_team) {
                startActivity(new Intent(this, TeamMembersActivity.class));
                return true;
            } else if (id == R.id.nav_progress) {
                startActivity(new Intent(this, ProgressTrackingActivity.class));
                return true;
            } else if (id == R.id.nav_logs) {
                startActivity(new Intent(this, ActivityLogsActivity.class));
                return true;
            }
            return false;
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
            .beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit();
    }

    // Call this from any screen (e.g. a menu button)
    public void showLogoutDialog() {
        new AlertDialog.Builder(this)
            .setTitle("Sign Out")
            .setMessage("Are you sure you want to sign out?")
            .setPositiveButton("Sign Out", (dialog, which) -> {
                userManager.logout();
                goToLogin();
            })
            .setNegativeButton("Cancel", null)
            .show();
    }

    private void goToLogin() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}

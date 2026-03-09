package com.nkemouo.taskdelegation.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import com.nkemouo.taskdelegation.R;
import com.nkemouo.taskdelegation.utils.UserManager;

public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DURATION = 2000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            UserManager userManager = new UserManager(this);

            Intent intent;
            // If remembered session exists → go straight to Main
            if (userManager.isLoggedIn() && userManager.isRememberMe()) {
                intent = new Intent(this, MainActivity.class);
            } else {
                // Otherwise go to Login
                intent = new Intent(this, LoginActivity.class);
            }
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();

        }, SPLASH_DURATION);
    }
}

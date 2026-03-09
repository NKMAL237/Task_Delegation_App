package com.nkemouo.taskdelegation.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.nkemouo.taskdelegation.R;
import com.nkemouo.taskdelegation.utils.UserManager;

public class LoginActivity extends AppCompatActivity {

    // Views
    private TextView tabLogin, tabRegister, tvFormTitle, tvFormSubtitle;
    private TextView tvForgotPassword, tvError, tvDefaultHint;
    private TextInputLayout tilName, tilRole, tilUsername, tilPassword, tilConfirmPassword;
    private TextInputEditText etName, etUsername, etPassword, etConfirmPassword;
    private AutoCompleteTextView acvRole;
    private CheckBox cbRememberMe;
    private MaterialButton btnSubmit;

    private UserManager userManager;
    private boolean isLoginMode = true;

    private final String[] roles = {
        "Manager", "UI Designer", "Backend Developer",
        "Frontend Developer", "QA Engineer", "DevOps Engineer"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        userManager = new UserManager(this);

        // Auto-login if remembered
        if (userManager.isLoggedIn() && userManager.isRememberMe()) {
            goToMain();
            return;
        }

        initViews();
        setupRoleDropdown();
        setupTabs();
        setupButtons();
    }

    private void initViews() {
        tabLogin             = findViewById(R.id.tab_login);
        tabRegister          = findViewById(R.id.tab_register);
        tvFormTitle          = findViewById(R.id.tv_form_title);
        tvFormSubtitle       = findViewById(R.id.tv_form_subtitle);
        tvForgotPassword     = findViewById(R.id.tv_forgot_password);
        tvError              = findViewById(R.id.tv_error);
        tvDefaultHint        = findViewById(R.id.tv_default_hint);
        tilName              = findViewById(R.id.til_name);
        tilRole              = findViewById(R.id.til_role);
        tilUsername          = findViewById(R.id.til_username);
        tilPassword          = findViewById(R.id.til_password);
        tilConfirmPassword   = findViewById(R.id.til_confirm_password);
        etName               = findViewById(R.id.et_name);
        etUsername           = findViewById(R.id.et_username);
        etPassword           = findViewById(R.id.et_password);
        etConfirmPassword    = findViewById(R.id.et_confirm_password);
        acvRole              = findViewById(R.id.acv_role);
        cbRememberMe         = findViewById(R.id.cb_remember_me);
        btnSubmit            = findViewById(R.id.btn_submit);
    }

    private void setupRoleDropdown() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
            this, android.R.layout.simple_dropdown_item_1line, roles);
        acvRole.setAdapter(adapter);
    }

    private void setupTabs() {
        tabLogin.setOnClickListener(v -> switchToLogin());
        tabRegister.setOnClickListener(v -> switchToRegister());
    }

    private void switchToLogin() {
        isLoginMode = true;

        // Tab styling
        tabLogin.setBackgroundColor(getColor(R.color.primary));
        tabLogin.setTextColor(getColor(R.color.white));
        tabRegister.setBackgroundColor(getColor(R.color.background));
        tabRegister.setTextColor(getColor(R.color.text_secondary));

        // Show/hide fields
        tilName.setVisibility(View.GONE);
        tilRole.setVisibility(View.GONE);
        tilConfirmPassword.setVisibility(View.GONE);
        tvForgotPassword.setVisibility(View.VISIBLE);
        tvDefaultHint.setVisibility(View.VISIBLE);

        // Text
        tvFormTitle.setText("Welcome back 👋");
        tvFormSubtitle.setText("Sign in to your account");
        btnSubmit.setText("Sign In");
        tvError.setVisibility(View.GONE);
    }

    private void switchToRegister() {
        isLoginMode = false;

        // Tab styling
        tabRegister.setBackgroundColor(getColor(R.color.primary));
        tabRegister.setTextColor(getColor(R.color.white));
        tabLogin.setBackgroundColor(getColor(R.color.background));
        tabLogin.setTextColor(getColor(R.color.text_secondary));

        // Show/hide fields
        tilName.setVisibility(View.VISIBLE);
        tilRole.setVisibility(View.VISIBLE);
        tilConfirmPassword.setVisibility(View.VISIBLE);
        tvForgotPassword.setVisibility(View.GONE);
        tvDefaultHint.setVisibility(View.GONE);

        // Text
        tvFormTitle.setText("Create Account 🚀");
        tvFormSubtitle.setText("Join your team on TaskFlow");
        btnSubmit.setText("Create Account");
        tvError.setVisibility(View.GONE);
    }

    private void setupButtons() {
        btnSubmit.setOnClickListener(v -> {
            if (isLoginMode) handleLogin();
            else handleRegister();
        });

        tvForgotPassword.setOnClickListener(v -> showForgotPassword());
    }

    // ─── LOGIN ────────────────────────────────────────────────────────────────

    private void handleLogin() {
        String username = getText(etUsername);
        String password = getText(etPassword);
        boolean remember = cbRememberMe.isChecked();

        UserManager.LoginResult result = userManager.login(username, password, remember);

        if (result.success) {
            showError(null);
            goToMain();
        } else {
            showError(result.message);
        }
    }

    // ─── REGISTER ─────────────────────────────────────────────────────────────

    private void handleRegister() {
        String name            = getText(etName);
        String username        = getText(etUsername);
        String password        = getText(etPassword);
        String confirmPassword = getText(etConfirmPassword);
        String role            = acvRole.getText().toString().trim();

        if (role.isEmpty()) role = "Member";

        // Validate
        String validationError = userManager.validateRegistration(
            name, username, password, confirmPassword);

        if (validationError != null) {
            showError(validationError);
            return;
        }

        // Register
        boolean registered = userManager.registerUser(name, username, password, role);

        if (registered) {
            // Auto login after registration
            userManager.login(username, password, cbRememberMe.isChecked());
            showError(null);
            goToMain();
        } else {
            showError("Username '" + username + "' is already taken. Please choose another.");
        }
    }

    // ─── FORGOT PASSWORD ──────────────────────────────────────────────────────

    private void showForgotPassword() {
        // Since we use SharedPreferences, show a simple reset dialog
        new androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Reset Password")
            .setMessage("Since this app stores data locally on your device, " +
                "there is no email recovery.\n\n" +
                "Default credentials:\n" +
                "Username: admin\n" +
                "Password: admin123\n\n" +
                "Contact your system administrator to reset your password.")
            .setPositiveButton("OK", null)
            .show();
    }

    // ─── HELPERS ──────────────────────────────────────────────────────────────

    private void showError(String message) {
        if (message == null || message.isEmpty()) {
            tvError.setVisibility(View.GONE);
        } else {
            tvError.setText("⚠ " + message);
            tvError.setVisibility(View.VISIBLE);
        }
    }

    private String getText(TextInputEditText et) {
        return et.getText() != null ? et.getText().toString().trim() : "";
    }

    private void goToMain() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}

package com.nkemouo.taskdelegation.utils;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.HashMap;
import java.util.Map;

/**
 * UserManager handles all user authentication using SharedPreferences.
 *
 * Data is stored in:
 * /data/data/com.nkemouo.taskdelegation/shared_prefs/taskflow_users.xml
 * /data/data/com.nkemouo.taskdelegation/shared_prefs/taskflow_session.xml
 *
 * Each user is stored as a JSON string:
 * Key:   "user_<username>"
 * Value: {"username":"admin","password":"admin123","name":"Admin","role":"Manager"}
 */
public class UserManager {

    // SharedPreferences file names
    private static final String PREFS_USERS    = "taskflow_users";
    private static final String PREFS_SESSION  = "taskflow_session";

    // Session keys
    private static final String KEY_LOGGED_IN  = "is_logged_in";
    private static final String KEY_USERNAME   = "session_username";
    private static final String KEY_NAME       = "session_name";
    private static final String KEY_ROLE       = "session_role";
    private static final String KEY_REMEMBER   = "remember_me";

    private Context context;

    public UserManager(Context context) {
        this.context = context.getApplicationContext();
        // Create default admin account on first launch
        createDefaultAdminIfNeeded();
    }

    // ─── CREATE DEFAULT ADMIN ────────────────────────────────────────────────

    private void createDefaultAdminIfNeeded() {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_USERS, Context.MODE_PRIVATE);
        // Only create if no users exist yet
        if (!prefs.contains("user_admin")) {
            registerUser("Admin User", "admin", "admin123", "Manager");
        }
    }

    // ─── REGISTER ────────────────────────────────────────────────────────────

    /**
     * Register a new user.
     * @return true if successful, false if username already exists
     */
    public boolean registerUser(String name, String username, String password, String role) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_USERS, Context.MODE_PRIVATE);

        String key = "user_" + username.toLowerCase().trim();

        // Check if username already taken
        if (prefs.contains(key)) {
            return false;
        }

        try {
            JSONObject userJson = new JSONObject();
            userJson.put("username", username.toLowerCase().trim());
            userJson.put("password", password);
            userJson.put("name", name);
            userJson.put("role", role);

            prefs.edit().putString(key, userJson.toString()).apply();
            return true;

        } catch (JSONException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ─── LOGIN ────────────────────────────────────────────────────────────────

    public static class LoginResult {
        public boolean success;
        public String message;
        public String name;
        public String role;

        LoginResult(boolean success, String message, String name, String role) {
            this.success = success;
            this.message = message;
            this.name = name;
            this.role = role;
        }
    }

    /**
     * Attempt login.
     * @return LoginResult with success status and user info
     */
    public LoginResult login(String username, String password, boolean rememberMe) {
        if (username == null || username.trim().isEmpty()) {
            return new LoginResult(false, "Please enter your username", null, null);
        }
        if (password == null || password.isEmpty()) {
            return new LoginResult(false, "Please enter your password", null, null);
        }

        SharedPreferences prefs = context.getSharedPreferences(PREFS_USERS, Context.MODE_PRIVATE);
        String key = "user_" + username.toLowerCase().trim();
        String userJson = prefs.getString(key, null);

        if (userJson == null) {
            return new LoginResult(false, "Username not found", null, null);
        }

        try {
            JSONObject user = new JSONObject(userJson);
            String storedPassword = user.getString("password");

            if (!storedPassword.equals(password)) {
                return new LoginResult(false, "Incorrect password", null, null);
            }

            String name = user.getString("name");
            String role = user.getString("role");

            // Save session
            saveSession(username.toLowerCase().trim(), name, role, rememberMe);

            return new LoginResult(true, "Login successful", name, role);

        } catch (JSONException e) {
            e.printStackTrace();
            return new LoginResult(false, "Login error. Please try again.", null, null);
        }
    }

    // ─── SESSION ─────────────────────────────────────────────────────────────

    private void saveSession(String username, String name, String role, boolean rememberMe) {
        SharedPreferences session = context.getSharedPreferences(PREFS_SESSION, Context.MODE_PRIVATE);
        session.edit()
            .putBoolean(KEY_LOGGED_IN, true)
            .putString(KEY_USERNAME, username)
            .putString(KEY_NAME, name)
            .putString(KEY_ROLE, role)
            .putBoolean(KEY_REMEMBER, rememberMe)
            .apply();
    }

    public void logout() {
        SharedPreferences session = context.getSharedPreferences(PREFS_SESSION, Context.MODE_PRIVATE);
        session.edit()
            .putBoolean(KEY_LOGGED_IN, false)
            .remove(KEY_USERNAME)
            .remove(KEY_NAME)
            .remove(KEY_ROLE)
            .apply();
    }

    public boolean isLoggedIn() {
        SharedPreferences session = context.getSharedPreferences(PREFS_SESSION, Context.MODE_PRIVATE);
        return session.getBoolean(KEY_LOGGED_IN, false);
    }

    public boolean isRememberMe() {
        SharedPreferences session = context.getSharedPreferences(PREFS_SESSION, Context.MODE_PRIVATE);
        return session.getBoolean(KEY_REMEMBER, false);
    }

    public String getSessionName() {
        SharedPreferences session = context.getSharedPreferences(PREFS_SESSION, Context.MODE_PRIVATE);
        return session.getString(KEY_NAME, "User");
    }

    public String getSessionUsername() {
        SharedPreferences session = context.getSharedPreferences(PREFS_SESSION, Context.MODE_PRIVATE);
        return session.getString(KEY_USERNAME, "");
    }

    public String getSessionRole() {
        SharedPreferences session = context.getSharedPreferences(PREFS_SESSION, Context.MODE_PRIVATE);
        return session.getString(KEY_ROLE, "");
    }

    // ─── VALIDATION ──────────────────────────────────────────────────────────

    public String validateRegistration(String name, String username,
                                        String password, String confirmPassword) {
        if (name == null || name.trim().isEmpty())
            return "Please enter your full name";
        if (username == null || username.trim().isEmpty())
            return "Please choose a username";
        if (username.trim().length() < 3)
            return "Username must be at least 3 characters";
        if (password == null || password.isEmpty())
            return "Please enter a password";
        if (password.length() < 6)
            return "Password must be at least 6 characters";
        if (!password.equals(confirmPassword))
            return "Passwords do not match";
        return null; // null = valid
    }
}

package com.ibm.furniturestore;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.ibm.furniturestore.utils.SessionManager;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        try {
            sessionManager = new SessionManager(this);
            
            // Small delay for splash effect
            new Handler().postDelayed(() -> {
                try {
                    // Check if user is logged in
                    if (sessionManager.isLoggedIn()) {
                        // Navigate based on role
                        if (sessionManager.isAdmin()) {
                            Log.d(TAG, "Navigating to Admin Dashboard");
                            startActivity(new Intent(MainActivity.this, AdminDashboardActivity.class));
                        } else {
                            Log.d(TAG, "Navigating to Product Activity");
                            startActivity(new Intent(MainActivity.this, ProductActivity.class));
                        }
                    } else {
                        // Show login screen
                        Log.d(TAG, "Navigating to Login");
                        startActivity(new Intent(MainActivity.this, LoginActivity.class));
                    }
                    finish();
                } catch (Exception e) {
                    Log.e(TAG, "Error navigating", e);
                    // Fallback to login
                    startActivity(new Intent(MainActivity.this, LoginActivity.class));
                    finish();
                }
            }, 500);
            
        } catch (Exception e) {
            Log.e(TAG, "Error in onCreate", e);
            // Fallback to login
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        }
    }
}

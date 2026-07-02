package com.ibm.furniturestore;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ibm.furniturestore.utils.SessionManager;

import java.util.ArrayList;
import java.util.List;

public class ProductActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ProductAdapter adapter;
    List<Product> productList;
    Button btnMyARCart;
    TextView tvTitle;
    ImageView btnBack, btnSearch, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product);

        btnMyARCart = findViewById(R.id.btnMyARCart);
        tvTitle = findViewById(R.id.tvCategoryTitle);
        btnBack = findViewById(R.id.btnBack);
        btnSearch = findViewById(R.id.btnSearch);
        btnLogout = findViewById(R.id.btnLogout);
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setHasFixedSize(true);

        productList = new java.util.ArrayList<>();

        // My AR Cart button
        btnMyARCart.setOnClickListener(v -> {
            Intent intent = new Intent(this, CartActivity.class);
            startActivity(intent);
        });

        // Back button
        btnBack.setOnClickListener(v -> finish());

        // Search button (top bar)
        btnSearch.setOnClickListener(v -> {
            Intent intent = new Intent(this, SearchActivity.class);
            startActivity(intent);
        });

        // Logout button
        btnLogout.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Logout")
                    .setMessage("Are you sure you want to logout?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        SessionManager sessionManager = new SessionManager(this);
                        sessionManager.logout();
                        Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(this, LoginActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                        finish();
                    })
                    .setNegativeButton("No", null)
                    .show();
        });

        // Bottom Navigation
        findViewById(R.id.navCart).setOnClickListener(v -> {
            startActivity(new Intent(this, CartActivity.class));
        });

        findViewById(R.id.navCategories).setOnClickListener(v -> {
            startActivity(new Intent(this, CategoriesActivity.class));
        });

        findViewById(R.id.navSearch).setOnClickListener(v -> {
            startActivity(new Intent(this, SearchActivity.class));
        });

        findViewById(R.id.navFurnitures).setOnClickListener(v -> {
            Toast.makeText(this, "You are on the Furnitures page", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        productList = com.ibm.furniturestore.utils.ProductManager.getInstance(this).getAllProducts();
        loadData();
    }

    public void loadData() {
        Runnable run = () -> {
            adapter = new ProductAdapter(this, productList);
            recyclerView.setAdapter(adapter);
            // Use GridLayoutManager with 2 columns
            recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        };
        this.runOnUiThread(run);
    }
}

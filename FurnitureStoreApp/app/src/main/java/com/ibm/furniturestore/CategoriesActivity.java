package com.ibm.furniturestore;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class CategoriesActivity extends AppCompatActivity {

    private RecyclerView rvCategories;
    private ImageView btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_categories);

        rvCategories = findViewById(R.id.rvCategories);
        btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> finish());

        // Define categories dynamically from ProductManager
        List<Product> allProducts = com.ibm.furniturestore.utils.ProductManager.getInstance(this).getAllProducts();
        java.util.Map<String, Integer> categoryCounts = new java.util.HashMap<>();
        
        for (Product p : allProducts) {
            String cat = p.getCategory();
            if (cat == null || cat.trim().isEmpty()) {
                cat = "Other";
            }
            categoryCounts.put(cat, categoryCounts.getOrDefault(cat, 0) + 1);
        }

        List<String[]> categories = new ArrayList<>();
        for (java.util.Map.Entry<String, Integer> entry : categoryCounts.entrySet()) {
            categories.add(new String[]{entry.getKey(), String.valueOf(entry.getValue())});
        }

        CategoryAdapter adapter = new CategoryAdapter(this, categories, categoryName -> {
            Toast.makeText(this, "Selected: " + categoryName, Toast.LENGTH_SHORT).show();
            // In a full app, this would filter products by category
        });

        rvCategories.setLayoutManager(new GridLayoutManager(this, 2));
        rvCategories.setAdapter(adapter);
    }
}

package com.ibm.furniturestore;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class SearchActivity extends AppCompatActivity {

    private EditText etSearch;
    private ImageView btnBack, btnSearchAction;
    private RecyclerView rvSearchResults;
    private LinearLayout emptyState;
    private ProductAdapter adapter;
    private List<Product> allProducts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        etSearch = findViewById(R.id.etSearch);
        btnBack = findViewById(R.id.btnBack);
        btnSearchAction = findViewById(R.id.btnSearchAction);
        rvSearchResults = findViewById(R.id.rvSearchResults);
        emptyState = findViewById(R.id.emptyState);

        // Load all products
        allProducts = com.ibm.furniturestore.utils.ProductManager.getInstance(this).getAllProducts();

        rvSearchResults.setLayoutManager(new GridLayoutManager(this, 2));

        btnBack.setOnClickListener(v -> finish());

        btnSearchAction.setOnClickListener(v -> performSearch());

        etSearch.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                performSearch();
                return true;
            }
            return false;
        });
    }

    private void performSearch() {
        String query = etSearch.getText().toString().trim().toLowerCase();
        if (query.isEmpty()) {
            Toast.makeText(this, "Please enter a search term", Toast.LENGTH_SHORT).show();
            return;
        }

        List<Product> results = new ArrayList<>();
        for (Product p : allProducts) {
            if (p.getTitle().toLowerCase().contains(query) ||
                p.getShortdesc().toLowerCase().contains(query) ||
                p.getCategory().toLowerCase().contains(query)) {
                results.add(p);
            }
        }

        if (results.isEmpty()) {
            rvSearchResults.setVisibility(View.GONE);
            emptyState.setVisibility(View.VISIBLE);
            Toast.makeText(this, "No results found for \"" + query + "\"", Toast.LENGTH_SHORT).show();
        } else {
            emptyState.setVisibility(View.GONE);
            rvSearchResults.setVisibility(View.VISIBLE);
            adapter = new ProductAdapter(this, results);
            rvSearchResults.setAdapter(adapter);
        }
    }
}

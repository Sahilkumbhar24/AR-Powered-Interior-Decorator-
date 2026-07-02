package com.ibm.furniturestore;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.ibm.furniturestore.utils.SessionManager;

public class AdminDashboardActivity extends AppCompatActivity {

    private TextView tvWelcome, tvTotalProducts, tvWithModels, tvWithoutModels;
    private CardView cardManageProducts, cardViewModels, cardAddProduct, cardLogout;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        sessionManager = new SessionManager(this);

        tvWelcome = findViewById(R.id.tvWelcome);
        tvTotalProducts = findViewById(R.id.tvTotalProducts);
        tvWithModels = findViewById(R.id.tvWithModels);
        tvWithoutModels = findViewById(R.id.tvWithoutModels);
        cardManageProducts = findViewById(R.id.cardManageProducts);
        cardViewModels = findViewById(R.id.cardViewModels);
        cardAddProduct = findViewById(R.id.cardAddProduct);
        cardLogout = findViewById(R.id.cardLogout);

        tvWelcome.setText("Welcome, " + sessionManager.getFullName());

        cardManageProducts.setOnClickListener(v -> {
            Intent intent = new Intent(this, AdminProductManagementActivity.class);
            startActivity(intent);
        });

        cardViewModels.setOnClickListener(v -> {
            com.ibm.furniturestore.utils.ProductManager pm = com.ibm.furniturestore.utils.ProductManager.getInstance(this);
            java.util.List<Product> productsWithModels = new java.util.ArrayList<>();
            for (Product p : pm.getAllProducts()) {
                if (p.getModelFile() != null && !p.getModelFile().isEmpty()) {
                    productsWithModels.add(p);
                }
            }

            if (productsWithModels.isEmpty()) {
                android.widget.Toast.makeText(this, "No 3D models available to view", android.widget.Toast.LENGTH_SHORT).show();
                return;
            }

            String[] options = new String[productsWithModels.size()];
            for (int i = 0; i < productsWithModels.size(); i++) {
                options[i] = productsWithModels.get(i).getTitle();
            }

            new android.app.AlertDialog.Builder(this)
                .setTitle("Select Model to Preview")
                .setItems(options, (dialog, which) -> {
                    Intent modelIntent = new Intent(this, Admin3DModelViewerActivity.class);
                    modelIntent.putExtra("modelFile", productsWithModels.get(which).getModelFile());
                    modelIntent.putExtra("productName", productsWithModels.get(which).getTitle());
                    startActivity(modelIntent);
                })
                .show();
        });

        cardAddProduct.setOnClickListener(v -> {
            Intent intent = new Intent(this, AdminAddProductActivity.class);
            startActivity(intent);
        });

        cardLogout.setOnClickListener(v -> {
            sessionManager.logout();
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateStatistics();
    }

    private void updateStatistics() {
        com.ibm.furniturestore.utils.ProductManager pm = com.ibm.furniturestore.utils.ProductManager.getInstance(this);
        int total = pm.getTotalProducts();
        int withModels = pm.getProductsWithModelCount();
        int withoutModels = total - withModels;
        
        tvTotalProducts.setText(String.valueOf(total));
        tvWithModels.setText(String.valueOf(withModels));
        tvWithoutModels.setText(String.valueOf(withoutModels));
    }
}

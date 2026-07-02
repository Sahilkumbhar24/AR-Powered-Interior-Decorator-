package com.ibm.furniturestore;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ibm.furniturestore.utils.CartManager;

import java.util.List;

public class CartActivity extends AppCompatActivity {

    private RecyclerView rvCartItems;
    private LinearLayout emptyCartLayout, bottomPanel;
    private TextView tvCartSummary, btnClearCart;
    private Button btnViewInAR;
    private ImageView btnBack;
    private CartItemAdapter adapter;
    private List<Product> cartItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        rvCartItems = findViewById(R.id.rvCartItems);
        emptyCartLayout = findViewById(R.id.emptyCartLayout);
        bottomPanel = findViewById(R.id.bottomPanel);
        tvCartSummary = findViewById(R.id.tvCartSummary);
        btnClearCart = findViewById(R.id.btnClearCart);
        btnViewInAR = findViewById(R.id.btnViewInAR);
        btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> finish());

        btnClearCart.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Clear Cart")
                    .setMessage("Remove all items from your AR cart?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        CartManager.getInstance().clearCart();
                        refreshCart();
                        Toast.makeText(this, "Cart cleared", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("No", null)
                    .show();
        });

        btnViewInAR.setOnClickListener(v -> {
            if (CartManager.getInstance().getCartItems().isEmpty()) {
                Toast.makeText(this, "Add items to your cart first", Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(this, ARActivity.class);
            startActivity(intent);
        });

        refreshCart();
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshCart();
    }

    private void refreshCart() {
        cartItems = CartManager.getInstance().getCartItems();

        if (cartItems.isEmpty()) {
            emptyCartLayout.setVisibility(View.VISIBLE);
            rvCartItems.setVisibility(View.GONE);
            bottomPanel.setVisibility(View.GONE);
        } else {
            emptyCartLayout.setVisibility(View.GONE);
            rvCartItems.setVisibility(View.VISIBLE);
            bottomPanel.setVisibility(View.VISIBLE);

            tvCartSummary.setText(cartItems.size() + " item(s) selected for AR viewing");

            adapter = new CartItemAdapter(this, cartItems, position -> {
                Product removed = cartItems.get(position);
                CartManager.getInstance().removeFromCart(removed.getId());
                adapter.notifyItemRemoved(position);
                adapter.notifyItemRangeChanged(position, cartItems.size());
                refreshCart();
                Toast.makeText(this, removed.getTitle() + " removed", Toast.LENGTH_SHORT).show();
            });
            rvCartItems.setLayoutManager(new LinearLayoutManager(this));
            rvCartItems.setAdapter(adapter);
        }
    }
}

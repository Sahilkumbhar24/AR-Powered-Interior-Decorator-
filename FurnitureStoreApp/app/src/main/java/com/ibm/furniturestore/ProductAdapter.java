package com.ibm.furniturestore;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import com.ibm.furniturestore.utils.CartManager;

import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder>{

    private Context mCtx;
    private List<Product> productList;

    public ProductAdapter(Context mCtx, List<Product> productList) {
        this.mCtx = mCtx;
        this.productList = productList;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        LayoutInflater inflater = LayoutInflater.from(mCtx);
        View view = inflater.inflate(R.layout.item_product_grid, viewGroup, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product product = productList.get(position);

        holder.productTitle.setText(product.getTitle());
        holder.productDescription.setText(product.getShortdesc());
        holder.productPrice.setText("Rs." + String.format("%.0f", product.getPrice()));
        holder.reviewCount.setText("(" + product.getReviewCount() + ")");
        holder.ratingBar.setRating((float) product.getRating());
        if (product.getCustomImageUri() != null && !product.getCustomImageUri().isEmpty()) {
            java.io.File imgFile = new java.io.File(product.getCustomImageUri());
            if (imgFile.exists()) {
                android.graphics.Bitmap myBitmap = android.graphics.BitmapFactory.decodeFile(imgFile.getAbsolutePath());
                holder.productImage.setImageBitmap(myBitmap);
            } else {
                holder.productImage.setImageResource(product.getImage());
            }
        } else {
            holder.productImage.setImageResource(product.getImage());
        }
        
        // Show/hide top seller badge
        holder.topSellerBadge.setVisibility(product.isTopSeller() ? View.VISIBLE : View.GONE);

        // Click on card to open product details
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(mCtx, ProductDetailActivity.class);
            intent.putExtra("id", product.getId());
            intent.putExtra("title", product.getTitle());
            intent.putExtra("description", product.getShortdesc());
            intent.putExtra("category", product.getCategory());
            intent.putExtra("price", product.getPrice());
            intent.putExtra("rating", product.getRating());
            intent.putExtra("reviewCount", product.getReviewCount());
            intent.putExtra("image", product.getImage());
            intent.putExtra("modelFile", product.getModelFile());
            mCtx.startActivity(intent);
        });

        // Click on AR button to open 3D viewer first
        holder.btnViewAR.setOnClickListener(v -> {
            Intent intent = new Intent(mCtx, Model3DViewerActivity.class);
            intent.putExtra("modelFile", product.getModelFile());
            intent.putExtra("productName", product.getTitle());
            intent.putExtra("modelScale", product.getModelScale());
            mCtx.startActivity(intent);
        });

        // Add to Cart logic
        CartManager cartManager = CartManager.getInstance();
        boolean inCart = cartManager.isInCart(product.getId());
        holder.btnAddCart.setBackgroundTintList(android.content.res.ColorStateList.valueOf(
                android.graphics.Color.parseColor(inCart ? "#4CAF50" : "#333333")));

        holder.btnAddCart.setOnClickListener(v -> {
            if (cartManager.isInCart(product.getId())) {
                cartManager.removeFromCart(product.getId());
                holder.btnAddCart.setBackgroundTintList(android.content.res.ColorStateList.valueOf(
                        android.graphics.Color.parseColor("#333333")));
                android.widget.Toast.makeText(mCtx, "Removed from AR Cart", android.widget.Toast.LENGTH_SHORT).show();
            } else {
                cartManager.addToCart(product);
                holder.btnAddCart.setBackgroundTintList(android.content.res.ColorStateList.valueOf(
                        android.graphics.Color.parseColor("#4CAF50")));
                android.widget.Toast.makeText(mCtx, "Added to AR Cart", android.widget.Toast.LENGTH_SHORT).show();
            }
        });

        // Favorite button
        holder.btnFavorite.setOnClickListener(v -> {
            // Toggle favorite logic
        });
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    class ProductViewHolder extends RecyclerView.ViewHolder {

        ImageView productImage, btnFavorite, btnViewAR, btnAddCart;
        TextView productTitle, productDescription, productPrice, reviewCount, topSellerBadge;
        RatingBar ratingBar;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);

            productImage = itemView.findViewById(R.id.productImage);
            btnFavorite = itemView.findViewById(R.id.btnFavorite);
            btnViewAR = itemView.findViewById(R.id.btnViewAR);
            btnAddCart = itemView.findViewById(R.id.btnAddCart);
            productTitle = itemView.findViewById(R.id.productTitle);
            productDescription = itemView.findViewById(R.id.productDescription);
            productPrice = itemView.findViewById(R.id.productPrice);
            reviewCount = itemView.findViewById(R.id.reviewCount);
            topSellerBadge = itemView.findViewById(R.id.topSellerBadge);
            ratingBar = itemView.findViewById(R.id.ratingBar);
        }
    }
}


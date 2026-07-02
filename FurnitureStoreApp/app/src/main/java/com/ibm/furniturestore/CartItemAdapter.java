package com.ibm.furniturestore;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CartItemAdapter extends RecyclerView.Adapter<CartItemAdapter.ViewHolder> {

    private Context context;
    private List<Product> cartItems;
    private OnItemRemovedListener listener;

    public interface OnItemRemovedListener {
        void onItemRemoved(int position);
    }

    public CartItemAdapter(Context context, List<Product> cartItems, OnItemRemovedListener listener) {
        this.context = context;
        this.cartItems = cartItems;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_cart, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product product = cartItems.get(position);

        holder.tvProductTitle.setText(product.getTitle());
        holder.tvProductDesc.setText(product.getShortdesc());
        holder.tvProductPrice.setText("Rs." + String.format("%.0f", product.getPrice()));
        holder.tvModelFile.setText("3D Model: " + product.getModelFile());
        if (product.getCustomImageUri() != null && !product.getCustomImageUri().isEmpty()) {
            java.io.File imgFile = new java.io.File(product.getCustomImageUri());
            if (imgFile.exists()) {
                android.graphics.Bitmap myBitmap = android.graphics.BitmapFactory.decodeFile(imgFile.getAbsolutePath());
                holder.ivProductImage.setImageBitmap(myBitmap);
            } else {
                holder.ivProductImage.setImageResource(product.getImage());
            }
        } else {
            holder.ivProductImage.setImageResource(product.getImage());
        }

        holder.btnRemove.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos != RecyclerView.NO_POSITION) {
                listener.onItemRemoved(pos);
            }
        });
    }

    @Override
    public int getItemCount() {
        return cartItems.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivProductImage, btnRemove;
        TextView tvProductTitle, tvProductDesc, tvProductPrice, tvModelFile;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivProductImage = itemView.findViewById(R.id.ivProductImage);
            btnRemove = itemView.findViewById(R.id.btnRemove);
            tvProductTitle = itemView.findViewById(R.id.tvProductTitle);
            tvProductDesc = itemView.findViewById(R.id.tvProductDesc);
            tvProductPrice = itemView.findViewById(R.id.tvProductPrice);
            tvModelFile = itemView.findViewById(R.id.tvModelFile);
        }
    }
}

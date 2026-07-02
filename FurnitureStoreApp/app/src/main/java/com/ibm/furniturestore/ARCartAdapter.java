package com.ibm.furniturestore;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ARCartAdapter extends RecyclerView.Adapter<ARCartAdapter.ViewHolder> {

    private Context context;
    private List<Product> cartItems;
    private OnItemClickListener listener;
    private int selectedPosition = -1;

    public interface OnItemClickListener {
        void onItemClick(Product product);
    }

    public ARCartAdapter(Context context, List<Product> cartItems, OnItemClickListener listener) {
        this.context = context;
        this.cartItems = cartItems;
        this.listener = listener;
        if (!cartItems.isEmpty()) {
            selectedPosition = 0; // default select first
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_ar_cart, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product product = cartItems.get(position);
        holder.tvCartItemName.setText(product.getTitle());
        if (product.getCustomImageUri() != null && !product.getCustomImageUri().isEmpty()) {
            java.io.File imgFile = new java.io.File(product.getCustomImageUri());
            if (imgFile.exists()) {
                android.graphics.Bitmap myBitmap = android.graphics.BitmapFactory.decodeFile(imgFile.getAbsolutePath());
                holder.ivCartItemImage.setImageBitmap(myBitmap);
            } else {
                holder.ivCartItemImage.setImageResource(product.getImage());
            }
        } else {
            holder.ivCartItemImage.setImageResource(product.getImage());
        }

        if (selectedPosition == position) {
            holder.cvCartItem.setCardBackgroundColor(Color.parseColor("#4CAF50")); // Green highlight
        } else {
            holder.cvCartItem.setCardBackgroundColor(Color.parseColor("#CCFFFFFF"));
        }

        holder.itemView.setOnClickListener(v -> {
            int previousPosition = selectedPosition;
            selectedPosition = holder.getAdapterPosition();
            notifyItemChanged(previousPosition);
            notifyItemChanged(selectedPosition);
            
            listener.onItemClick(product);
        });
    }

    @Override
    public int getItemCount() {
        return cartItems.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivCartItemImage;
        TextView tvCartItemName;
        CardView cvCartItem;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivCartItemImage = itemView.findViewById(R.id.ivCartItemImage);
            tvCartItemName = itemView.findViewById(R.id.tvCartItemName);
            cvCartItem = itemView.findViewById(R.id.cvCartItem);
        }
    }
}

package com.ibm.furniturestore;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AdminProductAdapter extends RecyclerView.Adapter<AdminProductAdapter.ViewHolder> {

    private Context context;
    private List<Product> productList;

    public AdminProductAdapter(Context context, List<Product> productList) {
        this.context = context;
        this.productList = productList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_admin_product, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product product = productList.get(position);

        holder.tvProductName.setText(product.getTitle());
        holder.tvProductCategory.setText(product.getCategory());
        holder.tvProductPrice.setText("Rs." + String.format("%.0f", product.getPrice()));
        if (product.getCustomImageUri() != null && !product.getCustomImageUri().isEmpty()) {
            java.io.File imgFile = new java.io.File(product.getCustomImageUri());
            if (imgFile.exists()) {
                android.graphics.Bitmap myBitmap = android.graphics.BitmapFactory.decodeFile(imgFile.getAbsolutePath());
                holder.imgProduct.setImageBitmap(myBitmap);
            } else {
                holder.imgProduct.setImageResource(product.getImage());
            }
        } else {
            holder.imgProduct.setImageResource(product.getImage());
        }

        // Check if model exists
        boolean hasModel = product.getModelFile() != null && !product.getModelFile().isEmpty();
        
        if (hasModel) {
            holder.tvModelStatus.setText("✓ Model Uploaded");
            holder.tvModelStatus.setTextColor(0xFF4CAF50); // Green
        } else {
            holder.tvModelStatus.setText("✗ Model Missing");
            holder.tvModelStatus.setTextColor(0xFFF44336); // Red
        }

        holder.btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(context, AdminAddProductActivity.class);
            intent.putExtra("productId", product.getId());
            context.startActivity(intent);
        });

        holder.btnDelete.setOnClickListener(v -> {
            new android.app.AlertDialog.Builder(context)
                    .setTitle("Delete Product")
                    .setMessage("Are you sure you want to delete " + product.getTitle() + "?")
                    .setPositiveButton("Delete", (dialog, which) -> {
                        com.ibm.furniturestore.utils.ProductManager.getInstance(context).deleteProduct(product.getId());
                        productList.remove(position);
                        notifyItemRemoved(position);
                        notifyItemRangeChanged(position, productList.size());
                        Toast.makeText(context, product.getTitle() + " deleted", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });

        holder.itemView.setOnClickListener(v -> {
            if (hasModel) {
                Intent intent = new Intent(context, Admin3DModelViewerActivity.class);
                intent.putExtra("modelFile", product.getModelFile());
                intent.putExtra("productName", product.getTitle());
                context.startActivity(intent);
            } else {
                Toast.makeText(context, "No 3D model available", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgProduct;
        TextView tvProductName, tvProductCategory, tvProductPrice, tvModelStatus;
        Button btnEdit, btnDelete;

        ViewHolder(View itemView) {
            super(itemView);
            imgProduct = itemView.findViewById(R.id.imgProduct);
            tvProductName = itemView.findViewById(R.id.tvProductName);
            tvProductCategory = itemView.findViewById(R.id.tvProductCategory);
            tvProductPrice = itemView.findViewById(R.id.tvProductPrice);
            tvModelStatus = itemView.findViewById(R.id.tvModelStatus);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}

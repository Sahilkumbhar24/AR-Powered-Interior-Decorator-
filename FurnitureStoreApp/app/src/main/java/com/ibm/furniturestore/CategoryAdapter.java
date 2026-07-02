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

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.ViewHolder> {

    private Context context;
    private List<String[]> categories; // [name, count, icon_type]
    private OnCategoryClickListener listener;

    public interface OnCategoryClickListener {
        void onCategoryClick(String categoryName);
    }

    public CategoryAdapter(Context context, List<String[]> categories, OnCategoryClickListener listener) {
        this.context = context;
        this.categories = categories;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_category, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String[] category = categories.get(position);
        holder.tvCategoryName.setText(category[0]);
        holder.tvCategoryCount.setText(category[1] + " items");

        // Set different icons per category
        int iconRes;
        switch (category[0]) {
            case "Chairs":
                iconRes = android.R.drawable.ic_menu_myplaces;
                break;
            case "Beds":
                iconRes = android.R.drawable.ic_menu_gallery;
                break;
            case "Lamps":
                iconRes = android.R.drawable.ic_menu_compass;
                break;
            case "Tables":
                iconRes = android.R.drawable.ic_menu_view;
                break;
            default:
                iconRes = android.R.drawable.ic_menu_sort_by_size;
                break;
        }
        holder.ivCategoryIcon.setImageResource(iconRes);

        holder.itemView.setOnClickListener(v -> listener.onCategoryClick(category[0]));
    }

    @Override
    public int getItemCount() {
        return categories.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivCategoryIcon;
        TextView tvCategoryName, tvCategoryCount;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivCategoryIcon = itemView.findViewById(R.id.ivCategoryIcon);
            tvCategoryName = itemView.findViewById(R.id.tvCategoryName);
            tvCategoryCount = itemView.findViewById(R.id.tvCategoryCount);
        }
    }
}

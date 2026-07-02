package com.ibm.furniturestore;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ReviewAdapter extends RecyclerView.Adapter<ReviewAdapter.ViewHolder> {

    public interface OnHelpfulClickListener {
        void onHelpfulClick(Review review, int position);
    }

    private Context context;
    private List<Review> reviews;
    private OnHelpfulClickListener helpfulClickListener;

    public ReviewAdapter(Context context, List<Review> reviews) {
        this.context = context;
        this.reviews = reviews;
    }

    public void setOnHelpfulClickListener(OnHelpfulClickListener listener) {
        this.helpfulClickListener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_review, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Review review = reviews.get(position);

        holder.tvUserName.setText(review.getUserName());
        holder.tvComment.setText(review.getComment());
        holder.tvDate.setText(review.getDate());
        holder.ratingBar.setRating(review.getRating());

        // Set avatar letter (first letter of user name)
        String initial = review.getUserName().substring(0, 1).toUpperCase();
        holder.tvAvatar.setText(initial);

        // Vary avatar colors
        int[] colors = {0xFF1E88E5, 0xFF43A047, 0xFFE53935, 0xFFFB8C00, 0xFF8E24AA};
        holder.tvAvatar.setBackgroundColor(colors[position % colors.length]);

        // Helpful count
        int helpfulCount = review.getHelpfulCount();
        if (helpfulCount > 0) {
            holder.tvHelpful.setText("👍 Helpful (" + helpfulCount + ")");
        } else {
            holder.tvHelpful.setText("👍 Helpful");
        }

        holder.tvHelpful.setOnClickListener(v -> {
            if (helpfulClickListener != null) {
                helpfulClickListener.onHelpfulClick(review, position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return reviews.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvAvatar, tvUserName, tvDate, tvComment, tvHelpful;
        RatingBar ratingBar;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvAvatar = itemView.findViewById(R.id.tvAvatar);
            tvUserName = itemView.findViewById(R.id.tvUserName);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvComment = itemView.findViewById(R.id.tvComment);
            ratingBar = itemView.findViewById(R.id.ratingBar);
            tvHelpful = itemView.findViewById(R.id.tvHelpful);
        }
    }
}

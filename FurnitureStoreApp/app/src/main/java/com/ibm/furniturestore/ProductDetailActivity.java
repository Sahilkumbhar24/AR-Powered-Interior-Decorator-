package com.ibm.furniturestore;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ibm.furniturestore.utils.CartManager;
import com.ibm.furniturestore.utils.ReviewManager;
import com.ibm.furniturestore.utils.SessionManager;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ProductDetailActivity extends AppCompatActivity {

    private ImageView productImage, btnBack, btnShare, btnFavorite;
    private TextView productTitle, productDescription, productPrice, productRating, reviewCount, productCategory;
    private TextView tvSpecLength, tvSpecBreadth, tvSpecWidth, tvSpecHeight;
    private View layoutSpecifications;
    private RatingBar ratingBar;
    private Button btnViewIn3D, btnAddToBag, btnWriteReview;
    private RecyclerView rvReviews;
    private TextView tvReviewsHeader, tvAvgRating, tvTotalReviews, tvNoReviews;
    private RatingBar avgRatingBar;
    private ReviewAdapter reviewAdapter;

    // Rating distribution views
    private ProgressBar progressBar5, progressBar4, progressBar3, progressBar2, progressBar1;
    private TextView tvCount5, tvCount4, tvCount3, tvCount2, tvCount1;

    private int productId;
    private String modelFile;
    private String title;
    private boolean isFavorite = false;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        sessionManager = new SessionManager(this);

        // Initialize views
        productImage = findViewById(R.id.productImage);
        btnBack = findViewById(R.id.btnBack);
        btnShare = findViewById(R.id.btnShare);
        btnFavorite = findViewById(R.id.btnFavorite);
        productTitle = findViewById(R.id.productTitle);
        productDescription = findViewById(R.id.productDescription);
        productPrice = findViewById(R.id.productPrice);
        productRating = findViewById(R.id.productRating);
        reviewCount = findViewById(R.id.reviewCount);
        productCategory = findViewById(R.id.productCategory);
        ratingBar = findViewById(R.id.ratingBar);
        btnViewIn3D = findViewById(R.id.btnViewIn3D);
        btnAddToBag = findViewById(R.id.btnAddToBag);
        tvSpecLength = findViewById(R.id.tvSpecLength);
        tvSpecBreadth = findViewById(R.id.tvSpecBreadth);
        tvSpecWidth = findViewById(R.id.tvSpecWidth);
        tvSpecHeight = findViewById(R.id.tvSpecHeight);
        layoutSpecifications = findViewById(R.id.layoutSpecifications);

        // Reviews views
        btnWriteReview = findViewById(R.id.btnWriteReview);
        rvReviews = findViewById(R.id.rvReviews);
        tvReviewsHeader = findViewById(R.id.tvReviewsHeader);
        tvAvgRating = findViewById(R.id.tvAvgRating);
        tvTotalReviews = findViewById(R.id.tvTotalReviews);
        tvNoReviews = findViewById(R.id.tvNoReviews);
        avgRatingBar = findViewById(R.id.avgRatingBar);

        // Rating distribution views
        progressBar5 = findViewById(R.id.progressBar5);
        progressBar4 = findViewById(R.id.progressBar4);
        progressBar3 = findViewById(R.id.progressBar3);
        progressBar2 = findViewById(R.id.progressBar2);
        progressBar1 = findViewById(R.id.progressBar1);
        tvCount5 = findViewById(R.id.tvCount5);
        tvCount4 = findViewById(R.id.tvCount4);
        tvCount3 = findViewById(R.id.tvCount3);
        tvCount2 = findViewById(R.id.tvCount2);
        tvCount1 = findViewById(R.id.tvCount1);

        // Get data from intent
        Intent intent = getIntent();
        productId = intent.getIntExtra("id", 0);
        title = intent.getStringExtra("title");
        String description = intent.getStringExtra("description");
        String category = intent.getStringExtra("category");
        double price = intent.getDoubleExtra("price", 0.0);
        double rating = intent.getDoubleExtra("rating", 0.0);
        int reviews = intent.getIntExtra("reviewCount", 0);
        int imageRes = intent.getIntExtra("image", 0);
        modelFile = intent.getStringExtra("modelFile");

        // Set data to views
        productTitle.setText(title);
        productDescription.setText(description);
        productCategory.setText(category);
        productPrice.setText("Rs." + String.format("%.0f", price));
        productRating.setText(String.format("%.1f", rating));
        reviewCount.setText("(" + reviews + ")");
        ratingBar.setRating((float) rating);
        Product currentProduct = com.ibm.furniturestore.utils.ProductManager.getInstance(this).getProductById(productId);

        if (currentProduct != null) {
            boolean hasSpecs = false;

            if (currentProduct.getLength() != null && !currentProduct.getLength().trim().isEmpty()) {
                tvSpecLength.setText(currentProduct.getLength());
                findViewById(R.id.rowLength).setVisibility(View.VISIBLE);
                findViewById(R.id.dividerLength).setVisibility(View.VISIBLE);
                hasSpecs = true;
            } else {
                findViewById(R.id.rowLength).setVisibility(View.GONE);
                findViewById(R.id.dividerLength).setVisibility(View.GONE);
            }

            if (currentProduct.getBreadth() != null && !currentProduct.getBreadth().trim().isEmpty()) {
                tvSpecBreadth.setText(currentProduct.getBreadth());
                findViewById(R.id.rowBreadth).setVisibility(View.VISIBLE);
                findViewById(R.id.dividerBreadth).setVisibility(View.VISIBLE);
                hasSpecs = true;
            } else {
                findViewById(R.id.rowBreadth).setVisibility(View.GONE);
                findViewById(R.id.dividerBreadth).setVisibility(View.GONE);
            }

            if (currentProduct.getWidth() != null && !currentProduct.getWidth().trim().isEmpty()) {
                tvSpecWidth.setText(currentProduct.getWidth());
                findViewById(R.id.rowWidth).setVisibility(View.VISIBLE);
                findViewById(R.id.dividerWidth).setVisibility(View.VISIBLE);
                hasSpecs = true;
            } else {
                findViewById(R.id.rowWidth).setVisibility(View.GONE);
                findViewById(R.id.dividerWidth).setVisibility(View.GONE);
            }

            if (currentProduct.getHeight() != null && !currentProduct.getHeight().trim().isEmpty()) {
                tvSpecHeight.setText(currentProduct.getHeight());
                findViewById(R.id.rowHeight).setVisibility(View.VISIBLE);
                hasSpecs = true;
            } else {
                findViewById(R.id.rowHeight).setVisibility(View.GONE);
            }

            layoutSpecifications.setVisibility(hasSpecs ? View.VISIBLE : View.GONE);
        } else {
            layoutSpecifications.setVisibility(View.GONE);
        }

        if (currentProduct != null && currentProduct.getCustomImageUri() != null && !currentProduct.getCustomImageUri().isEmpty()) {
            java.io.File imgFile = new java.io.File(currentProduct.getCustomImageUri());
            if (imgFile.exists()) {
                android.graphics.Bitmap myBitmap = android.graphics.BitmapFactory.decodeFile(imgFile.getAbsolutePath());
                productImage.setImageBitmap(myBitmap);
            } else {
                productImage.setImageResource(imageRes);
            }
        } else {
            productImage.setImageResource(imageRes);
        }

        // Button listeners
        btnBack.setOnClickListener(v -> finish());

        btnShare.setOnClickListener(v -> {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Check out this " + title + " for Rs." + price);
            startActivity(Intent.createChooser(shareIntent, "Share via"));
        });

        btnFavorite.setOnClickListener(v -> {
            isFavorite = !isFavorite;
            if (isFavorite) {
                btnFavorite.setImageResource(android.R.drawable.btn_star_big_on);
                Toast.makeText(this, "Added to favorites", Toast.LENGTH_SHORT).show();
            } else {
                btnFavorite.setImageResource(android.R.drawable.btn_star_big_off);
                Toast.makeText(this, "Removed from favorites", Toast.LENGTH_SHORT).show();
            }
        });

        btnViewIn3D.setOnClickListener(v -> {
            Intent viewerIntent = new Intent(this, Model3DViewerActivity.class);
            viewerIntent.putExtra("modelFile", modelFile);
            viewerIntent.putExtra("productName", title);
            if (currentProduct != null) {
                viewerIntent.putExtra("modelScale", currentProduct.getModelScale());
            }
            startActivity(viewerIntent);
        });

        btnAddToBag.setOnClickListener(v -> {
            Product product = currentProduct != null ? currentProduct : new Product(productId, title, description, category, rating, reviews, price, imageRes, modelFile, false);
            CartManager.getInstance().addToCart(product);

            new AlertDialog.Builder(this)
                    .setTitle("Added to Bag")
                    .setMessage(title + " has been added to your shopping bag.")
                    .setPositiveButton("View Bag", (dialog, which) -> {
                        Intent cartIntent = new Intent(this, CartActivity.class);
                        startActivity(cartIntent);
                    })
                    .setNegativeButton("Continue Shopping", null)
                    .show();
        });

        // Write Review button
        btnWriteReview.setOnClickListener(v -> {
            if (!sessionManager.isLoggedIn()) {
                new AlertDialog.Builder(this)
                        .setTitle("Login Required")
                        .setMessage("You need to be logged in to write a review.")
                        .setPositiveButton("Login", (dialog, which) -> {
                            Intent loginIntent = new Intent(this, LoginActivity.class);
                            startActivity(loginIntent);
                        })
                        .setNegativeButton("Cancel", null)
                        .show();
                return;
            }

            // Check if user already reviewed this product
            String userName = sessionManager.getFullName();
            if (userName == null || userName.isEmpty()) {
                userName = "Customer";
            }
            ReviewManager reviewManager = ReviewManager.getInstance(this);
            if (reviewManager.hasUserReviewed(productId, userName)) {
                new AlertDialog.Builder(this)
                        .setTitle("Already Reviewed")
                        .setMessage("You have already reviewed this product. Would you like to update your review?")
                        .setPositiveButton("Update", (dialog, which) -> {
                            // Delete old review and show dialog for new one
                            reviewManager.deleteReview(productId, sessionManager.getFullName());
                            showWriteReviewDialog();
                        })
                        .setNegativeButton("Cancel", null)
                        .show();
                return;
            }

            showWriteReviewDialog();
        });

        // Load reviews
        loadReviews();
    }

    private void loadReviews() {
        ReviewManager reviewManager = ReviewManager.getInstance(this);
        List<Review> productReviews = reviewManager.getReviewsForProduct(productId);
        int count = productReviews.size();
        float avg = reviewManager.getAverageRating(productId);

        // Update header
        tvReviewsHeader.setText("Customer Reviews (" + count + ")");
        tvAvgRating.setText(String.format("%.1f", avg));
        avgRatingBar.setRating(avg);
        tvTotalReviews.setText("Based on " + count + " review" + (count != 1 ? "s" : ""));

        // Update the top rating section with real data
        productRating.setText(String.format("%.1f", avg));
        reviewCount.setText("(" + count + ")");
        ratingBar.setRating(avg);

        // Update rating distribution
        updateRatingDistribution(reviewManager);

        if (productReviews.isEmpty()) {
            rvReviews.setVisibility(View.GONE);
            tvNoReviews.setVisibility(View.VISIBLE);
        } else {
            rvReviews.setVisibility(View.VISIBLE);
            tvNoReviews.setVisibility(View.GONE);

            reviewAdapter = new ReviewAdapter(this, productReviews);
            reviewAdapter.setOnHelpfulClickListener((review, position) -> {
                reviewManager.incrementHelpful(review.getProductId(), review.getUserName());
                reviewAdapter.notifyItemChanged(position);
                Toast.makeText(this, "Marked as helpful", Toast.LENGTH_SHORT).show();
            });
            rvReviews.setLayoutManager(new LinearLayoutManager(this));
            rvReviews.setAdapter(reviewAdapter);
        }
    }

    private void updateRatingDistribution(ReviewManager reviewManager) {
        int[] distribution = reviewManager.getRatingDistribution(productId);
        int total = 0;
        for (int d : distribution) total += d;

        if (total > 0) {
            progressBar1.setProgress((distribution[0] * 100) / total);
            progressBar2.setProgress((distribution[1] * 100) / total);
            progressBar3.setProgress((distribution[2] * 100) / total);
            progressBar4.setProgress((distribution[3] * 100) / total);
            progressBar5.setProgress((distribution[4] * 100) / total);
        }

        tvCount1.setText(String.valueOf(distribution[0]));
        tvCount2.setText(String.valueOf(distribution[1]));
        tvCount3.setText(String.valueOf(distribution[2]));
        tvCount4.setText(String.valueOf(distribution[3]));
        tvCount5.setText(String.valueOf(distribution[4]));
    }

    private void showWriteReviewDialog() {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_write_review, null);
        RatingBar ratingBarInput = dialogView.findViewById(R.id.ratingBarInput);
        EditText etReviewComment = dialogView.findViewById(R.id.etReviewComment);

        // Get user name from session
        String userName = sessionManager.getFullName();
        if (userName == null || userName.isEmpty()) {
            userName = "Customer";
        }

        String finalUserName = userName;

        new AlertDialog.Builder(this)
                .setView(dialogView)
                .setPositiveButton("Submit", (dialog, which) -> {
                    float userRating = ratingBarInput.getRating();
                    String comment = etReviewComment.getText().toString().trim();

                    if (comment.isEmpty()) {
                        Toast.makeText(this, "Please write a review", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if (userRating == 0) {
                        Toast.makeText(this, "Please provide a rating", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    // Create and add review
                    String date = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(new Date());
                    Review newReview = new Review(productId, finalUserName, comment, userRating, date);
                    ReviewManager.getInstance(this).addReview(newReview);

                    Toast.makeText(this, "Review submitted! Thank you. ⭐", Toast.LENGTH_SHORT).show();
                    loadReviews(); // Refresh
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}

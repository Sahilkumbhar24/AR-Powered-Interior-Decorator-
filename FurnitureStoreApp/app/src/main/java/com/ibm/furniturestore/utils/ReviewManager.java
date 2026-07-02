package com.ibm.furniturestore.utils;

import android.content.Context;
import android.content.SharedPreferences;

import com.ibm.furniturestore.Review;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class ReviewManager {

    private static final String PREF_NAME = "FurnitureStoreReviews";
    private static final String KEY_REVIEWS = "reviews_data";
    private static final String KEY_INITIALIZED = "dummy_data_loaded_v18";

    private static ReviewManager instance;
    private List<Review> allReviews;
    private SharedPreferences prefs;

    private ReviewManager(Context context) {
        prefs = context.getApplicationContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        allReviews = new ArrayList<>();
        loadReviewsFromPrefs();
    }

    public static synchronized ReviewManager getInstance(Context context) {
        if (instance == null) {
            instance = new ReviewManager(context);
        }
        return instance;
    }

    /**
     * @deprecated Use getInstance(Context) instead. Kept for backward compatibility.
     */
    public static synchronized ReviewManager getInstance() {
        if (instance == null) {
            throw new IllegalStateException("ReviewManager not initialized. Call getInstance(Context) first.");
        }
        return instance;
    }

    private void loadReviewsFromPrefs() {
        // Check if we need to seed dummy data
        boolean initialized = prefs.getBoolean(KEY_INITIALIZED, false);

        String json = prefs.getString(KEY_REVIEWS, null);
        if (json != null) {
            try {
                JSONArray array = new JSONArray(json);
                for (int i = 0; i < array.length(); i++) {
                    JSONObject obj = array.getJSONObject(i);
                    Review review = new Review(
                            obj.getInt("productId"),
                            obj.getString("userName"),
                            obj.getString("comment"),
                            (float) obj.getDouble("rating"),
                            obj.getString("date"),
                            obj.optInt("helpfulCount", 0)
                    );
                    allReviews.add(review);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        if (!initialized) {
            loadDummyReviews();
            prefs.edit().putBoolean(KEY_INITIALIZED, true).apply();
            saveReviewsToPrefs();
        }
    }

    private void saveReviewsToPrefs() {
        try {
            JSONArray array = new JSONArray();
            for (Review r : allReviews) {
                JSONObject obj = new JSONObject();
                obj.put("productId", r.getProductId());
                obj.put("userName", r.getUserName());
                obj.put("comment", r.getComment());
                obj.put("rating", r.getRating());
                obj.put("date", r.getDate());
                obj.put("helpfulCount", r.getHelpfulCount());
                array.put(obj);
            }
            prefs.edit().putString(KEY_REVIEWS, array.toString()).apply();
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void loadDummyReviews() {
        // Chair reviews (productId = 1)
        allReviews.add(new Review(1, "Rahul S.", "Very comfortable chair! Perfect for long work hours. The cushioning is excellent.", 5.0f, "28 Mar 2026", 12));
        allReviews.add(new Review(1, "Priya M.", "Good quality but slightly smaller than expected. Still a great buy for the price.", 4.0f, "25 Mar 2026", 8));
        allReviews.add(new Review(1, "Amit K.", "Looks exactly like the AR preview! Very happy with my purchase.", 4.5f, "20 Mar 2026", 15));

        // King Size Bed reviews (productId = 2)
        allReviews.add(new Review(2, "Sneha R.", "Best bed I've ever slept on! Super spacious and sturdy build quality.", 5.0f, "27 Mar 2026", 20));
        allReviews.add(new Review(2, "Vikram P.", "Assembly was a bit tricky but the end result is amazing. Kids love jumping on it!", 4.0f, "22 Mar 2026", 6));

        // Lamp reviews (productId = 3)
        allReviews.add(new Review(3, "Deepika N.", "Beautiful ambient lighting. Creates such a cozy atmosphere in the living room.", 4.5f, "26 Mar 2026", 10));
        allReviews.add(new Review(3, "Rajan T.", "Elegant design but the switch could be better positioned. Light quality is warm and pleasant.", 3.5f, "18 Mar 2026", 4));

        // Table reviews (productId = 4)
        allReviews.add(new Review(4, "Meera J.", "Minimalist and classy! Exactly what I needed for my new apartment.", 5.0f, "29 Mar 2026", 18));
        allReviews.add(new Review(4, "Karthik B.", "Solid construction. The AR feature helped me see it fits perfectly in my space before buying.", 4.5f, "24 Mar 2026", 9));

        // Modern Fluted Oak Desk reviews (productId = 5)
        allReviews.add(new Review(5, "Arjun D.", "Stunning desk! The fluted oak design looks premium and the cable management holes are super useful.", 5.0f, "28 Jun 2026", 14));
        allReviews.add(new Review(5, "Nisha P.", "Beautiful craftsmanship. Fits perfectly in my home office. Worth every rupee!", 4.5f, "26 Jun 2026", 11));
        allReviews.add(new Review(5, "Rohit S.", "Very sturdy and elegant. The curved legs give it a unique modern look. Highly recommend.", 4.0f, "22 Jun 2026", 7));

        // Two-Seater Sofa reviews (productId = 6)
        allReviews.add(new Review(6, "Kunal M.", "Extremely comfortable and fits two people easily. The wooden panel on sides is a beautiful design detail.", 5.0f, "28 Jun 2026", 8));
        allReviews.add(new Review(6, "Simran K.", "Great value for money. The fabric feels soft and premium. Delivery was very fast too.", 4.5f, "27 Jun 2026", 5));

        // Rustic Log Frame Sofa reviews (productId = 7)
        allReviews.add(new Review(7, "Vikram S.", "Absolutely stunning! The log frame looks incredibly unique and fits my holiday home perfectly.", 5.0f, "28 Jun 2026", 12));
        allReviews.add(new Review(7, "Pooja R.", "Very heavy and sturdy wood. The cushions are thick and comfortable.", 4.5f, "26 Jun 2026", 9));

        // Modern Cream Three-Seater Sofa reviews (productId = 8)
        allReviews.add(new Review(8, "Anjali G.", "Incredible sofa! It looks so luxury and minimal. The cream fabric feels extremely soft.", 5.0f, "28 Jun 2026", 10));
        allReviews.add(new Review(8, "Rahul P.", "Excellent low-profile design. The black wood structural base is solid and stylish.", 4.5f, "27 Jun 2026", 8));

        // Modular Sectional Sofa reviews (productId = 9)
        allReviews.add(new Review(9, "Preeti V.", "The rounded, biomorphic form is a masterclass in modern design. The terracotta bouclé fabric is gorgeous.", 5.0f, "28 Jun 2026", 15));
        allReviews.add(new Review(9, "Sameer K.", "Super plush and lounge-worthy. Everyone who visits asks where I got it.", 4.5f, "26 Jun 2026", 11));

        // Mid-Century Walnut Sofa reviews (productId = 10)
        allReviews.add(new Review(10, "Gaurav D.", "The walnut wood is gorgeous and beautifully finished. The forest green color is rich and elegant.", 5.0f, "28 Jun 2026", 12));
        allReviews.add(new Review(10, "Neha A.", "A stunning mid-century statement piece. Very comfortable for sitting and reading.", 4.5f, "27 Jun 2026", 7));

        // Modern Pet-Friendly Sofa reviews (productId = 11)
        allReviews.add(new Review(11, "Divya K.", "My cats absolutely love the tunnels! They sleep inside them all day. The scratcher is high quality too.", 5.0f, "28 Jun 2026", 9));
        allReviews.add(new Review(11, "Aman S.", "Very smart design. Stylish, functional, and very comfortable for both pets and humans.", 4.5f, "27 Jun 2026", 6));

        // Dark Wood Dining Chair reviews (productId = 12)
        allReviews.add(new Review(12, "Rohit T.", "Solid mahogany wood! Very sturdy and has a very rich mahogany color. The cushion is soft too.", 5.0f, "28 Jun 2026", 8));
        allReviews.add(new Review(12, "Kavita M.", "Super classic dining room addition. Very comfortable and fits perfectly with my table.", 4.5f, "27 Jun 2026", 5));

        // Sculptural Dark Wood Dining Chair reviews (productId = 13)
        allReviews.add(new Review(13, "Sneha P.", "An absolute work of art! The wood grain on the curved back is breathtaking. It's surprisingly comfortable too.", 5.0f, "28 Jun 2026", 11));
        allReviews.add(new Review(13, "Rajiv S.", "Stunning fluid lines. The corduroy fabric is high-quality and very soft. A conversation starter.", 4.5f, "27 Jun 2026", 4));

        // Minimalist Metal Upholstered Chair reviews (productId = 14)
        allReviews.add(new Review(14, "Aditya R.", "Beautiful minimalist aesthetic. The velvet seat is extremely comfortable and the metal structure feels solid.", 5.0f, "28 Jun 2026", 9));
        allReviews.add(new Review(14, "Kriti S.", "Sleek and premium! Love the contrast of black metal and beige velvet. Highly recommend.", 4.5f, "27 Jun 2026", 6));

        // Modern Executive Leather Office Chair reviews (productId = 15)
        allReviews.add(new Review(15, "Manish J.", "Super high back and extremely comfortable. Provides great lumbar support. The walnut shell casing looks incredibly classy.", 5.0f, "28 Jun 2026", 14));
        allReviews.add(new Review(15, "Shalini K.", "Outstanding build quality. Adjustments are smooth, leather is top-tier. Worth every rupee.", 4.5f, "27 Jun 2026", 8));

        // Contemporary Upholstered Office Chair reviews (productId = 16)
        allReviews.add(new Review(16, "Pankaj V.", "The beige linen fabric looks clean and stays cool. Lumbar support is surprisingly good.", 5.0f, "28 Jun 2026", 10));
        allReviews.add(new Review(16, "Swati S.", "Perfect for my home office setup. Sleek, minimal and very comfortable.", 4.5f, "27 Jun 2026", 5));

        // Navy Upholstered Armchair reviews (productId = 17)
        allReviews.add(new Review(17, "Vikas N.", "Incredibly comfortable armchair. The navy leather looks extremely premium and the turned wooden legs are beautiful.", 5.0f, "28 Jun 2026", 12));
        allReviews.add(new Review(17, "Meera R.", "Excellent addition to my reading corner. Very supportive and the leather feels rich.", 4.5f, "27 Jun 2026", 7));

        // Transitional Wood Brass Floor Lamp reviews (productId = 18)
        allReviews.add(new Review(18, "Rahul P.", "Stunning lamp. The warm brass neck and pleated shade give a beautiful vintage aesthetic. Solid wood base is very heavy and stable.", 5.0f, "28 Jun 2026", 15));
        allReviews.add(new Review(18, "Priya M.", "Perfect warm ambient light. It fits my living room decor seamlessly. Extremely pleased with this purchase.", 4.5f, "27 Jun 2026", 9));

        // Black Metal Multi-Arm Floor Lamp reviews (productId = 19)
        allReviews.add(new Review(19, "Rohan G.", "Modern industrial look. Sturdy metal base and very cool curved arms. The three light points spread light beautifully.", 5.0f, "28 Jun 2026", 10));
        allReviews.add(new Review(19, "Ananya S.", "Very unique design. It's a statement piece in my office. Fabric shades feel premium.", 4.5f, "27 Jun 2026", 6));

        // Modern Frosted Brass Wall Lamp reviews (productId = 20)
        allReviews.add(new Review(20, "Kartik A.", "Super sleek wall light. The frosted glass looks gorgeous and gives a lovely soft diffused light. Clean modern styling.", 5.0f, "28 Jun 2026", 8));
        allReviews.add(new Review(20, "Divya N.", "Easy to mount and looks stunning in our hallway. Very premium brass finish.", 4.5f, "27 Jun 2026", 4));

        // Gradient Blue Striped Rug reviews (productId = 21)
        allReviews.add(new Review(21, "Vikram S.", "Beautiful blue gradient stripes. The texture is extremely soft to walk on and it stays firmly in place.", 5.0f, "28 Jun 2026", 11));
        allReviews.add(new Review(21, "Pooja D.", "Outstanding quality rug. The colors are very vibrant and matches our blue sofa perfectly.", 4.5f, "27 Jun 2026", 6));
    }

    public List<Review> getReviewsForProduct(int productId) {
        List<Review> productReviews = new ArrayList<>();
        for (Review r : allReviews) {
            if (r.getProductId() == productId) {
                productReviews.add(r);
            }
        }
        return productReviews;
    }

    public void addReview(Review review) {
        allReviews.add(0, review); // Add to top
        saveReviewsToPrefs();
    }

    public boolean hasUserReviewed(int productId, String userName) {
        for (Review r : allReviews) {
            if (r.getProductId() == productId && r.getUserName().equals(userName)) {
                return true;
            }
        }
        return false;
    }

    public void deleteReview(int productId, String userName) {
        for (int i = allReviews.size() - 1; i >= 0; i--) {
            Review r = allReviews.get(i);
            if (r.getProductId() == productId && r.getUserName().equals(userName)) {
                allReviews.remove(i);
                break;
            }
        }
        saveReviewsToPrefs();
    }

    public void incrementHelpful(int productId, String userName) {
        for (Review r : allReviews) {
            if (r.getProductId() == productId && r.getUserName().equals(userName)) {
                r.setHelpfulCount(r.getHelpfulCount() + 1);
                break;
            }
        }
        saveReviewsToPrefs();
    }

    public float getAverageRating(int productId) {
        List<Review> reviews = getReviewsForProduct(productId);
        if (reviews.isEmpty()) return 0;
        float sum = 0;
        for (Review r : reviews) {
            sum += r.getRating();
        }
        return sum / reviews.size();
    }

    public int getReviewCount(int productId) {
        return getReviewsForProduct(productId).size();
    }

    /**
     * Get the distribution of ratings (1-5 stars) for a product.
     * Returns an array where index 0 = 1-star count, index 4 = 5-star count.
     */
    public int[] getRatingDistribution(int productId) {
        int[] distribution = new int[5];
        List<Review> reviews = getReviewsForProduct(productId);
        for (Review r : reviews) {
            int starIndex = Math.max(0, Math.min(4, (int) Math.ceil(r.getRating()) - 1));
            distribution[starIndex]++;
        }
        return distribution;
    }
}

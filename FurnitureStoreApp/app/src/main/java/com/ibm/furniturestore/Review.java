package com.ibm.furniturestore;

public class Review {
    private int productId;
    private String userName;
    private String comment;
    private float rating;
    private String date;
    private int helpfulCount;

    public Review(int productId, String userName, String comment, float rating, String date) {
        this(productId, userName, comment, rating, date, 0);
    }

    public Review(int productId, String userName, String comment, float rating, String date, int helpfulCount) {
        this.productId = productId;
        this.userName = userName;
        this.comment = comment;
        this.rating = rating;
        this.date = date;
        this.helpfulCount = helpfulCount;
    }

    public int getProductId() { return productId; }
    public String getUserName() { return userName; }
    public String getComment() { return comment; }
    public float getRating() { return rating; }
    public String getDate() { return date; }
    public int getHelpfulCount() { return helpfulCount; }
    public void setHelpfulCount(int helpfulCount) { this.helpfulCount = helpfulCount; }
}

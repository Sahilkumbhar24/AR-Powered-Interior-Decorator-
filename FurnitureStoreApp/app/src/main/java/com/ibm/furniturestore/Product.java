package com.ibm.furniturestore;

public class Product {

    private int id;
    private String title, shortdesc, category, modelFile, customImageUri;
    private String length = "", breadth = "", width = "", height = "";
    private float modelScale = 1.0f;
    private double rating, price;
    private int image, reviewCount;
    private boolean isTopSeller;

    public Product(int id, String title, String shortdesc, String category, double rating, int reviewCount, double price, int image, String modelFile, boolean isTopSeller) {
        this.id = id;
        this.title = title;
        this.shortdesc = shortdesc;
        this.category = category;
        this.rating = rating;
        this.reviewCount = reviewCount;
        this.price = price;
        this.image = image;
        this.modelFile = modelFile;
        this.isTopSeller = isTopSeller;
        this.customImageUri = "";
    }

    public int getId() {
        return id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setShortdesc(String shortdesc) {
        this.shortdesc = shortdesc;
    }

    public String getShortdesc() {
        return shortdesc;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCategory() {
        return category;
    }

    public double getRating() {
        return rating;
    }

    public int getReviewCount() {
        return reviewCount;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public int getImage() { 
        return image; 
    }

    public void setModelFile(String modelFile) {
        this.modelFile = modelFile;
    }

    public String getModelFile() {
        return modelFile;
    }

    public boolean isTopSeller() {
        return isTopSeller;
    }

    public void setCustomImageUri(String customImageUri) {
        this.customImageUri = customImageUri;
    }

    public String getCustomImageUri() {
        return customImageUri;
    }

    public void setLength(String length) { this.length = length != null ? length : ""; }
    public String getLength() { return length; }
    public void setBreadth(String breadth) { this.breadth = breadth != null ? breadth : ""; }
    public String getBreadth() { return breadth; }
    public void setWidth(String width) { this.width = width != null ? width : ""; }
    public String getWidth() { return width; }
    public void setHeight(String height) { this.height = height != null ? height : ""; }
    public String getHeight() { return height; }

    public Product withSpecs(String length, String breadth, String width, String height) {
        setLength(length);
        setBreadth(breadth);
        setWidth(width);
        setHeight(height);
        return this;
    }

    public void setModelScale(float modelScale) { this.modelScale = modelScale > 0 ? modelScale : 1.0f; }
    public float getModelScale() { return modelScale; }

    public Product withScale(float scale) {
        setModelScale(scale);
        return this;
    }
}

package com.ibm.furniturestore.utils;

import android.content.Context;
import android.content.SharedPreferences;

import com.ibm.furniturestore.Product;
import com.ibm.furniturestore.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class ProductManager {

    private static final String PREF_NAME = "FurnitureStoreProducts";
    private static final String KEY_PRODUCTS = "products_data";
    private static final String KEY_INITIALIZED = "dummy_products_loaded_v25";

    private static ProductManager instance;
    private List<Product> allProducts;
    private SharedPreferences prefs;
    private int nextId = 1;

    private ProductManager(Context context) {
        prefs = context.getApplicationContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        allProducts = new ArrayList<>();
        loadProductsFromPrefs();
    }

    public static synchronized ProductManager getInstance(Context context) {
        if (instance == null) {
            instance = new ProductManager(context);
        }
        return instance;
    }

    private void loadProductsFromPrefs() {
        boolean initialized = prefs.getBoolean(KEY_INITIALIZED, false);

        if (!initialized) {
            prefs.edit().clear().apply(); // Wipe old data for the V2 sync
        } else {
            String json = prefs.getString(KEY_PRODUCTS, null);
            if (json != null) {
                try {
                    JSONArray array = new JSONArray(json);
                    for (int i = 0; i < array.length(); i++) {
                        JSONObject obj = array.getJSONObject(i);
                        Product p = new Product(
                                obj.getInt("id"),
                                obj.getString("title"),
                                obj.getString("shortdesc"),
                                obj.getString("category"),
                                obj.getDouble("rating"),
                                obj.getInt("reviewCount"),
                                obj.getDouble("price"),
                                obj.getInt("image"),
                                obj.optString("modelFile", ""),
                                obj.getBoolean("isTopSeller")
                        );
                        p.setCustomImageUri(obj.optString("customImageUri", ""));
                        p.setLength(obj.optString("length", ""));
                        p.setBreadth(obj.optString("breadth", ""));
                        p.setWidth(obj.optString("width", ""));
                        p.setHeight(obj.optString("height", ""));
                        p.setModelScale((float) obj.optDouble("modelScale", 1.0));
                        allProducts.add(p);
                        if (p.getId() >= nextId) {
                            nextId = p.getId() + 1;
                        }
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }

        if (!initialized) {
            loadDummyProducts();
            prefs.edit().putBoolean(KEY_INITIALIZED, true).apply();
            saveProductsToPrefs();
        }
    }

    private void saveProductsToPrefs() {
        try {
            JSONArray array = new JSONArray();
            for (Product p : allProducts) {
                JSONObject obj = new JSONObject();
                obj.put("id", p.getId());
                obj.put("title", p.getTitle());
                obj.put("shortdesc", p.getShortdesc());
                obj.put("category", p.getCategory());
                obj.put("rating", p.getRating());
                obj.put("reviewCount", p.getReviewCount());
                obj.put("price", p.getPrice());
                obj.put("image", p.getImage());
                obj.put("modelFile", p.getModelFile() != null ? p.getModelFile() : "");
                obj.put("isTopSeller", p.isTopSeller());
                obj.put("customImageUri", p.getCustomImageUri() != null ? p.getCustomImageUri() : "");
                obj.put("length", p.getLength() != null ? p.getLength() : "");
                obj.put("breadth", p.getBreadth() != null ? p.getBreadth() : "");
                obj.put("width", p.getWidth() != null ? p.getWidth() : "");
                obj.put("height", p.getHeight() != null ? p.getHeight() : "");
                obj.put("modelScale", p.getModelScale());
                array.put(obj);
            }
            prefs.edit().putString(KEY_PRODUCTS, array.toString()).apply();
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void loadDummyProducts() {
        addProductInternal(new Product(1, "Chair", "Ergonomic design, comfortable seating", "Chairs", 4.5, 120, 4999, R.drawable.chair, "chair.glb", true).withSpecs("60 cm", "60 cm", "60 cm", "85 cm").withScale(1.0f));
        addProductInternal(new Product(2, "King Size Bed", "Spacious king size bed for comfort", "Beds", 4.8, 85, 25999, R.drawable.sofa, "Bed.glb", true).withSpecs("210 cm", "195 cm", "195 cm", "120 cm").withScale(0.83f));
        addProductInternal(new Product(3, "Lamp", "Elegant floor lamp for ambient lighting", "Lamps", 4.2, 210, 1999, R.drawable.sofa_chair, "lamp.glb", true).withSpecs("40 cm", "40 cm", "40 cm", "160 cm").withScale(1.0f));
        addProductInternal(new Product(4, "Table", "Minimalist white round coffee table", "Tables", 4.6, 150, 3499, R.drawable.table, "White_Round_Coffee_Table.glb", true).withSpecs("90 cm", "90 cm", "90 cm", "45 cm").withScale(1.0f));
        addProductInternal(new Product(5, "Modern Fluted Oak Desk", "Premium fluted oak desk with elegant curved legs and cable management", "Desks", 4.7, 95, 18999, R.drawable.oak_desk, "Modern Fluted Oak Desk.glb", true).withSpecs("140 cm", "70 cm", "70 cm", "75 cm").withScale(1.0f));
        addProductInternal(new Product(6, "Two-Seater Sofa", "Premium two-seater sofa with wood base panel and slim black metal legs", "Sofas", 4.8, 112, 29999, R.drawable.two_seater_sofa, "two_seater_sofa.glb", true).withSpecs("160 cm", "85 cm", "85 cm", "80 cm").withScale(2.54f));
        addProductInternal(new Product(7, "Rustic Log Frame Sofa", "Two-seater rustic sofa with natural log frame and comfortable linen cushions", "Sofas", 4.9, 78, 34999, R.drawable.rustic_log_sofa, "rustic_log_sofa.glb", true).withSpecs("165 cm", "88 cm", "88 cm", "82 cm").withScale(2.54f));
        addProductInternal(new Product(8, "Modern Cream Three-Seater Sofa", "Luxury low-profile three-seater sofa in modern cream fabric with structural black wood base", "Sofas", 4.9, 64, 39999, R.drawable.modern_cream_three_seater, "modern_cream_three_seater.glb", true).withSpecs("210 cm", "90 cm", "90 cm", "78 cm").withScale(2.85f));
        addProductInternal(new Product(9, "Modular Sectional Sofa", "Luxury modular sectional sofa characterized by its rounded, biomorphic forms and plush terracotta bouclé upholstery", "Sofas", 4.8, 52, 49999, R.drawable.modular_sectional_sofa, "modular_sectional_sofa.glb", true).withSpecs("240 cm", "110 cm", "110 cm", "75 cm").withScale(2.36f));
        addProductInternal(new Product(10, "Mid-Century Walnut Sofa", "Classic Mid-Century modern sofa featuring warm walnut wood armrests and structure with forest green tufted fabric cushions", "Sofas", 4.9, 46, 42999, R.drawable.mid_century_walnut_sofa, "mid_century_walnut_sofa.glb", true).withSpecs("190 cm", "88 cm", "88 cm", "80 cm").withScale(2.59f));
        addProductInternal(new Product(11, "Modern Pet-Friendly Sofa", "Sleek low-profile curved sofa with integrated cat scratcher side table and cozy pet hideaway tunnels", "Sofas", 4.8, 39, 45999, R.drawable.modern_pet_friendly_sofa, "modern_pet_friendly_sofa.glb", true).withSpecs("200 cm", "92 cm", "92 cm", "78 cm").withScale(3.14f));
        addProductInternal(new Product(12, "Dark Wood Dining Chair", "Elegant dining chair crafted from dark mahogany wood with padded beige fabric seat cushion", "Chairs", 4.7, 92, 6499, R.drawable.dark_wood_dining_chair, "dark_wood_dining_chair.glb", true).withSpecs("48 cm", "50 cm", "50 cm", "92 cm").withScale(1.56f));
        addProductInternal(new Product(13, "Sculptural Dark Wood Dining Chair", "Artistic high-back dining chair with fluid sculptural curves, crafted from dark stained oak with premium corduroy fabric seat", "Chairs", 4.8, 57, 8499, R.drawable.sculptural_dark_wood_dining_chair, "sculptural_dark_wood_dining_chair.glb", true).withSpecs("52 cm", "54 cm", "54 cm", "105 cm").withScale(1.42f));
        addProductInternal(new Product(14, "Minimalist Metal Upholstered Chair", "Sleek dining chair with a black powder-coated metal frame and comfortable curved beige velvet upholstered seat", "Chairs", 4.8, 73, 5999, R.drawable.minimalist_metal_chair, "minimalist_metal_chair.glb", true).withSpecs("46 cm", "48 cm", "48 cm", "88 cm").withScale(1.33f));
        addProductInternal(new Product(15, "Modern Executive Leather Office Chair", "High-back ergonomic executive office chair upholstered in premium black leather with rich wood accents and a polished chrome base", "Chairs", 4.9, 65, 15499, R.drawable.modern_executive_office_chair, "modern_executive_office_chair.glb", true).withSpecs("68 cm", "65 cm", "65 cm", "118 cm").withScale(1.75f));
        addProductInternal(new Product(16, "Contemporary Upholstered Office Chair", "Modern office chair featuring a high back upholstered in structured beige linen fabric with black armrests and height-adjustable swivel base", "Chairs", 4.8, 43, 11999, R.drawable.contemporary_office_chair, "contemporary_office_chair.glb", true).withSpecs("64 cm", "62 cm", "62 cm", "108 cm").withScale(1.61f));
        addProductInternal(new Product(17, "Navy Upholstered Armchair", "Classic roll-arm armchair upholstered in soft navy blue top-grain leather with elegant turned wooden feet", "Chairs", 4.8, 51, 18999, R.drawable.navy_armchair, "navy_armchair.glb", true).withSpecs("85 cm", "82 cm", "82 cm", "90 cm").withScale(1.33f));
        addProductInternal(new Product(18, "Transitional Wood Brass Floor Lamp", "Elegant floor lamp featuring a slender dark wood stem with brushed brass accents and a flared pleated fabric shade", "Lamps", 4.8, 88, 6999, R.drawable.wood_brass_floor_lamp, "wood_brass_floor_lamp.glb", true).withSpecs("45 cm", "45 cm", "45 cm", "155 cm").withScale(1.10f));
        addProductInternal(new Product(19, "Black Metal Multi-Arm Floor Lamp", "Sleek multi-arm floor lamp featuring three curved black metal stems ending in elegant white conical fabric shades", "Lamps", 4.7, 62, 8499, R.drawable.multi_arm_floor_lamp, "multi_arm_floor_lamp.glb", true).withSpecs("50 cm", "50 cm", "50 cm", "170 cm").withScale(1.0f));
        addProductInternal(new Product(20, "Modern Frosted Brass Wall Lamp", "Contemporary wall-mounted sconce featuring three frosted glass bowl shades stacked vertically on a brushed brass pole", "Lamps", 4.8, 39, 4999, R.drawable.frosted_brass_wall_lamp, "frosted_brass_wall_lamp.glb", true).withSpecs("20 cm", "18 cm", "18 cm", "65 cm").withScale(1.0f));
        addProductInternal(new Product(21, "Gradient Blue Striped Rug", "Luxurious rectangular rug featuring a gradient stripe pattern in shades of indigo, steel blue, and silver-grey, woven from soft durable wool blend fibers", "Rugs", 4.9, 46, 12999, R.drawable.gradient_blue_striped_rug, "gradient_blue_striped_rug.glb", true).withSpecs("240 cm", "170 cm", "170 cm", "2 cm").withScale(1.0f));
    }

    private void addProductInternal(Product product) {
        Product newProduct = new Product(
                nextId++,
                product.getTitle(),
                product.getShortdesc(),
                product.getCategory(),
                product.getRating(),
                product.getReviewCount(),
                product.getPrice(),
                product.getImage(),
                product.getModelFile(),
                product.isTopSeller()
        );
        newProduct.setCustomImageUri(product.getCustomImageUri());
        newProduct.setLength(product.getLength());
        newProduct.setBreadth(product.getBreadth());
        newProduct.setWidth(product.getWidth());
        newProduct.setHeight(product.getHeight());
        newProduct.setModelScale(product.getModelScale());
        allProducts.add(newProduct);
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(allProducts);
    }

    public void addProduct(Product product) {
        addProductInternal(product);
        saveProductsToPrefs();
    }

    public void updateProduct(Product product) {
        for (int i = 0; i < allProducts.size(); i++) {
            if (allProducts.get(i).getId() == product.getId()) {
                allProducts.set(i, product);
                saveProductsToPrefs();
                return;
            }
        }
    }

    public void deleteProduct(int id) {
        for (int i = 0; i < allProducts.size(); i++) {
            if (allProducts.get(i).getId() == id) {
                allProducts.remove(i);
                saveProductsToPrefs();
                return;
            }
        }
    }

    public Product getProductById(int id) {
        for (Product p : allProducts) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }
    
    public int getTotalProducts() {
        return allProducts.size();
    }
    
    public int getProductsWithModelCount() {
        int count = 0;
        for (Product p : allProducts) {
            if (p.getModelFile() != null && !p.getModelFile().isEmpty()) {
                count++;
            }
        }
        return count;
    }
}

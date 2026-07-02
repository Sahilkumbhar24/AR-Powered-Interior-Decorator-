package com.ibm.furniturestore;

import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.ibm.furniturestore.utils.ProductManager;

public class AdminAddProductActivity extends AppCompatActivity {

    private EditText etProductName, etCategory, etDescription, etPrice;
    private EditText etLength, etBreadth, etWidth, etHeight;
    private Button btnSelectImage, btnSelectModel, btnSave;
    
    private int selectedImageRes = R.drawable.chair; // default
    private String selectedModelFileName = "";
    private int editProductId = -1;
    private String customImageUri = "";

    private androidx.activity.result.ActivityResultLauncher<String> pickImageLauncher;
    private androidx.activity.result.ActivityResultLauncher<String> pickModelLauncher;

    private String copyFileToInternalStorage(android.net.Uri uri, String prefix, String extension) {
        try {
            java.io.InputStream inputStream = getContentResolver().openInputStream(uri);
            if (inputStream == null) return "";
            String fileName = prefix + "_" + System.currentTimeMillis() + extension;
            java.io.File outFile = new java.io.File(getFilesDir(), fileName);
            java.io.FileOutputStream outputStream = new java.io.FileOutputStream(outFile);
            byte[] buffer = new byte[1024];
            int length;
            while ((length = inputStream.read(buffer)) > 0) {
                outputStream.write(buffer, 0, length);
            }
            outputStream.close();
            inputStream.close();
            return outFile.getAbsolutePath();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Failed to copy file", Toast.LENGTH_SHORT).show();
            return "";
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_add_product);
        
        pickImageLauncher = registerForActivityResult(
            new androidx.activity.result.contract.ActivityResultContracts.GetContent(),
            uri -> {
                if (uri != null) {
                    customImageUri = copyFileToInternalStorage(uri, "img", ".jpg");
                    if (!customImageUri.isEmpty()) {
                        btnSelectImage.setText("Image: Uploaded");
                        selectedImageRes = 0; // indicates custom image
                    }
                }
            });

        pickModelLauncher = registerForActivityResult(
            new androidx.activity.result.contract.ActivityResultContracts.GetContent(),
            uri -> {
                if (uri != null) {
                    selectedModelFileName = copyFileToInternalStorage(uri, "model", ".glb");
                    if (!selectedModelFileName.isEmpty()) {
                        java.io.File file = new java.io.File(selectedModelFileName);
                        btnSelectModel.setText("Model: " + file.getName());
                    }
                }
            });

        etProductName = findViewById(R.id.etProductName);
        etCategory = findViewById(R.id.etCategory);
        etDescription = findViewById(R.id.etDescription);
        etPrice = findViewById(R.id.etPrice);
        etLength = findViewById(R.id.etLength);
        etBreadth = findViewById(R.id.etBreadth);
        etWidth = findViewById(R.id.etWidth);
        etHeight = findViewById(R.id.etHeight);
        btnSelectImage = findViewById(R.id.btnSelectImage);
        btnSelectModel = findViewById(R.id.btnSelectModel);
        btnSave = findViewById(R.id.btnSave);

        editProductId = getIntent().getIntExtra("productId", -1);
        if (editProductId != -1) {
            Product productToEdit = ProductManager.getInstance(this).getProductById(editProductId);
            if (productToEdit != null) {
                etProductName.setText(productToEdit.getTitle());
                etCategory.setText(productToEdit.getCategory());
                etDescription.setText(productToEdit.getShortdesc());
                etPrice.setText(String.valueOf(productToEdit.getPrice()));
                etLength.setText(productToEdit.getLength());
                etBreadth.setText(productToEdit.getBreadth());
                etWidth.setText(productToEdit.getWidth());
                etHeight.setText(productToEdit.getHeight());
                selectedImageRes = productToEdit.getImage();
                selectedModelFileName = productToEdit.getModelFile() != null ? productToEdit.getModelFile() : "";
                
                btnSave.setText("Update Product");
                btnSelectImage.setText("Image: Preserved");
                if (!selectedModelFileName.isEmpty()) {
                    btnSelectModel.setText("Model: " + selectedModelFileName);
                }
            }
        }

        btnSelectImage.setOnClickListener(v -> {
            String[] options = {"Chair Image", "Sofa Image", "Table Image", "Lamp/Armchair Image", "Oak Desk Image", "Two-Seater Sofa Image", "Rustic Log Sofa Image", "Modern Cream Sofa Image", "Modular Sectional Sofa Image", "Mid-Century Walnut Sofa Image", "Modern Pet-Friendly Sofa Image", "Dark Wood Dining Chair Image", "Sculptural Dark Wood Dining Chair Image", "Minimalist Metal Upholstered Chair Image", "Modern Executive Leather Office Chair Image", "Contemporary Upholstered Office Chair Image", "Navy Upholstered Armchair Image", "Transitional Wood Brass Floor Lamp Image", "Black Metal Multi-Arm Floor Lamp Image", "Modern Frosted Brass Wall Lamp Image", "Gradient Blue Striped Rug Image", "Upload from Device"};
            final int[] resIds = {R.drawable.chair, R.drawable.sofa, R.drawable.table, R.drawable.sofa_chair, R.drawable.oak_desk, R.drawable.two_seater_sofa, R.drawable.rustic_log_sofa, R.drawable.modern_cream_three_seater, R.drawable.modular_sectional_sofa, R.drawable.mid_century_walnut_sofa, R.drawable.modern_pet_friendly_sofa, R.drawable.dark_wood_dining_chair, R.drawable.sculptural_dark_wood_dining_chair, R.drawable.minimalist_metal_chair, R.drawable.modern_executive_office_chair, R.drawable.contemporary_office_chair, R.drawable.navy_armchair, R.drawable.wood_brass_floor_lamp, R.drawable.multi_arm_floor_lamp, R.drawable.frosted_brass_wall_lamp, R.drawable.gradient_blue_striped_rug};
            
            new AlertDialog.Builder(this)
                .setTitle("Select Image Source")
                .setItems(options, (dialog, which) -> {
                    if (which == options.length - 1) {
                        pickImageLauncher.launch("image/*");
                    } else {
                        selectedImageRes = resIds[which];
                        customImageUri = "";
                        btnSelectImage.setText("Image: " + options[which]);
                    }
                })
                .show();
        });

        btnSelectModel.setOnClickListener(v -> {
            String[] options = {"chair.glb", "Bed.glb", "lamp.glb", "White_Round_Coffee_Table.glb", "Modern Fluted Oak Desk.glb", "two_seater_sofa.glb", "rustic_log_sofa.glb", "modern_cream_three_seater.glb", "modular_sectional_sofa.glb", "mid_century_walnut_sofa.glb", "modern_pet_friendly_sofa.glb", "dark_wood_dining_chair.glb", "sculptural_dark_wood_dining_chair.glb", "minimalist_metal_chair.glb", "modern_executive_office_chair.glb", "contemporary_office_chair.glb", "navy_armchair.glb", "wood_brass_floor_lamp.glb", "multi_arm_floor_lamp.glb", "frosted_brass_wall_lamp.glb", "gradient_blue_striped_rug.glb", "sofa.glb", "None", "Upload from Device"};
            
            new AlertDialog.Builder(this)
                .setTitle("Select 3D Model")
                .setItems(options, (dialog, which) -> {
                    if (which == options.length - 1) {
                        pickModelLauncher.launch("*/*");
                    } else if (which == options.length - 2) {
                        selectedModelFileName = "";
                        btnSelectModel.setText("Upload Model");
                    } else {
                        selectedModelFileName = options[which];
                        btnSelectModel.setText("Model: " + options[which]);
                    }
                })
                .show();
        });

        btnSave.setOnClickListener(v -> {
            String name = etProductName.getText().toString().trim();
            String category = etCategory.getText().toString().trim();
            String desc = etDescription.getText().toString().trim();
            String priceStr = etPrice.getText().toString().trim();
            String length = etLength.getText().toString().trim();
            String breadth = etBreadth.getText().toString().trim();
            String width = etWidth.getText().toString().trim();
            String height = etHeight.getText().toString().trim();
            
            if (name.isEmpty()) {
                etProductName.setError("Required");
                return;
            }
            if (priceStr.isEmpty()) {
                etPrice.setError("Required");
                return;
            }
            
            double price = 0;
            try {
                price = Double.parseDouble(priceStr);
            } catch (NumberFormatException e) {
                etPrice.setError("Invalid Number");
                return;
            }
            
            if (category.isEmpty()) category = "General";
            if (desc.isEmpty()) desc = "No description";

            if (editProductId != -1) {
                Product productToEdit = ProductManager.getInstance(this).getProductById(editProductId);
                if (productToEdit != null) {
                    Product updatedProduct = new Product(
                        editProductId, name, desc, category, 
                        productToEdit.getRating(), productToEdit.getReviewCount(), 
                        price, selectedImageRes, selectedModelFileName, productToEdit.isTopSeller()
                    );
                    updatedProduct.setCustomImageUri(customImageUri.isEmpty() ? productToEdit.getCustomImageUri() : customImageUri);
                    updatedProduct.setLength(length);
                    updatedProduct.setBreadth(breadth);
                    updatedProduct.setWidth(width);
                    updatedProduct.setHeight(height);
                    ProductManager.getInstance(this).updateProduct(updatedProduct);
                    Toast.makeText(this, "Product updated: " + name, Toast.LENGTH_SHORT).show();
                    finish();
                    return;
                }
            }

            Product newProduct = new Product(0, name, desc, category, 0.0, 0, price, selectedImageRes, selectedModelFileName, false);
            newProduct.setCustomImageUri(customImageUri);
            newProduct.setLength(length);
            newProduct.setBreadth(breadth);
            newProduct.setWidth(width);
            newProduct.setHeight(height);
            ProductManager.getInstance(this).addProduct(newProduct);

            Toast.makeText(this, "Product saved: " + name, Toast.LENGTH_SHORT).show();
            finish();
        });

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}

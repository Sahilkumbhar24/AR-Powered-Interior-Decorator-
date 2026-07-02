package com.ibm.furniturestore;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ibm.furniturestore.utils.CartManager;

import java.util.List;

import com.google.ar.core.HitResult;
import com.google.ar.core.Plane;
import com.google.ar.sceneform.AnchorNode;
import com.google.ar.sceneform.math.Quaternion;
import com.google.ar.sceneform.math.Vector3;
import com.google.ar.sceneform.rendering.ModelRenderable;
import com.google.ar.sceneform.ux.ArFragment;
import com.google.ar.sceneform.ux.TransformableNode;

public class ARActivity extends AppCompatActivity {

    private ArFragment arFragment;
    private ModelRenderable modelRenderable;
    private TransformableNode currentFocusNode;
    
    private Button btnBack, btnRotateLeft, btnRotateRight, btnLock, btnRemove;
    private Button btnScaleDown, btnScaleUp;
    private TextView tvInstructions, tvModelInfo, tvProductName, tvScalePercent;
    private LinearLayout controlPanel;
    private RecyclerView rvCartItems;
    private ARCartAdapter cartAdapter;
    private List<Product> cartItems;

    private String currentModelFile = "chair.glb";
    private String productName = "Furniture";
    private float currentModelScale = 1.0f;
    private boolean isLocked = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ar);

        initializeViews();
        setupIntentData();
        setupArFragment();
    }

    private void initializeViews() {
        arFragment = (ArFragment) getSupportFragmentManager().findFragmentById(R.id.arFragment);
        
        tvInstructions = findViewById(R.id.tvInstructions);
        tvModelInfo = findViewById(R.id.tvModelInfo);
        tvProductName = findViewById(R.id.tvProductName);
        btnBack = findViewById(R.id.btnBack);
        controlPanel = findViewById(R.id.controlPanel);
        rvCartItems = findViewById(R.id.rvCartItems);
        
        btnRotateLeft = findViewById(R.id.btnRotateLeft);
        btnRotateRight = findViewById(R.id.btnRotateRight);
        btnLock = findViewById(R.id.btnLock);
        btnRemove = findViewById(R.id.btnRemove);
        btnScaleDown = findViewById(R.id.btnScaleDown);
        btnScaleUp = findViewById(R.id.btnScaleUp);
        tvScalePercent = findViewById(R.id.tvScalePercent);

        btnScaleDown.setOnClickListener(v -> adjustCurrentNodeScale(0.9f));
        btnScaleUp.setOnClickListener(v -> adjustCurrentNodeScale(1.1f));

        btnBack.setOnClickListener(v -> finish());
        
        btnRotateLeft.setOnClickListener(v -> {
            if (currentFocusNode != null && !isLocked) {
                Quaternion current = currentFocusNode.getLocalRotation();
                Quaternion delta = Quaternion.axisAngle(Vector3.up(), 15f);
                currentFocusNode.setLocalRotation(Quaternion.multiply(current, delta));
            }
        });
        
        btnRotateRight.setOnClickListener(v -> {
            if (currentFocusNode != null && !isLocked) {
                Quaternion current = currentFocusNode.getLocalRotation();
                Quaternion delta = Quaternion.axisAngle(Vector3.up(), -15f);
                currentFocusNode.setLocalRotation(Quaternion.multiply(current, delta));
            }
        });

        btnLock.setOnClickListener(v -> {
            if (currentFocusNode != null) {
                isLocked = !isLocked;
                if (isLocked) {
                    btnLock.setText("🔒");
                    currentFocusNode.getTranslationController().setEnabled(false);
                    currentFocusNode.getRotationController().setEnabled(false);
                    currentFocusNode.getScaleController().setEnabled(false);
                    Toast.makeText(this, "Position Locked", Toast.LENGTH_SHORT).show();
                } else {
                    btnLock.setText("🔓");
                    currentFocusNode.getTranslationController().setEnabled(true);
                    currentFocusNode.getRotationController().setEnabled(true);
                    currentFocusNode.getScaleController().setEnabled(true);
                    Toast.makeText(this, "Unlocked", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnRemove.setOnClickListener(v -> {
             if (currentFocusNode != null) {
                 currentFocusNode.setParent(null);
                 currentFocusNode = null;
                 controlPanel.setVisibility(View.GONE);
                 tvInstructions.setText("Model removed. Tap to place again.");
             }
        });
    }

    private void setupIntentData() {
        Intent intent = getIntent();
        
        cartItems = CartManager.getInstance().getCartItems();
        
        if (!cartItems.isEmpty()) {
            cartAdapter = new ARCartAdapter(this, cartItems, product -> {
                currentModelFile = product.getModelFile();
                productName = product.getTitle();
                currentModelScale = product.getModelScale();
                tvProductName.setText(productName);
                tvModelInfo.setText("Model: " + currentModelFile);
                loadModel();
            });
            rvCartItems.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
            rvCartItems.setAdapter(cartAdapter);
            rvCartItems.setVisibility(View.VISIBLE);

            // Load first model as default
            currentModelFile = cartItems.get(0).getModelFile();
            productName = cartItems.get(0).getTitle();
            currentModelScale = cartItems.get(0).getModelScale();
        } else {
            rvCartItems.setVisibility(View.GONE);
            String modelFile = intent.getStringExtra("modelFile");
            String productNameFromIntent = intent.getStringExtra("productName");
            if (modelFile != null && !modelFile.isEmpty()) currentModelFile = modelFile;
            if (productNameFromIntent != null && !productNameFromIntent.isEmpty()) productName = productNameFromIntent;
            currentModelScale = intent.getFloatExtra("modelScale", 1.0f);
        }

        tvProductName.setText(productName);
        tvModelInfo.setText("Model: " + currentModelFile);
        
        loadModel();
    }

    private void loadModel() {
        Uri modelUri = currentModelFile != null && currentModelFile.startsWith("/") ? 
            Uri.fromFile(new java.io.File(currentModelFile)) : Uri.parse(currentModelFile);
            
        ModelRenderable.builder()
            .setSource(this, modelUri)
            .setIsFilamentGltf(true) 
            .build()
            .thenAccept(renderable -> {
                modelRenderable = renderable;
                tvInstructions.setText("Model Loaded. Tap detected surface to place.");
                Toast.makeText(this, "Model Loaded!", Toast.LENGTH_SHORT).show();
            })
            .exceptionally(throwable -> {
                Toast.makeText(this, "Error loading model: " + throwable.getMessage(), Toast.LENGTH_LONG).show();
                return null;
            });
    }

    private void setupArFragment() {
        arFragment.setOnSessionConfigurationListener((session, config) -> {
            config.setLightEstimationMode(com.google.ar.core.Config.LightEstimationMode.DISABLED);
        });
        arFragment.setOnTapArPlaneListener(
            (HitResult hitResult, Plane plane, MotionEvent motionEvent) -> {
                if (modelRenderable == null) return;
                
                AnchorNode anchorNode = new AnchorNode(hitResult.createAnchor());
                anchorNode.setParent(arFragment.getArSceneView().getScene());

                TransformableNode transformableNode = new TransformableNode(arFragment.getTransformationSystem());
                transformableNode.setParent(anchorNode);

                com.google.ar.sceneform.Node modelNode = new com.google.ar.sceneform.Node();
                modelNode.setParent(transformableNode);
                modelNode.setRenderable(modelRenderable);
                modelNode.setLocalScale(new Vector3(currentModelScale, currentModelScale, currentModelScale));

                transformableNode.select();
                
                currentFocusNode = transformableNode;
                updateScaleDisplay();
                controlPanel.setVisibility(View.VISIBLE);
                
                transformableNode.setOnTapListener((hitTestResult, motionEvent1) -> {
                     currentFocusNode = transformableNode;
                     updateScaleDisplay();
                     controlPanel.setVisibility(View.VISIBLE);
                });
            });
    }

    private void adjustCurrentNodeScale(float factor) {
        if (currentFocusNode != null && !isLocked) {
            for (com.google.ar.sceneform.Node child : currentFocusNode.getChildren()) {
                if (child.getRenderable() != null) {
                    Vector3 currentScale = child.getLocalScale();
                    float newX = currentScale.x * factor;
                    float newY = currentScale.y * factor;
                    float newZ = currentScale.z * factor;
                    
                    // Boundary check to prevent extreme values
                    if (newX < 0.05f || newX > 100f) return;
                    
                    child.setLocalScale(new Vector3(newX, newY, newZ));
                    updateScaleDisplay();
                    break;
                }
            }
        }
    }

    private void updateScaleDisplay() {
        if (currentFocusNode != null && tvScalePercent != null) {
            for (com.google.ar.sceneform.Node child : currentFocusNode.getChildren()) {
                if (child.getRenderable() != null) {
                    float currentScaleX = child.getLocalScale().x;
                    float percent = (currentScaleX / currentModelScale) * 100f;
                    tvScalePercent.setText(String.format("Scale: %.0f%%", percent));
                    break;
                }
            }
        }
    }
}

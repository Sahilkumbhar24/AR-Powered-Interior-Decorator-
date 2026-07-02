package com.ibm.furniturestore;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.ar.core.HitResult;
import com.google.ar.core.Plane;
import com.google.ar.sceneform.AnchorNode;
import com.google.ar.sceneform.rendering.ModelRenderable;
import com.google.ar.sceneform.ux.ArFragment;
import com.google.ar.sceneform.ux.TransformableNode;

public class ARAutoPlaceActivity extends AppCompatActivity {

    private ArFragment arFragment;
    private TextView tvInstructions;
    private ImageView btnBack;
    
    private String modelFile;
    private String productName;
    private ModelRenderable modelRenderable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ar_auto_place);

        arFragment = (ArFragment) getSupportFragmentManager().findFragmentById(R.id.arFragment);
        tvInstructions = findViewById(R.id.tvInstructions);
        btnBack = findViewById(R.id.btnBack);

        Intent intent = getIntent();
        modelFile = intent.getStringExtra("modelFile");
        productName = intent.getStringExtra("productName");
        
        if (modelFile == null || modelFile.isEmpty()) modelFile = "chair.glb";
        
        btnBack.setOnClickListener(v -> finish());
        
        loadModel();
        setupArFragment();
    }
    
    private void loadModel() {
        Uri modelUri = modelFile != null && modelFile.startsWith("/") ? 
            Uri.fromFile(new java.io.File(modelFile)) : Uri.parse(modelFile);

        ModelRenderable.builder()
            .setSource(this, modelUri)
            .setIsFilamentGltf(true)
            .build()
            .thenAccept(renderable -> {
                modelRenderable = renderable;
                tvInstructions.setText("Model loaded. Tap detected surface.");
            })
            .exceptionally(throwable -> {
                Toast.makeText(this, "Load failed: " + throwable.getMessage(), Toast.LENGTH_SHORT).show();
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

                TransformableNode node = new TransformableNode(arFragment.getTransformationSystem());
                node.setParent(anchorNode);
                node.setRenderable(modelRenderable);
                node.select();
            });
    }
}

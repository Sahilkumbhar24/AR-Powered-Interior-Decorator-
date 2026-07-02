package com.ibm.furniturestore;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.ar.sceneform.SceneView;
import com.google.ar.sceneform.Node;
import com.google.ar.sceneform.math.Quaternion;
import com.google.ar.sceneform.math.Vector3;
import com.google.ar.sceneform.rendering.ModelRenderable;

public class Model3DViewerActivity extends AppCompatActivity {

    private SceneView sceneView;
    private Button btnViewInSpace;
    private ImageView btnClose, btnMenu;
    private String modelFile;
    private String productName;
    private float modelScale = 1.0f;
    
    private Node currentModelNode;
    private ScaleGestureDetector scaleGestureDetector;
    private float lastTouchX;
    private float lastTouchY;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_3d_viewer);

        sceneView = findViewById(R.id.sceneView3D);
        btnViewInSpace = findViewById(R.id.btnViewInSpace);
        btnClose = findViewById(R.id.btnClose);
        btnMenu = findViewById(R.id.btnMenu);

        Intent intent = getIntent();
        modelFile = intent.getStringExtra("modelFile");
        productName = intent.getStringExtra("productName");
        modelScale = intent.getFloatExtra("modelScale", 1.0f);

        if (modelFile == null || modelFile.isEmpty()) modelFile = "chair.glb";
        if (productName == null || productName.isEmpty()) productName = "Chair";
        
        loadModel();
        setupGestures();

        btnClose.setOnClickListener(v -> finish());
        btnMenu.setOnClickListener(v -> Toast.makeText(this, "Drag to rotate, Pinch to resize", Toast.LENGTH_SHORT).show());

        btnViewInSpace.setOnClickListener(v -> {
            Intent arIntent = new Intent(this, ARActivity.class);
            arIntent.putExtra("modelFile", modelFile);
            arIntent.putExtra("productName", productName);
            arIntent.putExtra("modelScale", modelScale);
            startActivity(arIntent);
        });
    }

    private void loadModel() {
        Uri modelUri = modelFile != null && modelFile.startsWith("/") ? 
            Uri.fromFile(new java.io.File(modelFile)) : Uri.parse(modelFile);
            
        ModelRenderable.builder()
            .setSource(this, modelUri)
            .setIsFilamentGltf(true)
            .build()
            .thenAccept(renderable -> {
                Node node = new Node();
                node.setParent(sceneView.getScene());
                node.setRenderable(renderable);
                node.setLocalPosition(new Vector3(0f, 0f, -1f));
                node.setLocalScale(new Vector3(1f, 1f, 1f));
                
                currentModelNode = node;
                
                // Add default lights
                sceneView.getScene().addChild(node);
            })
            .exceptionally(throwable -> {
                Toast.makeText(this, "Failed to load: " + throwable.getMessage(), Toast.LENGTH_LONG).show();
                return null;
            });
    }
    
    private void setupGestures() {
        scaleGestureDetector = new ScaleGestureDetector(this, new ScaleListener());
        
        sceneView.setOnTouchListener((v, event) -> {
            scaleGestureDetector.onTouchEvent(event);
            
            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    lastTouchX = event.getX();
                    lastTouchY = event.getY();
                    return true;
                    
                case MotionEvent.ACTION_MOVE:
                    float dx = event.getX() - lastTouchX;
                    float dy = event.getY() - lastTouchY;
                    
                    if (currentModelNode != null) {
                        float rotationFactor = 0.5f;
                        
                        // Create rotations
                        // Yaw (Y-axis) from Input X
                        Quaternion rotateY = Quaternion.axisAngle(Vector3.up(), dx * rotationFactor);
                        
                        // Pitch (X-axis) from Input Y
                        Quaternion rotateX = Quaternion.axisAngle(Vector3.right(), dy * rotationFactor);

                        Quaternion currentRotation = currentModelNode.getLocalRotation();
                        // Combine: Apply rotateY (world up) then rotateX (local right)
                        Quaternion newRotation = Quaternion.multiply(currentRotation, rotateY);
                        newRotation = Quaternion.multiply(newRotation, rotateX);
                        
                        currentModelNode.setLocalRotation(newRotation);
                    }
                    lastTouchX = event.getX();
                    lastTouchY = event.getY();
                    return true;
            }
            return false;
        });
    }
    
    // Scale Listener class
    private class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        @Override
        public boolean onScale(ScaleGestureDetector detector) {
            if (currentModelNode != null) {
                float scaleFactor = detector.getScaleFactor();
                Vector3 currentScale = currentModelNode.getLocalScale();
                Vector3 newScale = new Vector3(
                    currentScale.x * scaleFactor,
                    currentScale.y * scaleFactor,
                    currentScale.z * scaleFactor);
                    
                // Limit scale
                if (newScale.x > 0.1f && newScale.x < 5.0f) {
                    currentModelNode.setLocalScale(newScale);
                }
            }
            return true;
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (sceneView != null) {
            try {
                sceneView.resume();
            } catch (Exception e) {}
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (sceneView != null) {
            sceneView.pause();
        }
    }
}

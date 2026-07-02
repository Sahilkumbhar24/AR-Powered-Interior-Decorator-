package com.ibm.furniturestore;

import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.ar.sceneform.SceneView;
import com.google.ar.sceneform.Node;
import com.google.ar.sceneform.math.Quaternion;
import com.google.ar.sceneform.math.Vector3;
import com.google.ar.sceneform.rendering.ModelRenderable;

public class Admin3DModelViewerActivity extends AppCompatActivity {

    private SceneView sceneView;
    private String modelName;
    
    private Node currentModelNode;
    private ScaleGestureDetector scaleGestureDetector;
    private float lastTouchX;
    private float lastTouchY;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_3d_model_viewer);

        sceneView = findViewById(R.id.sceneView3D);
        
        modelName = getIntent().getStringExtra("modelName");
        if (modelName == null || modelName.isEmpty()) {
            modelName = getIntent().getStringExtra("modelFile");
        }

        if (modelName == null || modelName.isEmpty()) {
            Toast.makeText(this, "No model specified", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        loadModel();
        setupGestures();
    }

    private void loadModel() {
        Uri modelUri = modelName != null && modelName.startsWith("/") ? 
            Uri.fromFile(new java.io.File(modelName)) : Uri.parse(modelName);
            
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
                sceneView.getScene().addChild(node);
                
                currentModelNode = node;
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
                        
                        Quaternion rotateY = Quaternion.axisAngle(Vector3.up(), dx * rotationFactor);
                        Quaternion rotateX = Quaternion.axisAngle(Vector3.right(), dy * rotationFactor);

                        Quaternion currentRotation = currentModelNode.getLocalRotation();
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

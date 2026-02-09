package com.example.aurovillebustracking

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.material.card.MaterialCardView

class Driverlog : AppCompatActivity() {

    // Launcher for Gallery (Bus and Number Plate)
    private val pickImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            Toast.makeText(this, "Photo Selected Successfully", Toast.LENGTH_SHORT).show()
        }
    }

    // Launcher for Camera (Face ID)
    private val takePhotoLauncher = registerForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
        if (bitmap != null) {
            val faceView = findViewById<ImageView>(R.id.faceCaptureView)
            faceView.setImageBitmap(bitmap)
            faceView.imageTintList = null
            faceView.scaleType = ImageView.ScaleType.CENTER_CROP
        }
    }

    private val requestCameraPermission = registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
        if (isGranted) takePhotoLauncher.launch(null)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_driverlog)

        // 1. Face ID Click
        findViewById<FrameLayout>(R.id.faceCaptureAction).setOnClickListener {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
                takePhotoLauncher.launch(null)
            } else {
                requestCameraPermission.launch(Manifest.permission.CAMERA)
            }
        }

        // 2. Bus Photo Click
        findViewById<MaterialCardView>(R.id.uploadBusCard).setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        // 3. Bus Number Photo Click
        findViewById<MaterialCardView>(R.id.uploadBusNumberCard).setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        findViewById<android.view.View>(R.id.btnConfirm).setOnClickListener {
            Toast.makeText(this, "Shift Starting...", Toast.LENGTH_SHORT).show()
        }
    }
}
package com.example.kisandrishti

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat

// Placeholder for SAM2 model integration
// In a real scenario, you would integrate ONNX Runtime here
class SAM2Model {
    fun segmentImage(bitmap: Bitmap): Bitmap {
        // Simulate segmentation: return a red overlay for now
        val segmentedBitmap = bitmap.copy(Bitmap.Config.ARGB_8888, true)
        // For demonstration, let's just draw a red rectangle
        // In a real app, this would be the SAM2 output
        android.graphics.Canvas(segmentedBitmap).drawRect(100f, 100f, 300f, 300f, android.graphics.Paint().apply { color = android.graphics.Color.RED; alpha = 128 })
        return segmentedBitmap
    }

    fun calculateArea(segmentedBitmap: Bitmap): Float {
        // Simulate area calculation: count red pixels
        var redPixels = 0
        for (x in 0 until segmentedBitmap.width) {
            for (y in 0 until segmentedBitmap.height) {
                if (android.graphics.Color.red(segmentedBitmap.getPixel(x, y)) > 200) { // Check for red component
                    redPixels++
                }
            }
        }
        return redPixels.toFloat() / (segmentedBitmap.width * segmentedBitmap.height) * 100 // Percentage
    }
}

class MainActivity : ComponentActivity() {

    private val sam2Model = SAM2Model()
    private var selectedImageUri by mutableStateOf<Uri?>(null)
    private var segmentedBitmap by mutableStateOf<Bitmap?>(null)
    private var diseasedAreaPercentage by mutableStateOf<Float>(0f)

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            Toast.makeText(this, "Camera permission granted", Toast.LENGTH_SHORT).show()
            // Proceed with camera operation
        } else {
            Toast.makeText(this, "Camera permission denied", Toast.LENGTH_SHORT).show()
        }
    }

    private val pickImageLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        selectedImageUri = uri
        uri?.let { processImage(it) }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                Button(onClick = { checkCameraPermission() }) {
                    Text("Request Camera Permission")
                }
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = { pickImageLauncher.launch("image/*") }) {
                    Text("Select Image from Gallery")
                }
                Spacer(modifier = Modifier.height(16.dp))

                selectedImageUri?.let { uri ->
                    Text("Selected Image: ${uri.lastPathSegment}")
                    Spacer(modifier = Modifier.height(8.dp))
                    val bitmap = remember(uri) {
                        contentResolver.openInputStream(uri)?.use { inputStream ->
                            BitmapFactory.decodeStream(inputStream)
                        }
                    }
                    bitmap?.let { btm ->
                        Image(bitmap = btm.asImageBitmap(), contentDescription = "Selected Image", modifier = Modifier.fillMaxWidth().height(200.dp))
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(onClick = { segmentAndCalculateArea(btm) }) {
                            Text("Segment Image & Calculate Area")
                        }
                    }
                }

                segmentedBitmap?.let { segmentedBtm ->
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Segmented Result:")
                    Image(bitmap = segmentedBtm.asImageBitmap(), contentDescription = "Segmented Image", modifier = Modifier.fillMaxWidth().height(200.dp))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Diseased Area: %.2f%%".format(diseasedAreaPercentage))
                }
            }
        }
    }

    private fun checkCameraPermission() {
        when {
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED -> {
                Toast.makeText(this, "Camera permission already granted", Toast.LENGTH_SHORT).show()
            }
            shouldShowRequestPermissionRationale(Manifest.permission.CAMERA) -> {
                // Explain to the user why the permission is needed
                Toast.makeText(this, "Camera permission is needed to capture images for analysis.", Toast.LENGTH_LONG).show()
                requestPermissionLauncher.launch(Manifest.permission.CAMERA)
            }
            else -> {
                requestPermissionLauncher.launch(Manifest.permission.CAMERA)
            }
        }
    }

    private fun processImage(uri: Uri) {
        contentResolver.openInputStream(uri)?.use { inputStream ->
            val bitmap = BitmapFactory.decodeStream(inputStream)
            // You might want to resize the bitmap here before displaying or processing
            // For now, we'll just display it as is.
            segmentedBitmap = null // Clear previous segmentation
            diseasedAreaPercentage = 0f
        }
    }

    private fun segmentAndCalculateArea(bitmap: Bitmap) {
        // In a real app, this is where you'd pass the bitmap to the ONNX Runtime for SAM2 inference
        // For this POC, we use the placeholder SAM2Model class
        val resultBitmap = sam2Model.segmentImage(bitmap)
        val area = sam2Model.calculateArea(resultBitmap)
        segmentedBitmap = resultBitmap
        diseasedAreaPercentage = area
        Toast.makeText(this, "Segmentation complete!", Toast.LENGTH_SHORT).show()
    }
}

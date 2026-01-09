package com.example.safeplaycommunity

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import java.util.concurrent.Executors

// Placeholder for SAM2 model integration and tracking
// In a real scenario, you would integrate ONNX Runtime here
class SAM2Tracker {
    private val trackedChildren = mutableStateListOf<ChildInfo>()

    fun trackFrame(bitmap: Bitmap): Bitmap {
        // Simulate SAM2 segmentation and tracking
        // For POC, let's just draw a green circle for a tracked child
        val trackedBitmap = bitmap.copy(Bitmap.Config.ARGB_8888, true)
        val canvas = Canvas(trackedBitmap)
        val paint = Paint().apply { color = Color.GREEN; style = Paint.Style.STROKE; strokeWidth = 5f }

        for (child in trackedChildren) {
            // Simulate child position (e.g., move slightly each frame)
            child.x = (child.x + 5) % bitmap.width
            child.y = (child.y + 5) % bitmap.height
            canvas.drawCircle(child.x.toFloat(), child.y.toFloat(), 50f, paint)
            canvas.drawText(child.name, child.x.toFloat() + 60, child.y.toFloat(), paint.apply { textSize = 40f })
        }
        return trackedBitmap
    }

    fun addChild(name: String, initialX: Int, initialY: Int) {
        trackedChildren.add(ChildInfo(name, initialX, initialY))
    }

    fun getTrackedChildren(): List<ChildInfo> = trackedChildren

    fun checkSafeZone(child: ChildInfo, safeZone: android.graphics.Rect): Boolean {
        return safeZone.contains(child.x, child.y)
    }

    fun checkProximity(child1: ChildInfo, child2: ChildInfo, threshold: Int): Boolean {
        val distance = Math.sqrt(Math.pow((child1.x - child2.x).toDouble(), 2.0) + Math.pow((child1.y - child2.y).toDouble(), 2.0))
        return distance < threshold
    }
}

data class ChildInfo(val name: String, var x: Int, var y: Int)

class MainActivity : ComponentActivity() {

    private val sam2Tracker = SAM2Tracker()
    private var previewBitmap by mutableStateOf<Bitmap?>(null)
    private var safeZoneRect by mutableStateOf<android.graphics.Rect?>(null)

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            Toast.makeText(this, "Camera permission granted", Toast.LENGTH_SHORT).show()
            // Recreate activity to restart camera preview
            recreate()
        } else {
            Toast.makeText(this, "Camera permission denied", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val context = LocalContext.current
            val lifecycleOwner = LocalLifecycleOwner.current

            var hasCameraPermission by remember { mutableStateOf(
                ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
            )}

            if (!hasCameraPermission) {
                LaunchedEffect(Unit) {
                    requestPermissionLauncher.launch(Manifest.permission.CAMERA)
                }
            }

            Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                Text("SafePlay Community App", modifier = Modifier.padding(bottom = 16.dp))

                if (hasCameraPermission) {
                    AndroidView(
                        factory = { ctx ->
                            val previewView = PreviewView(ctx)
                            val cameraProviderFuture = ProcessCameraProvider.getInstance(ctx)
                            cameraProviderFuture.addListener({
                                val cameraProvider = cameraProviderFuture.get()
                                val preview = Preview.Builder().build().also {
                                    it.setSurfaceProvider(previewView.surfaceProvider)
                                }

                                val imageAnalysis = ImageAnalysis.Builder()
                                    .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_LATEST)
                                    .build()
                                    .also {
                                        it.setAnalyzer(Executors.newSingleThreadExecutor()) { imageProxy ->
                                            val bitmap = previewView.bitmap // Get bitmap from PreviewView
                                            bitmap?.let { btm ->
                                                previewBitmap = sam2Tracker.trackFrame(btm)
                                                // Simulate safe zone and proximity alerts
                                                safeZoneRect?.let { zone ->
                                                    for (child in sam2Tracker.getTrackedChildren()) {
                                                        if (!sam2Tracker.checkSafeZone(child, zone)) {
                                                            Log.d("SafePlay", "ALERT: ${child.name} left safe zone!")
                                                            // Trigger notification
                                                        }
                                                    }
                                                }
                                            }
                                            imageProxy.close()
                                        }
                                    }

                                val cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA
                                try {
                                    cameraProvider.unbindAll()
                                    cameraProvider.bindToLifecycle(
                                        lifecycleOwner,
                                        cameraSelector,
                                        preview,
                                        imageAnalysis
                                    )
                                } catch (exc: Exception) {
                                    Log.e("SafePlay", "Use case binding failed", exc)
                                }
                            }, ContextCompat.getMainExecutor(ctx))
                            previewView
                        },
                        modifier = Modifier.fillMaxWidth().height(300.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(onClick = { sam2Tracker.addChild("Child 1", 100, 100) }) {
                        Text("Add Child 1 (Simulated)")
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(onClick = { sam2Tracker.addChild("Child 2", 200, 200) }) {
                        Text("Add Child 2 (Simulated)")
                    }
                    Spacer(modifier = Modifier.height(16.dp))

                    // Display the processed frame with tracking overlays
                    previewBitmap?.let { btm ->
                        Image(bitmap = btm.asImageBitmap(), contentDescription = "Live Feed with Tracking", modifier = Modifier.fillMaxWidth().height(300.dp))
                    }

                    // Simple UI to define a safe zone (for POC, just a fixed rect)
                    LaunchedEffect(Unit) {
                        safeZoneRect = android.graphics.Rect(50, 50, 250, 250) // Example safe zone
                    }
                    safeZoneRect?.let { zone ->
                        Text("Safe Zone: Top=${zone.top}, Left=${zone.left}, Bottom=${zone.bottom}, Right=${zone.right}")
                    }

                } else {
                    Text("Camera permission is required to use this app.")
                }
            }
        }
    }
}

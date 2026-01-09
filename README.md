# Kisan-Drishti: SAM2-Powered Agricultural Impact POC

## 1. Project Overview
**Kisan-Drishti** (Farmer's Vision) is a Proof-of-Concept (POC) Android application designed to empower smallholder farmers in rural and developing regions. By leveraging Meta's **Segment Anything Model 2 (SAM2)**, the app enables users to precisely identify and quantify crop diseases or pest damage directly from their smartphone camera.

### 1.1 Problem Statement
In many developing countries, farmers lack access to agricultural experts. Identifying the exact extent of a crop disease is often subjective, leading to either over-application of expensive pesticides or under-treatment, which results in crop loss.

### 1.2 The Solution
Kisan-Drishti provides a simple, on-device tool where a farmer can:
1.  **Capture** a high-resolution image of a diseased leaf or plant.
2.  **Segment** the affected area using SAM2's zero-shot segmentation capabilities.
3.  **Quantify** the damage as a percentage of the total leaf area, providing data-driven insights for treatment.

---

## 2. Technical Architecture
The app is built on a modern Android stack, optimized for on-device AI inference.

| Component | Technology | Purpose |
| :--- | :--- | :--- |
| **UI Framework** | Jetpack Compose | Modern, declarative UI for rapid development. |
| **Language** | Kotlin | Official Android language with strong safety features. |
| **AI Engine** | ONNX Runtime (Mobile) | Cross-platform engine to run SAM2 models on-device. |
| **Model** | SAM2 (Hiera-Small) | Lightweight version of SAM2 optimized for mobile performance. |
| **Camera** | CameraX | Simplified camera integration with lifecycle awareness. |

### 2.1 Data Flow
1.  **Input**: User captures an image via CameraX.
2.  **Preprocessing**: Image is resized to 1024x1024 and normalized for the SAM2 Encoder.
3.  **Encoder Inference**: Generates image embeddings (the most compute-heavy part).
4.  **Prompting**: A default central point or user tap provides the "prompt" for the decoder.
5.  **Decoder Inference**: Generates the segmentation mask in real-time.
6.  **Post-processing**: Mask is overlaid on the UI, and pixel-counting algorithms calculate the affected area.

---

## 3. Implementation Roadmap (1-Hour Daily Sessions)
This roadmap is specifically designed for a 22-year-old beginner, respecting a **1-hour daily screen time limit**.

### Week 1: Foundations
*   **Day 1**: Install Android Studio and run "Hello World".
*   **Day 2**: Learn basic UI (Buttons, Text, Images) in Jetpack Compose.
*   **Day 3**: Kotlin basics: Variables, Functions, and Click Listeners.
*   **Day 4**: Requesting Camera and Storage permissions.
*   **Day 5**: Picking an image from the gallery and displaying it.

### Week 2: Camera & Image Handling
*   **Day 6**: Setting up CameraX Preview.
*   **Day 7**: Implementing "Take Photo" functionality.
*   **Day 8**: Saving and loading Bitmaps from internal storage.
*   **Day 9**: Basic Image Processing (Resizing and Cropping).
*   **Day 10**: Reviewing code and fixing UI layout issues.

### Week 3: SAM2 Integration
*   **Day 11**: Adding ONNX Runtime dependencies to `build.gradle`.
*   **Day 12**: Downloading SAM2 ONNX models and placing them in `assets`.
*   **Day 13**: Writing the `SAM2Inference` wrapper class.
*   **Day 14**: Converting Bitmaps to Tensors for model input.
*   **Day 15**: Running the Encoder and handling embeddings.

### Week 4: Results & Refinement
*   **Day 16**: Implementing the Decoder with a point prompt.
*   **Day 17**: Converting the output mask back to a Bitmap.
*   **Day 18**: Creating the "Overlay" view to show the mask on the leaf.
*   **Day 19**: Implementing the Area Calculation algorithm.
*   **Day 20**: Final UI polish and basic error handling.

---

## 4. Resource Links
*   **SAM2 Model Repository**: [Meta Segment Anything 2](https://github.com/facebookresearch/segment-anything-2)
*   **Android SAM2 Example**: [shubham0204/Segment-Anything-Android](https://github.com/shubham0204/Segment-Anything-Android)
*   **ONNX Runtime Mobile**: [ONNX Runtime Documentation](https://onnxruntime.ai/docs/tutorials/mobile/)

---

## 5. Future Impact
While this POC focuses on crop disease, the same architecture can be adapted for:
*   **Rural Healthcare**: Segmenting skin lesions for remote diagnosis.
*   **Water Management**: Measuring water levels in small village ponds from drone imagery.
*   **Infrastructure**: Identifying road damage or cracks in rural buildings.

**Prepared by**: Manus AI
**Date**: January 09, 2026

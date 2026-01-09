# Kisan-Drishti: Implementation Roadmap (1-Hour Daily Sessions) - Updated

This roadmap is designed for a beginner with basic coding understanding, focusing on achievable tasks within a 1-hour daily screen time limit. Each session builds upon the previous one, ensuring steady progress. This updated roadmap incorporates the strategy for data collection and future fine-tuning.

## Phase 1: Android Studio Setup & Basic App (Days 1-5)

| Day | Task Description | Estimated Time | Learning Focus |
|---|---|---|---|
| **Day 1** | **Install Android Studio & SDK**: Download and install Android Studio. Ensure all necessary SDK components are installed. Create a new basic "Hello World" project to verify the setup. | 1 hour | Android Studio IDE, Project Structure, Running an App |
| **Day 2** | **Explore basic UI elements**: Learn about `TextView`, `ImageView`, `Button`. Add these to the `activity_main.xml` layout. | 1 hour | XML Layouts, Basic UI Components |
| **Day 3** | **Kotlin Basics (Variables, Functions)**: Understand basic Kotlin syntax. Create simple functions to change text on a `TextView` when a `Button` is clicked. | 1 hour | Kotlin Syntax, Event Handling |
| **Day 4** | **Camera Permissions**: Implement code to request camera permissions from the user. | 1 hour | Android Permissions, Manifest File |
| **Day 5** | **Display Image from Gallery**: Allow the user to pick an image from the device gallery and display it in an `ImageView`. | 1 hour | Intent, Gallery Access |

## Phase 2: Camera Integration & Image Handling (Days 6-10)

| Day | Task Description | Estimated Time | Learning Focus |
|---|---|---|---|
| **Day 6** | **Integrate CameraX (Basic Capture)**: Set up CameraX to display a camera preview. | 1 hour | CameraX API, Lifecycle Management |
| **Day 7** | **Capture Photo**: Implement functionality to capture a photo using CameraX and save it temporarily. | 1 hour | Image Capture, File Storage |
| **Day 8** | **Display Captured Photo**: Display the photo captured by the camera in an `ImageView`. | 1 hour | Bitmap Handling, UI Updates |
| **Day 9** | **Image Resizing/Scaling**: Implement basic image resizing to prepare for model input. | 1 hour | Image Manipulation, Aspect Ratios |
| **Day 10** | **Review & Refactor**: Review code from previous days, refactor for clarity and efficiency. | 1 hour | Code Quality, Best Practices |

## Phase 3: SAM2 Model Integration (Days 11-15)

| Day | Task Description | Estimated Time | Learning Focus |
|---|---|---|---|
| **Day 11** | **Add ONNX Runtime Dependency**: Add the ONNX Runtime library to the `build.gradle` file. | 1 hour | Gradle Dependencies, External Libraries |
| **Day 12** | **Download SAM2 Models**: Download the `*_encoder.onnx` and `*_decoder.onnx` models (e.g., `sam2_hiera_small_encoder.onnx`, `sam2_hiera_small_decoder.onnx`) and place them in the `app/src/main/assets` folder. | 1 hour | Asset Management, Model Files |
| **Day 13** | **Load SAM2 Models**: Write code to load the SAM2 encoder and decoder models using ONNX Runtime. | 1 hour | ONNX Runtime API, Model Loading |
| **Day 14** | **Prepare Model Input**: Convert the captured image (Bitmap) into the required input format for the SAM2 encoder (e.g., `Tensor`). | 1 hour | Tensor Operations, Data Conversion |
| **Day 15** | **Run SAM2 Encoder Inference**: Execute the SAM2 encoder model with the prepared input and retrieve the image embeddings. | 1 hour | Model Inference, Asynchronous Tasks |

## Phase 4: Segmentation & Post-processing (Days 16-20)

| Day | Task Description | Estimated Time | Learning Focus |
|---|---|---|---|
| **Day 16** | **Prepare Decoder Input (Prompt)**: Implement user interaction to tap on the diseased area, generating a point prompt for the SAM2 decoder. | 1 hour | User Input, Coordinate Systems |
| **Day 17** | **Run SAM2 Decoder Inference**: Execute the SAM2 decoder model with image embeddings and the user-generated prompt to get the segmentation mask. | 1 hour | Model Inference, Output Interpretation |
| **Day 18** | **Process Segmentation Mask**: Convert the raw mask output into a usable format (e.g., a Bitmap). | 1 hour | Image Processing, Mask Manipulation |
| **Day 19** | **Overlay Mask on Image**: Overlay the generated segmentation mask onto the original image for visual feedback. | 1 hour | Canvas Drawing, Bitmap Compositing |
| **Day 20** | **Calculate Diseased Area**: Implement a basic algorithm to count segmented pixels and estimate the diseased area. | 1 hour | Pixel Manipulation, Basic Geometry |

## Phase 5: UI Refinements & Data Collection for Fine-Tuning (Days 21-25)

| Day | Task Description | Estimated Time | Learning Focus |
|---|---|---|---|
| **Day 21** | **Display Results**: Present the segmented image and the calculated area clearly on the UI. | 1 hour | UI Layouts, Data Display |
| **Day 22** | **User Validation & Save Data**: Add buttons for "Accept Segmentation" and "Refine/Discard". If accepted, save the original image and the generated mask (as a separate file or embedded in metadata) to a designated folder for future fine-tuning. | 1 hour | Data Persistence, User Feedback Loops |
| **Day 23** | **Error Handling**: Add basic error handling for camera issues, model loading failures, etc. | 1 hour | Exception Handling, Robustness |
| **Day 24** | **Basic Documentation**: Start documenting the code and the app's functionality. | 1 hour | Code Comments, README |
| **Day 25** | **Final Review & Testing**: Test the app thoroughly, fix any remaining bugs, and prepare for presentation. | 1 hour | Quality Assurance, Deployment Prep |

## Beyond the POC: Iterative Fine-Tuning

After completing the initial 25-day POC, you will have a functional app that collects valuable annotated data. This data can then be used for:

*   **Fine-tuning SAM2**: Once you have collected 100-200 high-quality image-mask pairs, you can use them to fine-tune the SAM2 model. This process will make the model more accurate and robust for specific crop diseases in your local context. This step would typically involve a Python environment and potentially a GPU, and could be done periodically.
*   **Model Update**: The fine-tuned SAM2 model can then be integrated into an updated version of the Kisan-Drishti app, improving its performance and reducing the need for manual prompting.

**Note**: This roadmap is a guideline. The actual time taken for each task may vary based on the individual's learning pace and prior experience. It's crucial to focus on understanding each step rather than rushing through it. The 1-hour daily limit encourages focused learning and prevents burnout.

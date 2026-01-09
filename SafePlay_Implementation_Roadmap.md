# SafePlay Community: Implementation Roadmap (1-Hour Daily Sessions)

This roadmap is designed for a beginner with basic coding understanding, focusing on achievable tasks within a 1-hour daily screen time limit. Each session builds upon the previous one, ensuring steady progress. This roadmap outlines the development of the "SafePlay Community" POC.

## Phase 1: Android Studio Setup & Basic UI (Days 1-5)

| Day | Task Description | Estimated Time | Learning Focus |
|---|---|---|---|
| **Day 1** | **Install Android Studio & SDK**: Download and install Android Studio. Ensure all necessary SDK components are installed. Create a new basic "Hello World" project to verify the setup. | 1 hour | Android Studio IDE, Project Structure, Running an App |
| **Day 2** | **Explore basic UI elements**: Learn about `TextView`, `ImageView`, `Button`. Add these to the `activity_main.xml` layout. | 1 hour | XML Layouts, Basic UI Components |
| **Day 3** | **Kotlin Basics (Variables, Functions)**: Understand basic Kotlin syntax. Create simple functions to change text on a `TextView` when a `Button` is clicked. | 1 hour | Kotlin Syntax, Event Handling |
| **Day 4** | **Camera Permissions**: Implement code to request camera permissions from the user. | 1 hour | Android Permissions, Manifest File |
| **Day 5** | **Basic Layout for Live Feed**: Create a simple UI layout to display a video feed (e.g., using a `SurfaceView` or `TextureView` placeholder). | 1 hour | UI Layouts, Video Placeholders |

## Phase 2: Camera Integration & Video Handling (Days 6-10)

| Day | Task Description | Estimated Time | Learning Focus |
|---|---|---|---|
| **Day 6** | **Integrate CameraX (Basic Preview)**: Set up CameraX to display a camera preview on the UI. (For POC, we might simulate a CCTV feed with the device camera). | 1 hour | CameraX API, Lifecycle Management |
| **Day 7** | **Capture Still Frames**: Implement functionality to capture still frames from the camera preview. | 1 hour | Image Capture, Bitmap Handling |
| **Day 8** | **Display Captured Frame**: Display the captured still frame in an `ImageView`. | 1 hour | Bitmap Handling, UI Updates |
| **Day 9** | **Image Resizing/Scaling**: Implement basic image resizing to prepare frames for SAM2 model input. | 1 hour | Image Manipulation, Aspect Ratios |
| **Day 10** | **Review & Refactor**: Review code from previous days, refactor for clarity and efficiency. | 1 hour | Code Quality, Best Practices |

## Phase 3: SAM2 Model Integration (Days 11-15)

| Day | Task Description | Estimated Time | Learning Focus |
|---|---|---|---|
| **Day 11** | **Add ONNX Runtime Dependency**: Add the ONNX Runtime library to the `build.gradle` file. | 1 hour | Gradle Dependencies, External Libraries |
| **Day 12** | **Download SAM2 Models**: Download the `*_encoder.onnx` and `*_decoder.onnx` models (e.g., `sam2_hiera_small_encoder.onnx`, `sam2_hiera_small_decoder.onnx`) and place them in the `app/src/main/assets` folder. | 1 hour | Asset Management, Model Files |
| **Day 13** | **Load SAM2 Models**: Write code to load the SAM2 encoder and decoder models using ONNX Runtime. | 1 hour | ONNX Runtime API, Model Loading |
| **Day 14** | **Prepare Model Input**: Convert a captured frame (Bitmap) into the required input format for the SAM2 encoder (e.g., `Tensor`). | 1 hour | Tensor Operations, Data Conversion |
| **Day 15** | **Run SAM2 Encoder Inference**: Execute the SAM2 encoder model with the prepared input and retrieve the image embeddings. | 1 hour | Model Inference, Asynchronous Tasks |

## Phase 4: Segmentation & Tracking (Days 16-20)

| Day | Task Description | Estimated Time | Learning Focus |
|---|---|---|---|
| **Day 16** | **Implement Child Tagging (Point Prompt)**: Allow the user to tap on a child in a still frame to generate a point prompt for the SAM2 decoder. | 1 hour | User Input, Coordinate Systems |
| **Day 17** | **Run SAM2 Decoder Inference**: Execute the SAM2 decoder model with image embeddings and the user-generated prompt to get the initial segmentation mask for the child. | 1 hour | Model Inference, Output Interpretation |
| **Day 18** | **Process Segmentation Mask**: Convert the raw mask output into a usable format (e.g., a Bitmap) and overlay it on the original frame. | 1 hour | Image Processing, Mask Manipulation |
| **Day 19** | **Basic Object Tracking (Placeholder)**: Implement a simple method to maintain the child's bounding box across a few subsequent frames (e.g., using the centroid of the previous mask). This will be a simplified tracking for POC. | 1 hour | Basic Tracking Logic, Frame-to-Frame Consistency |
| **Day 20** | **Define Safe Zones (UI)**: Implement a UI element (e.g., drawing a rectangle) for parents to define a "safe zone" on the live camera feed. | 1 hour | UI Drawing, Geometric Shapes |

## Phase 5: Alerts, Privacy & Refinements (Days 21-25)

| Day | Task Description | Estimated Time | Learning Focus |
|---|---|---|---|
| **Day 21** | **Safe Zone Monitoring Logic**: Implement logic to check if the tracked child's position is within the defined safe zone. | 1 hour | Conditional Logic, Geofencing Concepts |
| **Day 22** | **Proximity Alert Logic (Basic)**: Implement basic logic to detect if *any* other segmented object (person) is too close to the tracked child for a short duration. (Full person detection and recognition is advanced and out of scope for POC). | 1 hour | Proximity Calculation, Simple Heuristics |
| **Day 23** | **Notification System**: Trigger a simple toast message or local notification when a safe zone violation or proximity alert occurs. | 1 hour | Android Notifications, User Feedback |
| **Day 24** | **Basic Privacy Controls (Placeholder)**: Implement a toggle or simple setting to enable/disable tracking for a child. Emphasize the importance of data privacy. | 1 hour | Settings UI, Privacy Considerations |
| **Day 25** | **Final Review & Testing**: Test the app thoroughly, fix any remaining bugs, and prepare for presentation. | 1 hour | Quality Assurance, Deployment Prep |

**Note**: This roadmap is a guideline. The actual time taken for each task may vary based on the individual's learning pace and prior experience. It's crucial to focus on understanding each step rather than rushing through it. The 1-hour daily limit encourages focused learning and prevents burnout. For a full production system, more robust tracking algorithms, person re-identification, and secure backend integration would be required.

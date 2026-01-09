# SafePlay Community: App Architecture Design

## 1. Core Features
Based on the "SafePlay Community" concept, the app will focus on the following core features:
*   **Live Camera Feed Integration**: Display live video streams from designated community cameras (e.g., playground cameras).
*   **Child Registration & Tagging**: Parents can register their children within the app, optionally uploading a photo for identification. Using SAM2, parents can "tag" their child in a live feed or a captured image to initiate tracking.
*   **Safe Zone Definition**: Parents can define virtual "safe zones" within the camera view (e.g., the playground area).
*   **Real-time Child Tracking (SAM2)**: Utilize SAM2 to segment and track the registered child within the camera feed. This involves continuously identifying the child and their location.
*   **Proximity Alerts**: Generate alerts if:
    *   A child leaves a defined safe zone.
    *   An unrecognized adult (not a registered parent/guardian) enters a child's immediate proximity for an extended period.
*   **Activity Logging**: Record child's presence and movement within the safe zone.
*   **Privacy Controls**: Robust privacy settings allowing parents to control who can view their child's activity and when.

## 2. Architectural Components
The app will consist of the following main components:
*   **User Interface (UI)**: Developed using Kotlin and Jetpack Compose. This will include live video display, safe zone drawing tools, child registration forms, alert notifications, and privacy settings.
*   **Camera Stream Module**: Handles integration with community CCTV systems (e.g., RTSP/ONVIF protocols) to receive live video feeds. This might involve a backend service or direct device-to-camera communication (if allowed by infrastructure).
*   **Image Preprocessing Module**: Prepares video frames for SAM2 inference (resizing, normalization).
*   **SAM2 Inference Module**: Integrates the ONNX runtime for executing the SAM2 model on-device (or on a local community server). This module will load the pre-trained SAM2 encoder and decoder models.
*   **Object Tracking Module**: Uses SAM2's segmentation output to maintain a persistent identity and track the movement of registered children across frames.
*   **Geofencing & Alerting Module**: Monitors child positions relative to defined safe zones and triggers alerts based on predefined rules (e.g., leaving zone, unknown proximity).
*   **User & Child Database**: Securely stores registered child profiles, parent information, and privacy settings. This would likely be a local SQLite database or a secure cloud-based solution.
*   **Notification Service**: Sends real-time alerts to parents (e.g., push notifications).

## 3. Data Flow
1.  **Video Stream Acquisition**: The Camera Stream Module receives live video frames from community cameras.
2.  **Frame Preprocessing**: Each video frame is preprocessed and sent to the SAM2 Inference Module.
3.  **Child Tagging (Initial)**: Parents use the UI to select their child in a frame, providing a prompt for SAM2 to generate an initial segmentation mask for that child.
4.  **SAM2 Inference & Tracking**: SAM2 segments the child in the current frame. The Object Tracking Module then uses this segmentation to track the child across subsequent frames, updating their position.
5.  **Safe Zone Monitoring**: The Geofencing & Alerting Module continuously checks the child's tracked position against defined safe zones.
6.  **Proximity Detection**: The Object Tracking Module also identifies other segmented objects (people) and their proximity to tracked children. If an unrecognized person is too close for too long, an alert is triggered.
7.  **Alert Generation**: If a rule is violated (e.g., child leaves safe zone, proximity alert), the Notification Service sends an alert to the parent.
8.  **UI Update**: The live video feed in the app displays tracked children, safe zones, and any active alerts.

# Lost & Found Application

An Android application developed in Java designed to help users report, track, and manage lost and found items efficiently.

---

## 📱 Features

- **Report Management**: Create reports for items that are either **Lost** or **Found**.
- **Photo Capture**: Take photos of items directly using the device camera (`MediaStore.ACTION_IMAGE_CAPTURE`) via the modern `ActivityResultLauncher` API.
- **Detailed View**: View comprehensive details of each report including item name, report type, description, location, contact info, timestamp, and photo.
- **Local Persistence**: Stores report data securely using an embedded **SQLite Database** (`SQLiteOpenHelper`).
- **Modern UI / UX**: Clean, responsive interface featuring Material Design components and Edge-to-Edge support.

---

## 🛠️ Tech Stack

- **Language**: Java
- **Architecture & Framework**: Android SDK, Activity KTX, AppCompat
- **Database**: SQLite
- **UI Components**: Material Design Components (`com.google.android.material`), ConstraintLayout, ListView / Custom Adapters
- **Min SDK**: 24 (Android 7.0+)
- **Compile/Target SDK**: 37

---

## 📂 Project Structure

```text
com.mobappdev.lostfoundapplication/
├── MainActivity.java        # Displays the list of all reports
├── AddReportActivity.java   # Form to create new lost/found reports + Camera capture
├── ReportDetailActivity.java# Displays full details of a specific report
├── Report.java              # Data model representing a report item
├── ReportAdapter.java       # Custom adapter for rendering report list items
└── DatabaseHelper.java      # SQLite database handler (CRUD operations)
```

---

## 🚀 Getting Started

1. Clone the repository:
   ```bash
   git clone https://github.com/Putri-mahardika/Lost-and-found-application.git
   ```
2. Open the project in **Android Studio**.
3. Sync project with Gradle files.
4. Run the app on an Android Emulator or physical device (API 24+).

---

## 📄 License

This project is developed for academic / mobile application development assignment purposes.

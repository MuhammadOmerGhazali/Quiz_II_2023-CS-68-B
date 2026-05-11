# Complaint Registration App

A complete Android application for managing student complaints with Firebase Firestore integration.

## Features

### 1. Splash Screen
- Displays app name for 2 seconds before navigating to main screen
- Clean, professional design

### 2. Complaint Registration Form
The app provides a comprehensive form with the following fields:
- **Student Name** (EditText)
- **Roll Number** (EditText)
- **Complaint Title** (EditText)
- **Complaint Category** (Spinner/Dropdown)
- **Priority Level** (Spinner/Dropdown)
- **Complaint Description** (Multi-line EditText)

### 3. Complaint Categories
The app includes 8 predefined categories:
- **IT** - Internet, computer lab, software, or system issues
- **Library** - Book, card, seating, or library service issues
- **Transport** - Bus, route, timing, or driver-related issues
- **Hostel** - Room, cleanliness, water, or maintenance issues
- **Accounts** - Fee, challan, payment, or account issues
- **Examination** - Roll number slip, marks, result, or exam-related issues
- **Cafeteria** - Food quality, pricing, or service issues
- **Administration** - General administrative complaints

### 4. Priority Levels
Four priority levels with color coding:
- **Low** (Green) - Complaint is not urgent
- **Medium** (Yellow) - Complaint needs normal attention
- **High** (Orange) - Complaint should be handled quickly
- **Urgent** (Red) - Complaint requires immediate action

### 5. Complaint List Screen
- Displays all complaints in a RecyclerView
- Shows latest complaints first (sorted by creation date)
- Each card displays:
  - Complaint Title
  - Student Name
  - Roll Number
  - Category
  - Priority (with color coding)
- Empty state message when no complaints exist
- Floating Action Button to add new complaints

### 6. Complaint Detail Screen
When clicking on any complaint, a detailed view shows:
- Complete complaint information
- Student details (Name, Roll Number)
- Complaint category
- Priority level (color-coded)
- Complaint description
- Status (Pending by default)
- Creation date and time (formatted)
- Back button to return to list

### 7. Firebase Integration
- Real-time data synchronization with Firestore
- Automatic updates when new complaints are added
- Secure data storage
- Timestamp tracking for each complaint

## Technical Implementation

### Technologies Used
- **Language**: Kotlin
- **UI**: XML Layouts (Traditional Android Views)
- **Database**: Firebase Firestore
- **Architecture**: MVVM-ready structure
- **View Binding**: Enabled for type-safe view access

### Key Components
1. **SplashActivity** - Entry point with app branding
2. **MainActivity** - Displays complaint list with RecyclerView
3. **ComplaintRegistrationActivity** - Form for submitting complaints
4. **ComplaintDetailActivity** - Shows full complaint details
5. **ComplaintAdapter** - RecyclerView adapter with click handling
6. **Complaint** - Data class for complaint model

### Firebase Setup
The app uses Firebase Firestore with the following structure:
```
complaints (collection)
  └── [document_id]
      ├── studentName: String
      ├── rollNumber: String
      ├── title: String
      ├── category: String
      ├── priority: String
      ├── description: String
      ├── status: String (default: "Pending")
      └── createdAt: Timestamp
```

## Setup Instructions

1. **Clone the repository**
2. **Add Firebase to your project**:
   - Go to [Firebase Console](https://console.firebase.google.com/)
   - Create a new project or use existing one
   - Add an Android app with package name: `com.example.activity2`
   - Download `google-services.json` and place it in the `app/` directory
3. **Enable Firestore**:
   - In Firebase Console, go to Firestore Database
   - Create database in test mode (or production mode with proper rules)
4. **Build and run** the app on an Android device or emulator

## Firestore Security Rules (Recommended)
```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    match /complaints/{complaint} {
      allow read, write: if true; // For testing only
      // For production, add proper authentication rules
    }
  }
}
```

## App Permissions
- **INTERNET** - Required for Firebase connectivity

## Minimum Requirements
- Android SDK 24 (Android 7.0)
- Target SDK 35
- Kotlin 1.9+
- Gradle 8.0+

## Project Structure
```
app/src/main/
├── java/com/example/activity2/
│   ├── Complaint.kt
│   ├── ComplaintAdapter.kt
│   ├── ComplaintDetailActivity.kt
│   ├── ComplaintRegistrationActivity.kt
│   ├── MainActivity.kt
│   └── SplashActivity.kt
├── res/
│   ├── layout/
│   │   ├── activity_splash.xml
│   │   ├── activity_main.xml
│   │   ├── activity_complaint_registration.xml
│   │   ├── activity_complaint_detail.xml
│   │   └── item_complaint.xml
│   └── values/
│       ├── strings.xml
│       ├── colors.xml
│       └── themes.xml
└── AndroidManifest.xml
```

## Features Implemented
✅ Splash Screen with app name  
✅ Complaint registration form with validation  
✅ 8 complaint categories  
✅ 4 priority levels with color coding  
✅ Firebase Firestore integration  
✅ Real-time complaint list  
✅ RecyclerView with custom adapter  
✅ Complaint detail screen  
✅ Date/time formatting  
✅ Empty state handling  
✅ Form validation  
✅ Success messages  
✅ Automatic form clearing after submission  

## Future Enhancements
- User authentication
- Admin panel for managing complaints
- Status update functionality
- Push notifications
- Search and filter options
- Complaint resolution tracking
- Image attachment support
- Export complaints to PDF

## License
This project is created for educational purposes.

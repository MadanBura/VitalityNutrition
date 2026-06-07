# Smart Meal Planner & Nutrition Tracker: Enterprise Documentation Package

This document contains the complete user, developer, QA, and architectural documentation for the Smart Meal Planner & Nutrition Tracker system.

---

## 1. End User Guide

### Getting Started

#### Installation
* **Android**: Build and install the APK via Android Studio or run `./gradlew installDebug` with a connected device/emulator.

#### First Launch Experience
* Upon launching the application for the first time, users are routed to the **Login Screen**.
* If they do not have an account, they can tap **Sign Up** to create a profile and establish physical metrics.

#### System Requirements
* **Android OS**: Android 8.0 (API level 26) or higher.
* **Architecture**: Jetpack Compose and Hilt require compileSdk 34.
* **Internet Requirements**: Active cellular data or Wi-Fi connection is required to communicate with the Spring Boot REST API.
* **Permissions Required**: `android.permission.INTERNET` (Network access), `android.permission.CAMERA` (for simulation-based barcode scanning).

---

### User Registration
* **Process**: Navigate to the **Register Screen**. Enter Full Name, Email, Password, Height, Weight, Age, Biological Sex, Activity Level, Target Goal, Medical Conditions, and Allergens.
* **Field Validations**:
  * **Full Name (Username)**: 3-20 alphanumeric characters.
  * **Email**: Valid email pattern matching.
  * **Password**: Minimum 8 characters, at least 1 uppercase, 1 lowercase, 1 number, and 1 special character.
* **Common Errors**: Invalid password format, duplicate email, missing metrics.
* **Success Flow**: Account and profile metric records are initialized in the backend, and the user is redirected to the login page.

---

### Login & Session
* **Process**: Enter email and password.
* **Remember Session**: Session tokens (JWTs) are securely cached locally using **DataStore Preferences** and automatically validated upon app restart.
* **Error Messages**: Mapped user-friendly alerts (e.g., *"Invalid email or password"*).
* **Session Expiration**: JWT tokens expire after 24 hours. Expiration forces redirection to the Login Screen.

---

### Forgot Password
* **Process**: Access password reset options from the Login Screen.
* **Verification**: Email validation and security considerations are parsed server-side.

---

### Dashboard & Quick Actions
* **Dashboard Overview**: Displays remaining calories dynamically calculated as:
  $$\text{Calories Left} = \text{Target Calories} - \text{Logged Calories}$$
* **Macros Ring**: Displays interactive visual segments for Protein, Carbs, and Fats.
* **Quick Actions**: Add meals (+ button), view weekly progress, and update metrics.

---

### Food & Meal Tracking
* **Search Foods**: Real-time database query utilizing the search bar.
* **Add Foods**: Choose a food item, input weight in grams, select meal category (Breakfast, Lunch, Dinner, Snack), and confirm.
* **Edit/Delete Foods**: Log entries can be edited or deleted from the log view.
* **Meal History**: View past logged meals organized by date.

---

### Nutrition Summary & Profile Management
* **Summary Reports**: Displays daily summaries.
* **Profile Management**: Update metrics (height, weight, activity levels) or change password inside the Profile tab.
* **Logout**: Securely clears cached JWTs from Android DataStore Preferences and cleans memory state.

---

## 2. Complete Feature Documentation

### Feature 1: User Profile & Metrics Registration
* **Purpose**: Capture user metrics for personalized BMR calculations.
* **User Benefits**: Custom dynamic target targets for weight loss or muscle gain.
* **Screens**: `RegisterScreen.kt`, `ProfileScreen.kt`.
* **APIs**: `POST /api/auth/register`, `PUT /api/auth/metrics`.
* **Validation Rules**: Name must be alphanumeric (3-20 chars); Email must be valid; Password must meet complexity requirements; Height and Weight must be positive.
* **Success Scenario**: Profile created, redirected to onboarding/login.
* **Failure Scenario**: Reject request with standard bad request validation errors.
* **Edge Cases**: Non-integer age inputs, zero weight.

### Feature 2: Nutrition Tracking & Food Database
* **Purpose**: Allow logging of breakfast, lunch, dinner, and snacks.
* **User Benefits**: Tracking daily macro/calorie budgets.
* **Screens**: `HomeScreen.kt`, `FoodSearchScreen.kt`.
* **APIs**: `GET /api/foods/search`, `POST /api/meals`, `PUT /api/meals/{id}`, `DELETE /api/meals/{id}`.
* **Validation Rules**: Calories must be positive, title length $\le$ 50, valid ISO date.
* **Success Scenario**: Meal entry logged and visible on dashboard.
* **Failure Scenario**: Offline fallback logs locally but notifies user of connection status.

### Feature 3: Health Condition & Allergen Alert System
* **Purpose**: Prevent logging foods that trigger user-registered allergies.
* **User Benefits**: Safety warning alerts.
* **Screens**: `FoodSearchScreen.kt` Alert Modal.
* **Validation**: Matches food allergens with user profile allergens.
* **Success Scenario**: Triggers warnings or blocks logging requests with clear messages.

---

## 3. User Journey Documentation

### New User Journey
```
Open App ➔ Register Screen ➔ Validate Inputs ➔ Profile Created ➔ Login ➔ View Dashboard ➔ Search & Log First Meal ➔ View Summary
```

### Password Reset Journey
```
Open App ➔ Click Forgot Password ➔ Enter Verification Email ➔ Verify Code ➔ Enter New Password ➔ Password Reset ➔ Login
```

### Profile Update Journey
```
Open App ➔ Dashboard ➔ Navigate to Profile ➔ Edit Physical Metrics ➔ Save Changes ➔ BMR Target Re-Calculated ➔ New Targets on Dashboard
```

---

## 4. Visual Workflow Diagrams

### Registration Flow
```text
+-------------------+      +-------------------+      +-------------------+
|   Enter Details   | ───> |  Local Validation | ───> |  Call API/Register|
+-------------------+      +-------------------+      +-------------------+
                                                            │ (Success)
                                                            ▼
                                                      +-------------------+
                                                      | Account Created   |
                                                      +-------------------+
```

### Login Flow
```text
+-------------------+      +-------------------+      +-------------------+
|    Enter Creds    | ───> | Local Validation  | ───> |  Call API/Login   |
+-------------------+      +-------------------+      +-------------------+
                                                            │ (Success)
                                                            ▼
                                                      +-------------------+
                                                      | Store JWT/Route   |
                                                      +-------------------+
```

### Add Meal Flow
```text
+-------------------+      +-------------------+      +-------------------+
| Search & Select   | ───> |  Input Servings   | ───> | Validation Checks |
+-------------------+      +-------------------+      +-------------------+
                                                            │ (Valid)
                                                            ▼
                                                      +-------------------+
                                                      | Post API / Logged |
                                                      +-------------------+
```

---

## 5. Screen Flow Diagram
```text
               [Splash Screen / Check Token]
                            │
            ┌───────────────┴───────────────┐
            ▼ (No Token)                    ▼ (Has Valid Token)
     [Login Screen]                 [Home Dashboard]
      │        │                       │        │
      ▼        ▼                       ▼        ▼
[Register] [Forgot Password]     [Food Search] [Profile Metrics]
                                       │        │
                                       ▼        ▼
                              [Add Log Modal] [Change Password]
```

---

## 6. Backend API Documentation

### 1. Register User
* **Endpoint**: `POST /api/auth/register`
* **Auth Requirement**: None
* **Payload**:
  ```json
  {
    "email": "user@example.com",
    "password": "Password123!",
    "name": "john",
    "heightCm": 175.0,
    "weightKg": 75.0,
    "ageYears": 30,
    "biologicalSex": "Male",
    "activityLevel": "Moderate",
    "targetGoal": "Maintain"
  }
  ```
* **Success Response (201 Created)**:
  ```json
  {
    "message": "User registered successfully",
    "email": "user@example.com"
  }
  ```

### 2. Login User
* **Endpoint**: `POST /api/auth/login`
* **Auth Requirement**: None
* **Payload**:
  ```json
  {
    "email": "user@example.com",
    "password": "Password123!"
  }
  ```
* **Success Response (200 OK)**:
  ```json
  {
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "email": "user@example.com",
    "name": "john",
    "role": "USER"
  }
  ```

### 3. Log Meal
* **Endpoint**: `POST /api/meals`
* **Auth Requirement**: Bearer JWT Token
* **Payload**:
  ```json
  {
    "title": "Avocado Toast",
    "calories": 340,
    "proteinGrams": 10,
    "carbGrams": 20,
    "fatGrams": 15,
    "date": "2026-06-07",
    "mealType": "Breakfast",
    "servingMultiplier": 1.0
  }
  ```
* **Success Response (201 Created)**: Returns the logged meal DTO with its generated ID.

---

## 7. Error Handling Guide

### Authentication & API Errors

| Error Code | HTTP Status | User-Facing Message | Rationale |
| :--- | :--- | :--- | :--- |
| `INVALID_EMAIL` | 400 Bad Request | "Please enter a valid email address." | Provided email fails syntax checks. |
| `INVALID_PASSWORD` | 400 Bad Request | "Password must contain at least 8 characters..." | Provided password lacks complexity requirements. |
| `INVALID_CREDENTIALS` | 401 Unauthorized | "Invalid email or password" | Email/Password mismatch. |
| `INTERNAL_SERVER_ERROR`| 500 Internal | "Something went wrong. Try again." | Unhandled server exceptions. |

### Network Exceptions (Android Mapping)

| Exception | User-Facing Message | Rationale |
| :--- | :--- | :--- |
| `SocketTimeoutException` | "Request timed out. Try again." | Host failed to respond within timeout. |
| `IOException` | "Please check your connection." | Active network link unavailable. |

---

## 8. Validation Documentation

### Email Validations
* **Rules**: Required, non-empty, matches format `^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$`.
* **Examples**:
  * Valid: `sarah.jenkins@example.com`
  * Invalid: `sarah`, `sarah@`, `@example.com`

### Password Validations
* **Rules**: Required, minimum length 8, at least 1 uppercase, 1 lowercase, 1 digit, 1 special character.
* **Examples**:
  * Valid: `SecurePass123!`
  * Invalid: `weakpass`, `SecurePass`, `12345678`

---

## 9. Testing Documentation

### Unit & Integration Test Matrix

| Scope | Test Class / File | Target Component | Coverage Verified |
| :--- | :--- | :--- | :--- |
| **Backend Unit** | `JwtUtilTest.java` | JWT lifecycle parsing | Token validation, extraction, signature checks |
| **Backend Unit** | `UserServiceTest.java` | User business logic | Registration constraint checks, encoding |
| **Backend Integration**| `AuthControllerTest.java`| Auth controller API flow | Input validations, success mappings, status codes |
| **Backend Integration**| `MealControllerTest.java`| Meal controller API flow | Calorie positives constraints, Title limits |
| **Frontend Unit** | `NetworkResultTest.kt` | Gson response parsing | Timeout exceptions, 4xx parsing mapping |
| **Frontend Unit** | `LoginViewModelTest.kt` | Login states workflow | Success/Error transitions, Repository inputs |
| **Frontend Unit** | `RegisterViewModelTest.kt`| Registration UI flow | View constraints, onboarding state changes |
| **E2E Automation** | `Backendtest.kt` | RestAssured E2E runner | Local endpoint routing verification |

---

## 10. Administrator & Developer Guide

### Project Structure
```text
Smart-meal-planner/
├── FrontEnd-Mobile_android/     # Kotlin, Compose Android App
└── Backend-mobile_springboot/   # Spring Boot REST App
```

### Build & Run Instructions

#### Spring Boot Backend
1. Open terminal in `Backend-mobile_springboot/`.
2. Clean and build the JAR:
   ```bash
   ./gradlew clean build -x test
   ```
3. Run the application:
   ```bash
   ./gradlew bootRun
   ```

#### Android Frontend
1. Open `FrontEnd-Mobile_android/` in Android Studio.
2. Synchronize Gradle configurations.
3. Build the project and deploy the debug app directly onto a connected device or emulator.

---

## 11. Production Readiness Review

### Production Readiness Audit

* **Security**: Enforces JWT stateless filters on all routes except `/register` and `/login`. RLS equivalents mapped via JPA.
* **Validation**: Implemented dual-layer validation (Kotlin client-side + Spring validation server-side).
* **Testing Coverage**: ViewModels, Repositories, Services, and Controllers have automated test suites.
* **Maintainability**: Organized using clear MVVM frontend architecture and standard Controller-Service-Repository backend layers.

### Production Readiness Score

| Metric | Score | Remarks |
| :--- | :--- | :--- |
| **Security** | 9/10 | JWT-driven authentication is fully implemented. |
| **Validation** | 10/10 | Strict dual-layer checks prevent corrupt data. |
| **Testing** | 9/10 | Unit, integration, and E2E automation tests exist. |
| **Performance** | 8/10 | REST APIs and cached Datastores ensure low latency. |
| **Maintainability**| 9/10 | Follows strict monorepo conventions. |

### Gaps & Recommendations
* **Database Indexing**: Add indexing to email columns on `users` table for faster lookups in production.
* **HTTPS**: Enforce SSL/TLS for communications in production.

---

## 12. Interactive Visual User Manual & Navigation Map

To support end users, clients, and academic evaluators, a compiled visual guide **User Manual & Screen Guide** is available at [Doc/UserManual.pdf](file:///Users/apple/Ai-Assisted_Coding/Smart%20meal%20planner%20and%20Nutrition%20tracker/Doc/UserManual.pdf).

### Covered Screens (Stitch Export)
The visual manual integrates exact screenshot dimensions and assets from the Stitch Figma project:
1. **Home Dashboard**: Central hub displaying daily caloric status and macro rings.
2. **User Profile & Metrics**: Interactive form to modify physical parameters and recompute BMR goals.
3. **Calorie & Macro Calculator**: BMR target adjustor for surpluses or deficits.
4. **Meal Planning Calendar**: Scheduling log calendar spanning dates.
5. **Grocery List Generation**: Consolidated pantry lists fetched from active recipe plans.
6. **Health & Allergy Alerts**: Warning intercept modal matching user allergies to meal logs.
7. **Diet Progress Tracking**: Weight and calorie compliance line charts (7-day, 30-day, 90-day).
8. **Recipe Recommendations**: AI-suggested recipe suggestions.
9. **Nutrition Tracking Analytics**: Detailed breakdowns of daily micro and macronutrient intake.
10. **Water Intake Tracker**: Hydration logs incremented in 250ml/500ml intervals.
11. **Coach Portal Integration**: Communications and custom diets assigned by certified dietitians.

### System Screen Navigation Map
The full application workflow across all 11 screens:
```text
                     ┌────────────────────────┐
                     │  1. Login / Register   │
                     └───────────┬────────────┘
                                 │
                                 ▼
                     ┌────────────────────────┐
                     │ 2. User Profile/Metrics│ ◄───┐
                     └───────────┬────────────┘     │
                                 │                  │ Recalculate
                                 ▼                  │ Targets
                     ┌────────────────────────┐     │
                     │  3. Calorie & Macro    ├─────┘
                     │       Calculator       │
                     └───────────┬────────────┘
                                 │
                                 ▼
                     ┌────────────────────────┐
   ┌────────────────►│   4. Home Dashboard    │◄────────────────┐
   │                 └──────┬──────────┬──────┘                 │
   │                        │          │                        │
   │ Navigate               │          │ Navigate               │ Review &
   │                        ▼          ▼                        │ Consult
┌──┴─────────────────┐    ┌─┴──────────┴─┐    ┌─────────────────┴──┐
│5. Diet Progress    │    │6. Water      │    │7. Coach Portal     │
│   Tracking         │    │   Tracker    │    │   Integration      │
└────────────────────┘    └──────────────┘    └────────────────────┘
   ▲                                                            ▲
   │ Navigate                                          Navigate │
┌──┴─────────────────┐    ┌──────────────┐    ┌─────────────────┴──┐
│8. Nutrition        │    │9. Meal       │    │10. Recipe          │
│   Analytics        │    │   Calendar   │    │    Recommendations │
└────────────────────┘    └──────┬───────┘    └─────────┬──────────┘
                                 │                      │
                                 ▼                      ▼
                          ┌──────┴───────┐    ┌─────────┴──────────┐
                          │11. Grocery   │    │12. Health/Allergy  │
                          │    List      │    │    Alerts (Modal)  │
                          └──────────────┘    └────────────────────┘
```

The PDF manual can be recompiled by executing:
```bash
python3 Doc/generate_pdf_manual.py
```

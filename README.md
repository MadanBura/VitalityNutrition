# Smart Meal Planner & Nutrition Tracker (Monorepo)

This repository is organized as a monorepo containing both the Android mobile frontend and the Spring Boot REST API backend.

---

## 📁 Project Folder Structure

```
Smart-meal-planner/ (Workspace Root)
 │
 ├── FrontEnd-Mobile_android/
 │   ├── app/                    # Android source code module (Jetpack Compose, Domain, Data layers)
 │   ├── build.gradle            # Root build Gradle script
 │   ├── settings.gradle         # Configured with include ':app'
 │   └── gradlew                 # Android Gradle wrapper
 │
 ├── Backend-mobile_springboot/
 │   ├── build.gradle            # Spring Boot Gradle dependencies
 │   ├── settings.gradle         # Spring Boot project name configuration
 │   ├── gradlew                 # Spring Boot Gradle wrapper
 │   └── src/main/
 │       ├── java/com/vitality/nutrition/
 │       │   ├── VitalityNutritionApplication.java  # Main application entry point
 │       │   ├── config/          # Spring Security, stateless JWT, and global CORS configurations
 │       │   ├── controller/      # REST API Controllers (Auth, Foods catalog, Meal logs)
 │       │   ├── dto/             # Data Transfer Objects (Authentication and logs inputs/outputs)
 │       │   ├── model/           # JPA entities (User, UserMetrics, FoodItem, MealLog)
 │       │   ├── repository/      # Spring Data JPA repositories (Users, Foods, Meals)
 │       │   └── service/         # Business logic layer (BMR target computations & catalogs)
 │       └── resources/
 │           └── application.yml  # MySQL connection & JWT credentials configuration
 │
 └── README.md                   # Reorganization layout and instruction manuals
```

---

## 🛠️ Step-by-Step Directory Migration Commands

To safely move the legacy standalone Android project structure to the monorepo frontend location, the following commands were used:

1. **Verify Git Status**:
   ```bash
   git status
   ```
   *Note: Because `android-app` was untracked in Git, standard filesystem operations were preferred to retain file contents cleanly.*

2. **Move Directory**:
   ```bash
   mv android-app FrontEnd-Mobile_android
   ```

3. **Verify Build Stability**:
   ```bash
   cd FrontEnd-Mobile_android
   ./gradlew compileDebugKotlin
   ```
   *Verification Result: **BUILD SUCCESSFUL**. The Android project compiled without any pathing or package errors.*

---

## ☕ Spring Boot Backend Architecture

### Core Tech Stack
* **Framework**: Spring Boot 3.3.0 & Spring Security 6
* **Java Version**: Java 17
* **Build System**: Gradle 8.5
* **Relational Store**: MySQL (JPA / Hibernate)
* **Auth Scheme**: Stateless JSON Web Tokens (JWT)

### REST API Definition

#### 1. Authentication (`/api/auth`)
* `POST /api/auth/register`: Signup a user and configure their target height, weight, activity profile, and allergens.
* `POST /api/auth/login`: Authenticate credentials, returning a signed JWT token.
* `GET /api/auth/profile`: Retrieve account details.
* `PUT /api/auth/metrics`: Edit physical metrics, recalculating metabolic values.

#### 2. Nutrition Catalog (`/api/foods`)
* `GET /api/foods/search?query={search_term}`: Search food nutrition profiles.
* `GET /api/foods/scan/{barcode}`: Fetch food items directly via scanned barcodes.

#### 3. Meal Logger (`/api/meals`)
* `GET /api/meals?date=yyyy-MM-dd`: View logged meals.
* `POST /api/meals`: Log a breakfast, lunch, dinner, or snack.
* `PUT /api/meals/{id}`: Modify logged item details.
* `DELETE /api/meals/{id}`: Remove logs.
* `GET /api/meals/summary?date=yyyy-MM-dd`: Fetch daily consumption totals compared against dynamic BMR targets.

---

## ⚙️ Importing & Running the Backend inside Spring Tool Suite (STS)

The Spring Boot backend is pre-configured to be runnable inside **Spring Tool Suite (STS)** out of the box with zero manual config:

1. Open **Spring Tool Suite (STS)**.
2. Select **File** -> **Import...**.
3. Choose **Gradle** -> **Existing Gradle Project** and click **Next**.
4. In the **Project root directory**, browse and select the `Backend-mobile_springboot` folder inside this workspace.
5. Click **Finish**. STS will automatically run the Gradle import task, resolve the Spring dependencies, and add the project to your Package Explorer.
6. Right-click the project, choose **Run As** -> **Spring Boot App**.

### Database Verification
Ensure you have MySQL running locally. The database named `smart_meal_planner` is automatically created and Hibernate is configured to create/update tables dynamically. You can customize port, username, and password inside [application.yml](file:///Users/apple/Ai-Assisted_Coding/Smart%20meal%20planner%20and%20Nutrition%20tracker/Backend-mobile_springboot/src/main/resources/application.yml).

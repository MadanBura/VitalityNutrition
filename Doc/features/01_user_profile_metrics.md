# Feature Specification: F01 — User Profile & Health Metric Registration

---

### 1. Purpose & Scope
Allow users to create and manage their profile, containing critical dietary, demographic, physical, and medical variables. This data forms the base-layer constraints and calculations used for meal plans, calorie tracking, and ingredient alerts.

---

### 2. Inputs & Parameters
* `userId` (UUID): Unique identifier of the user session.
* `dateOfBirth` (Date): User's birthday to determine age.
* `biologicalSex` (Enum): `MALE`, `FEMALE`.
* `heightCm` (Decimal): Height in centimeters.
* `weightKg` (Decimal): Weight in kilograms.
* `activityLevel` (Enum): `SEDENTARY`, `LIGHTLY_ACTIVE`, `MODERATELY_ACTIVE`, `VERY_ACTIVE`.
* `allergens` (Array of Strings): Allergens (e.g., `PEANUTS`, `GLUTEN`, `DAIRY`).
* `healthConditions` (Array of Strings): Medical conditions (e.g., `HYPERTENSION`, `DIABETES_T2`, `CELIAC`).
* `dietaryPreference` (Enum): `VEGAN`, `KETO`, `PALEO`, `MEDITERRANEAN`, `NONE`.

---

### 3. Outputs & Results
* Success: `HTTP 201 Created` / `HTTP 200 OK` with JSON user profile metadata.
* Derived metrics: TDEE, BMR, base caloric recommendations.
* Failure: Error array detailing missing or invalid inputs (e.g., negative weight value).

---

### 4. API Responsibilities
* **`POST /api/v1/profile`**: Set up a new user profile.
* **`GET /api/v1/profile`**: Retrieve profile details.
* **`PUT /api/v1/profile`**: Update profile metrics (e.g., weight change).
* **Payload Structure**:
  ```json
  {
    "dob": "1990-05-15",
    "sex": "FEMALE",
    "height": 165.5,
    "weight": 62.0,
    "activityLevel": "MODERATELY_ACTIVE",
    "allergens": ["PEANUTS", "SHELLFISH"],
    "healthConditions": ["HYPERTENSION"],
    "dietaryPreference": "MEDITERRANEAN"
  }
  ```

---

### 5. Integration Boundaries
* **Identity Provider**: Validates session authentication tokens.
* **Calorie Calculator (F03)**: Triggers macro/calorie re-calculation upon profile save.
* **Alert System (F07)**: Registers allergen tags to session filter list.

---

### 6. Error & Failure Scenarios
* **Boundary Validation Error**: Weight <= 0 or Height <= 0. Response: `HTTP 400 Bad Request` with message `"Invalid physical metric parameters."`
* **Conflict State**: User tries to specify `CELIAC` condition but has selected `NONE` for allergen safety tags. System automatically forces `GLUTEN` into the allergen list.
* **DB Connection Failure**: Profile save fails. Response: `HTTP 503 Service Unavailable` with retry-after header.

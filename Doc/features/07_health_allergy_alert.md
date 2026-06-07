# Feature Specification: F07 — Health Condition & Allergen Alert System

---

### 1. Purpose & Scope
This is the system's safety engine. It dynamically monitors and intersects recipe selections, database search queries, and daily tracking logs against the user's registered allergies and medical conditions. It generates hard blocks (allergens) and soft/informational alerts (hypertension/diabetes nutritional limits).

---

### 2. Guardrails Rules Matrix

| Threat Trigger | Action | Target Limit | UI/API Behavior |
| :--- | :--- | :--- | :--- |
| **Allergen Found** (e.g. Peanut in recipe) | **Block** | Absolute (0 presence allowed) | Fail API request. UI modal block. |
| **Gluten for Celiac Disease** | **Block** | Absolute (0 presence allowed) | Fail API request. UI modal block. |
| **Sodium for Hypertension** | **Alert** | > 1000mg sodium in single meal | Allow action. Display warning: *"High Sodium Alert: Exceeds 50% of your daily clinical budget (2300mg)."* |
| **Sugar for Diabetes T2** | **Alert** | > 15g sugar in single meal | Allow action. Display warning: *"High Sugar Alert: May cause blood glucose spike."* |

---

### 3. Inputs & Parameters
* `userId` (UUID): Target user.
* `ingredientsList` (Array of objects containing ingredient name, ID, and nutrient levels).
* `recipeId` (UUID, Optional): Target recipe being audited.

---

### 4. Outputs & Results
* **Audit Verdict**:
  * `isSafe` (Boolean): Master safety flag.
  * `alertLevel` (Enum): `NONE`, `WARNING` (soft alert), `BLOCKED` (hard allergen block).
  * `messages` (Array of Strings): Explanatory reasons (e.g., *"Contains peanuts"*).

---

### 5. API Responsibilities
* **`POST /api/v1/safety/audit`**: Synchronous audit endpoint.
* **Payload Request**:
  ```json
  {
    "recipeId": "e2bb368c-dfa2-4a0b-9df0-7c70311f9f25"
  }
  ```
* **Payload Response (Block Example)**:
  ```json
  {
    "isSafe": false,
    "alertLevel": "BLOCKED",
    "messages": ["Recipe contains 'Peanut Butter' which conflicts with your registered PEANUT allergy."]
  }
  ```

---

### 6. Error & Failure Scenarios
* **Missing Allergen Metadata**: If a food item lacks verified ingredient declarations, the system errs on the side of caution: it flags a warning: *"Unverified ingredient database record. Check package label."*
* **Bypass Attempt**: Script injection attempting to alter the HTTP response client-side. Mitigated by strict backend enforcement — the database transactions will reject writes if validation fails server-side.

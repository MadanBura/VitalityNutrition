# Feature Specification: F10 — Dietitian & Coach Portal Integration

---

### 1. Purpose & Scope
Facilitate secure, HIPAA-compliant collaboration between clients and certified coaches/dietitians. Allows the professional to review client logs, monitor nutrition goal compliance (target vs. actual), and directly add custom recipes and meal plans onto the client's planning calendar.

---

### 2. Security & Compliance Guardrails
* **HIPAA/GDPR Shielding**: Shared data must be explicitly authorized via client opt-in. Access tokens expire automatically after a set duration.
* **Audit Trail**: Every action performed by a dietitian on behalf of a user is logged (record creation, view events, changes).
* **Communication Channel Encryption**: WebRTC/Chat messaging between the coach and user must use End-to-End Encryption.

---

### 3. Inputs & Parameters
* `coachId` (UUID): Professional's account identifier.
* `clientId` (UUID): Standard user's identifier.
* `consentScope` (Enum): `READ_ONLY`, `COLLABORATIVE_WRITE`, `REVOKED`.

---

### 4. Outputs & Results
* Success: Authorized read/write context initialized.
* Custom recipes pushes or calendar overrides reflected on client view.

---

### 5. API Responsibilities
* **`POST /api/v1/portal/link`**: Request linkage authorization.
* **`GET /api/v1/portal/clients`**: List active clients for a coach.
* **`GET /api/v1/portal/client/{clientId}/dashboard`**: Coach view of client calories/macros.
* **`POST /api/v1/portal/client/{clientId}/calendar-override`**: Override calendar entry.
* **Payload Structure (Calendar override)**:
  ```json
  {
    "date": "2026-06-08",
    "mealType": "DINNER",
    "recipeId": "aa1d81bc-5692-4a0b-8df0-7c70311f9f25",
    "coachNote": "Focus on high-quality fat sources tonight."
  }
  ```

---

### 6. Error & Failure Scenarios
* **Consent Revocation Exception**: Dietitian attempts to access client data after client has toggled off authorization. Returns `HTTP 403 Forbidden` with error code `"CONSENT_REVOKED"`.
* **Credential Verification Failure**: Access is rejected if dietitian's state licensing status (e.g. NPI number validation) is marked as inactive or expired.

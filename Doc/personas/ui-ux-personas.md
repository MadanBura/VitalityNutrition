# Personas: UI/UX Designer Persona

---

### Name: Clara Delgado — Lead Product Designer
* **Focus**: User empathy, intuitive information architecture, clear warning feedback systems, and minimalist aesthetics.
* **Tools**: Figma, Adobe Creative Suite, Tailwind UI.

---

### Design System Requirements
* **Color Psychology**:
  * **Primary (Safe/Acceptable)**: Soft emerald green (`#10B981`) for balanced nutrients and active targets.
  * **Secondary (Informational Alerts)**: Amber/Gold (`#F59E0B`) for soft alerts (e.g., sodium warnings).
  * **Alerts (Safety Overrides)**: Crimson (`#EF4444`) for allergen blocks.
  * **Neutrals**: Crisp slate/gray spectrums (`#1F2937` to `#F9FAFB`) for borders and backgrounds.
* **Font Heirarchy**:
  * Header Font: *Outfit* (Geometric, clean).
  * Body/Numeric Font: *Inter* (High tabular legibility, monospace-aligned numbers to prevent alignment shifts in tracking tables).

---

### Key UI Features Design Mandates
1. **The portion slider (F02)**: Must provide instant, visual reactive scaling of calories and macronutrient rings when dragged.
2. **Allergen warning modal (F07)**: Must use a full-screen blurred glass overlay to force absolute focus, requiring the user to explicitly acknowledge the warning before continuing.
3. **Daily Hydration tracker (F09)**: Uses an interactive liquid physics glass widget that fills dynamically to gamify water logging.

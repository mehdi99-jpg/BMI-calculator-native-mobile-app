# BMI (IMC) Calculator

**Author:** HYNDI ELMEHDI  
**Paradigm:** Native Android Development (Java & XML Layouts)  

---

## 📱 Project Overview

This is an Android application that performs real-time **Body Mass Index (BMI / IMC)** calculation. The system takes the user's weight (in kilograms) and height (in meters or centimeters), calculates the BMI score, classifies the score into international categories, and displays a corresponding illustration representing their category.

It features:
1. **Adaptive Input Fields**: Two numeric inputs for Weight (kg) and Height (m/cm).
2. **Auto-Correction (Height Fallback)**: If the user inputs their height in centimeters (e.g. `175` instead of `1.75`), the app automatically detects this and divides the height by `100` to prevent math errors.
3. **Dynamic Classification**: Categorizes scores into five standardized tiers:
   * **Underweight (Maigre)**: $\text{BMI} < 18.5$
   * **Normal**: $18.5 \le \text{BMI} < 25.0$
   * **Overweight (Surpoids)**: $25.0 \le \text{BMI} < 30.0$
   * **Obese (Obèse)**: $30.0 \le \text{BMI} < 35.0$
   * **Severely Obese (Très Obèse)**: $\text{BMI} \ge 35.0$
4. **Visual Indicators**: Displays a customized illustrative graphic (`ImageView`) for each weight category to provide immediate visual feedback.

---

## 📸 App Preview

Here is a screenshot of the application running in the emulator displaying a calculated BMI:

![BMI Calculator App Preview](bmi_preview.png)

---

## 🛠️ Architectural Breakdown

The project follows a standard **Model-View-Controller (MVC)** architectural pattern:

```mermaid
flowchart TD
    %% Styling definitions
    classDef viewClass fill:#FFE0B2,stroke:#FB8C00,stroke-width:2px,color:#5D4037;
    classDef controllerClass fill:#E1BEE7,stroke:#8E24AA,stroke-width:2px,color:#4A148C;
    classDef modelClass fill:#C8E6C9,stroke:#388E3C,stroke-width:2px,color:#1B5E20;

    %% View Component Group
    subgraph View ["View (Layouts & Drawables)"]
        V["activity_main.xml"]:::viewClass
        I["Illustrations (maigre, normal, surpoids, obese, t_obese)"]:::viewClass
    end

    %% Controller Component Group
    subgraph Controller ["Controller (App Coordinator)"]
        C["MainActivity.java"]:::controllerClass
    end

    %% Model Component Group
    subgraph Model ["Model (State & Formulas)"]
        M["BMI Calculation Formula<br>Classification thresholds<br>Height validation check"]:::modelClass
    end

    %% Architectural Flow Arrows
    V -->|User input & Button click| C
    C -->|Updates UI labels & sets graphic resource| V
    C -->|Validates inputs & computes score| M
    M -->|Provides calculated index & category| C
```

*(If your editor does not have a Mermaid plugin installed, here is the text-based architecture model):*

```text
    +-------------------------------------------------------+
    |           VIEW: User Interface & Resources            |
    |  - activity_main.xml (Layout inputs & displays)       |
    |  - drawable/ (maigre, normal, surpoids, etc. images)  |
    +---------------------------+---------------------------+
                                |
                                | 1. User Inputs Weight/Height & Clicks button
                                v
    +---------------------------+---------------------------+
    |            CONTROLLER: MainActivity.java              |<---+
    |  - Binds UI inputs and display tags via ID            |    |
    |  - Sets click listeners to run computation logic       |    |
    |  - Feeds numeric values into calculation helper       |    |
    |  - Selects and renders the matching category graphic  |    |
    +---------------------------+---------------------------+    |
                                |                                |
                                | 2. Parses values & computes    | 3. Returns computed
                                v                                |    score & class
    +---------------------------+---------------------------+    |
    |            MODEL: Calculation & Math                  |----+
    |  - formula: BMI = weight / height^2                   |
    |  - auto-correct check: if height > 3.0, div by 100    |
    |  - tier criteria: matches score to categorization     |
    +-------------------------------------------------------+
```

---

## 📂 Project Structure & Key Files Explained

Below is the explanation of each key file in this project, written to serve as an educational study guide.

---

### 1. The Design Assets (Drawables)
**Files:** `res/drawable/maigre.png`, `res/drawable/normal.png`, `res/drawable/surpoids.png`, `res/drawable/obese.png`, `res/drawable/t_obese.png`

These graphic files are stored in the resources directory. The controller references their unique resource IDs (e.g., `R.drawable.normal`) to update the app's `ImageView` based on the calculation result.

---

### 2. The User Interface Layout (View)
**File:** [app/src/main/res/layout/activity_main.xml](file:///C:/Users/thinkpad/AndroidStudioProjects/BMICalculator/app/src/main/res/layout/activity_main.xml)

Uses a vertical `LinearLayout` aligning widgets linearly:
*   **Weight Input**: `EditText` labeled with `etWeight`, utilizing `android:inputType="numberDecimal"` to ensure floating point values can be processed.
*   **Height Input**: `EditText` labeled with `etHeight`, also accepting decimal inputs.
*   **Calculate Trigger**: `Button` labeled with `btnCalculateBMI`.
*   **Numeric Score**: `TextView` labeled with `tvBMIValue` displaying the numerical score (e.g., `BMI: 22.86`).
*   **Categorization Label**: `TextView` labeled with `tvBMICategory` showing the weight status.
*   **Illustration Frame**: `ImageView` labeled with `ivBMIGraphic` set to scale and render the corresponding drawable.

---

### 3. Controller & Application Logic (Java)
**File:** [app/src/main/java/net/bdcc/imcapp/MainActivity.java](file:///C:/Users/thinkpad/AndroidStudioProjects/BMICalculator/app/src/main/java/net/bdcc/imcapp/MainActivity.java)

Manages the core operational logic:
*   **Binding Views**: Grabs layout components via `findViewById()`.
*   **Validation Check**: Warns the user with a `Toast` popup if any fields are left blank.
*   **Height Fallback Check**:
    ```java
    if (height > 3.0) {
        height = height / 100.0;
    }
    ```
    This converts heights given in centimeters (like `175`) into meters (`1.75`) dynamically.
*   **Classification & Graphic Binding**: Performs the conditional check of the index and updates the category labels and drawable graphics using `ivBMIGraphic.setImageResource()`.

---

## 📈 Learnings & Skills Practiced
*   **UI Widget Binding**: Mapping EditText, Button, TextView, and ImageView fields.
*   **Drawable Resource Handling**: Programmatically swapping images in an `ImageView` using resource pointers.
*   **Defensive Programming**: Validating user inputs, handling math limits, and checking input ranges to prevent application crashes.
*   **Mathematical Operations**: Executing calculations and formatting output decimals (`String.format("BMI: %.2f", bmi)`).

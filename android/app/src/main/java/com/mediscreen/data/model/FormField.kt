package com.mediscreen.data.model

/**
 * Represents a form field for predictor input.
 */
data class FormField(
    val name: String,
    val label: String,
    val type: FieldType,
    val min: Float? = null,
    val max: Float? = null,
    val step: Float = 1f,
    val placeholder: String? = null,
    val unit: String? = null,
    val options: List<SelectOption>? = null
)

enum class FieldType {
    NUMBER,
    SELECT
}

data class SelectOption(
    val value: Int,
    val label: String
)

/**
 * Form field configurations for each disease.
 * Matches the formFields arrays from the React components.
 */
object FormFieldConfigs {

    val heartFields = listOf(
        FormField("age", "Age", FieldType.NUMBER, 20f, 100f, 1f, "55", "years"),
        FormField("sex", "Sex", FieldType.SELECT, options = listOf(
            SelectOption(0, "Female"),
            SelectOption(1, "Male")
        )),
        FormField("chest_pain_type", "Chest Pain Type", FieldType.SELECT, options = listOf(
            SelectOption(0, "Typical Angina"),
            SelectOption(1, "Atypical Angina"),
            SelectOption(2, "Non-anginal"),
            SelectOption(3, "Asymptomatic")
        )),
        FormField("resting_bp", "Resting Blood Pressure", FieldType.NUMBER, 80f, 200f, 1f, "130", "mm Hg"),
        FormField("cholesterol", "Cholesterol", FieldType.NUMBER, 100f, 600f, 1f, "250", "mg/dL"),
        FormField("fasting_blood_sugar", "Fasting Blood Sugar > 120 mg/dL", FieldType.SELECT, options = listOf(
            SelectOption(0, "No"),
            SelectOption(1, "Yes")
        )),
        FormField("resting_ecg", "Resting ECG", FieldType.SELECT, options = listOf(
            SelectOption(0, "Normal"),
            SelectOption(1, "ST-T Abnormality"),
            SelectOption(2, "LV Hypertrophy")
        )),
        FormField("max_heart_rate", "Max Heart Rate", FieldType.NUMBER, 60f, 220f, 1f, "150", "bpm"),
        FormField("exercise_angina", "Exercise Induced Angina", FieldType.SELECT, options = listOf(
            SelectOption(0, "No"),
            SelectOption(1, "Yes")
        )),
        FormField("st_depression", "ST Depression", FieldType.NUMBER, 0f, 10f, 0.1f, "1.0"),
        FormField("st_slope", "ST Slope", FieldType.SELECT, options = listOf(
            SelectOption(0, "Upsloping"),
            SelectOption(1, "Flat"),
            SelectOption(2, "Downsloping")
        )),
        FormField("num_vessels", "Major Vessels Colored", FieldType.SELECT, options = listOf(
            SelectOption(0, "0"),
            SelectOption(1, "1"),
            SelectOption(2, "2"),
            SelectOption(3, "3")
        )),
        FormField("thalassemia", "Thalassemia", FieldType.SELECT, options = listOf(
            SelectOption(1, "Normal"),
            SelectOption(2, "Fixed Defect"),
            SelectOption(3, "Reversible Defect")
        ))
    )

    val diabetesFields = listOf(
        FormField("pregnancies", "Pregnancies", FieldType.NUMBER, 0f, 20f, 1f, "0"),
        FormField("glucose", "Glucose", FieldType.NUMBER, 0f, 200f, 1f, "120", "mg/dL"),
        FormField("blood_pressure", "Blood Pressure", FieldType.NUMBER, 0f, 150f, 1f, "70", "mm Hg"),
        FormField("skin_thickness", "Skin Thickness", FieldType.NUMBER, 0f, 100f, 1f, "20", "mm"),
        FormField("insulin", "Insulin", FieldType.NUMBER, 0f, 900f, 1f, "80", "μU/mL"),
        FormField("bmi", "BMI", FieldType.NUMBER, 10f, 70f, 0.1f, "25.0", "kg/m²"),
        FormField("diabetes_pedigree", "Diabetes Pedigree Function", FieldType.NUMBER, 0f, 3f, 0.01f, "0.5"),
        FormField("age", "Age", FieldType.NUMBER, 18f, 100f, 1f, "30", "years")
    )

    val kidneyFields = listOf(
        FormField("age", "Age", FieldType.NUMBER, 1f, 100f, 1f, "50", "years"),
        FormField("blood_pressure", "Blood Pressure", FieldType.NUMBER, 50f, 200f, 1f, "80", "mm Hg"),
        FormField("specific_gravity", "Specific Gravity", FieldType.SELECT, options = listOf(
            SelectOption(1005, "1.005"),
            SelectOption(1010, "1.010"),
            SelectOption(1015, "1.015"),
            SelectOption(1020, "1.020"),
            SelectOption(1025, "1.025")
        )),
        FormField("albumin", "Albumin", FieldType.SELECT, options = listOf(
            SelectOption(0, "0"),
            SelectOption(1, "1"),
            SelectOption(2, "2"),
            SelectOption(3, "3"),
            SelectOption(4, "4"),
            SelectOption(5, "5")
        )),
        FormField("sugar", "Sugar", FieldType.SELECT, options = listOf(
            SelectOption(0, "0"),
            SelectOption(1, "1"),
            SelectOption(2, "2"),
            SelectOption(3, "3"),
            SelectOption(4, "4"),
            SelectOption(5, "5")
        )),
        FormField("red_blood_cells", "Red Blood Cells", FieldType.SELECT, options = listOf(
            SelectOption(0, "Normal"),
            SelectOption(1, "Abnormal")
        )),
        FormField("pus_cell", "Pus Cell", FieldType.SELECT, options = listOf(
            SelectOption(0, "Normal"),
            SelectOption(1, "Abnormal")
        )),
        FormField("pus_cell_clumps", "Pus Cell Clumps", FieldType.SELECT, options = listOf(
            SelectOption(0, "Not Present"),
            SelectOption(1, "Present")
        )),
        FormField("bacteria", "Bacteria", FieldType.SELECT, options = listOf(
            SelectOption(0, "Not Present"),
            SelectOption(1, "Present")
        )),
        FormField("blood_glucose_random", "Blood Glucose Random", FieldType.NUMBER, 20f, 500f, 1f, "120", "mg/dL"),
        FormField("blood_urea", "Blood Urea", FieldType.NUMBER, 10f, 400f, 1f, "40", "mg/dL"),
        FormField("serum_creatinine", "Serum Creatinine", FieldType.NUMBER, 0.1f, 30f, 0.1f, "1.2", "mg/dL"),
        FormField("sodium", "Sodium", FieldType.NUMBER, 100f, 170f, 1f, "140", "mEq/L"),
        FormField("potassium", "Potassium", FieldType.NUMBER, 2f, 8f, 0.1f, "4.5", "mEq/L"),
        FormField("hemoglobin", "Hemoglobin", FieldType.NUMBER, 3f, 20f, 0.1f, "13.0", "g/dL"),
        FormField("packed_cell_volume", "Packed Cell Volume", FieldType.NUMBER, 10f, 60f, 1f, "40"),
        FormField("white_blood_cell_count", "White Blood Cell Count", FieldType.NUMBER, 2000f, 30000f, 100f, "8000", "cells/cumm"),
        FormField("red_blood_cell_count", "Red Blood Cell Count", FieldType.NUMBER, 2f, 8f, 0.1f, "5.0", "million/cumm"),
        FormField("hypertension", "Hypertension", FieldType.SELECT, options = listOf(
            SelectOption(0, "No"),
            SelectOption(1, "Yes")
        )),
        FormField("diabetes_mellitus", "Diabetes Mellitus", FieldType.SELECT, options = listOf(
            SelectOption(0, "No"),
            SelectOption(1, "Yes")
        )),
        FormField("coronary_artery_disease", "Coronary Artery Disease", FieldType.SELECT, options = listOf(
            SelectOption(0, "No"),
            SelectOption(1, "Yes")
        )),
        FormField("appetite", "Appetite", FieldType.SELECT, options = listOf(
            SelectOption(0, "Good"),
            SelectOption(1, "Poor")
        )),
        FormField("pedal_edema", "Pedal Edema", FieldType.SELECT, options = listOf(
            SelectOption(0, "No"),
            SelectOption(1, "Yes")
        )),
        FormField("anemia", "Anemia", FieldType.SELECT, options = listOf(
            SelectOption(0, "No"),
            SelectOption(1, "Yes")
        ))
    )

    val liverFields = listOf(
        FormField("age", "Age", FieldType.NUMBER, 1f, 100f, 1f, "45", "years"),
        FormField("gender", "Gender", FieldType.SELECT, options = listOf(
            SelectOption(0, "Female"),
            SelectOption(1, "Male")
        )),
        FormField("total_bilirubin", "Total Bilirubin", FieldType.NUMBER, 0.1f, 100f, 0.1f, "1.0", "mg/dL"),
        FormField("direct_bilirubin", "Direct Bilirubin", FieldType.NUMBER, 0.1f, 50f, 0.1f, "0.3", "mg/dL"),
        FormField("alkaline_phosphatase", "Alkaline Phosphatase", FieldType.NUMBER, 10f, 2000f, 1f, "200", "IU/L"),
        FormField("alamine_aminotransferase", "Alamine Aminotransferase", FieldType.NUMBER, 5f, 2000f, 1f, "25", "IU/L"),
        FormField("aspartate_aminotransferase", "Aspartate Aminotransferase", FieldType.NUMBER, 5f, 5000f, 1f, "25", "IU/L"),
        FormField("total_proteins", "Total Proteins", FieldType.NUMBER, 2f, 10f, 0.1f, "6.5", "g/dL"),
        FormField("albumin", "Albumin", FieldType.NUMBER, 0.5f, 6f, 0.1f, "3.5", "g/dL"),
        FormField("albumin_globulin_ratio", "Albumin/Globulin Ratio", FieldType.NUMBER, 0.1f, 3f, 0.01f, "1.0")
    )

    val breastCancerFields = listOf(
        FormField("radius_mean", "Radius Mean", FieldType.NUMBER, 5f, 30f, 0.01f, "14.0"),
        FormField("texture_mean", "Texture Mean", FieldType.NUMBER, 5f, 40f, 0.01f, "19.0"),
        FormField("perimeter_mean", "Perimeter Mean", FieldType.NUMBER, 40f, 200f, 0.1f, "92.0"),
        FormField("area_mean", "Area Mean", FieldType.NUMBER, 100f, 3000f, 1f, "650"),
        FormField("smoothness_mean", "Smoothness Mean", FieldType.NUMBER, 0.05f, 0.2f, 0.001f, "0.1"),
        FormField("compactness_mean", "Compactness Mean", FieldType.NUMBER, 0.01f, 0.4f, 0.001f, "0.1"),
        FormField("concavity_mean", "Concavity Mean", FieldType.NUMBER, 0f, 0.5f, 0.001f, "0.09"),
        FormField("concave_points_mean", "Concave Points Mean", FieldType.NUMBER, 0f, 0.2f, 0.001f, "0.05"),
        FormField("symmetry_mean", "Symmetry Mean", FieldType.NUMBER, 0.1f, 0.4f, 0.001f, "0.18"),
        FormField("fractal_dimension_mean", "Fractal Dimension Mean", FieldType.NUMBER, 0.04f, 0.1f, 0.001f, "0.06")
    )

    fun getFieldsForDisease(disease: Disease): List<FormField> {
        return when (disease) {
            Disease.HEART -> heartFields
            Disease.DIABETES -> diabetesFields
            Disease.KIDNEY -> kidneyFields
            Disease.LIVER -> liverFields
            Disease.BREAST_CANCER -> breastCancerFields
            Disease.MALARIA, Disease.PNEUMONIA -> emptyList() // Image-based, handled separately
        }
    }
}

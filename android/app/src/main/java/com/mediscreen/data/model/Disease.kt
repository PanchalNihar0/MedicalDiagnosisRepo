package com.mediscreen.data.model

import androidx.compose.ui.graphics.Color
import com.mediscreen.ui.theme.*

/**
 * Enum representing all supported diseases in the app.
 */
enum class Disease(
    val id: String,
    val displayName: String,
    val description: String,
    val inputType: String,
    val color: Color,
    val apiPath: String
) {
    DIABETES(
        id = "diabetes",
        displayName = "Diabetes",
        description = "Assess type 2 diabetes risk based on glucose, BMI, and other factors",
        inputType = "Clinical values",
        color = DiabetesColor,
        apiPath = "diabetes"
    ),
    HEART(
        id = "heart",
        displayName = "Heart Disease",
        description = "Evaluate cardiovascular disease risk factors",
        inputType = "Clinical values",
        color = HeartColor,
        apiPath = "heart"
    ),
    KIDNEY(
        id = "kidney",
        displayName = "Kidney Disease",
        description = "Screen for chronic kidney disease indicators",
        inputType = "Lab values",
        color = KidneyColor,
        apiPath = "kidney"
    ),
    LIVER(
        id = "liver",
        displayName = "Liver Disease",
        description = "Assess liver function and disease risk",
        inputType = "Lab values",
        color = LiverColor,
        apiPath = "liver"
    ),
    BREAST_CANCER(
        id = "breast-cancer",
        displayName = "Breast Cancer",
        description = "Analyze tumor characteristics for malignancy assessment",
        inputType = "Biopsy data",
        color = BreastCancerColor,
        apiPath = "breast-cancer"
    ),
    MALARIA(
        id = "malaria",
        displayName = "Malaria",
        description = "Detect malaria parasites from blood smear images",
        inputType = "Cell image",
        color = MalariaColor,
        apiPath = "malaria"
    ),
    PNEUMONIA(
        id = "pneumonia",
        displayName = "Pneumonia",
        description = "Analyze chest X-rays for pneumonia indicators",
        inputType = "X-ray image",
        color = PneumoniaColor,
        apiPath = "pneumonia"
    );

    companion object {
        fun fromId(id: String): Disease? = entries.find { it.id == id }
    }
}

package com.mediscreen.data.model

import com.google.gson.annotations.SerializedName

/**
 * Response from the prediction API.
 */
data class PredictionResponse(
    val result: PredictionResult,
    val warnings: List<String>?,
    @SerializedName("input_summary")
    val inputSummary: Map<String, String>?
)

/**
 * Prediction result details.
 */
data class PredictionResult(
    val prediction: Int,
    val probability: Float,
    @SerializedName("confidence_level")
    val confidenceLevel: String,
    val recommendation: String,
    val disclaimer: String,
    @SerializedName("top_factors")
    val topFactors: List<Factor>?,
    @SerializedName("lifestyle_tips")
    val lifestyleTips: List<String>?
)

/**
 * A contributing factor to the prediction.
 */
data class Factor(
    val feature: String,
    @SerializedName("display_name")
    val displayName: String,
    val contribution: Float,
    val interpretation: String
)

/**
 * UI state for predictor screens.
 */
sealed class PredictionUiState {
    data object Idle : PredictionUiState()
    data object Loading : PredictionUiState()
    data class Success(val response: PredictionResponse) : PredictionUiState()
    data class Error(val message: String) : PredictionUiState()
}

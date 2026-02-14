package com.mediscreen.data.repository

import com.google.gson.Gson
import com.google.gson.JsonObject
import com.mediscreen.data.api.MedicalApiService
import com.mediscreen.data.model.Disease
import com.mediscreen.data.model.PredictionResponse
import com.mediscreen.data.model.PredictionResult
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Repository for handling prediction API calls.
 */
@Singleton
class PredictionRepository @Inject constructor(
    private val apiService: MedicalApiService,
    private val gson: Gson
) {

    /**
     * Make a prediction request for the given disease.
     * @param disease The disease type
     * @param formData Map of form field names to their values
     * @return Result containing either the prediction response or an error
     */
    suspend fun predict(
        disease: Disease,
        formData: Map<String, Any>
    ): Result<PredictionResponse> {
        return try {
            // Convert Map to JsonObject for Retrofit
            val jsonObject = gson.toJsonTree(formData).asJsonObject
            
            val response = apiService.predict(disease.apiPath, jsonObject)
            if (response.isSuccessful) {
                response.body()?.let {
                    Result.success(it)
                } ?: Result.failure(Exception("Empty response body"))
            } else {
                val errorBody = response.errorBody()?.string() ?: "Unknown error"
                Result.failure(Exception("API error: ${response.code()} - $errorBody"))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Network error: ${e.message}"))
        }
    }

    /**
     * Generate a PDF report for the prediction result.
     * @param disease The disease type
     * @param predictionResult The prediction result to include in the report
     * @param patientInputs The original form inputs
     * @return Result containing the PDF bytes or an error
     */
    suspend fun generateReport(
        disease: Disease,
        predictionResult: PredictionResult,
        patientInputs: Map<String, Any>
    ): Result<ByteArray> {
        return try {
            // Build the request object matching the backend's ReportRequest schema
            val requestObject = JsonObject().apply {
                // Add prediction_result
                add("prediction_result", JsonObject().apply {
                    addProperty("disease", disease.apiPath)
                    addProperty("prediction", predictionResult.prediction)
                    addProperty("probability", predictionResult.probability)
                    addProperty("confidence_level", predictionResult.confidenceLevel)
                    addProperty("recommendation", predictionResult.recommendation)
                    addProperty("disclaimer", predictionResult.disclaimer)
                    add("top_factors", gson.toJsonTree(predictionResult.topFactors?.map {
                        mapOf(
                            "feature_name" to it.feature,
                            "display_name" to it.displayName,
                            "value" to 0f, // Not stored in our model
                            "contribution" to it.contribution,
                            "interpretation" to it.interpretation
                        )
                    } ?: emptyList<Any>()))
                    add("lifestyle_tips", gson.toJsonTree(predictionResult.lifestyleTips ?: emptyList<String>()))
                })
                // Add patient_inputs
                add("patient_inputs", gson.toJsonTree(patientInputs))
                addProperty("include_recommendations", true)
                addProperty("include_explanations", true)
            }
            
            val response = apiService.generateReport(requestObject)
            if (response.isSuccessful) {
                response.body()?.bytes()?.let {
                    Result.success(it)
                } ?: Result.failure(Exception("Empty response body"))
            } else {
                val errorBody = response.errorBody()?.string() ?: "Unknown error"
                Result.failure(Exception("Report generation failed: ${response.code()} - $errorBody"))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Network error: ${e.message}"))
        }
    }

    /**
     * Check if the API is healthy.
     */
    suspend fun healthCheck(): Result<Boolean> {
        return try {
            val response = apiService.healthCheck()
            Result.success(response.isSuccessful)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}



package com.mediscreen.data.api

import com.google.gson.JsonObject
import com.mediscreen.data.model.PredictionResponse
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

/**
 * Retrofit API interface for the Medical Diagnosis backend.
 * Base URL is configured in BuildConfig.API_BASE_URL
 */
interface MedicalApiService {

    /**
     * Get prediction for a specific disease.
     * @param disease The disease API path (e.g., "heart", "diabetes")
     * @param request The request body containing form field values
     */
    @POST("{disease}/predict")
    suspend fun predict(
        @Path("disease") disease: String,
        @Body request: JsonObject
    ): Response<PredictionResponse>

    /**
     * Generate a PDF report for prediction results.
     * @param request The report request containing prediction result and patient inputs
     * @return PDF file as response body
     */
    @POST("report/generate")
    suspend fun generateReport(
        @Body request: JsonObject
    ): Response<ResponseBody>

    /**
     * Health check endpoint.
     */
    @GET("health")
    suspend fun healthCheck(): Response<JsonObject>

    /**
     * Get model info for a specific disease.
     */
    @GET("{disease}/info")
    suspend fun getModelInfo(
        @Path("disease") disease: String
    ): Response<JsonObject>
}



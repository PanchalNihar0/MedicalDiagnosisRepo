package com.mediscreen.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mediscreen.data.model.*
import com.mediscreen.data.repository.PredictionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * State for report download.
 */
sealed class ReportDownloadState {
    data object Idle : ReportDownloadState()
    data object Loading : ReportDownloadState()
    data class Success(val pdfBytes: ByteArray) : ReportDownloadState()
    data class Error(val message: String) : ReportDownloadState()
}

/**
 * ViewModel for predictor screens.
 * Handles form state, validation, and API calls.
 */
@HiltViewModel
class PredictorViewModel @Inject constructor(
    private val repository: PredictionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<PredictionUiState>(PredictionUiState.Idle)
    val uiState: StateFlow<PredictionUiState> = _uiState.asStateFlow()

    private val _formData = MutableStateFlow<Map<String, String>>(emptyMap())
    val formData: StateFlow<Map<String, String>> = _formData.asStateFlow()

    private val _errors = MutableStateFlow<Map<String, String>>(emptyMap())
    val errors: StateFlow<Map<String, String>> = _errors.asStateFlow()

    private val _reportDownloadState = MutableStateFlow<ReportDownloadState>(ReportDownloadState.Idle)
    val reportDownloadState: StateFlow<ReportDownloadState> = _reportDownloadState.asStateFlow()

    /**
     * Update a form field value.
     */
    fun updateField(fieldName: String, value: String) {
        _formData.value = _formData.value + (fieldName to value)
        // Clear error for this field when user updates it
        if (_errors.value.containsKey(fieldName)) {
            _errors.value = _errors.value - fieldName
        }
    }

    /**
     * Validate form and submit prediction request.
     */
    fun submitPrediction(disease: Disease) {
        val fields = FormFieldConfigs.getFieldsForDisease(disease)
        val currentData = _formData.value
        
        // Validate all fields
        val validationErrors = mutableMapOf<String, String>()
        fields.forEach { field ->
            val value = currentData[field.name]
            if (value.isNullOrBlank()) {
                validationErrors[field.name] = "Required"
            }
        }
        
        if (validationErrors.isNotEmpty()) {
            _errors.value = validationErrors
            return
        }
        
        // Convert form data to API request format
        // Use Int for dropdown/select fields, Float for number fields
        val fieldMap = fields.associateBy { it.name }
        val requestData = currentData.mapValues { (key, value) ->
            val field = fieldMap[key]
            when {
                // Dropdowns should be integers
                field?.type == FieldType.SELECT -> value.toIntOrNull() ?: value
                // Number fields can be floats
                else -> value.toFloatOrNull() ?: value
            }
        }
        
        viewModelScope.launch {
            _uiState.value = PredictionUiState.Loading
            
            val result = repository.predict(disease, requestData)
            
            _uiState.value = result.fold(
                onSuccess = { response -> PredictionUiState.Success(response) },
                onFailure = { error -> PredictionUiState.Error(error.message ?: "Unknown error") }
            )
        }
    }

    /**
     * Download PDF report for the current prediction result.
     */
    fun downloadReport(disease: Disease) {
        val successState = _uiState.value as? PredictionUiState.Success ?: return
        val predictionResult = successState.response.result
        
        // Get form data as Map<String, Any>
        val patientInputs = _formData.value.mapValues { (_, value) ->
            value.toFloatOrNull() ?: value
        }
        
        viewModelScope.launch {
            _reportDownloadState.value = ReportDownloadState.Loading
            
            val result = repository.generateReport(disease, predictionResult, patientInputs)
            
            _reportDownloadState.value = result.fold(
                onSuccess = { bytes -> ReportDownloadState.Success(bytes) },
                onFailure = { error -> ReportDownloadState.Error(error.message ?: "Failed to generate report") }
            )
        }
    }

    /**
     * Reset report download state.
     */
    fun resetReportState() {
        _reportDownloadState.value = ReportDownloadState.Idle
    }

    /**
     * Reset the form and UI state.
     */
    fun reset() {
        _uiState.value = PredictionUiState.Idle
        _formData.value = emptyMap()
        _errors.value = emptyMap()
        _reportDownloadState.value = ReportDownloadState.Idle
    }
}


package com.mediscreen.ui.screens

import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import androidx.hilt.navigation.compose.hiltViewModel
import com.mediscreen.data.model.*
import com.mediscreen.ui.components.DynamicFormField
import com.mediscreen.ui.components.ResultsCard
import com.mediscreen.ui.theme.*
import com.mediscreen.viewmodel.PredictorViewModel
import com.mediscreen.viewmodel.ReportDownloadState
import java.io.File

/**
 * Generic predictor screen that works for all clinical diseases.
 * Matches the pattern from HeartPredictor.jsx and other predictor pages.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PredictorScreen(
    disease: Disease,
    onBackClick: () -> Unit,
    viewModel: PredictorViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val formData by viewModel.formData.collectAsState()
    val errors by viewModel.errors.collectAsState()
    val reportDownloadState by viewModel.reportDownloadState.collectAsState()
    
    val context = LocalContext.current
    val scrollState = rememberScrollState()
    val fields = remember(disease) { FormFieldConfigs.getFieldsForDisease(disease) }
    
    // Check if this is an image-based predictor
    val isImageBased = disease == Disease.MALARIA || disease == Disease.PNEUMONIA
    
    // Handle successful PDF download
    LaunchedEffect(reportDownloadState) {
        if (reportDownloadState is ReportDownloadState.Success) {
            val pdfBytes = (reportDownloadState as ReportDownloadState.Success).pdfBytes
            savePdfAndShare(context, pdfBytes, disease.displayName)
            viewModel.resetReportState()
        } else if (reportDownloadState is ReportDownloadState.Error) {
            Toast.makeText(
                context,
                (reportDownloadState as ReportDownloadState.Error).message,
                Toast.LENGTH_LONG
            ).show()
            viewModel.resetReportState()
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(disease.color.copy(alpha = 0.1f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = getDiseaseIcon(disease),
                                contentDescription = null,
                                tint = disease.color,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "${disease.displayName} Risk Assessment",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = disease.description,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(scrollState)
                .padding(16.dp)
        ) {
            when {
                isImageBased -> {
                    // Placeholder for image-based predictors
                    ImagePredictorPlaceholder(disease = disease)
                }
                uiState is PredictionUiState.Success -> {
                    // Show results
                    ResultsCard(response = (uiState as PredictionUiState.Success).response)
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Download PDF button
                    Button(
                        onClick = { viewModel.downloadReport(disease) },
                        enabled = reportDownloadState !is ReportDownloadState.Loading,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Primary600)
                    ) {
                        if (reportDownloadState is ReportDownloadState.Loading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                color = MaterialTheme.colorScheme.onPrimary,
                                strokeWidth = 2.dp
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Generating PDF...")
                        } else {
                            Icon(
                                imageVector = Icons.Default.Download,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Download PDF Report")
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    // Reset button
                    Button(
                        onClick = { viewModel.reset() },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Gray200, contentColor = Gray700)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("New Assessment")
                    }
                }
                else -> {
                    // Show form
                    PredictorForm(
                        fields = fields,
                        formData = formData,
                        errors = errors,
                        isLoading = uiState is PredictionUiState.Loading,
                        errorMessage = (uiState as? PredictionUiState.Error)?.message,
                        onFieldChange = { name, value -> viewModel.updateField(name, value) },
                        onSubmit = { viewModel.submitPrediction(disease) }
                    )
                }
            }
        }
    }
}

/**
 * Save PDF to cache and open share sheet.
 */
private fun savePdfAndShare(context: Context, pdfBytes: ByteArray, diseaseName: String) {
    try {
        // Save to cache directory
        val fileName = "health-assessment-${diseaseName.lowercase().replace(" ", "-")}.pdf"
        val file = File(context.cacheDir, fileName)
        file.writeBytes(pdfBytes)
        
        // Get content URI via FileProvider
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
        
        // Open share sheet
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "application/pdf"
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        
        context.startActivity(Intent.createChooser(shareIntent, "Share PDF Report"))
        
        Toast.makeText(context, "PDF ready to share!", Toast.LENGTH_SHORT).show()
    } catch (e: Exception) {
        Toast.makeText(context, "Failed to save PDF: ${e.message}", Toast.LENGTH_LONG).show()
    }
}

@Composable
private fun PredictorForm(
    fields: List<FormField>,
    formData: Map<String, String>,
    errors: Map<String, String>,
    isLoading: Boolean,
    errorMessage: String?,
    onFieldChange: (String, String) -> Unit,
    onSubmit: () -> Unit
) {
    // Information card
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Primary50)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                tint = Primary600,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = "About This Assessment",
                    style = MaterialTheme.typography.titleSmall,
                    color = Primary800
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Fill in all fields below to get your risk assessment. The model will analyze your data and provide a prediction with confidence level.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Primary700
                )
            }
        }
    }
    
    Spacer(modifier = Modifier.height(20.dp))
    
    // Form fields in grid layout (2 columns on tablets, 1 on phones)
    fields.forEachIndexed { index, field ->
        DynamicFormField(
            field = field,
            value = formData[field.name] ?: "",
            onValueChange = { value -> onFieldChange(field.name, value) },
            error = errors[field.name]
        )
        
        if (index < fields.lastIndex) {
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
    
    // Error message
    errorMessage?.let { error ->
        Spacer(modifier = Modifier.height(16.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Danger50)
        ) {
            Text(
                text = error,
                style = MaterialTheme.typography.bodyMedium,
                color = Danger700,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
    
    Spacer(modifier = Modifier.height(24.dp))
    
    // Submit button
    Button(
        onClick = onSubmit,
        enabled = !isLoading,
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Primary600)
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(24.dp),
                color = MaterialTheme.colorScheme.onPrimary,
                strokeWidth = 2.dp
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text("Analyzing...")
        } else {
            Text("Analyze Risk")
            Spacer(modifier = Modifier.width(8.dp))
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
private fun ImagePredictorPlaceholder(disease: Disease) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(disease.color.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = getDiseaseIcon(disease),
                    contentDescription = null,
                    tint = disease.color,
                    modifier = Modifier.size(40.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(20.dp))
            
            Text(
                text = "Coming Soon",
                style = MaterialTheme.typography.headlineSmall,
                color = disease.color
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "Image-based prediction for ${disease.displayName} requires camera access and will be available in a future update.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = "This feature uses ${disease.inputType} as input.",
                style = MaterialTheme.typography.labelMedium,
                color = Gray500
            )
        }
    }
}

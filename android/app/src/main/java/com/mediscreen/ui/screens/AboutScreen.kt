package com.mediscreen.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.mediscreen.ui.theme.*

/**
 * About screen matching About.jsx
 * Displays information about the app and its mission.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(
    onBackClick: () -> Unit
) {
    val scrollState = rememberScrollState()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("About MediScreen") },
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
            // Hero section
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Primary600)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(Primary50.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.MonitorHeart,
                            contentDescription = null,
                            tint = Gray50,
                            modifier = Modifier.size(36.dp)
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Text(
                        text = "MediScreen",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Gray50
                    )
                    
                    Text(
                        text = "AI Health Risk Assessment",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Primary100
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Mission section
            SectionCard(
                title = "Our Mission",
                icon = Icons.Default.Flag,
                content = "MediScreen is an AI-powered health screening platform designed to help individuals understand their risk factors for common health conditions. Our mission is to make health awareness accessible to everyone."
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // How it works section
            SectionCard(
                title = "How It Works",
                icon = Icons.Default.Help,
                content = "Our machine learning models are trained on validated medical datasets. When you input your health parameters, the models analyze the data and provide a risk assessment with confidence levels and contributing factors."
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Disclaimer section
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Warning50)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = null,
                            tint = Warning600,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "Important Disclaimer",
                            style = MaterialTheme.typography.titleMedium,
                            color = Warning700
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    Text(
                        text = "MediScreen is a screening tool for educational purposes only. It is NOT a substitute for professional medical advice, diagnosis, or treatment. Always seek the advice of your physician or other qualified health provider with any questions you may have regarding a medical condition.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Warning700
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Supported conditions
            SectionCard(
                title = "Supported Conditions",
                icon = Icons.Default.List,
                content = "• Diabetes - Type 2 diabetes risk assessment\n• Heart Disease - Cardiovascular risk evaluation\n• Kidney Disease - Chronic kidney disease screening\n• Liver Disease - Liver function assessment\n• Breast Cancer - Tumor malignancy analysis\n• Malaria - Blood smear image analysis (coming soon)\n• Pneumonia - Chest X-ray analysis (coming soon)"
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Technology section
            SectionCard(
                title = "Technology",
                icon = Icons.Default.Code,
                content = "Built with:\n• Kotlin & Jetpack Compose for the Android app\n• Python & FastAPI for the backend\n• Machine Learning models trained with scikit-learn\n• Modern Material Design 3 for the interface"
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Version info
            Text(
                text = "Version 1.0.0",
                style = MaterialTheme.typography.labelMedium,
                color = Gray400,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}

@Composable
private fun SectionCard(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    content: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(Primary100),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = Primary600,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = content,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

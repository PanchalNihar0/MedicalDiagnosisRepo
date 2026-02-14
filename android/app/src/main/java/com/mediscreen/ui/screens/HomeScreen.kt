package com.mediscreen.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.mediscreen.data.model.Disease
import com.mediscreen.ui.components.DiseaseCard
import com.mediscreen.ui.components.FeatureCard
import com.mediscreen.ui.theme.*

/**
 * Home screen matching Home.jsx
 * Contains hero section, disease cards grid, and features section.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onDiseaseClick: (Disease) -> Unit,
    onAboutClick: () -> Unit
) {
    val scrollState = rememberScrollState()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.MonitorHeart,
                            contentDescription = null,
                            tint = Primary600,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = "MediScreen",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "AI Health Risk Assessment",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                },
                actions = {
                    IconButton(onClick = onAboutClick) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = "About"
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
        ) {
            // Disclaimer Banner
            DisclaimerBanner()
            
            // Hero Section
            HeroSection(
                onStartClick = { onDiseaseClick(Disease.DIABETES) },
                onLearnMoreClick = onAboutClick
            )
            
            // Disease Cards Section
            DiseaseCardsSection(onDiseaseClick = onDiseaseClick)
            
            // Features Section
            FeaturesSection()
            
            // CTA Section
            CTASection(onStartClick = { onDiseaseClick(Disease.DIABETES) })
            
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun DisclaimerBanner() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Warning50)
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.Warning,
            contentDescription = null,
            tint = Warning600,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = buildAnnotatedString {
                withStyle(SpanStyle(fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)) {
                    append("Screening Tool Only: ")
                }
                append("This system provides risk assessments, not medical diagnoses. Always consult healthcare professionals.")
            },
            style = MaterialTheme.typography.bodySmall,
            color = Warning700
        )
    }
}

@Composable
private fun HeroSection(
    onStartClick: () -> Unit,
    onLearnMoreClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
    ) {
        // Badge
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = Primary50
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Shield,
                    contentDescription = null,
                    tint = Primary600,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "AI-Powered Health Screening",
                    style = MaterialTheme.typography.labelMedium,
                    color = Primary700
                )
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Title with gradient text
        Text(
            text = buildAnnotatedString {
                append("Understand Your\n")
                withStyle(SpanStyle(brush = Brush.linearGradient(listOf(Primary500, Primary700)))) {
                    append("Health Risks")
                }
            },
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.onSurface
        )
        
        Spacer(modifier = Modifier.height(12.dp))
        
        Text(
            text = "Get AI-powered risk assessments for common health conditions. Our models provide transparent, explainable predictions to help you have informed conversations with healthcare providers.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        
        Spacer(modifier = Modifier.height(20.dp))
        
        // Action buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = onStartClick,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Primary600)
            ) {
                Text("Start Assessment")
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }
            
            OutlinedButton(
                onClick = onLearnMoreClick,
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Learn More")
            }
        }
    }
}

@Composable
private fun DiseaseCardsSection(onDiseaseClick: (Disease) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Text(
            text = "Health Assessments",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = "Select a condition to begin your risk assessment",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Disease cards
        Disease.entries.forEach { disease ->
            DiseaseCard(
                disease = disease,
                icon = getDiseaseIcon(disease),
                onClick = { onDiseaseClick(disease) }
            )
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun FeaturesSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "How It Works",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = "Transparent, explainable AI for better health decisions",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            FeatureCard(
                icon = Icons.Default.Psychology,
                title = "AI-Powered",
                description = "ML models trained on datasets",
                modifier = Modifier.weight(1f)
            )
            FeatureCard(
                icon = Icons.Default.Shield,
                title = "Confidence",
                description = "Transparent confidence levels",
                modifier = Modifier.weight(1f)
            )
        }
        
        Spacer(modifier = Modifier.height(12.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            FeatureCard(
                icon = Icons.Default.TrendingUp,
                title = "What-If",
                description = "See how changes affect risk",
                modifier = Modifier.weight(1f)
            )
            FeatureCard(
                icon = Icons.Default.Description,
                title = "PDF Reports",
                description = "Download detailed reports",
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun CTASection(onStartClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Primary600)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Ready to assess your health risks?",
                style = MaterialTheme.typography.titleLarge,
                color = Gray50
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Start with any of our screening tools. Remember, these are educational tools—always consult healthcare professionals for medical advice.",
                style = MaterialTheme.typography.bodyMedium,
                color = Primary100
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = onStartClick,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Gray50,
                    contentColor = Primary700
                )
            ) {
                Text("Begin Assessment")
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

/**
 * Get the appropriate icon for each disease.
 */
fun getDiseaseIcon(disease: Disease): ImageVector {
    return when (disease) {
        Disease.DIABETES -> Icons.Default.MonitorHeart
        Disease.HEART -> Icons.Default.Favorite
        Disease.KIDNEY -> Icons.Default.WaterDrop
        Disease.LIVER -> Icons.Default.Science
        Disease.BREAST_CANCER -> Icons.Default.Diversity1
        Disease.MALARIA -> Icons.Default.BugReport
        Disease.PNEUMONIA -> Icons.Default.Air
    }
}

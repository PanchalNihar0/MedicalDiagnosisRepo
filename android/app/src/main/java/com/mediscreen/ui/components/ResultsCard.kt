package com.mediscreen.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.TrendingDown
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.mediscreen.data.model.Factor
import com.mediscreen.data.model.PredictionResponse
import com.mediscreen.ui.theme.*

/**
 * Results card displaying prediction outcome.
 * Matches ResultsView.jsx styling.
 */
@Composable
fun ResultsCard(
    response: PredictionResponse,
    modifier: Modifier = Modifier
) {
    val result = response.result
    val isHighRisk = result.prediction == 1
    
    Column(modifier = modifier.fillMaxWidth()) {
        // Disclaimer banner
        DisclaimerBanner(text = result.disclaimer)
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Risk Assessment Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Risk Assessment",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Risk icon
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(RoundedCornerShape(32.dp))
                        .background(if (isHighRisk) Danger50 else Success50),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (isHighRisk) Icons.Default.TrendingUp else Icons.Default.Check,
                        contentDescription = null,
                        tint = if (isHighRisk) Danger500 else Success500,
                        modifier = Modifier.size(32.dp)
                    )
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                
                Text(
                    text = if (isHighRisk) "Elevated Risk Detected" else "Low Risk Indicated",
                    style = MaterialTheme.typography.headlineSmall,
                    color = if (isHighRisk) Danger600 else Success600
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = result.recommendation,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Confidence Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Confidence Level",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                ConfidenceMeter(
                    probability = result.probability,
                    confidenceLevel = result.confidenceLevel,
                    prediction = result.prediction
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                Text(
                    text = when (result.confidenceLevel) {
                        "HIGH" -> "The model is highly confident in this assessment."
                        "MEDIUM" -> "The model has moderate confidence. Consider consulting a healthcare provider."
                        else -> "The model confidence is low. Results are inconclusive."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        
        // Top Factors
        result.topFactors?.takeIf { it.isNotEmpty() }?.let { factors ->
            Spacer(modifier = Modifier.height(16.dp))
            FactorsCard(factors = factors)
        }
        
        // Lifestyle Tips
        result.lifestyleTips?.takeIf { it.isNotEmpty() }?.let { tips ->
            Spacer(modifier = Modifier.height(16.dp))
            TipsCard(tips = tips)
        }
        
        // Warnings
        response.warnings?.takeIf { it.isNotEmpty() }?.let { warnings ->
            Spacer(modifier = Modifier.height(16.dp))
            WarningsCard(warnings = warnings)
        }
    }
}

@Composable
private fun DisclaimerBanner(text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Warning50)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.Warning,
            contentDescription = null,
            tint = Warning600,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = Warning700
        )
    }
}

@Composable
private fun FactorsCard(factors: List<Factor>) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = "Key Contributing Factors",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            factors.forEach { factor ->
                FactorItem(factor = factor)
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
private fun FactorItem(factor: Factor) {
    val isPositive = factor.contribution > 0
    
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(if (isPositive) Danger50 else Success50),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = if (isPositive) Icons.Default.TrendingUp else Icons.Default.TrendingDown,
                contentDescription = null,
                tint = if (isPositive) Danger500 else Success500,
                modifier = Modifier.size(18.dp)
            )
        }
        
        Spacer(modifier = Modifier.width(12.dp))
        
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = factor.displayName,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = factor.interpretation,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun TipsCard(tips: List<String>) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = "Recommendations",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            tips.forEach { tip ->
                Row(
                    modifier = Modifier.padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = Success500,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = tip,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Composable
private fun WarningsCard(warnings: List<String>) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Warning50)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = "Clinical Warnings",
                style = MaterialTheme.typography.titleMedium,
                color = Warning700
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            warnings.forEach { warning ->
                Row(
                    modifier = Modifier.padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = null,
                        tint = Warning600,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = warning,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Warning700
                    )
                }
            }
        }
    }
}

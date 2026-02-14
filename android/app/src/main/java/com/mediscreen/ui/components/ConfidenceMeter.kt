package com.mediscreen.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.mediscreen.ui.theme.*

/**
 * Confidence meter visualization matching ConfidenceMeter.jsx
 * Shows a circular progress indicator with percentage and confidence level.
 */
@Composable
fun ConfidenceMeter(
    probability: Float,
    confidenceLevel: String,
    prediction: Int,
    modifier: Modifier = Modifier
) {
    val percentage = (probability * 100).toInt()
    val isHighRisk = prediction == 1
    
    // Animate the progress
    var animatedProgress by remember { mutableFloatStateOf(0f) }
    val animatedValue by animateFloatAsState(
        targetValue = animatedProgress,
        animationSpec = tween(durationMillis = 1000),
        label = "progress"
    )
    
    LaunchedEffect(probability) {
        animatedProgress = probability
    }
    
    // Determine colors based on risk and confidence
    val progressColor = when {
        isHighRisk -> Danger500
        else -> Success500
    }
    
    val confidenceColor = when (confidenceLevel) {
        "HIGH" -> Success500
        "MEDIUM" -> Warning500
        else -> Gray400
    }
    
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Circular progress indicator
        Box(
            modifier = Modifier.size(120.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val strokeWidth = 12.dp.toPx()
                val radius = (size.minDimension - strokeWidth) / 2
                val topLeft = Offset(strokeWidth / 2, strokeWidth / 2)
                val arcSize = Size(radius * 2, radius * 2)
                
                // Background circle
                drawArc(
                    color = Gray200,
                    startAngle = -90f,
                    sweepAngle = 360f,
                    useCenter = false,
                    topLeft = topLeft,
                    size = arcSize,
                    style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                )
                
                // Progress arc
                drawArc(
                    color = progressColor,
                    startAngle = -90f,
                    sweepAngle = 360f * animatedValue,
                    useCenter = false,
                    topLeft = topLeft,
                    size = arcSize,
                    style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                )
            }
            
            // Percentage text in center
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "$percentage%",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = if (isHighRisk) "Risk" else "Safe",
                    style = MaterialTheme.typography.labelSmall,
                    color = progressColor
                )
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Confidence level badge
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(16.dp))
                .background(confidenceColor.copy(alpha = 0.1f))
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Text(
                text = "$confidenceLevel Confidence",
                style = MaterialTheme.typography.labelMedium,
                color = confidenceColor
            )
        }
    }
}

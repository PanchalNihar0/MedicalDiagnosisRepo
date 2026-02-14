package com.mediscreen.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.mediscreen.data.model.FieldType
import com.mediscreen.data.model.FormField
import com.mediscreen.ui.theme.*

/**
 * Dynamic form field component that renders number inputs or dropdowns.
 * Matches the form styling from Predictor.css
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DynamicFormField(
    field: FormField,
    value: String,
    onValueChange: (String) -> Unit,
    error: String?,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = field.label,
            style = MaterialTheme.typography.labelLarge,
            color = Gray700,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        when (field.type) {
            FieldType.NUMBER -> {
                NumberInputField(
                    value = value,
                    onValueChange = onValueChange,
                    placeholder = field.placeholder ?: "",
                    unit = field.unit,
                    isError = error != null
                )
            }
            FieldType.SELECT -> {
                SelectField(
                    value = value,
                    options = field.options ?: emptyList(),
                    onValueChange = onValueChange,
                    isError = error != null
                )
            }
        }
        
        if (error != null) {
            Text(
                text = error,
                style = MaterialTheme.typography.labelSmall,
                color = Danger600,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Composable
private fun NumberInputField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    unit: String?,
    isError: Boolean
) {
    OutlinedTextField(
        value = value,
        onValueChange = { newValue ->
            // Allow only numeric input (including decimals and negatives)
            if (newValue.isEmpty() || newValue.matches(Regex("^-?\\d*\\.?\\d*$"))) {
                onValueChange(newValue)
            }
        },
        placeholder = { Text(placeholder, color = Gray400) },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        singleLine = true,
        isError = isError,
        trailingIcon = if (unit != null) {
            {
                Text(
                    text = unit,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Gray400,
                    modifier = Modifier.padding(end = 12.dp)
                )
            }
        } else null,
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Primary500,
            unfocusedBorderColor = Gray200,
            errorBorderColor = Danger500,
            focusedContainerColor = MaterialTheme.colorScheme.surface,
            unfocusedContainerColor = MaterialTheme.colorScheme.surface
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SelectField(
    value: String,
    options: List<com.mediscreen.data.model.SelectOption>,
    onValueChange: (String) -> Unit,
    isError: Boolean
) {
    var expanded by remember { mutableStateOf(false) }
    val selectedOption = options.find { it.value.toString() == value }
    
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it }
    ) {
        OutlinedTextField(
            value = selectedOption?.label ?: "",
            onValueChange = {},
            readOnly = true,
            placeholder = { Text("Select...", color = Gray400) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            isError = isError,
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Primary500,
                unfocusedBorderColor = Gray200,
                errorBorderColor = Danger500,
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface
            ),
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor()
        )
        
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option.label) },
                    onClick = {
                        onValueChange(option.value.toString())
                        expanded = false
                    }
                )
            }
        }
    }
}

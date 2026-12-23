package com.example.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun AddWordDialog(
    onDismiss: () -> Unit,
    onSave: (roman: String, arabic: String, english: String, pronunciation: String, category: String) -> Unit
) {
    var roman by remember { mutableStateOf("") }
    var arabic by remember { mutableStateOf("") }
    var english by remember { mutableStateOf("") }
    var pronunciation by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("My Vocabulary") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Add Custom Brahui Word",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = roman,
                    onValueChange = { roman = it },
                    label = { Text("Roman Brahui (e.g. Dír)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("input_custom_roman")
                )

                OutlinedTextField(
                    value = arabic,
                    onValueChange = { arabic = it },
                    label = { Text("Arabic Script (e.g. دیر)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("input_custom_arabic")
                )

                OutlinedTextField(
                    value = english,
                    onValueChange = { english = it },
                    label = { Text("English Meaning (e.g. Water)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("input_custom_english")
                )

                OutlinedTextField(
                    value = pronunciation,
                    onValueChange = { pronunciation = it },
                    label = { Text("Pronunciation Guide (Optional)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = category,
                    onValueChange = { category = it },
                    label = { Text("Category / Tag") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (roman.isNotBlank() && english.isNotBlank()) {
                        onSave(roman.trim(), arabic.trim(), english.trim(), pronunciation.trim(), category.trim())
                    }
                },
                enabled = roman.isNotBlank() && english.isNotBlank(),
                modifier = Modifier.testTag("btn_save_custom_word")
            ) {
                Text("Save to Vocabulary")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        },
        shape = RoundedCornerShape(20.dp)
    )
}

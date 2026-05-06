package com.simats.Toothcare

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ThemeScreen(onBackClick: () -> Unit) {
    var selectedTheme by remember { mutableStateOf("System Default") }

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFFF8FAFC))) {
        Column(modifier = Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 48.dp, bottom = 16.dp, start = 16.dp, end = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color(0xFF0F172A),
                    modifier = Modifier
                        .size(28.dp)
                        .clickable { onBackClick() }
                )
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = "Display Theme",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F172A)
                )
            }
            
            Column(modifier = Modifier.padding(24.dp)) {
                Text(
                    text = "Choose your preferred viewing experience.",
                    color = Color(0xFF64748B),
                    fontSize = 14.sp
                )
                
                Spacer(modifier = Modifier.height(24.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column {
                        ThemeOptionRow("System Default", selectedTheme) { selectedTheme = it }
                        Divider(color = Color(0xFFF1F5F9))
                        ThemeOptionRow("Light Theme", selectedTheme) { selectedTheme = it }
                        Divider(color = Color(0xFFF1F5F9))
                        ThemeOptionRow("Dark Theme", selectedTheme) { selectedTheme = it }
                    }
                }
            }
        }
    }
}

@Composable
fun ThemeOptionRow(title: String, selectedTheme: String, onSelect: (String) -> Unit) {
    val isSelected = title == selectedTheme
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSelect(title) }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = title, 
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal, 
            fontSize = 16.sp, 
            color = if (isSelected) Color(0xFF3B82F6) else Color(0xFF1E293B)
        )
        if (isSelected) {
            Icon(imageVector = Icons.Default.Check, contentDescription = "Selected", tint = Color(0xFF3B82F6))
        }
    }
}

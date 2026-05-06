package com.simats.Toothcare

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun VitaGuideScreen(
    onBackClick: () -> Unit,
    onHomeClick: () -> Unit
) {
    val scrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFFDE7), // Very light yellow
                        Color(0xFFFFF3E0)  // Light orange/warm hue
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // White Top Header Bar (Breadcrumb)
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White,
                shape = RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp),
                shadowElevation = 2.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                        .padding(top = 24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Home,
                        contentDescription = "Home",
                        tint = Color(0xFF6B7280),
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Home",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF4B5563),
                        modifier = Modifier.clickable { onHomeClick() }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = ">",
                        fontSize = 12.sp,
                        color = Color(0xFF9CA3AF)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    // Tag
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFFEFF6FF))
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "VITA Guide",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF3B82F6) // Blue text
                        )
                    }
                }
            }

            // Body Content
            Box(modifier = Modifier.fillMaxWidth()) {
                // Floating Back Button
                Row(
                    modifier = Modifier
                        .padding(start = 16.dp, top = 24.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.White.copy(alpha = 0.5f))
                        .clickable { onBackClick() }
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "← Back",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }

                // Centered Logo and Text
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Image(
                        painter = painterResource(id = R.drawable.tooth_logo),
                        contentDescription = "Tooth Logo",
                        modifier = Modifier.height(80.dp),
                        contentScale = ContentScale.Fit
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "VITA Shade Guide",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Classical 16-Shade System",
                        fontSize = 12.sp,
                        color = Color.White,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Match Header Banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xFF10B981)) // Green Background
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.MilitaryTech, // Badge/Ribbon
                            contentDescription = "Badge",
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "AI Match: A2",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp
                            )
                            Text(
                                text = "95% Confidence",
                                color = Color.White.copy(alpha = 0.9f),
                                fontSize = 12.sp
                            )
                        }
                    }
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Check",
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            
            // Grid Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF7ED)), // Very pale orange bg
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    
                    // Category A
                    CategoryHeader("Category A")
                    CategoryGrid(
                        items = listOf(
                            Triple("A1", Color(0xFFEFE8E1), false),
                            Triple("A2", Color(0xFFEBE0D3), true),
                            Triple("A3", Color(0xFFDCCDBE), false),
                            Triple("A3.5", Color(0xFFDCC3AD), false),
                            Triple("A4", Color(0xFFCCB3A0), false)
                        )
                    )

                    // Category B
                    CategoryHeader("Category B")
                    CategoryGrid(
                        items = listOf(
                            Triple("B1", Color(0xFFEBE4D5), false),
                            Triple("B2", Color(0xFFE6DBC6), false),
                            Triple("B3", Color(0xFFDBCDAB), false),
                            Triple("B4", Color(0xFFCBB794), false)
                        )
                    )

                    // Category C
                    CategoryHeader("Category C")
                    CategoryGrid(
                        items = listOf(
                            Triple("C1", Color(0xFFE2DDD1), false),
                            Triple("C2", Color(0xFFDCD2C3), false),
                            Triple("C3", Color(0xFFCCBCAB), false),
                            Triple("C4", Color(0xFFAC9C8C), false)
                        )
                    )

                    // Category D
                    CategoryHeader("Category D")
                    CategoryGrid(
                        items = listOf(
                            Triple("D2", Color(0xFFE3D6CA), false),
                            Triple("D3", Color(0xFFDCC3AD), false), // approximate
                            Triple("D4", Color(0xFFCCA58C), false)  // approximate
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Footer Information Box
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(Color(0xFF9333EA), Color(0xFFDB2777)) // Purple to Pink
                        )
                    )
                    .padding(16.dp)
            ) {
                Row(verticalAlignment = Alignment.Top) {
                    Icon(
                        imageVector = Icons.Outlined.Info,
                        contentDescription = "Info",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "The VITA Classical shade guide is the industry standard. Categories A-D represent different hue families: A (reddish-brown), B (reddish-yellow), C (grey), and D (reddish-grey).",
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        lineHeight = 16.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(96.dp))
        }
    }
}

@Composable
fun CategoryHeader(title: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFFF7A00)) // Exact vibrant orange from screenshot
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text(
            text = title,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
        )
    }
}

@Composable
fun CategoryGrid(items: List<Triple<String, Color, Boolean>>) {
    Box(modifier = Modifier.fillMaxWidth().background(Color.White).padding(16.dp)) {
        // Simple manual grid layout
        val cols = 2
        val rows = (items.size + 1) / cols

        Column(modifier = Modifier.fillMaxWidth()) {
            for (r in 0 until rows) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    for (c in 0 until cols) {
                        val index = r * cols + c
                        if (index < items.size) {
                            val item = items[index]
                            Box(modifier = Modifier.weight(1f)) {
                                ShadeCard(
                                    label = item.first,
                                    shadeColor = item.second,
                                    isMatched = item.third
                                )
                            }
                        } else {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                        
                        // Add spacing in between columns
                        if (c < cols - 1) {
                            Spacer(modifier = Modifier.width(16.dp))
                        }
                    }
                }
                if (r < rows - 1) {
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
fun ShadeCard(label: String, shadeColor: Color, isMatched: Boolean) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .border(
                width = if (isMatched) 2.dp else 1.dp,
                color = if (isMatched) Color(0xFF10B981) else Color(0xFFE5E7EB),
                shape = RoundedCornerShape(8.dp)
            )
            .background(if (isMatched) Color(0xFFF0FDF4) else Color.White) // Light green bg if matched
            .padding(if (isMatched) 8.dp else 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            if (isMatched) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.TopEnd
                ) {
                    Box(
                        modifier = Modifier
                            .size(16.dp)
                            .background(Color(0xFF10B981), RoundedCornerShape(8.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = "Match",
                            tint = Color.White,
                            modifier = Modifier.size(10.dp)
                        )
                    }
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(40.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(8.dp)) // Shade frame
                    .background(shadeColor)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = label,
                color = Color(0xFF1F2937),
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )

            if (isMatched) {
                Spacer(modifier = Modifier.height(4.dp))
                Box(
                    modifier = Modifier
                        .background(Color(0xFF10B981), RoundedCornerShape(4.dp))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = "AI MATCH",
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

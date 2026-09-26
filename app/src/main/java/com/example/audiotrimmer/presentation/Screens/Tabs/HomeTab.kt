package com.example.audiotrimmer.presentation.Screens.Tabs

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.audiotrimmer.data.room.entity.RecentTable
import com.example.audiotrimmer.presentation.Navigation.*
import com.example.audiotrimmer.presentation.Screens.*

@Composable
fun HomeTab(
    navController: NavController,
    recentFiles: List<RecentTable>,
    features: List<FeatureItem>,
    onFeedbackClick: () -> Unit
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 20.dp)
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "GOOD MORNING",
                    color = Color(0xFF8A8A8F),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
                Text(
                    text = "Alex Rivera",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.linearGradient(
                            colors = listOf(Color(0xFF7C3AED), Color(0xFF3B82F6))
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "AR",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Title
        RichTextTitle("Pick a ", "file.")

        Spacer(modifier = Modifier.height(24.dp))

        // Browse Bar
        BrowseBar(onBrowse = {
            navController.navigate(ALLVIDEOSCREEN)
        })

        Spacer(modifier = Modifier.height(16.dp))

        // Recent files count
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF22C55E))
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "${recentFiles.size} recent files found",
                color = Color(0xFF8A8A8F),
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.width(4.dp))
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
                contentDescription = null,
                tint = Color(0xFF8A8A8F),
                modifier = Modifier.size(10.dp)
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Recent Files Section
        SectionHeader("RECENT FILES", onSeeAll = { navController.navigate(RECENTSCREEN) })
        Spacer(modifier = Modifier.height(16.dp))
        
        if (recentFiles.isEmpty()) {
            EmptyRecentFiles()
        } else {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(end = 20.dp)
            ) {
                items(recentFiles.take(5)) { file ->
                    RecentFileCard(file) {
                        if (file.featureType.lowercase().contains("video")) {
                            navController.navigate(RECENTVIDEOPLAYERSCREEN(file.outputUri, file.output_name, file.input_name))
                        } else {
                            navController.navigate(RECENTAUDIOPLAYERSCREEN(file.outputUri, file.output_name, file.input_name))
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Quick Tools Section
        SectionHeader("QUICK TOOLS", showSeeAll = false)
        Spacer(modifier = Modifier.height(16.dp))

        val quickTools = listOf(
            features[1], // Audio Trimmer
            features[3], // Audio Merge
            features[6], // Compress
            features[7], // Convert
            features[8], // Record
            features[4]  // Multi-Crop
        )

        val context = LocalContext.current
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier.height(240.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            userScrollEnabled = false
        ) {
            items(quickTools) { tool ->
                QuickToolCard(tool) {
                    HandleFeatureClick(tool, navController, onFeedbackClick, context)
                }
            }
        }
        
        Spacer(modifier = Modifier.height(20.dp))
    }
}

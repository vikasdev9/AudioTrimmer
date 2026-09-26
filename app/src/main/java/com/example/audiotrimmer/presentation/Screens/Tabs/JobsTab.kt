package com.example.audiotrimmer.presentation.Screens.Tabs

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audiotrimmer.presentation.Screens.ActiveJobCard
import com.example.audiotrimmer.presentation.Screens.CompletedJobCard
import com.example.audiotrimmer.presentation.Screens.RichTextTitle
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCut
import androidx.compose.material.icons.filled.FileDownload
import androidx.compose.material.icons.filled.SwapHoriz

@Composable
fun JobsTab() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "ACTIVE JOBS",
            color = Color(0xFF8A8A8F),
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        RichTextTitle("Working ", "on it.")

        Spacer(modifier = Modifier.height(24.dp))

        // Active Jobs
        ActiveJobCard("sunset_beach.mp4", "Trimming", 0.68f, Icons.Default.ContentCut)
        Spacer(modifier = Modifier.height(16.dp))
        ActiveJobCard("podcast_ep12.wav", "Compressing", 0.34f, Icons.Default.FileDownload)
        Spacer(modifier = Modifier.height(16.dp))
        ActiveJobCard("cityroll_04.mov", "Converting", 0.91f, Icons.Default.SwapHoriz)

        Spacer(modifier = Modifier.height(32.dp))
        Text(
            text = "COMPLETED",
            color = Color(0xFF8A8A8F),
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )
        Spacer(modifier = Modifier.height(16.dp))

        CompletedJobCard("interview_take3.mp4", "Merged", "2 min ago", "84 MB")

        Spacer(modifier = Modifier.height(20.dp))
    }
}

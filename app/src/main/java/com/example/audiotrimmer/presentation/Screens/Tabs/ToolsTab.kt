package com.example.audiotrimmer.presentation.Screens.Tabs

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.audiotrimmer.presentation.Navigation.HandleFeatureClick
import com.example.audiotrimmer.presentation.Screens.FeatureItem
import com.example.audiotrimmer.presentation.Screens.RichTextTitle
import com.example.audiotrimmer.presentation.Screens.ToolGridCard

@Composable
fun ToolsTab(navController: NavController, features: List<FeatureItem>) {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp)
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "ALL TOOLS",
            color = Color(0xFF8A8A8F),
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        RichTextTitle("Everything you need\n", "in one app.")

        Spacer(modifier = Modifier.height(24.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(bottom = 20.dp)
        ) {
            items(features.filter { !it.isComingSoon }) { tool ->
                ToolGridCard(tool) {
                    HandleFeatureClick(tool, navController, {}, context)
                }
            }
        }
    }
}

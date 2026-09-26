package com.example.audiotrimmer.presentation.Screens.Tabs

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import com.example.audiotrimmer.presentation.Navigation.RECENTSCREEN

@Composable
fun HistoryTab(navController: NavController) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = "History Tab Coming Soon", color = Color.White)
            androidx.compose.material3.Button(onClick = { navController.navigate(RECENTSCREEN) }) {
                Text("Go to Recent Files")
            }
        }
    }
}

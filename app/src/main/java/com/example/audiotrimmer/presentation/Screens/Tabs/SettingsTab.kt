package com.example.audiotrimmer.presentation.Screens.Tabs

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.audiotrimmer.BuildConfig
import com.example.audiotrimmer.Constant.Colors
import com.example.audiotrimmer.presentation.Navigation.THEMESELECTIONSCREEN
import com.example.audiotrimmer.presentation.Screens.*
import com.example.audiotrimmer.presentation.ViewModel.UserPrefViewModel
import java.io.File

@Composable
fun SettingsTab(
    navController: NavController,
    userPrefViewModel: UserPrefViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val selectedTheme by userPrefViewModel.themeSelection.collectAsStateWithLifecycle()
    val scrollState = rememberScrollState()

    val cacheSize = remember {
        val size = getFolderSize(context.cacheDir)
        if (size > 1024 * 1024) "${size / (1024 * 1024)} MB"
        else "${size / 1024} KB"
    }

    val themeLabel = when (selectedTheme) {
        Colors.REDTHEME -> "Red"
        Colors.GREENTHEME -> "Green"
        Colors.BLUETHEME -> "Blue"
        Colors.YELLOWTHEME -> "Yellow"
        Colors.PURPLETHEME -> "Purple"
        Colors.PINKTHEME -> "Pink"
        Colors.ORANGETHEME -> "Orange"
        else -> "Orange"
    }

    val themeColor = when (selectedTheme) {
        Colors.REDTHEME -> Color(0xFFFF0B55)
        Colors.GREENTHEME -> Color(0xFF8BC34A)
        Colors.BLUETHEME -> Color(0xFF03A9F4)
        Colors.YELLOWTHEME -> Color(0xFFFFEB3B)
        Colors.PURPLETHEME -> Color(0xFFDF77EE)
        Colors.PINKTHEME -> Color(0xFFF35389)
        Colors.ORANGETHEME -> Color(0xFFF54E1B)
        else -> Color(0xFFF54E1B)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 20.dp)
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "SETTINGS",
            color = Color(0xFF8A8A8F),
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        RichTextTitle("Make it ", "yours.")

        Spacer(modifier = Modifier.height(32.dp))

        SettingsSection("APPEARANCE") {
            SettingsToggleItem("Dark mode", true) {
                Toast.makeText(context, "Dark mode is forced for best experience", Toast.LENGTH_SHORT).show()
            }
            SettingsSelectorItem("Accent", themeLabel, themeColor) {
                navController.navigate(THEMESELECTIONSCREEN)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        SettingsSection("EXPORT") {
            SettingsSelectorItem("Default quality", "High", null) {}
            SettingsSelectorItem("Output folder", "AudioTrimmer/", null) {}
            SettingsToggleItem("Preserve metadata", true) {}
        }

        Spacer(modifier = Modifier.height(24.dp))

        SettingsSection("STORAGE & PRIVACY") {
            SettingsSelectorItem("Clear cache", cacheSize, null) {
                context.cacheDir.deleteRecursively()
                Toast.makeText(context, "Cache cleared", Toast.LENGTH_SHORT).show()
            }
            SettingsToggleItem("On-device processing", true) {}
            SettingsSelectorItem("About Toolkit", "v${BuildConfig.VERSION_NAME}", null) {}
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Privacy Footer
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0xFF15151D))
                .padding(20.dp)
        ) {
            Row {
                Icon(
                    imageVector = Icons.Outlined.Shield,
                    contentDescription = null,
                    tint = Color(0xFF22C55E),
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text("Your files never leave your device", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        "All processing happens locally. No uploads. No accounts. No tracking.",
                        color = Color(0xFF8A8A8F),
                        fontSize = 12.sp,
                        lineHeight = 16.sp
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
    }
}

fun getFolderSize(file: File): Long {
    var size: Long = 0
    if (file.isDirectory) {
        file.listFiles()?.forEach { child ->
            size += getFolderSize(child)
        }
    } else {
        size = file.length()
    }
    return size
}

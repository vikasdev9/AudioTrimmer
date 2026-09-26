package com.example.audiotrimmer.presentation.Navigation

import android.content.Context
import android.content.Intent
import androidx.core.net.toUri
import androidx.navigation.NavController
import com.example.audiotrimmer.BuildConfig
import com.example.audiotrimmer.presentation.Screens.FeatureItem

fun HandleFeatureClick(
    tool: FeatureItem,
    navController: NavController,
    onFeedbackClick: () -> Unit,
    context: Context
) {
    when (tool.title) {
        "Audio Trimmer" -> navController.navigate(HOMESCREEN)
        "Video Trimmer" -> navController.navigate(ALLVIDEOSCREEN)
        "Video Speed" -> navController.navigate(ALLVIDEOSFORSPEEDSCREEN)
        "Extract Audio" -> navController.navigate(ALLVIDEOFORAUDIOEXTRACTSCREEN)
        "Audio Merge" -> navController.navigate(ALLAUDIOFORMERGESCREEN)
        "Multi-Crop Audio" -> navController.navigate(ALLSONGSFORMULTICROPSCREEN)
        "Multi-Crop Video" -> navController.navigate(ALLVIDEOSFORMULTICROPSCREEN)
        "Convert" -> navController.navigate(ALLSONGSFORCONVERTAUDIOFORMATSCREEN)
        "Record Audio" -> navController.navigate(RECORDAUDIOSCREEN)
        "Recent" -> navController.navigate(RECENTSCREEN)
        "Pro" -> navController.navigate(PROPACKAGESCREEN)
        "Theme" -> navController.navigate(THEMESELECTIONSCREEN)
        "Feedback" -> onFeedbackClick()
        "Privacy" -> {
            val intent = Intent(Intent.ACTION_VIEW).apply {
                data = "https://codexyze.github.io/audio_cutter.html".toUri()
            }
            context.startActivity(intent)
        }
        "Feature Request" -> {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = "mailto:${BuildConfig.FEEDBACK_EMAIL}".toUri()
                putExtra(Intent.EXTRA_SUBJECT, "Feature Request")
            }
            context.startActivity(Intent.createChooser(intent, "Send Email"))
        }
    }
}

package com.example.audiotrimmer.presentation.OnboardingScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.audiotrimmer.presentation.Navigation.SELECTFEATURESCREEN
import com.example.audiotrimmer.presentation.Navigation.ONBOARDINGSCREEN
import com.example.audiotrimmer.presentation.ViewModel.UserPrefViewModel
import kotlinx.coroutines.launch

@Composable
fun OnboardingScreen(
    navController: NavController,
    userPrefViewModel: UserPrefViewModel
) {
    val pagerState = rememberPagerState(pageCount = { 3 })
    val scope = rememberCoroutineScope()

    val onboardingData = listOf(
        OnboardingData(
            step = "STEP 01 OF 03",
            title = "Pick any file.",
            description = "Choose a video or audio file already on your device — nothing is uploaded, nothing leaves your phone.",
            icon = Icons.Outlined.FolderOpen
        ),
        OnboardingData(
            step = "STEP 02 OF 03",
            title = "Choose your tool.",
            description = "Trim, merge, crop, compress, convert, or record — pick the tool you need.",
            icon = Icons.Default.Build
        ),
        OnboardingData(
            step = "STEP 03 OF 03",
            title = "Export instantly.",
            description = "Processing happens right on your device. Save, share, or reuse your file in seconds.",
            icon = Icons.Default.Check
        )
    )

    Scaffold(
        containerColor = Color(0xFF0A0A0F)
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp)
        ) {
            // Top Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "TOOLKIT",
                    color = Color(0xFF8A8A8F),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
                Text(
                    text = "Skip",
                    color = Color(0xFF8A8A8F),
                    fontSize = 14.sp,
                    modifier = Modifier.clickable {
                        userPrefViewModel.completeOnboarding()
                        navController.navigate(SELECTFEATURESCREEN) {
                            popUpTo(ONBOARDINGSCREEN) { inclusive = true }
                        }
                    }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Hero Card & Text Section
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f)
            ) { page ->
                val data = onboardingData[page]
                Column {
                    HeroCard(data = data)
                    Spacer(modifier = Modifier.height(32.dp))
                    TextSection(data = data)
                }
            }

            // Bottom Navigation
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 40.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Pagination Dots
                Row(verticalAlignment = Alignment.CenterVertically) {
                    repeat(3) { index ->
                        val isActive = pagerState.currentPage == index
                        Box(
                            modifier = Modifier
                                .padding(horizontal = 4.dp)
                                .height(8.dp)
                                .width(if (isActive) 24.dp else 8.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(
                                    if (isActive) {
                                        Brush.horizontalGradient(
                                            colors = listOf(Color(0xFF7C3AED), Color(0xFF3B82F6))
                                        )
                                    } else {
                                        Brush.linearGradient(listOf(Color(0xFF3A3A40), Color(0xFF3A3A40)))
                                    }
                                )
                        )
                    }
                }

                // Next Button
                val nextButtonBrush = Brush.linearGradient(
                    colors = listOf(Color(0xFF7C3AED), Color(0xFF3B82F6))
                )
                IconButton(
                    onClick = {
                        if (pagerState.currentPage < 2) {
                            scope.launch {
                                pagerState.animateScrollToPage(pagerState.currentPage + 1)
                            }
                        } else {
                            userPrefViewModel.completeOnboarding()
                            navController.navigate(SELECTFEATURESCREEN) {
                                popUpTo(ONBOARDINGSCREEN) { inclusive = true }
                            }
                        }
                    },
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(nextButtonBrush)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Next",
                        tint = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun HeroCard(data: OnboardingData) {
    val heroBrush = Brush.linearGradient(
        colors = listOf(Color(0xFF7C3AED), Color(0xFF3B82F6)),
        start = Offset(0f, 0f),
        end = Offset(1000f, 1000f)
    )
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(4f / 3f)
            .clip(RoundedCornerShape(24.dp))
            .background(heroBrush)
    ) {
        // Soft lighter purple glow in upper-left
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(Color(0xFFC084FC).copy(alpha = 0.4f), Color.Transparent),
                        center = Offset(0f, 0f),
                        radius = 500f
                    )
                )
        )
        // Icon Badge
        Box(
            modifier = Modifier
                .size(72.dp)
                .align(Alignment.Center)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.2f))
                .border(1.dp, Color.White.copy(alpha = 0.3f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = data.icon,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(28.dp)
            )
        }

        // On-Device Badge
        Row(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color.Black.copy(alpha = 0.2f))
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(12.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "100% ON-DEVICE",
                color = Color.White,
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun TextSection(data: OnboardingData) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = data.step,
            color = Color(0xFF8A8A8F),
            fontSize = 11.sp,
            letterSpacing = 1.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = data.title,
            color = Color.White,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = data.description,
            color = Color(0xFF9A9AA0),
            fontSize = 14.sp,
            lineHeight = 20.sp
        )
    }
}

data class OnboardingData(
    val step: String,
    val title: String,
    val description: String,
    val icon: ImageVector
)

package com.example.audiotrimmer.presentation.Screens

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.automirrored.filled.PlaylistAddCheck
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.audiotrimmer.data.room.entity.RecentTable
import com.example.audiotrimmer.presentation.Navigation.*
import com.example.audiotrimmer.presentation.Screens.Tabs.*
import com.example.audiotrimmer.presentation.ViewModel.AdsViewModel
import com.example.audiotrimmer.presentation.ViewModel.RecentViewModel
import com.example.audiotrimmer.presentation.components.BannerAdView

@Composable
fun SelectFeatureScreen(
    navController: NavController,
    adsViewModel: AdsViewModel = hiltViewModel(),
    recentViewModel: RecentViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val bottomNavController = rememberNavController()
    var showFeedbackDialog by remember { mutableStateOf(false) }
    val isUserProState by adsViewModel.isUserProState.collectAsStateWithLifecycle()
    val recentFilesState by recentViewModel.getAllRecentEntriesState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        recentViewModel.getAllRecentEntries()
    }

    LaunchedEffect(showFeedbackDialog) {
        if (showFeedbackDialog) {
            adsViewModel.refreshIsUserProStatusForAds()
        }
    }

    val features = remember {
        listOf(
            FeatureItem("Video Trimmer", Icons.Default.VideoLibrary, "Cut clips precisely"),
            FeatureItem("Audio Trimmer", Icons.Default.ContentCut, "Slice sound to length"),
            FeatureItem("Video Merge", Icons.Default.Merge, "Stitch clips together"),
            FeatureItem("Audio Merge", Icons.Default.MusicNote, "Chain tracks in order"),
            FeatureItem("Multi-Crop Video", Icons.Default.Crop, "Multiple ranges at once"),
            FeatureItem("Multi-Crop Audio", Icons.Default.ContentCut, "Bulk audio clips"),
            FeatureItem("Compress", Icons.Default.FileDownload, "Smaller files, fast"),
            FeatureItem("Convert", Icons.Default.SwapHoriz, "Any format you need"),
            FeatureItem("Record Audio", Icons.Default.Mic, "Studio-quality capture"),
            FeatureItem("Extract Audio", Icons.Default.GraphicEq, "Pull sound from video"),
            FeatureItem("Video Speed", Icons.Default.Speed, "Adjust playback rate"),
            FeatureItem("Recent", Icons.Outlined.History, "View your works"),
            FeatureItem("Pro", Icons.Default.Star, "Unlock all features"),
            FeatureItem("Theme", Icons.Default.Palette, "Customize UI colors"),
            FeatureItem("Feedback", Icons.Default.RateReview, "Help us improve", isFeedbackAds = true),
            FeatureItem("Privacy", Icons.Default.PrivacyTip, "Our policies", isPrivacyPolicy = true),
            FeatureItem("Feature Request", Icons.Default.Lightbulb, "Suggest new tools", isFeatureRequest = true)
        )
    }

    Scaffold(
        containerColor = Color(0xFF0A0A0F),
        bottomBar = {
            DashboardBottomNav(bottomNavController)
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Box(modifier = Modifier.weight(1f)) {
                NavHost(
                    navController = bottomNavController,
                    startDestination = HomeTabRoute
                ) {
                    composable<HomeTabRoute> {
                        HomeTab(
                            navController = navController,
                            recentFiles = recentFilesState.data,
                            features = features,
                            onFeedbackClick = { showFeedbackDialog = true }
                        )
                    }
                    composable<ToolsTabRoute> {
                        ToolsTab(navController = navController, features = features)
                    }
                    composable<JobsTabRoute> {
                        JobsTab()
                    }
                    composable<HistoryTabRoute> {
                        HistoryTab(navController = navController)
                    }
                    composable<SettingsTabRoute> {
                        SettingsTab(navController = navController)
                    }
                }
            }

            BannerAdView(
                modifier = Modifier.fillMaxWidth(),
                adsViewModel = adsViewModel
            )
        }
    }

    if (showFeedbackDialog) {
        FeedbackDialog(
            isUserProState = isUserProState,
            onDismiss = { showFeedbackDialog = false },
            onWatchAds = {
                val activity = context as? Activity
                activity?.let {
                    adsViewModel.requestAndShowAd(it, {}, {})
                }
            },
            onBuyPro = {
                navController.navigate(PROPACKAGESCREEN)
            }
        )
    }
}

@Composable
fun RichTextTitle(prefix: String, gradientText: String) {
    Row {
        Text(
            text = prefix,
            color = Color.White,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = gradientText,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF7C3AED)
        )
    }
}

@Composable
fun BrowseBar(onBrowse: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .clip(RoundedCornerShape(32.dp))
            .background(Color(0xFF15151D))
            .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(32.dp))
            .clickable { onBrowse() }
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Outlined.FolderOpen,
                contentDescription = null,
                tint = Color(0xFF8A8A8F),
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "Browse your ...",
                color = Color(0xFF8A8A8F),
                fontSize = 16.sp
            )
        }
        
        Button(
            onClick = onBrowse,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .height(44.dp)
                .width(100.dp),
            contentPadding = PaddingValues(0.dp),
            shape = RoundedCornerShape(22.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.linearGradient(
                            colors = listOf(Color(0xFF7C3AED), Color(0xFF3B82F6))
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "BROWSE", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun SectionHeader(title: String, showSeeAll: Boolean = true, onSeeAll: () -> Unit = {}) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            color = Color.White,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.5.sp
        )
        if (showSeeAll) {
            Text(
                text = "See all",
                color = Color(0xFF8A8A8F),
                fontSize = 12.sp,
                modifier = Modifier.clickable { onSeeAll() }
            )
        }
    }
}

@Composable
fun RecentFileCard(file: RecentTable, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .width(160.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF15151D))
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.2f)
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        Brush.linearGradient(
                            colors = if (file.featureType.contains("Audio"))
                                listOf(Color(0xFF3B82F6), Color(0xFF1E3A8A))
                            else
                                listOf(Color(0xFFF97316), Color(0xFF991B1B))
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (file.featureType.contains("Video")) Icons.Default.PlayArrow else Icons.Default.MusicNote,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(32.dp)
                )
                
                // Duration badge
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(8.dp)
                        .background(Color.Black.copy(alpha = 0.6f), RoundedCornerShape(4.dp))
                        .padding(horizontal = 4.dp, vertical = 2.dp)
                ) {
                    Text(text = "01:24", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = file.output_name,
                color = Color.White,
                fontSize = 12.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun EmptyRecentFiles() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .background(Color(0xFF15151D), RoundedCornerShape(16.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "No recent files", color = Color(0xFF8A8A8F))
    }
}

@Composable
fun QuickToolCard(tool: FeatureItem, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF15151D))
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF1F1F29)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = tool.icon,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = tool.title.split(" ").first(),
                color = Color.White,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun ToolGridCard(tool: FeatureItem, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF15151D))
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.linearGradient(
                            listOf(Color(0xFF7C3AED), Color(0xFF3B82F6))
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = tool.icon,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = tool.title,
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = tool.description,
                color = Color(0xFF8A8A8F),
                fontSize = 12.sp,
                lineHeight = 16.sp
            )
        }
    }
}

@Composable
fun ActiveJobCard(fileName: String, operation: String, progress: Float, icon: ImageVector) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Color(0xFF15151D))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(contentAlignment = Alignment.Center) {
            CircularProgressIndicator(
                progress = { progress },
                modifier = Modifier.size(56.dp),
                color = Color(0xFF7C3AED),
                strokeWidth = 4.dp,
                trackColor = Color(0xFF1F1F29)
            )
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = fileName, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(text = "$operation - ${(progress * 100).toInt()}%", color = Color(0xFF8A8A8F), fontSize = 13.sp)
        }
        IconButton(
            onClick = { },
            modifier = Modifier
                .size(32.dp)
                .clip(CircleShape)
                .background(Color(0xFF1F1F29))
        ) {
            Icon(Icons.Default.Close, contentDescription = "Cancel", tint = Color(0xFF8A8A8F), modifier = Modifier.size(16.dp))
        }
    }
}

@Composable
fun CompletedJobCard(fileName: String, operation: String, time: String, size: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Color(0xFF15151D))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(Color(0xFF22C55E).copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Check, contentDescription = null, tint = Color(0xFF22C55E), modifier = Modifier.size(20.dp))
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(text = fileName, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(text = "$operation - $time - $size", color = Color(0xFF8A8A8F), fontSize = 13.sp)
        }
    }
}

@Composable
fun DashboardBottomNav(navController: NavController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
            .height(64.dp)
            .clip(RoundedCornerShape(32.dp))
            .background(Color(0xFF15151D).copy(alpha = 0.9f))
            .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(32.dp)),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            val tabs = listOf(
                Triple(Icons.Outlined.Home, "Home", HomeTabRoute),
                Triple(Icons.Default.Layers, "Tools", ToolsTabRoute),
                Triple(Icons.AutoMirrored.Filled.PlaylistAddCheck, "Jobs", JobsTabRoute),
                Triple(Icons.Default.History, "History", HistoryTabRoute),
                Triple(Icons.Outlined.Settings, "Settings", SettingsTabRoute)
            )

            tabs.forEach { (icon, label, route) ->
                val isSelected = currentDestination?.hierarchy?.any { it.hasRoute(route::class) } == true
                
                if (isSelected) {
                    Box(
                        modifier = Modifier
                            .height(40.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(Color(0xFF7C3AED), Color(0xFF3B82F6))
                                )
                            )
                            .padding(horizontal = 16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = label, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                } else {
                    IconButton(onClick = {
                        navController.navigate(route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = Color(0xFF8A8A8F),
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun FeedbackDialog(
    isUserProState: com.example.audiotrimmer.domain.StateHandeling.IsUserProState,
    onDismiss: () -> Unit,
    onWatchAds: () -> Unit,
    onBuyPro: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            shape = RoundedCornerShape(28.dp),
            color = Color(0xFF15151D),
            tonalElevation = 8.dp
        ) {
            Column(
                modifier = Modifier.padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = null,
                    modifier = Modifier.size(48.dp),
                    tint = Color(0xFFFF6B9D)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "A Small Help Goes a Long Way 🤍",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(20.dp))
                
                if (isUserProState.data) {
                    Text(
                        text = "You already did a lot by going Pro. Thank you!",
                        color = Color.White.copy(alpha = 0.8f),
                        textAlign = TextAlign.Center
                    )
                } else {
                    Text(
                        text = "Watching a short ad helps support this independent app and keeps updates coming.",
                        color = Color.White.copy(alpha = 0.8f),
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(28.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    if (!isUserProState.data) {
                        Button(
                            onClick = onWatchAds,
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6B9D))
                        ) {
                            Text("Watch Ad", color = Color.White)
                        }
                    }
                    TextButton(
                        onClick = onBuyPro,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Go Pro", color = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsSection(title: String, content: @Composable ColumnScope.() -> Unit) {
    Column {
        Text(text = title, color = Color(0xFF8A8A8F), fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.5.sp)
        Spacer(modifier = Modifier.height(12.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0xFF15151D))
                .padding(vertical = 8.dp)
        ) {
            content()
        }
    }
}

@Composable
fun SettingsToggleItem(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Medium)
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = Color(0xFF7C3AED),
                uncheckedThumbColor = Color.Gray,
                uncheckedTrackColor = Color(0xFF1F1F29)
            )
        )
    }
}

@Composable
fun SettingsSelectorItem(label: String, value: String, accentColor: Color?, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Medium)
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (accentColor != null) {
                Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(accentColor))
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(text = value, color = Color(0xFF8A8A8F), fontSize = 14.sp)
            Spacer(modifier = Modifier.width(8.dp))
            Icon(Icons.AutoMirrored.Filled.ArrowForwardIos, contentDescription = null, tint = Color(0xFF3A3A40), modifier = Modifier.size(12.dp))
        }
    }
}

data class FeatureItem(
    val title: String,
    val icon: ImageVector,
    val description: String = "",
    val isComingSoon: Boolean = false,
    val isFeatureRequest: Boolean = false,
    val isFeedbackAds: Boolean = false,
    val isPrivacyPolicy: Boolean = false
)

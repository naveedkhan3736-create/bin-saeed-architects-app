package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.BinSaeedLogo
import com.example.ui.navigation.NavigationScreens
import com.example.ui.navigation.Screen
import com.example.ui.screens.AboutScreen
import com.example.ui.screens.ContactScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ProjectDetailSheet
import com.example.ui.screens.ProjectsScreen
import com.example.ui.screens.ServicesScreen
import com.example.ui.theme.ArchCharcoal
import com.example.ui.theme.ArchCream
import com.example.ui.theme.ArchGold
import com.example.ui.theme.ArchSlate
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.ArchViewModel
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    private val viewModel: ArchViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                var showSplash by remember { mutableStateOf(true) }

                // Simulated Premium Splash Screen with Logo spring animation
                if (showSplash) {
                    SplashScreen(
                        onSplashFinished = { showSplash = false }
                    )
                } else {
                    MainWorkspace(viewModel = viewModel)
                }
            }
        }
    }
}

@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
    onSplashFinished: () -> Unit
) {
    val scale = remember { Animatable(0.5f) }
    val alpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        // Trigger elegant springs simultaneously
        scale.animateTo(
            targetValue = 1f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessLow
            )
        )
        alpha.animateTo(1f, animationSpec = tween(1200))
        
        delay(1400) // luxurious pause
        onSplashFinished()
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ArchCream),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .scale(scale.value)
                .padding(24.dp)
        ) {
            BinSaeedLogo(size = 140.dp, showText = true)
        }
    }
}

@Composable
fun MainWorkspace(
    viewModel: ArchViewModel
) {
    var currentTab by remember { mutableStateOf<Screen>(Screen.Home) }
    
    // Allows deep-linking service types between tabs (e.g. from Services or details sheet to contact)
    var preselectedServiceInput by remember { mutableStateOf("") }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            // Standard Material 3 Navigation Bar
            NavigationBar(
                containerColor = ArchCream,
                tonalElevation = 8.dp,
                modifier = Modifier.navigationBarsPadding() // Protect Gesture controls safely
            ) {
                NavigationScreens.forEach { screen ->
                    val isSelected = currentTab.route == screen.route
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = {
                            if (!isSelected) {
                                // Clear preselected links if navigating manually
                                preselectedServiceInput = ""
                                currentTab = screen
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = if (isSelected) screen.iconFilled else screen.iconOutlined,
                                contentDescription = screen.title
                            )
                        },
                        label = {
                            Text(
                                text = screen.title,
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = ArchCharcoal,
                            unselectedIconColor = ArchSlate,
                            selectedTextColor = ArchCharcoal,
                            unselectedTextColor = ArchSlate,
                            indicatorColor = ArchGold.copy(alpha = 0.2f)
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        // Animated Crossfades when switching between workspaces
        AnimatedContent(
            targetState = currentTab,
            modifier = Modifier.padding(innerPadding),
            transitionSpec = {
                fadeIn(animationSpec = tween(250)).togetherWith(fadeOut(animationSpec = tween(200)))
            },
            label = "tab_crossfade"
        ) { tabState ->
            when (tabState) {
                is Screen.Home -> {
                    HomeScreen(
                        viewModel = viewModel,
                        onNavigateToContact = {
                            preselectedServiceInput = ""
                            currentTab = Screen.Contact
                        },
                        onNavigateToServices = {
                            currentTab = Screen.Services
                        }
                    )
                }
                is Screen.Services -> {
                    ServicesScreen(
                        onNavigateToContact = { serviceName ->
                            preselectedServiceInput = serviceName
                            currentTab = Screen.Contact
                        }
                    )
                }
                is Screen.Projects -> {
                    ProjectsScreen(
                        viewModel = viewModel
                    )
                }
                is Screen.About -> {
                    AboutScreen(
                        viewModel = viewModel
                    )
                }
                is Screen.Contact -> {
                    ContactScreen(
                        viewModel = viewModel,
                        preselectedService = preselectedServiceInput
                    )
                }
            }
        }

        // Global Bottom Sheet for Project Details
        ProjectDetailSheet(
            viewModel = viewModel,
            onNavigateToContact = { selectedProjectTitle ->
                preselectedServiceInput = "Inquiry: $selectedProjectTitle"
                currentTab = Screen.Contact
            }
        )
    }
}

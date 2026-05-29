package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.*
import com.example.ui.theme.ArchGoldLight
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Hearing
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Chat
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ProjectItem
import com.example.ui.components.BinSaeedLogo
import com.example.ui.components.DraftingCanvas
import com.example.ui.theme.ArchCharcoal
import com.example.ui.theme.ArchCream
import com.example.ui.theme.ArchDivider
import com.example.ui.theme.ArchGold
import com.example.ui.theme.ArchGoldTransparent
import com.example.ui.theme.ArchHighlight
import com.example.ui.theme.ArchMuted
import com.example.ui.theme.ArchSlate
import com.example.ui.theme.ArchWhite
import com.example.ui.viewmodel.ArchViewModel
import kotlinx.coroutines.delay

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: ArchViewModel,
    onNavigateToContact: () -> Unit,
    onNavigateToServices: () -> Unit
) {
    val scrollState = rememberScrollState()
    val allProjects = viewModel.allProjects.take(3) // Top 3 featured projects
    
    // Dynamic testimonial rotate animation
    val testimonials = listOf(
        Testimonial("Mr. Sohail Alam", "DHA Karachi", "Bin Saeed Architects designed our duplex villa beautifully. Their spatial planning, precision, and 3D interior visualization gave us a timeless residential experience. Exceptional detail!"),
        Testimonial("Sardar Tariq", "Islamabad Project", "Highly professional team. They designed our corporate plaza to maximize daylight and architectural space structure elegantly. Highly recommended!"),
        Testimonial("Naveed Ahmed", "Modern Home Client", "Their expertise in architectural design, floor planning, and modern exterior design helped us realize our dream home flawlessly.")
    )
    var currentTestimonialIndex by remember { mutableStateOf(0) }
    
    LaunchedEffect(Unit) {
        while(true) {
            delay(6000)
            currentTestimonialIndex = (currentTestimonialIndex + 1) % testimonials.size
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ArchCream)
            .verticalScroll(scrollState)
    ) {
        // App header containing custom brand logo
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(ArchCream)
                .padding(vertical = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            BinSaeedLogo(size = 80.dp, showText = true)
        }

        // Hero Section using beautiful vectors and blueprint CAD Drafting Canvas
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .background(ArchCharcoal)
        ) {
            // Drafting CAD animation canvas (Infinite live vectors)
            DraftingCanvas(modifier = Modifier.fillMaxSize())

            // Gradient cover overlay
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                ArchCharcoal.copy(alpha = 0.5f),
                                ArchCharcoal.copy(alpha = 0.95f)
                            )
                        )
                    )
            )

            // Dynamic card layered over the blueprint draft illustrating luxury
            Card(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(horizontal = 24.dp, vertical = 20.dp)
                    .fillMaxWidth()
                    .widthIn(max = 600.dp),
                colors = CardDefaults.cardColors(containerColor = ArchWhite.copy(alpha = 0.92f)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "BIN SAEED ARCHITECTS",
                        color = ArchGold,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Designing Modern Spaces with Creativity & Precision",
                        color = ArchCharcoal,
                        fontSize = 17.sp,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 22.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Professional Welcome & Introduction Block
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
        ) {
            Text(
                text = "CRAFTING TIMELESS SPACES",
                color = ArchGold,
                style = MaterialTheme.typography.labelMedium
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Welcome to Bin Saeed Architects",
                color = ArchCharcoal,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "At Bin Saeed Architects, we synthesize functional interior flow, elegant structural geometry, and cutting-edge 3D visualization. We convert structural blueprints into premium living and working experiences across Pakistan.",
                color = ArchMuted,
                style = MaterialTheme.typography.bodyLarge,
                lineHeight = 22.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Quick Contact Buttons from requirements
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = { onNavigateToContact() },
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .testTag("home_contact_button"),
                    colors = ButtonDefaults.buttonColors(containerColor = ArchCharcoal),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Call,
                        contentDescription = "Contact Info",
                        tint = ArchWhite,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Get free Consultation", color = ArchWhite, fontWeight = FontWeight.Bold)
                }

                OutlinedButton(
                    onClick = { onNavigateToServices() },
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = ArchCharcoal)
                ) {
                    Text("Our Services", color = ArchCharcoal, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(36.dp))

        // Featured Project Sector with Slider Mock/List
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            PaddingValues(horizontal = 24.dp).let {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "PORTFOLIO HIGHLIGHTS",
                            color = ArchGold,
                            style = MaterialTheme.typography.labelMedium
                        )
                        Text(
                            text = "Featured Projects",
                            color = ArchCharcoal,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Horizontal Featured Cards
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                allProjects.forEach { project ->
                    FeaturedProjectCard(
                        project = project,
                        viewModel = viewModel,
                        onClick = { viewModel.selectProject(project) }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(36.dp))

        // Testimonial Section (Beautiful animated carousel)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .shadow(4.dp, shape = RoundedCornerShape(16.dp)),
            colors = CardDefaults.cardColors(containerColor = ArchHighlight),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = "Star Rating",
                        tint = ArchGold,
                        modifier = Modifier.size(20.dp)
                    )
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = "Star Rating",
                        tint = ArchGold,
                        modifier = Modifier.size(20.dp)
                    )
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = "Star Rating",
                        tint = ArchGold,
                        modifier = Modifier.size(20.dp)
                    )
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = "Star Rating",
                        tint = ArchGold,
                        modifier = Modifier.size(20.dp)
                    )
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = "Star Rating",
                        tint = ArchGold,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "TESTIMONIALS",
                        color = ArchGold,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp)
                ) {
                    testimonials.forEachIndexed { idx, testimonial ->
                        androidx.compose.animation.AnimatedVisibility(
                            visible = currentTestimonialIndex == idx,
                            enter = fadeIn(),
                            exit = fadeOut(),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            Column {
                                Text(
                                    text = "\"${testimonial.quote}\"",
                                    color = ArchSlate,
                                    fontSize = 14.sp,
                                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                                    lineHeight = 20.sp,
                                    maxLines = 4,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = testimonial.clientName,
                                        color = ArchCharcoal,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp
                                    )
                                    Text(
                                        text = testimonial.location,
                                        color = ArchMuted,
                                        fontSize = 12.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(48.dp))
    }
}

@Composable
fun FeaturedProjectCard(
    project: ProjectItem,
    viewModel: ArchViewModel,
    onClick: () -> Unit
) {
    val isSaved by viewModel.isProjectSavedState(project.id).collectAsState(initial = false)

    Card(
        modifier = Modifier
            .width(280.dp)
            .height(290.dp)
            .shadow(2.dp, shape = RoundedCornerShape(12.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = ArchWhite)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Simulated gorgeous architectural illustration card header using vector geometry blocks
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .background(
                        Brush.linearGradient(
                            colors = listOf(ArchCharcoal, ArchSlate)
                        )
                    )
            ) {
                // Background design details
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = this.size.width
                    val h = this.size.height
                    // Draw intersecting luxury gold lines and angle brackets
                    drawLine(
                        color = ArchGold.copy(alpha = 0.4f),
                        start = Offset(0f, h * 0.2f),
                        end = Offset(w, h * 0.8f),
                        strokeWidth = 1.5f
                    )
                    drawLine(
                        color = ArchGold,
                        start = Offset(w * 0.8f, 0f),
                        end = Offset(w * 0.8f, h),
                        strokeWidth = 1f
                    )
                    drawRect(
                        color = ArchGold.copy(alpha = 0.08f),
                        topLeft = Offset(w * 0.2f, h * 0.1f),
                        size = androidx.compose.ui.geometry.Size(w * 0.4f, h * 0.5f)
                    )
                }

                // Category Tag
                Box(
                    modifier = Modifier
                        .padding(12.dp)
                        .background(ArchGold, shape = RoundedCornerShape(4.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = project.category.uppercase(),
                        color = ArchWhite,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                }

                // Save/Bookmark Heart Button (Dynamic persistence)
                IconButton(
                    onClick = { viewModel.toggleSaveProject(project) },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .background(ArchWhite.copy(alpha = 0.8f), shape = CircleShape)
                        .size(32.dp)
                ) {
                    Icon(
                        imageVector = if (isSaved) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                        contentDescription = "Bookmark Project",
                        tint = if (isSaved) Color.Red else ArchCharcoal,
                        modifier = Modifier.size(17.dp)
                    )
                }

                // Subtitle overlays
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(12.dp)
                ) {
                    Text(
                        text = project.location,
                        color = ArchGoldLight,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            // Description and titles
            Column(
                modifier = Modifier
                    .padding(14.dp)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = project.title,
                        color = ArchCharcoal,
                        fontSize = 16.sp,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = project.subtitle,
                        color = ArchMuted,
                        fontSize = 12.sp,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        lineHeight = 16.sp
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = project.area,
                        color = ArchGold,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 12.sp
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "View details",
                            color = ArchCharcoal,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.Filled.ArrowForward,
                            contentDescription = "Details",
                            tint = ArchCharcoal,
                            modifier = Modifier.size(12.dp)
                        )
                    }
                }
            }
        }
    }
}

data class Testimonial(
    val clientName: String,
    val location: String,
    val quote: String
)

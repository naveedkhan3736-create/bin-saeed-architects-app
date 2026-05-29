package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FolderSpecial
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.SavedProject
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

@Composable
fun AboutScreen(
    modifier: Modifier = Modifier,
    viewModel: ArchViewModel
) {
    val savedProjects by viewModel.savedProjects.collectAsState()

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(ArchCream),
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // Corporate Heading Block
        item {
            Column {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "ESTABLISHED EXPERTISE",
                    color = ArchGold,
                    style = MaterialTheme.typography.labelMedium
                )
                Text(
                    text = "About Our Studio",
                    color = ArchCharcoal,
                    style = MaterialTheme.typography.displayMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Beautiful Statement Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(2.dp, shape = RoundedCornerShape(12.dp)),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = ArchWhite)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        text = "BIN SAEED ARCHITECTS",
                        color = ArchGold,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Bin Saeed Architects is a modern architectural design studio specializing in residential and commercial projects. We provide creative architectural solutions including floor planning, 3D visualization, exterior elevation design, and modern space planning. Our goal is to combine functionality, aesthetics, and innovation to create timeless architectural experiences.",
                        color = ArchCharcoal,
                        style = MaterialTheme.typography.bodyLarge,
                        lineHeight = 22.sp,
                        fontFamily = FontFamily.SansSerif
                    )
                }
            }
        }

        // Core Values Block (Aesthetics, Precision, Innovation)
        item {
            Column {
                Text(
                    text = "OUR DESIGN APPROACH",
                    color = ArchGold,
                    style = MaterialTheme.typography.labelMedium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Core Pillars of Work",
                    color = ArchCharcoal,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    PhilosophyCard(
                        modifier = Modifier.weight(1f),
                        title = "Functionality",
                        desc = "Spaces organized meticulously for ergonomic flow."
                    )
                    PhilosophyCard(
                        modifier = Modifier.weight(1f),
                        title = "Aesthetics",
                        desc = "Striking symmetry balancing dark slate and gold."
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    PhilosophyCard(
                        modifier = Modifier.weight(1f),
                        title = "Precision",
                        desc = "Millimeter accuracy on blueprint drafts."
                    )
                    PhilosophyCard(
                        modifier = Modifier.weight(1f),
                        title = "Innovation",
                        desc = "Immersive computer 3D renderings and concepts."
                    )
                }
            }
        }

        // Local Persistence: Curated saved client folder
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.Bookmark,
                    contentDescription = "Saved projects",
                    tint = ArchGold,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "YOUR PORTFOLIO BRIEFCASE",
                    color = ArchGold,
                    style = MaterialTheme.typography.labelMedium
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Saved Inspirations (${savedProjects.size})",
                color = ArchCharcoal,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Keep track of floor plans, elevations, and render concepts you like for your upcoming consultation with our architect.",
                color = ArchMuted,
                style = MaterialTheme.typography.bodyMedium,
                lineHeight = 18.sp
            )
        }

        if (savedProjects.isEmpty()) {
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(1.dp, shape = RoundedCornerShape(12.dp)),
                    colors = CardDefaults.cardColors(containerColor = ArchHighlight),
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, ArchDivider)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.FolderSpecial,
                            contentDescription = "Saved folder",
                            tint = ArchMuted.copy(alpha = 0.5f),
                            modifier = Modifier.size(44.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Your briefcase is empty",
                            color = ArchSlate,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "Tap the heart on any project in our Architecture Gallery to save it here.",
                            color = ArchMuted,
                            fontSize = 11.sp,
                            lineHeight = 16.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )
                    }
                }
            }
        } else {
            items(savedProjects, key = { it.id }) { saved ->
                SavedProjectListItem(
                    project = saved,
                    onDelete = {
                        // Find matching static item or delete directly by ID
                        val matchingItem = viewModel.allProjects.find { it.id == saved.id }
                        if (matchingItem != null) {
                            viewModel.toggleSaveProject(matchingItem)
                        } else {
                            // Fallback to delete by toggling
                            viewModel.toggleSaveProject(
                                viewModel.allProjects.firstOrNull() ?: return@SavedProjectListItem
                            )
                        }
                    },
                    onClick = {
                        val matchingItem = viewModel.allProjects.find { it.id == saved.id }
                        viewModel.selectProject(matchingItem)
                    }
                )
            }
        }

        item {
            Spacer(modifier = Modifier.height(48.dp))
        }
    }
}

@Composable
fun PhilosophyCard(
    modifier: Modifier = Modifier,
    title: String,
    desc: String
) {
    Card(
        modifier = modifier.shadow(1.dp, shape = RoundedCornerShape(8.dp)),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = ArchWhite)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = title,
                color = ArchGold,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = desc,
                color = ArchSlate,
                fontSize = 11.sp,
                lineHeight = 15.sp
            )
        }
    }
}

@Composable
fun SavedProjectListItem(
    project: SavedProject,
    onDelete: () -> Unit,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .shadow(1.dp, shape = RoundedCornerShape(8.dp)),
        colors = CardDefaults.cardColors(containerColor = ArchWhite),
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Left small color indicator
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(ArchGoldTransparent, shape = RoundedCornerShape(6.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.Favorite,
                    contentDescription = "Saved",
                    tint = ArchGold,
                    modifier = Modifier.size(18.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = project.title,
                    color = ArchCharcoal,
                    fontSize = 14.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = project.category,
                    color = ArchMuted,
                    fontSize = 11.sp
                )
            }

            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Filled.Delete,
                    contentDescription = "Delete",
                    tint = ArchMuted.copy(alpha = 0.8f),
                    modifier = Modifier.size(20.dp)
                )
            }

            Icon(
                imageVector = Icons.Filled.KeyboardArrowRight,
                contentDescription = "Open",
                tint = ArchDivider,
                modifier = Modifier.size(22.dp)
            )
        }
    }
}

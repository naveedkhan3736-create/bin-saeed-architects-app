package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ProjectItem
import com.example.ui.theme.ArchCharcoal
import com.example.ui.theme.ArchCream
import com.example.ui.theme.ArchDivider
import com.example.ui.theme.ArchGold
import com.example.ui.theme.ArchGoldLight
import com.example.ui.theme.ArchGoldTransparent
import com.example.ui.theme.ArchHighlight
import com.example.ui.theme.ArchMuted
import com.example.ui.theme.ArchSlate
import com.example.ui.theme.ArchWarmGray
import com.example.ui.theme.ArchWhite
import com.example.ui.viewmodel.ArchViewModel

@Composable
fun ProjectsScreen(
    modifier: Modifier = Modifier,
    viewModel: ArchViewModel
) {
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val filteredProjects by viewModel.filteredProjects.collectAsState()

    val categories = listOf("All", "Residential", "Commercial", "3D Render")

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ArchCream)
            .padding(horizontal = 24.dp)
    ) {
        Spacer(modifier = Modifier.height(28.dp))

        // Title and Category Track
        Text(
            text = "PORTFOLIO EXPERIENCE",
            color = ArchGold,
            style = MaterialTheme.typography.labelMedium
        )
        Text(
            text = "Our Architecture Gallery",
            color = ArchCharcoal,
            style = MaterialTheme.typography.displayMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(10.dp))

        // Search Bar with architectural accents
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { viewModel.updateSearchQuery(it) },
            modifier = Modifier.fillMaxWidth().shadow(1.dp, RoundedCornerShape(8.dp)),
            placeholder = { Text("Search projects, locations, style variants...", color = ArchMuted) },
            leadingIcon = { Icon(imageVector = Icons.Filled.Search, contentDescription = "Search", tint = ArchGold) },
            trailingIcon = if (searchQuery.isNotEmpty()) {
                {
                    IconButton(onClick = { viewModel.updateSearchQuery("") }) {
                        Icon(imageVector = Icons.Filled.Close, contentDescription = "Clear", tint = ArchCharcoal)
                    }
                }
            } else null,
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = ArchWhite,
                unfocusedContainerColor = ArchWhite,
                focusedBorderColor = ArchGold,
                unfocusedBorderColor = ArchDivider,
                cursorColor = ArchCharcoal,
                focusedTextColor = ArchCharcoal,
                unfocusedTextColor = ArchCharcoal
            ),
            shape = RoundedCornerShape(8.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Horizontal Category Pill Selector
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            categories.forEach { category ->
                val isSelected = selectedCategory == category
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(if (isSelected) ArchCharcoal else ArchWarmGray)
                        .clickable { viewModel.selectCategory(category) }
                        .padding(horizontal = 18.dp, vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = category,
                        color = if (isSelected) ArchWhite else ArchSlate,
                        fontSize = 13.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Project Grid
        if (filteredProjects.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = "Not found",
                        tint = ArchMuted.copy(alpha = 0.5f),
                        modifier = Modifier.size(56.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "No matching projects found",
                        color = ArchMuted,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "Try refining your search text or filter tabs.",
                        color = ArchMuted.copy(alpha = 0.8f),
                        fontSize = 13.sp
                    )
                }
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 145.dp),
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(filteredProjects) { project ->
                    ProjectGridItemCard(
                        project = project,
                        viewModel = viewModel,
                        onClick = { viewModel.selectProject(project) }
                    )
                }
            }
        }
    }
}

@Composable
fun ProjectGridItemCard(
    project: ProjectItem,
    viewModel: ArchViewModel,
    onClick: () -> Unit
) {
    val isSaved by viewModel.isProjectSavedState(project.id).collectAsState(initial = false)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.82f)
            .shadow(1.dp, shape = RoundedCornerShape(12.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = ArchWhite)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Stylized Modern Architectural Visual representation
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.55f)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(ArchSlate, ArchCharcoal)
                        )
                    )
            ) {
                // Precise coordinate vectors
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = this.size.width
                    val h = this.size.height
                    
                    // Draw clean luxury alignment diagonals
                    drawLine(
                        color = ArchGold.copy(alpha = 0.25f),
                        start = Offset(0f, h),
                        end = Offset(w, 0f),
                        strokeWidth = 1f
                    )
                    drawLine(
                        color = ArchGold.copy(alpha = 0.3f),
                        start = Offset(0f, h * 0.5f),
                        end = Offset(w, h * 0.5f),
                        strokeWidth = 0.8f
                    )
                    
                    // Draw stylized block vectors (representing architectural structural building envelopes)
                    drawRect(
                        color = ArchGold,
                        topLeft = Offset(w * 0.3f, h * 0.25f),
                        size = androidx.compose.ui.geometry.Size(w * 0.4f, h * 0.6f),
                        style = androidx.compose.ui.graphics.drawscope.Stroke(width = 1.5f)
                    )
                }

                // Bookmark icon button aligned to top right
                IconButton(
                    onClick = { viewModel.toggleSaveProject(project) },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(6.dp)
                        .background(ArchWhite.copy(alpha = 0.85f), shape = CircleShape)
                        .size(28.dp)
                ) {
                    Icon(
                        imageVector = if (isSaved) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                        contentDescription = "Bookmark Project",
                        tint = if (isSaved) Color.Red else ArchCharcoal,
                        modifier = Modifier.size(15.dp)
                    )
                }

                // Category overlay pill aligned to bottom left
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(8.dp)
                        .background(ArchGold, shape = RoundedCornerShape(4.dp))
                        .padding(horizontal = 6.dp, vertical = 2.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = project.category.uppercase(),
                        color = ArchWhite,
                        fontSize = 8.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.5.sp
                    )
                }
            }

            // Description block at bottom of card
            Column(
                modifier = Modifier
                    .weight(0.45f)
                    .padding(10.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = project.title,
                        color = ArchCharcoal,
                        fontSize = 14.sp,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    
                    Spacer(modifier = Modifier.height(2.dp))
                    
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.LocationOn,
                            contentDescription = "Location",
                            tint = ArchMuted,
                            modifier = Modifier.size(10.dp)
                        )
                        Spacer(modifier = Modifier.width(3.dp))
                        Text(
                            text = project.location,
                            color = ArchMuted,
                            fontSize = 11.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Text(
                    text = project.area,
                    color = ArchGold,
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.sp
                )
            }
        }
    }
}

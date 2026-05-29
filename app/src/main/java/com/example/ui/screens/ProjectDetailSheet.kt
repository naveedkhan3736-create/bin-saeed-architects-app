package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.NavigateNext
import androidx.compose.material.icons.filled.Square
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ProjectItem
import com.example.ui.theme.ArchCharcoal
import com.example.ui.theme.ArchCream
import com.example.ui.theme.ArchDivider
import com.example.ui.theme.ArchGold
import com.example.ui.theme.ArchGoldTransparent
import com.example.ui.theme.ArchMuted
import com.example.ui.theme.ArchSlate
import com.example.ui.theme.ArchWhite
import com.example.ui.viewmodel.ArchViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ProjectDetailSheet(
    viewModel: ArchViewModel,
    onNavigateToContact: (String) -> Unit
) {
    val project by viewModel.selectedProject.collectAsState()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    if (project != null) {
        val activeProj = project!!
        val isSaved by viewModel.isProjectSavedState(activeProj.id).collectAsState(initial = false)

        ModalBottomSheet(
            onDismissRequest = { viewModel.selectProject(null) },
            sheetState = sheetState,
            containerColor = ArchCream,
            dragHandle = {
                Box(
                    modifier = Modifier
                        .padding(vertical = 12.dp)
                        .size(width = 40.dp, height = 4.dp)
                        .background(ArchDivider, shape = RoundedCornerShape(2.dp))
                )
            }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.88f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp)
            ) {
                // Top Header Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = activeProj.category.uppercase(),
                            color = ArchGold,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                        Text(
                            text = activeProj.title,
                            color = ArchCharcoal,
                            fontSize = 24.sp,
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(top = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.LocationOn,
                                contentDescription = "Location",
                                tint = ArchMuted,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = activeProj.location,
                                color = ArchMuted,
                                fontSize = 13.sp
                            )
                        }
                    }

                    // Toggle Heart Persistence in Bottom Sheet
                    IconButton(
                        onClick = { viewModel.toggleSaveProject(activeProj) },
                        modifier = Modifier
                            .background(ArchWhite, shape = CircleShape)
                            .shadow(1.dp, CircleShape)
                    ) {
                        Icon(
                            imageVector = if (isSaved) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                            contentDescription = "Save project",
                            tint = if (isSaved) Color.Red else ArchCharcoal
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Modern Architectural CAD schematic placeholder
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = ArchCharcoal)
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val w = size.width
                            val h = size.height

                            // Draw structured architectural guide boundaries
                            drawLine(
                                color = ArchGold.copy(alpha = 0.3f),
                                start = Offset(w * 0.1f, 0f),
                                end = Offset(w * 0.1f, h),
                                strokeWidth = 1f
                            )
                            drawLine(
                                color = ArchGold.copy(alpha = 0.3f),
                                start = Offset(w * 0.9f, 0f),
                                end = Offset(w * 0.9f, h),
                                strokeWidth = 1f
                            )
                            
                            // Concentric compass lines
                            drawCircle(
                                color = ArchGold.copy(alpha = 0.15f),
                                center = Offset(w * 0.5f, h * 0.5f),
                                radius = h * 0.4f,
                                style = androidx.compose.ui.graphics.drawscope.Stroke(width = 1f)
                            )

                            // Crosshair ticks
                            drawLine(
                                color = ArchGold,
                                start = Offset(w * 0.5f - 20f, h * 0.5f),
                                end = Offset(w * 0.5f + 20f, h * 0.5f),
                                strokeWidth = 1.5f
                            )
                            drawLine(
                                color = ArchGold,
                                start = Offset(w * 0.5f, h * 0.5f - 20f),
                                end = Offset(w * 0.5f, h * 0.5f + 20f),
                                strokeWidth = 1.5f
                            )
                        }

                        // Text indicating concept scale
                        Text(
                            text = "3D PERSPECTIVE CONCEPT",
                            color = ArchGold,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp,
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .padding(12.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Specification visual metrics deck
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SpecTile(
                        modifier = Modifier.weight(1f),
                        label = "COVERED AREA",
                        value = activeProj.area
                    )
                    SpecTile(
                        modifier = Modifier.weight(1f),
                        label = "ARCH STYLE",
                        value = activeProj.style
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Description
                Text(
                    text = "PROJECT OVERVIEW",
                    color = ArchGold,
                    style = MaterialTheme.typography.labelMedium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = activeProj.description,
                    color = ArchSlate,
                    style = MaterialTheme.typography.bodyLarge,
                    lineHeight = 22.sp,
                    fontFamily = FontFamily.SansSerif
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Key Materials Used
                Text(
                    text = "SPECIFIED MATERIALS",
                    color = ArchGold,
                    style = MaterialTheme.typography.labelMedium
                )
                Spacer(modifier = Modifier.height(8.dp))
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    activeProj.keyMaterials.forEach { material ->
                        Box(
                            modifier = Modifier
                                .background(ArchWhite, shape = RoundedCornerShape(4.dp))
                                .shadow(0.5.dp, RoundedCornerShape(4.dp))
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = material,
                                color = ArchCharcoal,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Key Highlights
                Text(
                    text = "DESIGN HIGHLIGHTS",
                    color = ArchGold,
                    style = MaterialTheme.typography.labelMedium
                )
                Spacer(modifier = Modifier.height(8.dp))
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    activeProj.highlights.forEach { highlight ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Square,
                                contentDescription = "Bullet",
                                tint = ArchGold,
                                modifier = Modifier.size(8.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = highlight,
                                color = ArchSlate,
                                fontSize = 14.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // CTA Button linked with seamless contact screen redirect
                Button(
                    onClick = {
                        viewModel.selectProject(null) // dismiss sheet
                        onNavigateToContact(activeProj.title)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ArchCharcoal),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.ChatBubbleOutline,
                        contentDescription = "Consult",
                        tint = ArchWhite,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Consult About This Project",
                        color = ArchWhite,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(48.dp))
            }
        }
    }
}

@Composable
fun SpecTile(
    modifier: Modifier = Modifier,
    label: String,
    value: String
) {
    Card(
        modifier = modifier.shadow(0.5.dp, shape = RoundedCornerShape(8.dp)),
        colors = CardDefaults.cardColors(containerColor = ArchWhite),
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Text(
                text = label,
                color = ArchMuted,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.5.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                color = ArchCharcoal,
                fontSize = 14.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

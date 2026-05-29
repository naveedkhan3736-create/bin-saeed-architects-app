package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Architecture
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Chair
import androidx.compose.material.icons.filled.Draw
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.ViewInAr
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.ArchCharcoal
import com.example.ui.theme.ArchCream
import com.example.ui.theme.ArchDivider
import com.example.ui.theme.ArchGold
import com.example.ui.theme.ArchGoldLight
import com.example.ui.theme.ArchGoldTransparent
import com.example.ui.theme.ArchHighlight
import com.example.ui.theme.ArchMuted
import com.example.ui.theme.ArchSlate
import com.example.ui.theme.ArchWhite

@Composable
fun ServicesScreen(
    modifier: Modifier = Modifier,
    onNavigateToContact: (String) -> Unit
) {
    val services = listOf(
        ServiceItem(
            title = "Architectural Design",
            description = "Bespoke conceptual blueprints, modern facades, spatial organization and holistic design coordinates.",
            icon = Icons.Filled.Architecture,
            details = "Our signature process. Includes site evaluation, sun-path analysis, master block design, conceptual facades, and integrated architectural drafts complying strictly with local development authorities.",
            timeline = "3 - 5 weeks"
        ),
        ServiceItem(
            title = "Floor Planning",
            description = "Detailed premium 2D space allocation and room flow planning mapping high ergonomics.",
            icon = Icons.Filled.Layers,
            details = "Precise coordinate grids dividing utility, storage, guest zones and personal chambers. Designed to maximize functional square footage and natural ventilation loops.",
            timeline = "1 - 2 weeks"
        ),
        ServiceItem(
            title = "3D Visualization",
            description = "Hyper-realistic high-fidelity computer-aided spatial rendering and immersive virtual tours.",
            icon = Icons.Filled.ViewInAr,
            details = "Photorealistic digital representations of lighting, materiality, textures, and landscapes. See exactly how your residence or business hub behaves before construction begins.",
            timeline = "2 - 3 weeks"
        ),
        ServiceItem(
            title = "Residential Projects",
            description = "Luxurious modern villas, spacious triplexes, customized farmhouses and dream spaces.",
            icon = Icons.Filled.Home,
            details = "End-to-end design layout tailored specifically to family dynamics. Specializing in elegant modern minimalism, open floors, floating pools and luxury structural frames.",
            timeline = "4 - 8 weeks"
        ),
        ServiceItem(
            title = "Commercial Projects",
            description = "Iconic corporate towers, high-density retail centers, boutique shops and plazas.",
            icon = Icons.Filled.Business,
            details = "High-performing workspaces prioritizing customer footfall dynamics, structural space efficiency, elegant storefront aesthetics, and premium executive conference modules.",
            timeline = "6 - 12 weeks"
        ),
        ServiceItem(
            title = "Exterior Design",
            description = "Stunning facade redesigns, travertine slate wall treatments and landscape elevation.",
            icon = Icons.Filled.Landscape,
            details = "Transforming basic elevations into elite artistic facades. We play with cantilevered steel plates, louvers, lighting profiles, and custom travertine elements.",
            timeline = "2 - 4 weeks"
        ),
        ServiceItem(
            title = "Interior Concepts",
            description = "Luxurious bespoke ceilings, lighting profiles, customized wardrobes and fluted timber wall slabs.",
            icon = Icons.Filled.Chair,
            details = "Detailed furniture maps, false ceiling electrical layout, custom carpentry guides, stone textures matching slate black and warm bronze colors.",
            timeline = "3 - 6 weeks"
        ),
        ServiceItem(
            title = "Construction Drawings",
            description = "Highly precise structural blueprints, electrical and plumbing schemas mapping construction.",
            icon = Icons.Filled.Draw,
            details = "Fully detailed blueprint folders. Crucial guides for contractors ensuring on-site implementation matches 3D visualization centimeter by centimeter.",
            timeline = "2 - 3 weeks"
        )
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ArchCream)
            .padding(horizontal = 24.dp)
    ) {
        Spacer(modifier = Modifier.height(28.dp))
        
        // Header Category Track
        Text(
            text = "COMPREHENSIVE EXPERTISE",
            color = ArchGold,
            style = MaterialTheme.typography.labelMedium
        )
        Text(
            text = "Our Specialized Services",
            color = ArchCharcoal,
            style = MaterialTheme.typography.displayMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Bin Saeed Architects offers bespoke blueprints, elevations, and visual concepts balancing ultimate utility with modern luxurious aesthetics.",
            color = ArchMuted,
            style = MaterialTheme.typography.bodyLarge,
            lineHeight = 20.sp
        )
        
        Spacer(modifier = Modifier.height(24.dp))

        // Grid of services mapping responsive cells (Supports both compact and expanded tablets neatly)
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 300.dp),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(services) { service ->
                ExpandableServiceCard(
                    service = service,
                    onGetQuote = { onNavigateToContact(service.title) }
                )
            }
        }
    }
}

@Composable
fun ExpandableServiceCard(
    service: ServiceItem,
    onGetQuote: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(1.dp, shape = RoundedCornerShape(12.dp))
            .clickable { expanded = !expanded },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (expanded) ArchHighlight else ArchWhite
        ),
        border = if (expanded) androidx.compose.foundation.BorderStroke(1.dp, ArchGold) else null
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Circular icon frame in classic Gold or Charcoal
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            if (expanded) ArchGold else ArchGoldTransparent,
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = service.icon,
                        contentDescription = service.title,
                        tint = if (expanded) ArchWhite else ArchCharcoal,
                        modifier = Modifier.size(22.dp)
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = service.title,
                        color = ArchCharcoal,
                        fontSize = 16.sp,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold
                    )
                }

                Icon(
                    imageVector = if (expanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                    contentDescription = if (expanded) "Collapse" else "Expand",
                    tint = ArchMuted,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = service.description,
                color = ArchSlate,
                style = MaterialTheme.typography.bodyMedium,
                lineHeight = 18.sp
            )

            // Expanded technical breakdown
            AnimatedVisibility(
                visible = expanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp)
                        .background(ArchCream, shape = RoundedCornerShape(8.dp))
                        .padding(14.dp)
                ) {
                    Text(
                        text = "DESIGN SPECS & PROCESS:",
                        color = ArchGold,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 11.sp,
                        letterSpacing = 0.5.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = service.details,
                        color = ArchCharcoal,
                        fontSize = 13.sp,
                        lineHeight = 18.sp
                    )
                    
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "ESTIMATED TIMELINE:",
                                color = ArchMuted,
                                fontWeight = FontWeight.Bold,
                                fontSize = 10.sp
                            )
                            Text(
                                text = service.timeline,
                                color = ArchGold,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 13.sp
                            )
                        }
                        
                        Box(
                            modifier = Modifier
                                .background(ArchCharcoal, shape = RoundedCornerShape(4.dp))
                                .clickable { onGetQuote() }
                                .padding(horizontal = 12.dp, vertical = 6.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Request Quote",
                                color = ArchWhite,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

data class ServiceItem(
    val title: String,
    val description: String,
    val icon: ImageVector,
    val details: String,
    val timeline: String
)

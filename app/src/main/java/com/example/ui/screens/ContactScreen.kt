package com.example.ui.screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CompassCalibration
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Facebook
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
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
import com.example.ui.viewmodel.ArchViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactScreen(
    modifier: Modifier = Modifier,
    viewModel: ArchViewModel,
    preselectedService: String = ""
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    // Form States from VM
    val formName by viewModel.formName.collectAsState()
    val formEmail by viewModel.formEmail.collectAsState()
    val formPhone by viewModel.formPhone.collectAsState()
    val formServiceType by viewModel.formServiceType.collectAsState()
    val formMessage by viewModel.formMessage.collectAsState()
    val submitSuccess by viewModel.formSubmitSuccess.collectAsState()

    // Apply preselected service if requested
    remember(preselectedService) {
        if (preselectedService.isNotEmpty()) {
            viewModel.updateFormFields(service = preselectedService)
        }
        true
    }

    // Dropdown open control
    var serviceExpanded by remember { mutableStateOf(false) }
    val servicesOptions = listOf(
        "Architectural Design",
        "Floor Planning",
        "3D Visualization",
        "Exterior Design",
        "Interior Concepts",
        "Construction Drawings",
        "Commercial Consultations"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ArchCream)
            .verticalScroll(scrollState)
            .padding(horizontal = 24.dp)
    ) {
        Spacer(modifier = Modifier.height(28.dp))

        // Title Area
        Text(
            text = "CONNECT WITH US",
            color = ArchGold,
            style = MaterialTheme.typography.labelMedium
        )
        Text(
            text = "Contact Bin Saeed",
            color = ArchCharcoal,
            style = MaterialTheme.typography.displayMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "Ready to build your masterpiece? Start a draft inquiry below, or call our architects instantly.",
            color = ArchMuted,
            style = MaterialTheme.typography.bodyLarge,
            lineHeight = 20.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Quick Communication Buttons mapped nicely
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ContactChannelCard(
                modifier = Modifier.weight(1f),
                title = "WhatsApp Us",
                subtitle = "Active Support",
                icon = Icons.Filled.Send,
                color = Color(0xFF25D366),
                onClick = {
                    openWhatsApp(context, "+923322104348", "Hello Bin Saeed Architects, I have an architectural design inquiry.")
                }
            )

            ContactChannelCard(
                modifier = Modifier.weight(1f),
                title = "Direct Call",
                subtitle = "+92 332 2104348",
                icon = Icons.Filled.Phone,
                color = ArchCharcoal,
                onClick = {
                    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:+923322104348"))
                    context.startActivity(intent)
                }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ContactChannelCard(
                modifier = Modifier.weight(1f),
                title = "Facebook Page",
                subtitle = "/share/1CrTAu9c8Q",
                icon = Icons.Filled.Facebook,
                color = Color(0xFF1877F2),
                onClick = {
                    openWebLink(context, "https://www.facebook.com/share/1CrTAu9c8Q/")
                }
            )

            ContactChannelCard(
                modifier = Modifier.weight(1f),
                title = "Email Support",
                subtitle = "Consultation Mail",
                icon = Icons.Filled.Email,
                color = ArchGold,
                onClick = {
                    val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:naveedkhan3736@gmail.com")).apply {
                        putExtra(Intent.EXTRA_SUBJECT, "Inquiry: Bin Saeed Architects")
                    }
                    try {
                        context.startActivity(intent)
                    } catch (e: Exception) {
                        Toast.makeText(context, "No email client found.", Toast.LENGTH_SHORT).show()
                    }
                }
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        // High-fidelity dynamic blueprint Map Container representation!
        Text(
            text = "STUDIO LOCATION",
            color = ArchGold,
            style = MaterialTheme.typography.labelMedium
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Map Coordinates",
            color = ArchCharcoal,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .shadow(1.dp, shape = RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = ArchCharcoal)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                // Interactive drafting grid with map alignments
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height
                    val dashEffect = PathEffect.dashPathEffect(floatArrayOf(5f, 10f), 0f)
                    
                    // Coordinates Grid
                    for (i in 1..4) {
                        drawLine(
                            color = ArchGold.copy(alpha = 0.2f),
                            start = Offset(0f, h * i / 5),
                            end = Offset(w, h * i / 5),
                            strokeWidth = 1f,
                            pathEffect = dashEffect
                        )
                        drawLine(
                            color = ArchGold.copy(alpha = 0.2f),
                            start = Offset(w * i / 5, 0f),
                            end = Offset(w * i / 5, h),
                            strokeWidth = 1f,
                            pathEffect = dashEffect
                        )
                    }

                    // Stylized Route paths
                    drawLine(
                        color = ArchGoldLight.copy(alpha = 0.4f),
                        start = Offset(w * 0.1f, h * 0.5f),
                        end = Offset(w * 0.9f, h * 0.5f),
                        strokeWidth = 14f
                    )
                    drawLine(
                        color = ArchGoldLight.copy(alpha = 0.3f),
                        start = Offset(w * 0.45f, 0f),
                        end = Offset(w * 0.45f, h),
                        strokeWidth = 10f
                    )
                }

                // Compass overlay
                Icon(
                    imageVector = Icons.Filled.CompassCalibration,
                    contentDescription = "North",
                    tint = ArchMuted.copy(alpha = 0.4f),
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp)
                        .size(36.dp)
                )

                // Label Box
                Column(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .background(ArchWhite, shape = RoundedCornerShape(8.dp))
                        .padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.LocationOn,
                            contentDescription = "Pin Saeed Architects",
                            tint = ArchGold,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Bin Saeed Architects",
                            color = ArchCharcoal,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            fontFamily = FontFamily.Serif
                        )
                    }
                    Text(
                        text = "Designing Modern Spaces, Pakistan",
                        color = ArchMuted,
                        fontSize = 11.sp
                    )
                }

                // Call to actions
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(10.dp)
                        .background(ArchCharcoal.copy(alpha = 0.82f), shape = RoundedCornerShape(4.dp))
                        .clickable { openWebLink(context, "https://www.google.com/maps/search/?api=1&query=Bin+Saeed+Architectural+Design") }
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.Navigation,
                        contentDescription = "Navigate",
                        tint = ArchGold,
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Open Maps",
                        color = ArchWhite,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Integrated Consultation Consultation Form
        Text(
            text = "BOOK CONSULTATION",
            color = ArchGold,
            style = MaterialTheme.typography.labelMedium
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Consultation Proposal Form",
            color = ArchCharcoal,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Fill in your specifications. Our architect will review and connect with you on WhatsApp with curated design proposals.",
            color = ArchMuted,
            style = MaterialTheme.typography.bodyMedium,
            lineHeight = 18.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Direct Inquiry fields
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Full Name input field
            OutlinedTextField(
                value = formName,
                onValueChange = { viewModel.updateFormFields(name = it) },
                modifier = Modifier.fillMaxWidth().testTag("form_name_input"),
                label = { Text("Full Name *", color = ArchMuted) },
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ArchGold,
                    unfocusedBorderColor = ArchDivider,
                    focusedTextColor = ArchCharcoal,
                    unfocusedTextColor = ArchCharcoal
                ),
                shape = RoundedCornerShape(6.dp)
            )

            // Contact number
            OutlinedTextField(
                value = formPhone,
                onValueChange = { viewModel.updateFormFields(phone = it) },
                modifier = Modifier.fillMaxWidth().testTag("form_phone_input"),
                label = { Text("Phone Number / WhatsApp *", color = ArchMuted) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ArchGold,
                    unfocusedBorderColor = ArchDivider,
                    focusedTextColor = ArchCharcoal,
                    unfocusedTextColor = ArchCharcoal
                ),
                shape = RoundedCornerShape(6.dp)
            )

            // Email (Optional)
            OutlinedTextField(
                value = formEmail,
                onValueChange = { viewModel.updateFormFields(email = it) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Email Address (Optional)", color = ArchMuted) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ArchGold,
                    unfocusedBorderColor = ArchDivider,
                    focusedTextColor = ArchCharcoal,
                    unfocusedTextColor = ArchCharcoal
                ),
                shape = RoundedCornerShape(6.dp)
            )

            // Exposed Dropdown Menu Box for Service Selection
            ExposedDropdownMenuBox(
                expanded = serviceExpanded,
                onExpandedChange = { serviceExpanded = !serviceExpanded }
            ) {
                OutlinedTextField(
                    readOnly = true,
                    value = formServiceType,
                    onValueChange = {},
                    label = { Text("Required Service Focus", color = ArchMuted) },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = serviceExpanded) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = ArchGold,
                        unfocusedBorderColor = ArchDivider,
                        focusedTextColor = ArchCharcoal,
                        unfocusedTextColor = ArchCharcoal
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(),
                    shape = RoundedCornerShape(6.dp)
                )

                ExposedDropdownMenu(
                    expanded = serviceExpanded,
                    onDismissRequest = { serviceExpanded = false },
                    modifier = Modifier.background(ArchWhite)
                ) {
                    servicesOptions.forEach { selectionOption ->
                        DropdownMenuItem(
                            text = { Text(text = selectionOption, color = ArchCharcoal) },
                            onClick = {
                                viewModel.updateFormFields(service = selectionOption)
                                serviceExpanded = false
                            }
                        )
                    }
                }
            }

            // Messages
            OutlinedTextField(
                value = formMessage,
                onValueChange = { viewModel.updateFormFields(message = it) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                label = { Text("Description (e.g., plot size, residential / commercial focus)", color = ArchMuted) },
                maxLines = 6,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ArchGold,
                    unfocusedBorderColor = ArchDivider,
                    focusedTextColor = ArchCharcoal,
                    unfocusedTextColor = ArchCharcoal
                ),
                shape = RoundedCornerShape(6.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Contact Dispatch Button
            val isFormComplete = formName.isNotBlank() && formPhone.isNotBlank()
            Button(
                onClick = {
                    if (isFormComplete) {
                        viewModel.submitInquiry { _, whatsAppText ->
                            openWhatsApp(context, "+923322104348", whatsAppText)
                        }
                    } else {
                        Toast.makeText(context, "Please write your Name and Phone Number.", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("form_submit_button"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isFormComplete) ArchCharcoal else ArchMuted.copy(alpha = 0.5f)
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Send,
                    contentDescription = "Submit",
                    tint = ArchWhite,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Submit Inquiry & Chat", color = ArchWhite, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(64.dp))

        // Success dialog overlay
        if (submitSuccess) {
            AlertDialog(
                onDismissRequest = { viewModel.dismissSuccessDialog() },
                icon = { Icon(Icons.Outlined.CheckCircle, contentDescription = "Success", tint = ArchGold, modifier = Modifier.size(40.dp)) },
                title = { Text("Proposal Stored Offline", color = ArchCharcoal, fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold) },
                text = { Text("Your consultation proposal has been successfully registered offline and drafted directly into WhatsApp message streams. We look forward to realizing your ideas!", color = ArchSlate) },
                confirmButton = {
                    Box(
                        modifier = Modifier
                            .background(ArchCharcoal, shape = RoundedCornerShape(4.dp))
                            .clickable { viewModel.dismissSuccessDialog() }
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text("Done", color = ArchWhite, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                },
                containerColor = ArchWhite
            )
        }
    }
}

@Composable
fun ContactChannelCard(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String,
    icon: ImageVector,
    color: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .shadow(1.dp, shape = RoundedCornerShape(10.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = ArchWhite)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(30.dp)
                        .background(color.copy(alpha = 0.12f), shape = CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = color,
                        modifier = Modifier.size(15.dp)
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = title,
                    color = ArchCharcoal,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = subtitle,
                color = ArchMuted,
                fontSize = 10.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

// Global safe helper transitions to protect crashing on user device configurations
fun openWhatsApp(context: Context, phone: String, messageText: String) {
    val cleanPhone = phone.replace("+", "").replace(" ", "").trim()
    val url = "https://api.whatsapp.com/send?phone=$cleanPhone&text=${Uri.encode(messageText)}"
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    try {
        context.startActivity(intent)
    } catch (e: Exception) {
        // Fallback webpage
        try {
            val fallbackUrl = "https://wa.me/$cleanPhone?text=${Uri.encode(messageText)}"
            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(fallbackUrl)))
        } catch (ex: Exception) {
            Toast.makeText(context, "WhatsApp is not installed on this device.", Toast.LENGTH_SHORT).show()
        }
    }
}

fun openWebLink(context: Context, url: String) {
    try {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        context.startActivity(intent)
    } catch (e: Exception) {
        Toast.makeText(context, "No web browser found.", Toast.LENGTH_SHORT).show()
    }
}

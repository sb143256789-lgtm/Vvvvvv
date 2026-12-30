package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.FlipCameraAndroid
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.ShopRepository
import com.example.ui.theme.BrightGold
import com.example.ui.theme.BrushedGold
import com.example.ui.theme.DeepNavySurface
import com.example.ui.theme.ElevatedNavyCard
import com.example.ui.theme.MidnightNavy
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.WhatsAppGreen
import com.example.util.IntentHelpers

@Composable
fun TechnicianIdPhotocardModal(
    onDismiss: () -> Unit
) {
    BackHandler(onBack = onDismiss)
    val context = LocalContext.current
    var isFlipped by remember { mutableStateOf(false) }

    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = tween(durationMillis = 550, easing = FastOutSlowInEasing),
        label = "id_card_flip"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBlack.copy(alpha = 0.92f))
            .safeDrawingPadding()
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .widthIn(max = 460.dp)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.Badge,
                        contentDescription = null,
                        tint = BrushedGold,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "OFFICIAL ID PHOTOCARD",
                        style = MaterialTheme.typography.labelLarge,
                        color = BrushedGold
                    )
                }
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.testTag("close_id_photocard_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = "Close Technician ID Photocard",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 3D Flippable ID Card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .graphicsLayer {
                        rotationY = rotation
                        cameraDistance = 14f * density
                    }
                    .clickable { isFlipped = !isFlipped }
                    .testTag("id_photocard_surface")
            ) {
                if (rotation <= 90f) {
                    IdCardFront()
                } else {
                    Box(modifier = Modifier.graphicsLayer { rotationY = 180f }) {
                        IdCardBack()
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = { isFlipped = !isFlipped },
                    border = BorderStroke(1.dp, BrushedGold),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = BrushedGold),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("flip_id_card_button")
                ) {
                    Icon(Icons.Rounded.FlipCameraAndroid, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(if (isFlipped) "Show Front" else "Flip Back")
                }

                Button(
                    onClick = { IntentHelpers.shareTechnicianIdCard(context) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BrushedGold,
                        contentColor = ObsidianBlack
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("share_id_card_button")
                ) {
                    Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Share Card")
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = { IntentHelpers.dialPhone(context, ShopRepository.PRIMARY_PHONE) },
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.onBackground),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("id_card_call_button")
                ) {
                    Icon(Icons.Rounded.Call, contentDescription = null, modifier = Modifier.size(18.dp), tint = BrushedGold)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Call Now")
                }

                Button(
                    onClick = { IntentHelpers.openWhatsApp(context, ShopRepository.PRIMARY_PHONE) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = WhatsAppGreen,
                        contentColor = ObsidianBlack
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("id_card_whatsapp_button")
                ) {
                    Icon(Icons.Rounded.Chat, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("WhatsApp")
                }
            }
        }
    }
}

@Composable
private fun IdCardFront() {
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MidnightNavy,
        border = BorderStroke(
            2.dp,
            Brush.linearGradient(listOf(BrightGold, BrushedGold, Color(0xFF7A5915), BrightGold))
        ),
        shadowElevation = 14.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .circuitGridBackground(BrushedGold.copy(alpha = 0.08f))
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Lanyard Slot Cutout Visual
            Box(
                modifier = Modifier
                    .width(56.dp)
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(ObsidianBlack)
                    .border(1.dp, BrushedGold.copy(alpha = 0.5f), RoundedCornerShape(4.dp))
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Brand Header
            Text(
                text = ShopRepository.SHOP_NAME,
                style = MaterialTheme.typography.titleLarge,
                color = BrushedGold,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Text(
                text = ShopRepository.SHOP_SUBTITLE,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Framed Portrait Photo
            Box(
                contentAlignment = Alignment.BottomEnd
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_technician_sachin),
                    contentDescription = "Technician Sachin Bagali Photo",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(152.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .border(
                            width = 2.5.dp,
                            brush = Brush.linearGradient(listOf(BrightGold, BrushedGold)),
                            shape = RoundedCornerShape(20.dp)
                        )
                )
                Surface(
                    shape = CircleShape,
                    color = ObsidianBlack,
                    border = BorderStroke(1.5.dp, BrushedGold),
                    modifier = Modifier.padding(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Verified,
                        contentDescription = "Verified Master Technician",
                        tint = BrushedGold,
                        modifier = Modifier
                            .padding(5.dp)
                            .size(18.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = ShopRepository.TECHNICIAN_NAME,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = ShopRepository.TECHNICIAN_ROLE,
                style = MaterialTheme.typography.bodyMedium,
                color = BrushedGold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(14.dp))

            Surface(
                shape = MaterialTheme.shapes.medium,
                color = DeepNavySurface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    IdFieldRow("ID NO", ShopRepository.TECHNICIAN_ID)
                    IdFieldRow("PRIMARY", "+91 ${ShopRepository.PRIMARY_PHONE}")
                    IdFieldRow("ALT NO", "+91 ${ShopRepository.SECONDARY_PHONE}")
                    IdFieldRow("EXPERTISE", "CPU Reball • IC • OLED • Flash")
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Tap card to flip for credentials & QR code",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun IdCardBack() {
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = ElevatedNavyCard,
        border = BorderStroke(
            2.dp,
            Brush.linearGradient(listOf(BrightGold, BrushedGold, Color(0xFF7A5915), BrightGold))
        ),
        shadowElevation = 14.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(28.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(ObsidianBlack)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "AUTHORIZED TECHNICAL LAB",
                style = MaterialTheme.typography.labelLarge,
                color = BrushedGold
            )
            Spacer(modifier = Modifier.height(10.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(MaterialTheme.shapes.medium)
                    .background(MidnightNavy)
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Core Certifications & Lab Capabilities",
                    style = MaterialTheme.typography.titleSmall,
                    color = BrushedGold
                )
                Text(
                    text = "• BGA CPU Reballing & Micro-Soldering\n• iPhone & Android Logic Board Recovery\n• Original OLED Display & TrueTone Calibration\n• Ultrasonic Water Damage Restoration\n• Official Firmware Flashing & Data Rescue",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                IdFieldRow("EMAIL", ShopRepository.EMAIL_ADDRESS)
                IdFieldRow("MON–SAT", "09:30 AM – 09:00 PM")
                IdFieldRow("SUNDAY", "10:30 AM – 06:30 PM")
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Stylized Geometric Digital Verification Matrix (QR-inspired visual)
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = Color.White,
                modifier = Modifier.size(96.dp)
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp)
                ) {
                    val grid = 9
                    val cell = size.width / grid
                    val pattern = listOf(
                        1,1,1,0,1,0,1,1,1,
                        1,0,1,1,0,1,1,0,1,
                        1,1,1,0,1,0,1,1,1,
                        0,1,0,1,1,1,0,1,0,
                        1,0,1,1,0,1,1,0,1,
                        0,1,1,0,1,0,0,1,0,
                        1,1,1,0,1,1,1,0,1,
                        1,0,1,1,0,0,1,1,0,
                        1,1,1,0,1,1,0,1,1
                    )
                    pattern.forEachIndexed { idx, value ->
                        if (value == 1) {
                            val r = idx / grid
                            val c = idx % grid
                            drawRect(
                                color = ObsidianBlack,
                                topLeft = Offset(c * cell, r * cell),
                                size = Size(cell * 0.88f, cell * 0.88f)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "VERIFIED: ${ShopRepository.TECHNICIAN_ID} • SACHIN BAGALI",
                style = MaterialTheme.typography.labelSmall,
                color = BrushedGold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "\"${ShopRepository.FOOTER_MOTTO}\"",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun IdFieldRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

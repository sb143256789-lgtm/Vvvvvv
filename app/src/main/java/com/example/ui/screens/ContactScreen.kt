package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.RateReview
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.ShopRepository
import com.example.model.CustomerReview
import com.example.model.FaqItem
import com.example.ui.components.BrandedFooter
import com.example.ui.components.GoldSectionHeader
import com.example.ui.components.circuitGridBackground
import com.example.ui.theme.BrightGold
import com.example.ui.theme.BrushedGold
import com.example.ui.theme.DeepNavySurface
import com.example.ui.theme.ElevatedNavyCard
import com.example.ui.theme.MidnightNavy
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.TechCyan
import com.example.ui.theme.WhatsAppGreen
import com.example.util.IntentHelpers

@Composable
fun ContactScreen(
    reviews: List<CustomerReview>,
    expandedFaqIds: Set<String>,
    onToggleFaq: (String) -> Unit,
    onAddReview: (String, String, String, Int, String) -> Unit,
    onOpenIdCard: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var showAddReviewDialog by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 104.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Direct Contact & Numbers
        item {
            GoldSectionHeader(
                eyebrow = "Direct Support",
                title = "Contact ${ShopRepository.SHOP_NAME}",
                subtitle = "Expert Technician: ${ShopRepository.TECHNICIAN_NAME}",
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }

        item {
            Surface(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                color = ElevatedNavyCard,
                border = BorderStroke(1.dp, BrushedGold.copy(alpha = 0.45f))
            ) {
                Column(
                    modifier = Modifier
                        .circuitGridBackground(BrushedGold.copy(alpha = 0.05f))
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    ContactNumberRow(
                        label = "Primary Contact (Call & WhatsApp)",
                        number = ShopRepository.PRIMARY_PHONE,
                        onCall = { IntentHelpers.dialPhone(context, ShopRepository.PRIMARY_PHONE) },
                        onWhatsApp = { IntentHelpers.openWhatsApp(context, ShopRepository.PRIMARY_PHONE) }
                    )

                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    ContactNumberRow(
                        label = "Secondary Contact (Call & WhatsApp)",
                        number = ShopRepository.SECONDARY_PHONE,
                        onCall = { IntentHelpers.dialPhone(context, ShopRepository.SECONDARY_PHONE) },
                        onWhatsApp = { IntentHelpers.openWhatsApp(context, ShopRepository.SECONDARY_PHONE) }
                    )

                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    // Email Contact
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Email Support",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = ShopRepository.EMAIL_ADDRESS,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Button(
                            onClick = { IntentHelpers.sendEmail(context) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = BrushedGold,
                                contentColor = ObsidianBlack
                            ),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("contact_email_button")
                        ) {
                            Icon(Icons.Rounded.Email, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Email")
                        }
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    // Quick ID Card Button
                    OutlinedButton(
                        onClick = onOpenIdCard,
                        border = BorderStroke(1.dp, BrushedGold),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = BrushedGold),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("contact_open_id_card_btn")
                    ) {
                        Icon(Icons.Rounded.Badge, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("View Technician ${ShopRepository.TECHNICIAN_NAME} ID Photocard")
                    }
                }
            }
        }

        // 2. Google Maps Location Section
        item {
            Surface(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                color = DeepNavySurface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.LocationOn, contentDescription = null, tint = BrushedGold)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Shop Location & Google Maps",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Text(
                        text = "${ShopRepository.SHOP_NAME} — Exact shop street address will be updated here soon. Tap below to search on Google Maps or request our live WhatsApp location pin before visiting.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = { IntentHelpers.openGoogleMaps(context, ShopRepository.SHOP_NAME) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = TechCyan,
                                contentColor = ObsidianBlack
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("contact_open_maps_btn")
                        ) {
                            Icon(Icons.Rounded.Map, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Open Maps")
                        }
                        OutlinedButton(
                            onClick = {
                                IntentHelpers.openWhatsApp(
                                    context,
                                    ShopRepository.PRIMARY_PHONE,
                                    "Hello ${ShopRepository.SHOP_NAME}, please share your live shop location pin on Google Maps."
                                )
                            },
                            border = BorderStroke(1.dp, WhatsAppGreen),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = WhatsAppGreen),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("contact_request_pin_btn")
                        ) {
                            Icon(Icons.Rounded.Chat, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Get Pin")
                        }
                    }
                }
            }
        }

        // 3. Opening Hours & Social Links
        item {
            Surface(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                color = MidnightNavy,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Schedule, contentDescription = null, tint = BrushedGold)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Opening Hours & Social Links",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    ShopRepository.businessHours.forEach { hour ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(hour.dayRange, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                            Text(hour.hours, style = MaterialTheme.typography.labelMedium, color = BrushedGold)
                        }
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        SocialLinkChip("WhatsApp") {
                            IntentHelpers.openWhatsApp(context, ShopRepository.PRIMARY_PHONE)
                        }
                        SocialLinkChip("Instagram") {
                            IntentHelpers.openSocialUrl(context, "https://www.instagram.com/")
                        }
                        SocialLinkChip("Facebook") {
                            IntentHelpers.openSocialUrl(context, "https://www.facebook.com/")
                        }
                        SocialLinkChip("YouTube") {
                            IntentHelpers.openSocialUrl(context, "https://www.youtube.com/")
                        }
                    }
                }
            }
        }

        // 4. Customer Reviews Section
        item {
            Row(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                GoldSectionHeader(
                    eyebrow = "4.9★ Average Rating",
                    title = "Customer Reviews",
                    modifier = Modifier.weight(1f)
                )
                OutlinedButton(
                    onClick = { showAddReviewDialog = true },
                    border = BorderStroke(1.dp, BrushedGold),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = BrushedGold),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("add_review_button")
                ) {
                    Icon(Icons.Rounded.RateReview, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Write Review")
                }
            }
        }

        items(reviews, key = { it.id }) { review ->
            Surface(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                color = DeepNavySurface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(review.customerName, style = MaterialTheme.typography.titleSmall, color = BrushedGold)
                            Text("${review.deviceModel} • ${review.repairType}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Row {
                            repeat(review.rating) {
                                Icon(Icons.Rounded.Star, contentDescription = null, tint = BrightGold, modifier = Modifier.size(16.dp))
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(review.comment, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                }
            }
        }

        // 5. Frequently Asked Questions
        item {
            GoldSectionHeader(
                eyebrow = "Quick Answers",
                title = "Frequently Asked Questions",
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .padding(top = 6.dp)
            )
        }

        items(ShopRepository.faqs, key = { it.id }) { faq ->
            FaqAccordionCard(
                faq = faq,
                expanded = faq.id in expandedFaqIds,
                onClick = { onToggleFaq(faq.id) },
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }

        // 6. Footer
        item {
            BrandedFooter(
                onOpenIdCard = onOpenIdCard,
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }
    }

    if (showAddReviewDialog) {
        AddReviewDialog(
            onDismiss = { showAddReviewDialog = false },
            onSubmit = { name, device, repair, rating, comment ->
                onAddReview(name, device, repair, rating, comment)
                showAddReviewDialog = false
            }
        )
    }
}

@Composable
private fun ContactNumberRow(
    label: String,
    number: String,
    onCall: () -> Unit,
    onWhatsApp: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "+91 $number",
                style = MaterialTheme.typography.titleLarge,
                color = BrightGold,
                fontWeight = FontWeight.Bold
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(
                    onClick = onCall,
                    border = BorderStroke(1.dp, BrushedGold),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = BrushedGold),
                    contentPadding = PaddingValues(horizontal = 12.dp),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("call_$number")
                ) {
                    Icon(Icons.Rounded.Call, contentDescription = "Call $number", modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Call")
                }
                Button(
                    onClick = onWhatsApp,
                    colors = ButtonDefaults.buttonColors(containerColor = WhatsAppGreen, contentColor = ObsidianBlack),
                    contentPadding = PaddingValues(horizontal = 12.dp),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("whatsapp_$number")
                ) {
                    Icon(Icons.Rounded.Chat, contentDescription = "WhatsApp $number", modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Chat")
                }
            }
        }
    }
}

@Composable
private fun SocialLinkChip(
    label: String,
    onClick: () -> Unit
) {
    Surface(
        shape = CircleShape,
        color = DeepNavySurface,
        border = BorderStroke(1.dp, BrushedGold.copy(alpha = 0.45f)),
        modifier = Modifier
            .clip(CircleShape)
            .clickable(onClick = onClick)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
        ) {
            Icon(Icons.Rounded.Public, contentDescription = label, tint = BrushedGold, modifier = Modifier.size(14.dp))
            Spacer(modifier = Modifier.width(5.dp))
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurface)
        }
    }
}

@Composable
private fun FaqAccordionCard(
    faq: FaqItem,
    expanded: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick)
            .testTag("faq_${faq.id}"),
        shape = MaterialTheme.shapes.medium,
        color = MidnightNavy,
        border = BorderStroke(
            1.dp,
            if (expanded) BrushedGold.copy(alpha = 0.55f) else MaterialTheme.colorScheme.outline
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = faq.question,
                    style = MaterialTheme.typography.titleSmall,
                    color = if (expanded) BrushedGold else MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (expanded) "Collapse answer" else "Expand answer",
                    tint = BrushedGold
                )
            }
            AnimatedVisibility(visible = expanded) {
                Column {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = faq.answer,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun AddReviewDialog(
    onDismiss: () -> Unit,
    onSubmit: (String, String, String, Int, String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var device by remember { mutableStateOf("") }
    var repair by remember { mutableStateOf("") }
    var rating by remember { mutableIntStateOf(5) }
    var comment by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = DeepNavySurface,
        title = { Text("Share Your Review", color = BrushedGold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text("Rating:", style = MaterialTheme.typography.labelMedium)
                    (1..5).forEach { star ->
                        IconButton(onClick = { rating = star }) {
                            Icon(
                                imageVector = Icons.Rounded.Star,
                                contentDescription = "$star stars",
                                tint = if (star <= rating) BrightGold else MaterialTheme.colorScheme.outline
                            )
                        }
                    }
                }
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Your Name *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = device,
                    onValueChange = { device = it },
                    label = { Text("Phone Model") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = repair,
                    onValueChange = { repair = it },
                    label = { Text("Repair Service") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = comment,
                    onValueChange = { comment = it },
                    label = { Text("Your Experience *") },
                    minLines = 2,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onSubmit(name, device, repair, rating, comment) },
                enabled = name.trim().isNotEmpty() && comment.trim().isNotEmpty(),
                colors = ButtonDefaults.buttonColors(containerColor = BrushedGold, contentColor = ObsidianBlack)
            ) {
                Text("Post Review")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

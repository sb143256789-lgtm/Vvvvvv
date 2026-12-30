package com.example.ui.screens

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.ShopRepository
import com.example.model.AppDestination
import com.example.model.CustomerReview
import com.example.model.RepairService
import com.example.ui.components.BrandedFooter
import com.example.ui.components.GoldSectionHeader
import com.example.ui.components.circuitGridBackground
import com.example.ui.theme.BrightGold
import com.example.ui.theme.BrushedGold
import com.example.ui.theme.DeepNavySurface
import com.example.ui.theme.ElevatedNavyCard
import com.example.ui.theme.MidnightNavy
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.WhatsAppGreen
import com.example.util.IntentHelpers

@Composable
fun HomeScreen(
    reviews: List<CustomerReview>,
    onBookRepair: () -> Unit,
    onSelectServiceToBook: (String) -> Unit,
    onCallClick: () -> Unit,
    onOpenIdCard: () -> Unit,
    onNavigate: (AppDestination) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 104.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // 1. Hero Section
        item {
            HeroBannerCard(
                onBookRepair = onBookRepair,
                onCallClick = onCallClick,
                onWhatsAppClick = {
                    IntentHelpers.openWhatsApp(
                        context = context,
                        phoneNumber = ShopRepository.PRIMARY_PHONE,
                        message = "Hello ${ShopRepository.SHOP_NAME}, I would like to book a mobile repair."
                    )
                },
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }

        // 2. Trust Stats Bar
        item {
            TrustMetricsStrip(modifier = Modifier.widthIn(max = 760.dp))
        }

        // 3. Technician Spotlight + ID Photocard Launch
        item {
            TechnicianSpotlightCard(
                onOpenIdCard = onOpenIdCard,
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }

        // 4. All 11 Core Services Grid
        item {
            Column(modifier = Modifier.widthIn(max = 760.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    GoldSectionHeader(
                        eyebrow = "Chip-Level Lab",
                        title = "Our Repair Services",
                        subtitle = "Tap any service to book an instant slot",
                        modifier = Modifier.weight(1f)
                    )
                    TextButton(
                        onClick = { onNavigate(AppDestination.SERVICES) },
                        modifier = Modifier.testTag("home_view_pricing_btn")
                    ) {
                        Text("Pricing", color = BrushedGold)
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = "See all services and pricing",
                            tint = BrushedGold,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    ShopRepository.services.chunked(2).forEach { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            pair.forEach { service ->
                                CompactServiceCard(
                                    service = service,
                                    onClick = { onSelectServiceToBook(service.title) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (pair.size == 1) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }
        }

        // 5. About Us Section
        item {
            AboutUsCard(
                onExploreGallery = { onNavigate(AppDestination.GALLERY) },
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }

        // 6. Business Opening Hours
        item {
            BusinessHoursCard(modifier = Modifier.widthIn(max = 760.dp))
        }

        // 7. Customer Testimonials Preview
        item {
            Column(modifier = Modifier.widthIn(max = 760.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    GoldSectionHeader(
                        eyebrow = "Trusted By Customers",
                        title = "Verified Reviews",
                        modifier = Modifier.weight(1f)
                    )
                    TextButton(
                        onClick = { onNavigate(AppDestination.CONTACT) },
                        modifier = Modifier.testTag("home_all_reviews_btn")
                    ) {
                        Text("All & FAQ", color = BrushedGold)
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(reviews, key = { it.id }) { review ->
                        TestimonialCard(review = review)
                    }
                }
            }
        }

        // 8. Branded Footer
        item {
            BrandedFooter(
                onOpenIdCard = onOpenIdCard,
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }
    }
}

@Composable
private fun HeroBannerCard(
    onBookRepair: () -> Unit,
    onCallClick: () -> Unit,
    onWhatsAppClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "hero_glow")
    val borderAlpha by infiniteTransition.animateFloat(
        initialValue = 0.35f,
        targetValue = 0.78f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200),
            repeatMode = RepeatMode.Reverse
        ),
        label = "border_alpha"
    )

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.dp),
        color = MidnightNavy,
        border = BorderStroke(
            1.5.dp,
            Brush.linearGradient(
                listOf(
                    BrushedGold.copy(alpha = borderAlpha),
                    MaterialTheme.colorScheme.outline,
                    BrightGold.copy(alpha = borderAlpha)
                )
            )
        ),
        shadowElevation = 10.dp
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(id = R.drawable.img_hero_motherboard),
                contentDescription = "Smartphone motherboard and precision repair tools",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .matchParentSize()
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                ObsidianBlack.copy(alpha = 0.76f),
                                MidnightNavy.copy(alpha = 0.88f),
                                ObsidianBlack.copy(alpha = 0.96f)
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = BrushedGold.copy(alpha = 0.16f),
                    border = BorderStroke(1.dp, BrushedGold.copy(alpha = 0.55f))
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Verified,
                            contentDescription = null,
                            tint = BrushedGold,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "CHIP-LEVEL REPAIR & SALES",
                            style = MaterialTheme.typography.labelSmall,
                            color = BrightGold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = ShopRepository.SHOP_NAME,
                    style = MaterialTheme.typography.displaySmall,
                    color = BrushedGold,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "\"${ShopRepository.SHOP_TAGLINE}\"",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(10.dp))

                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = DeepNavySurface.copy(alpha = 0.9f),
                    border = BorderStroke(1.dp, BrushedGold.copy(alpha = 0.35f))
                ) {
                    Text(
                        text = "Expert Technician: ${ShopRepository.TECHNICIAN_NAME}",
                        style = MaterialTheme.typography.labelLarge,
                        color = BrightGold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                Button(
                    onClick = onBookRepair,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BrushedGold,
                        contentColor = ObsidianBlack
                    ),
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("hero_book_repair_button")
                ) {
                    Icon(Icons.Rounded.CalendarMonth, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "BOOK YOUR REPAIR",
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onCallClick,
                        border = BorderStroke(1.dp, BrushedGold),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = BrushedGold),
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("hero_call_now_button")
                    ) {
                        Icon(Icons.Rounded.Call, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("CALL NOW", style = MaterialTheme.typography.labelLarge)
                    }

                    Button(
                        onClick = onWhatsAppClick,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = WhatsAppGreen,
                            contentColor = ObsidianBlack
                        ),
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("hero_whatsapp_now_button")
                    ) {
                        Icon(Icons.Rounded.Chat, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("WHATSAPP NOW", style = MaterialTheme.typography.labelLarge, maxLines = 1)
                    }
                }
            }
        }
    }
}

@Composable
private fun TrustMetricsStrip(modifier: Modifier = Modifier) {
    val metrics = listOf(
        "10+ Yrs" to "Expertise",
        "4.9 ★" to "450+ Reviews",
        "Same Day" to "Screen & Batt",
        "90 Days" to "Warranty"
    )
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        metrics.forEach { (value, label) ->
            Surface(
                modifier = Modifier.weight(1f),
                shape = MaterialTheme.shapes.medium,
                color = DeepNavySurface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
            ) {
                Column(
                    modifier = Modifier.padding(vertical = 12.dp, horizontal = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = value,
                        style = MaterialTheme.typography.titleSmall,
                        color = BrushedGold,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun TechnicianSpotlightCard(
    onOpenIdCard: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = ElevatedNavyCard,
        border = BorderStroke(1.dp, BrushedGold.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .circuitGridBackground(BrushedGold.copy(alpha = 0.05f))
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_technician_sachin),
                contentDescription = "Expert Technician Sachin Bagali",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(84.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .border(2.dp, BrushedGold, RoundedCornerShape(18.dp))
            )
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "LEAD TECHNICIAN",
                    style = MaterialTheme.typography.labelSmall,
                    color = BrushedGold
                )
                Text(
                    text = ShopRepository.TECHNICIAN_NAME,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "CPU Reballing • IC Level • OLED • Water Recovery",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedButton(
                    onClick = onOpenIdCard,
                    border = BorderStroke(1.dp, BrushedGold),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = BrushedGold),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("home_open_id_photocard_btn")
                ) {
                    Icon(Icons.Rounded.Badge, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("View Official ID Photocard")
                }
            }
        }
    }
}

@Composable
private fun CompactServiceCard(
    service: RepairService,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick)
            .testTag("home_service_${service.id}"),
        shape = MaterialTheme.shapes.medium,
        color = DeepNavySurface,
        border = BorderStroke(
            1.dp,
            if (service.isFeatured) BrushedGold.copy(alpha = 0.45f)
            else MaterialTheme.colorScheme.outline.copy(alpha = 0.55f)
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = BrushedGold.copy(alpha = 0.14f)
                ) {
                    Icon(
                        imageVector = service.icon,
                        contentDescription = service.title,
                        tint = BrushedGold,
                        modifier = Modifier
                            .padding(8.dp)
                            .size(20.dp)
                    )
                }
                Text(
                    text = service.startingPrice,
                    style = MaterialTheme.typography.labelMedium,
                    color = BrightGold
                )
            }
            Text(
                text = service.title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 2,
                minLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = "${service.turnaround} • Book",
                style = MaterialTheme.typography.labelSmall,
                color = BrushedGold
            )
        }
    }
}

@Composable
private fun AboutUsCard(
    onExploreGallery: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = DeepNavySurface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(170.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_shop_interior),
                    contentDescription = "Shree Krishna Mobile Shop Interior",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, DeepNavySurface)
                            )
                        )
                )
            }
            Column(modifier = Modifier.padding(18.dp)) {
                GoldSectionHeader(
                    eyebrow = "About Us",
                    title = "Precision Lab & Genuine Sales"
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Led by expert chip-level technician ${ShopRepository.TECHNICIAN_NAME}, ${ShopRepository.SHOP_NAME} combines microscope-guided motherboard repair, genuine OLED display calibration, and honest transparent diagnostics under one roof. From dead-phone CPU reballing to certified mobile accessories & sales, every device is treated with zero-compromise care.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedButton(
                    onClick = onExploreGallery,
                    border = BorderStroke(1.dp, BrushedGold),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = BrushedGold),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("about_explore_gallery_btn")
                ) {
                    Text("Explore Lab & Before/After Gallery")
                }
            }
        }
    }
}

@Composable
private fun BusinessHoursCard(modifier: Modifier = Modifier) {
    val isOpen = ShopRepository.isShopCurrentlyOpen()
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MidnightNavy,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.Schedule,
                        contentDescription = null,
                        tint = BrushedGold,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Business Opening Hours",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Surface(
                    shape = CircleShape,
                    color = if (isOpen) WhatsAppGreen.copy(alpha = 0.16f) else BrushedGold.copy(alpha = 0.16f)
                ) {
                    Text(
                        text = if (isOpen) "OPEN NOW" else "CLOSED NOW",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isOpen) WhatsAppGreen else BrushedGold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            ShopRepository.businessHours.forEachIndexed { index, item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = item.dayRange,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = item.isTodayOpenNote,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = item.hours,
                        style = MaterialTheme.typography.labelMedium,
                        color = BrushedGold
                    )
                }
                if (index < ShopRepository.businessHours.lastIndex) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                }
            }
        }
    }
}

@Composable
private fun TestimonialCard(review: CustomerReview) {
    Surface(
        modifier = Modifier.width(276.dp),
        shape = MaterialTheme.shapes.large,
        color = ElevatedNavyCard,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                repeat(review.rating) {
                    Icon(
                        imageVector = Icons.Rounded.Star,
                        contentDescription = null,
                        tint = BrushedGold,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = review.dateLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "\"${review.comment}\"",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 4,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = review.customerName,
                style = MaterialTheme.typography.titleSmall,
                color = BrushedGold
            )
            Text(
                text = "${review.deviceModel} • ${review.repairType}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

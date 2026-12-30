package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.ShopRepository
import com.example.model.RepairService
import com.example.model.ServicePricingItem
import com.example.ui.components.BrandedFooter
import com.example.ui.components.GoldSectionHeader
import com.example.ui.theme.BrightGold
import com.example.ui.theme.BrushedGold
import com.example.ui.theme.DeepNavySurface
import com.example.ui.theme.ElevatedNavyCard
import com.example.ui.theme.MidnightNavy
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.WhatsAppGreen
import com.example.util.IntentHelpers

@Composable
fun ServicesScreen(
    onBookService: (String) -> Unit,
    onOpenIdCard: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 104.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            GoldSectionHeader(
                eyebrow = "11 Specialized Services",
                title = "Repair & Hardware Lab",
                subtitle = "Every repair is performed by ${ShopRepository.TECHNICIAN_NAME} using precision ESD-safe equipment and genuine spare parts.",
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }

        items(ShopRepository.services, key = { it.id }) { service ->
            ServiceDetailCard(
                service = service,
                onBookClick = { onBookService(service.title) },
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }

        item {
            Spacer(modifier = Modifier.height(6.dp))
            GoldSectionHeader(
                eyebrow = "Transparent Estimates",
                title = "Service Pricing Guide",
                subtitle = "Final quote depends on exact model & part grade. Free inspection before repair.",
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }

        items(ShopRepository.pricingList, key = { it.id }) { pricing ->
            PricingRowCard(
                pricing = pricing,
                onAskQuote = {
                    IntentHelpers.openWhatsApp(
                        context = context,
                        phoneNumber = ShopRepository.PRIMARY_PHONE,
                        message = "Hello ${ShopRepository.SHOP_NAME}, please share exact quote for ${pricing.serviceName}."
                    )
                },
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }

        item {
            Spacer(modifier = Modifier.height(6.dp))
            BrandedFooter(
                onOpenIdCard = onOpenIdCard,
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }
    }
}

@Composable
private fun ServiceDetailCard(
    service: RepairService,
    onBookClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = if (service.isFeatured) ElevatedNavyCard else DeepNavySurface,
        border = BorderStroke(
            1.dp,
            if (service.isFeatured) BrushedGold.copy(alpha = 0.5f)
            else MaterialTheme.colorScheme.outline
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = BrushedGold.copy(alpha = 0.16f),
                    border = BorderStroke(1.dp, BrushedGold.copy(alpha = 0.4f))
                ) {
                    Icon(
                        imageVector = service.icon,
                        contentDescription = service.title,
                        tint = BrushedGold,
                        modifier = Modifier
                            .padding(10.dp)
                            .size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = service.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = service.subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Starts ${service.startingPrice}",
                        style = MaterialTheme.typography.titleSmall,
                        color = BrightGold,
                        fontWeight = FontWeight.Bold
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.VerifiedUser,
                            contentDescription = null,
                            tint = WhatsAppGreen,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "${service.turnaround} • ${service.warranty}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Button(
                    onClick = onBookClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BrushedGold,
                        contentColor = ObsidianBlack
                    ),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("services_book_${service.id}")
                ) {
                    Icon(Icons.Rounded.CalendarMonth, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Book")
                }
            }
        }
    }
}

@Composable
private fun PricingRowCard(
    pricing: ServicePricingItem,
    onAskQuote: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MidnightNavy,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = pricing.serviceName,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = pricing.tierDescription,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = pricing.priceRange,
                    style = MaterialTheme.typography.titleSmall,
                    color = BrushedGold,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Time: ${pricing.duration}  |  Warranty: ${pricing.warrantyNote}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                OutlinedButton(
                    onClick = onAskQuote,
                    border = BorderStroke(1.dp, WhatsAppGreen.copy(alpha = 0.7f)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = WhatsAppGreen),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("pricing_quote_${pricing.id}")
                ) {
                    Icon(Icons.Rounded.Chat, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Quote", style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}

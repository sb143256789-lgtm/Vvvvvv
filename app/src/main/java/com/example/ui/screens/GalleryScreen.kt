package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ZoomIn
import androidx.compose.material.icons.rounded.ZoomOut
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.ShopRepository
import com.example.model.GalleryCategory
import com.example.model.GalleryItem
import com.example.ui.components.BrandedFooter
import com.example.ui.components.GoldSectionHeader
import com.example.ui.theme.BrightGold
import com.example.ui.theme.BrushedGold
import com.example.ui.theme.DeepNavySurface
import com.example.ui.theme.ErrorRose
import com.example.ui.theme.MidnightNavy
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.WhatsAppGreen

@Composable
fun GalleryScreen(
    selectedCategory: GalleryCategory,
    onSelectCategory: (GalleryCategory) -> Unit,
    onOpenItem: (GalleryItem) -> Unit,
    onOpenIdCard: () -> Unit,
    modifier: Modifier = Modifier
) {
    val filteredItems = remember(selectedCategory) {
        if (selectedCategory == GalleryCategory.ALL) ShopRepository.galleryItems
        else ShopRepository.galleryItems.filter { it.category == selectedCategory }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 104.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            GoldSectionHeader(
                eyebrow = "Workshop Showcase",
                title = "Repair & Lab Gallery",
                subtitle = "Filter by category and tap any photo for full-screen inspection.",
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }

        item {
            Row(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                GalleryCategory.entries.forEach { category ->
                    val isSelected = category == selectedCategory
                    FilterChip(
                        selected = isSelected,
                        onClick = { onSelectCategory(category) },
                        label = { Text(category.label) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BrushedGold,
                            selectedLabelColor = ObsidianBlack,
                            containerColor = DeepNavySurface,
                            labelColor = MaterialTheme.colorScheme.onSurface
                        ),
                        modifier = Modifier.testTag("gallery_filter_${category.name.lowercase()}")
                    )
                }
            }
        }

        items(filteredItems, key = { it.id }) { item ->
            GalleryShowcaseCard(
                item = item,
                onClick = { onOpenItem(item) },
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }

        item {
            BrandedFooter(
                onOpenIdCard = onOpenIdCard,
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }
    }
}

@Composable
private fun GalleryShowcaseCard(
    item: GalleryItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.large)
            .clickable(onClick = onClick)
            .testTag("gallery_card_${item.id}"),
        shape = MaterialTheme.shapes.large,
        color = DeepNavySurface,
        border = BorderStroke(1.dp, BrushedGold.copy(alpha = 0.35f))
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
            ) {
                Image(
                    painter = painterResource(id = item.imageRes),
                    contentDescription = item.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    ObsidianBlack.copy(alpha = 0.15f),
                                    Color.Transparent,
                                    ObsidianBlack.copy(alpha = 0.86f)
                                )
                            )
                        )
                )
                Surface(
                    shape = CircleShape,
                    color = ObsidianBlack.copy(alpha = 0.82f),
                    border = BorderStroke(1.dp, BrushedGold.copy(alpha = 0.65f)),
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp)
                ) {
                    Text(
                        text = item.category.label.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = BrushedGold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }

                if (item.isBeforeAfter) {
                    Surface(
                        shape = CircleShape,
                        color = WhatsAppGreen.copy(alpha = 0.9f),
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(12.dp)
                    ) {
                        Text(
                            text = "BEFORE & AFTER",
                            style = MaterialTheme.typography.labelSmall,
                            color = ObsidianBlack,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }

                Surface(
                    shape = CircleShape,
                    color = ObsidianBlack.copy(alpha = 0.72f),
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ZoomIn,
                            contentDescription = "Inspect image fullscreen",
                            tint = BrightGold,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Inspect",
                            style = MaterialTheme.typography.labelSmall,
                            color = BrightGold
                        )
                    }
                }
            }

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = item.caption,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (item.isBeforeAfter) {
                    BeforeAfterComparisonBox(
                        beforeText = item.beforeSummary,
                        afterText = item.afterSummary
                    )
                }
                Text(
                    text = item.techSpecs,
                    style = MaterialTheme.typography.labelSmall,
                    color = BrushedGold
                )
            }
        }
    }
}

@Composable
private fun BeforeAfterComparisonBox(beforeText: String, afterText: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Surface(
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(10.dp),
            color = MidnightNavy,
            border = BorderStroke(1.dp, ErrorRose.copy(alpha = 0.45f))
        ) {
            Column(modifier = Modifier.padding(10.dp)) {
                Text("BEFORE", style = MaterialTheme.typography.labelSmall, color = ErrorRose)
                Spacer(modifier = Modifier.height(2.dp))
                Text(beforeText, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
            }
        }
        Surface(
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(10.dp),
            color = MidnightNavy,
            border = BorderStroke(1.dp, WhatsAppGreen.copy(alpha = 0.45f))
        ) {
            Column(modifier = Modifier.padding(10.dp)) {
                Text("AFTER", style = MaterialTheme.typography.labelSmall, color = WhatsAppGreen)
                Spacer(modifier = Modifier.height(2.dp))
                Text(afterText, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
            }
        }
    }
}

@Composable
fun FullscreenGalleryViewer(
    initialItem: GalleryItem,
    allItems: List<GalleryItem>,
    onDismiss: () -> Unit,
    onBookSimilar: (String) -> Unit
) {
    BackHandler(onBack = onDismiss)
    var currentIndex by remember(initialItem) {
        mutableStateOf(allItems.indexOfFirst { it.id == initialItem.id }.coerceAtLeast(0))
    }
    var zoomed by remember { mutableStateOf(false) }
    val item = allItems.getOrElse(currentIndex) { initialItem }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBlack.copy(alpha = 0.96f))
            .safeDrawingPadding()
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 700.dp)
                .align(Alignment.Center)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = DeepNavySurface,
                    border = BorderStroke(1.dp, BrushedGold.copy(alpha = 0.6f))
                ) {
                    Text(
                        text = "${currentIndex + 1} / ${allItems.size} • ${item.category.label}",
                        style = MaterialTheme.typography.labelSmall,
                        color = BrushedGold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }

                Row {
                    IconButton(
                        onClick = { zoomed = !zoomed },
                        modifier = Modifier.testTag("gallery_zoom_toggle")
                    ) {
                        Icon(
                            imageVector = if (zoomed) Icons.Rounded.ZoomOut else Icons.Rounded.ZoomIn,
                            contentDescription = if (zoomed) "Zoom out" else "Zoom in",
                            tint = BrushedGold
                        )
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("gallery_fullscreen_close")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Close fullscreen viewer",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(340.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(MidnightNavy)
                    .clickable { zoomed = !zoomed }
            ) {
                Image(
                    painter = painterResource(id = item.imageRes),
                    contentDescription = item.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            val scale = if (zoomed) 1.55f else 1f
                            scaleX = scale
                            scaleY = scale
                        }
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = BrushedGold
                )
                Text(
                    text = item.caption,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
                if (item.isBeforeAfter) {
                    BeforeAfterComparisonBox(
                        beforeText = item.beforeSummary,
                        afterText = item.afterSummary
                    )
                }
                Text(
                    text = item.techSpecs,
                    style = MaterialTheme.typography.labelMedium,
                    color = BrightGold
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = {
                        zoomed = false
                        currentIndex = if (currentIndex == 0) allItems.lastIndex else currentIndex - 1
                    },
                    modifier = Modifier.testTag("gallery_prev_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Previous image",
                        tint = BrushedGold
                    )
                }

                Button(
                    onClick = {
                        onDismiss()
                        onBookSimilar(item.title)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BrushedGold,
                        contentColor = ObsidianBlack
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("gallery_book_similar_button")
                ) {
                    Icon(Icons.Rounded.CalendarMonth, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Book Similar Repair")
                }

                IconButton(
                    onClick = {
                        zoomed = false
                        currentIndex = if (currentIndex == allItems.lastIndex) 0 else currentIndex + 1
                    },
                    modifier = Modifier.testTag("gallery_next_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = "Next image",
                        tint = BrushedGold
                    )
                }
            }
        }
    }
}

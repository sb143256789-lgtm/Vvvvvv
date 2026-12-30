package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.PhotoLibrary
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.ShopRepository
import com.example.model.AppDestination
import com.example.ui.components.CallNumberChooserDialog
import com.example.ui.components.FloatingWhatsAppFab
import com.example.ui.components.ShopTopBar
import com.example.ui.components.TechnicianIdPhotocardModal
import com.example.ui.screens.BookingScreen
import com.example.ui.screens.ContactScreen
import com.example.ui.screens.FullscreenGalleryViewer
import com.example.ui.screens.GalleryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ServicesScreen
import com.example.ui.theme.BrushedGold
import com.example.ui.theme.DeepNavySurface
import com.example.ui.theme.MidnightNavy
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.ShreeKrishnaMobileTheme
import com.example.util.IntentHelpers
import com.example.viewmodel.ShopViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ShreeKrishnaMobileTheme {
                ShreeKrishnaApp()
            }
        }
    }
}

private data class NavTabMeta(
    val destination: AppDestination,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val navTabs = listOf(
    NavTabMeta(AppDestination.HOME, Icons.Rounded.Home, Icons.Outlined.Home),
    NavTabMeta(AppDestination.SERVICES, Icons.Rounded.Build, Icons.Outlined.Build),
    NavTabMeta(AppDestination.BOOK, Icons.Rounded.CalendarMonth, Icons.Outlined.CalendarMonth),
    NavTabMeta(AppDestination.GALLERY, Icons.Rounded.PhotoLibrary, Icons.Outlined.PhotoLibrary),
    NavTabMeta(AppDestination.CONTACT, Icons.Rounded.Call, Icons.Outlined.Call)
)

@Composable
fun ShreeKrishnaApp(
    viewModel: ShopViewModel = viewModel()
) {
    val context = LocalContext.current
    val currentDestination by viewModel.currentDestination.collectAsStateWithLifecycle()
    val bookingForm by viewModel.bookingForm.collectAsStateWithLifecycle()
    val submittedBookings by viewModel.submittedBookings.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedGalleryCategory.collectAsStateWithLifecycle()
    val fullscreenGalleryItem by viewModel.fullscreenGalleryItem.collectAsStateWithLifecycle()
    val showIdPhotocard by viewModel.showIdPhotocard.collectAsStateWithLifecycle()
    val reviews by viewModel.reviews.collectAsStateWithLifecycle()
    val expandedFaqIds by viewModel.expandedFaqIds.collectAsStateWithLifecycle()

    var showCallChooser by remember { mutableStateOf(false) }

    if (currentDestination != AppDestination.HOME && !showIdPhotocard && fullscreenGalleryItem == null) {
        BackHandler {
            viewModel.navigateTo(AppDestination.HOME)
        }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(ObsidianBlack, MidnightNavy, ObsidianBlack)
                )
            )
    ) {
        val useNavigationRail = maxWidth >= 680.dp

        Scaffold(
            containerColor = androidx.compose.ui.graphics.Color.Transparent,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            topBar = {
                ShopTopBar(onOpenIdCard = viewModel::openIdPhotocard)
            },
            bottomBar = {
                if (!useNavigationRail) {
                    NavigationBar(
                        containerColor = MidnightNavy.copy(alpha = 0.96f),
                        contentColor = BrushedGold,
                        windowInsets = WindowInsets.navigationBars
                    ) {
                        navTabs.forEach { tab ->
                            val selected = currentDestination == tab.destination
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.navigateTo(tab.destination) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.destination.label
                                    )
                                },
                                label = { Text(tab.destination.label, maxLines = 1) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = ObsidianBlack,
                                    selectedTextColor = BrushedGold,
                                    indicatorColor = BrushedGold,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                modifier = Modifier.testTag("nav_${tab.destination.name.lowercase()}")
                            )
                        }
                    }
                }
            },
            floatingActionButton = {
                FloatingWhatsAppFab(
                    onClick = {
                        IntentHelpers.openWhatsApp(
                            context = context,
                            phoneNumber = ShopRepository.PRIMARY_PHONE,
                            message = "Hello ${ShopRepository.SHOP_NAME}, I need help with my mobile phone."
                        )
                    }
                )
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavigationRail) {
                    NavigationRail(
                        containerColor = DeepNavySurface,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        navTabs.forEach { tab ->
                            val selected = currentDestination == tab.destination
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.navigateTo(tab.destination) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.destination.label
                                    )
                                },
                                label = { Text(tab.destination.label) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = ObsidianBlack,
                                    selectedTextColor = BrushedGold,
                                    indicatorColor = BrushedGold,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                modifier = Modifier.testTag("rail_${tab.destination.name.lowercase()}")
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f)) {
                    Crossfade(
                        targetState = currentDestination,
                        label = "screen_crossfade"
                    ) { destination ->
                        when (destination) {
                            AppDestination.HOME -> HomeScreen(
                                reviews = reviews,
                                onBookRepair = { viewModel.navigateTo(AppDestination.BOOK) },
                                onSelectServiceToBook = viewModel::startBookingWithProblem,
                                onCallClick = { showCallChooser = true },
                                onOpenIdCard = viewModel::openIdPhotocard,
                                onNavigate = viewModel::navigateTo
                            )

                            AppDestination.SERVICES -> ServicesScreen(
                                onBookService = viewModel::startBookingWithProblem,
                                onOpenIdCard = viewModel::openIdPhotocard
                            )

                            AppDestination.BOOK -> BookingScreen(
                                formState = bookingForm,
                                submittedBookings = submittedBookings,
                                onNameChange = viewModel::updateCustomerName,
                                onMobileChange = viewModel::updateMobileNumber,
                                onBrandChange = viewModel::updatePhoneBrand,
                                onModelChange = viewModel::updatePhoneModel,
                                onProblemChange = viewModel::updateRepairProblem,
                                onDateChange = viewModel::updatePreferredDate,
                                onTimeChange = viewModel::updatePreferredTime,
                                onMessageChange = viewModel::updateAdditionalMessage,
                                onSubmitBooking = viewModel::validateAndCreateBooking,
                                onOpenIdCard = viewModel::openIdPhotocard
                            )

                            AppDestination.GALLERY -> GalleryScreen(
                                selectedCategory = selectedCategory,
                                onSelectCategory = viewModel::selectGalleryCategory,
                                onOpenItem = viewModel::openGalleryItem,
                                onOpenIdCard = viewModel::openIdPhotocard
                            )

                            AppDestination.CONTACT -> ContactScreen(
                                reviews = reviews,
                                expandedFaqIds = expandedFaqIds,
                                onToggleFaq = viewModel::toggleFaq,
                                onAddReview = viewModel::addReview,
                                onOpenIdCard = viewModel::openIdPhotocard
                            )
                        }
                    }
                }
            }
        }

        if (showCallChooser) {
            CallNumberChooserDialog(
                onDismiss = { showCallChooser = false },
                onCallNumber = { number -> IntentHelpers.dialPhone(context, number) }
            )
        }

        fullscreenGalleryItem?.let { item ->
            FullscreenGalleryViewer(
                initialItem = item,
                allItems = ShopRepository.galleryItems,
                onDismiss = viewModel::closeGalleryItem,
                onBookSimilar = viewModel::startBookingWithProblem
            )
        }

        if (showIdPhotocard) {
            TechnicianIdPhotocardModal(onDismiss = viewModel::closeIdPhotocard)
        }
    }
}

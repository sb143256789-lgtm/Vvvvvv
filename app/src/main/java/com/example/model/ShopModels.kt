package com.example.model

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.vector.ImageVector

enum class AppDestination(val label: String) {
    HOME("Home"),
    SERVICES("Services"),
    BOOK("Book"),
    GALLERY("Gallery"),
    CONTACT("Contact")
}

data class RepairService(
    val id: String,
    val title: String,
    val subtitle: String,
    val turnaround: String,
    val startingPrice: String,
    val warranty: String,
    val icon: ImageVector,
    val isFeatured: Boolean = false
)

data class ServicePricingItem(
    val id: String,
    val serviceName: String,
    val tierDescription: String,
    val priceRange: String,
    val duration: String,
    val warrantyNote: String
)

enum class GalleryCategory(val label: String) {
    ALL("All"),
    MOBILE_REPAIR("Mobile Repairing Work"),
    CPU_MOTHERBOARD("CPU & Motherboard Repair"),
    DISPLAY("Display Replacement"),
    SOFTWARE("Software Services"),
    SHOP_INTERIOR("Shop Interior"),
    TECHNICIAN("Technician SACHIN BAGALI"),
    BEFORE_AFTER("Before & After Repair")
}

data class GalleryItem(
    val id: String,
    val title: String,
    val category: GalleryCategory,
    val caption: String,
    val techSpecs: String,
    @DrawableRes val imageRes: Int,
    val isBeforeAfter: Boolean = false,
    val beforeSummary: String = "",
    val afterSummary: String = ""
)

data class CustomerReview(
    val id: String,
    val customerName: String,
    val deviceModel: String,
    val repairType: String,
    val rating: Int,
    val comment: String,
    val dateLabel: String
)

data class FaqItem(
    val id: String,
    val question: String,
    val answer: String
)

data class BusinessHour(
    val dayRange: String,
    val hours: String,
    val isTodayOpenNote: String
)

data class BookingFormState(
    val customerName: String = "",
    val mobileNumber: String = "",
    val phoneBrand: String = "",
    val phoneModel: String = "",
    val repairProblem: String = "",
    val preferredDate: String = "",
    val preferredTime: String = "",
    val additionalMessage: String = "",
    val nameError: String? = null,
    val mobileError: String? = null,
    val brandError: String? = null,
    val modelError: String? = null,
    val problemError: String? = null,
    val dateError: String? = null,
    val timeError: String? = null
)

data class SubmittedBooking(
    val referenceId: String,
    val customerName: String,
    val mobileNumber: String,
    val phoneBrand: String,
    val phoneModel: String,
    val repairProblem: String,
    val preferredDate: String,
    val preferredTime: String,
    val additionalMessage: String,
    val whatsappMessage: String
)

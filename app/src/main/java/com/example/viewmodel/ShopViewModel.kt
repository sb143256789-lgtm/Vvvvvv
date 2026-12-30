package com.example.viewmodel

import androidx.lifecycle.ViewModel
import com.example.data.ShopRepository
import com.example.model.AppDestination
import com.example.model.BookingFormState
import com.example.model.CustomerReview
import com.example.model.GalleryCategory
import com.example.model.GalleryItem
import com.example.model.SubmittedBooking
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ShopViewModel : ViewModel() {

    private val _currentDestination = MutableStateFlow(AppDestination.HOME)
    val currentDestination: StateFlow<AppDestination> = _currentDestination.asStateFlow()

    private val _bookingForm = MutableStateFlow(
        BookingFormState(
            preferredDate = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date()),
            preferredTime = ShopRepository.timeSlots.first()
        )
    )
    val bookingForm: StateFlow<BookingFormState> = _bookingForm.asStateFlow()

    private val _submittedBookings = MutableStateFlow<List<SubmittedBooking>>(emptyList())
    val submittedBookings: StateFlow<List<SubmittedBooking>> = _submittedBookings.asStateFlow()

    private val _selectedGalleryCategory = MutableStateFlow(GalleryCategory.ALL)
    val selectedGalleryCategory: StateFlow<GalleryCategory> = _selectedGalleryCategory.asStateFlow()

    private val _fullscreenGalleryItem = MutableStateFlow<GalleryItem?>(null)
    val fullscreenGalleryItem: StateFlow<GalleryItem?> = _fullscreenGalleryItem.asStateFlow()

    private val _showIdPhotocard = MutableStateFlow(false)
    val showIdPhotocard: StateFlow<Boolean> = _showIdPhotocard.asStateFlow()

    private val _reviews = MutableStateFlow(ShopRepository.initialReviews)
    val reviews: StateFlow<List<CustomerReview>> = _reviews.asStateFlow()

    private val _expandedFaqIds = MutableStateFlow(setOf("f1"))
    val expandedFaqIds: StateFlow<Set<String>> = _expandedFaqIds.asStateFlow()

    fun navigateTo(destination: AppDestination) {
        _currentDestination.value = destination
    }

    fun startBookingWithProblem(problemTitle: String) {
        _bookingForm.update {
            it.copy(
                repairProblem = problemTitle,
                problemError = null
            )
        }
        _currentDestination.value = AppDestination.BOOK
    }

    fun updateCustomerName(value: String) {
        _bookingForm.update { it.copy(customerName = value, nameError = null) }
    }

    fun updateMobileNumber(value: String) {
        val digitsOnly = value.filter { it.isDigit() }.take(10)
        _bookingForm.update { it.copy(mobileNumber = digitsOnly, mobileError = null) }
    }

    fun updatePhoneBrand(value: String) {
        _bookingForm.update { it.copy(phoneBrand = value, brandError = null) }
    }

    fun updatePhoneModel(value: String) {
        _bookingForm.update { it.copy(phoneModel = value, modelError = null) }
    }

    fun updateRepairProblem(value: String) {
        _bookingForm.update { it.copy(repairProblem = value, problemError = null) }
    }

    fun updatePreferredDate(value: String) {
        _bookingForm.update { it.copy(preferredDate = value, dateError = null) }
    }

    fun updatePreferredTime(value: String) {
        _bookingForm.update { it.copy(preferredTime = value, timeError = null) }
    }

    fun updateAdditionalMessage(value: String) {
        _bookingForm.update { it.copy(additionalMessage = value) }
    }

    fun validateAndCreateBooking(): SubmittedBooking? {
        val state = _bookingForm.value
        val nameErr = if (state.customerName.trim().length < 2) "Enter customer full name" else null
        val mobileErr = if (state.mobileNumber.length != 10) "Enter valid 10-digit mobile number" else null
        val brandErr = if (state.phoneBrand.trim().isEmpty()) "Select or enter phone brand" else null
        val modelErr = if (state.phoneModel.trim().isEmpty()) "Enter phone model (e.g. iPhone 14)" else null
        val problemErr = if (state.repairProblem.trim().isEmpty()) "Select or describe repair problem" else null
        val dateErr = if (state.preferredDate.trim().isEmpty()) "Choose preferred date" else null
        val timeErr = if (state.preferredTime.trim().isEmpty()) "Choose preferred time slot" else null

        if (listOf(nameErr, mobileErr, brandErr, modelErr, problemErr, dateErr, timeErr).any { it != null }) {
            _bookingForm.update {
                it.copy(
                    nameError = nameErr,
                    mobileError = mobileErr,
                    brandError = brandErr,
                    modelError = modelErr,
                    problemError = problemErr,
                    dateError = dateErr,
                    timeError = timeErr
                )
            }
            return null
        }

        val refId = "SKM-${(1000..9999).random()}"
        val noteLine = state.additionalMessage.trim().ifEmpty { "None" }
        val formattedWhatsApp = buildString {
            appendLine("*NEW REPAIR BOOKING — ${ShopRepository.SHOP_NAME}*")
            appendLine("Ref ID: *$refId*")
            appendLine("Technician: ${ShopRepository.TECHNICIAN_NAME}")
            appendLine("--------------------------------")
            appendLine("*Customer Name:* ${state.customerName.trim()}")
            appendLine("*Mobile Number:* ${state.mobileNumber}")
            appendLine("*Phone Brand:* ${state.phoneBrand.trim()}")
            appendLine("*Phone Model:* ${state.phoneModel.trim()}")
            appendLine("*Repair Problem:* ${state.repairProblem.trim()}")
            appendLine("*Preferred Date:* ${state.preferredDate.trim()}")
            appendLine("*Preferred Time:* ${state.preferredTime.trim()}")
            appendLine("*Additional Note:* $noteLine")
            appendLine("--------------------------------")
            append("Please confirm my repair appointment slot. Thank you!")
        }

        val booking = SubmittedBooking(
            referenceId = refId,
            customerName = state.customerName.trim(),
            mobileNumber = state.mobileNumber,
            phoneBrand = state.phoneBrand.trim(),
            phoneModel = state.phoneModel.trim(),
            repairProblem = state.repairProblem.trim(),
            preferredDate = state.preferredDate.trim(),
            preferredTime = state.preferredTime.trim(),
            additionalMessage = noteLine,
            whatsappMessage = formattedWhatsApp
        )

        _submittedBookings.update { listOf(booking) + it }
        _bookingForm.update {
            BookingFormState(
                preferredDate = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date()),
                preferredTime = ShopRepository.timeSlots.first()
            )
        }
        return booking
    }

    fun selectGalleryCategory(category: GalleryCategory) {
        _selectedGalleryCategory.value = category
    }

    fun openGalleryItem(item: GalleryItem) {
        _fullscreenGalleryItem.value = item
    }

    fun closeGalleryItem() {
        _fullscreenGalleryItem.value = null
    }

    fun openIdPhotocard() {
        _showIdPhotocard.value = true
    }

    fun closeIdPhotocard() {
        _showIdPhotocard.value = false
    }

    fun toggleFaq(faqId: String) {
        _expandedFaqIds.update { current ->
            if (faqId in current) current - faqId else current + faqId
        }
    }

    fun addReview(name: String, device: String, repairType: String, rating: Int, comment: String) {
        if (name.isBlank() || comment.isBlank()) return
        val newReview = CustomerReview(
            id = "rev_${System.currentTimeMillis()}",
            customerName = name.trim(),
            deviceModel = device.trim().ifEmpty { "Smartphone" },
            repairType = repairType.trim().ifEmpty { "Mobile Repair" },
            rating = rating.coerceIn(1, 5),
            comment = comment.trim(),
            dateLabel = "Just now"
        )
        _reviews.update { listOf(newReview) + it }
    }
}

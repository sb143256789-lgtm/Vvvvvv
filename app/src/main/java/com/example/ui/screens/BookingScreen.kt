package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccessTime
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.CalendarToday
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.Notes
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.Smartphone
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.ShopRepository
import com.example.model.BookingFormState
import com.example.model.SubmittedBooking
import com.example.ui.components.BrandedFooter
import com.example.ui.components.GoldSectionHeader
import com.example.ui.theme.BrightGold
import com.example.ui.theme.BrushedGold
import com.example.ui.theme.DeepNavySurface
import com.example.ui.theme.ElevatedNavyCard
import com.example.ui.theme.MidnightNavy
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.WhatsAppDarkGreen
import com.example.ui.theme.WhatsAppGreen
import com.example.util.IntentHelpers
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingScreen(
    formState: BookingFormState,
    submittedBookings: List<SubmittedBooking>,
    onNameChange: (String) -> Unit,
    onMobileChange: (String) -> Unit,
    onBrandChange: (String) -> Unit,
    onModelChange: (String) -> Unit,
    onProblemChange: (String) -> Unit,
    onDateChange: (String) -> Unit,
    onTimeChange: (String) -> Unit,
    onMessageChange: (String) -> Unit,
    onSubmitBooking: () -> SubmittedBooking?,
    onOpenIdCard: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var showProblemDropdown by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }
    var latestSubmitted by remember { mutableStateOf<SubmittedBooking?>(null) }

    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = BrushedGold,
        unfocusedBorderColor = MaterialTheme.colorScheme.outline,
        focusedLabelColor = BrushedGold,
        unfocusedLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
        cursorColor = BrushedGold,
        focusedContainerColor = MidnightNavy,
        unfocusedContainerColor = MidnightNavy
    )

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 104.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            GoldSectionHeader(
                eyebrow = "WhatsApp Instant Booking",
                title = "Book Repair Appointment",
                subtitle = "Validate your device details below and send directly to Technician ${ShopRepository.TECHNICIAN_NAME} via WhatsApp.",
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }

        item {
            AnimatedVisibility(visible = latestSubmitted != null) {
                latestSubmitted?.let { booking ->
                    BookingConfirmationBanner(
                        booking = booking,
                        onSendWhatsAppPrimary = {
                            IntentHelpers.openWhatsApp(
                                context,
                                ShopRepository.PRIMARY_PHONE,
                                booking.whatsappMessage
                            )
                        },
                        onSendWhatsAppSecondary = {
                            IntentHelpers.openWhatsApp(
                                context,
                                ShopRepository.SECONDARY_PHONE,
                                booking.whatsappMessage
                            )
                        },
                        modifier = Modifier
                            .widthIn(max = 760.dp)
                            .padding(bottom = 4.dp)
                    )
                }
            }
        }

        item {
            Surface(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                color = DeepNavySurface,
                border = BorderStroke(1.dp, BrushedGold.copy(alpha = 0.35f))
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Customer Name
                    OutlinedTextField(
                        value = formState.customerName,
                        onValueChange = onNameChange,
                        label = { Text("Customer Name *") },
                        placeholder = { Text("Enter your full name") },
                        leadingIcon = { Icon(Icons.Rounded.Person, contentDescription = null, tint = BrushedGold) },
                        isError = formState.nameError != null,
                        supportingText = formState.nameError?.let { { Text(it) } },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
                        colors = fieldColors,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("booking_name_input")
                    )

                    // Mobile Number
                    OutlinedTextField(
                        value = formState.mobileNumber,
                        onValueChange = onMobileChange,
                        label = { Text("Mobile Number *") },
                        placeholder = { Text("10-digit WhatsApp / contact number") },
                        leadingIcon = { Icon(Icons.Rounded.Smartphone, contentDescription = null, tint = BrushedGold) },
                        prefix = { Text("+91 ", color = BrushedGold) },
                        isError = formState.mobileError != null,
                        supportingText = formState.mobileError?.let { { Text(it) } },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        colors = fieldColors,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("booking_mobile_input")
                    )

                    // Phone Brand Quick Chips + Input
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "Select Phone Brand",
                            style = MaterialTheme.typography.labelMedium,
                            color = BrushedGold
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ShopRepository.popularBrands.forEach { brand ->
                                val selected = formState.phoneBrand.equals(brand, ignoreCase = true)
                                FilterChip(
                                    selected = selected,
                                    onClick = { onBrandChange(brand) },
                                    label = { Text(brand) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = BrushedGold,
                                        selectedLabelColor = ObsidianBlack,
                                        containerColor = MidnightNavy,
                                        labelColor = MaterialTheme.colorScheme.onSurface
                                    ),
                                    modifier = Modifier.testTag("brand_chip_${brand.lowercase().replace(" ", "_")}")
                                )
                            }
                        }
                        OutlinedTextField(
                            value = formState.phoneBrand,
                            onValueChange = onBrandChange,
                            label = { Text("Phone Brand *") },
                            placeholder = { Text("e.g. Apple, Samsung, OnePlus, Vivo") },
                            leadingIcon = { Icon(Icons.Rounded.PhoneAndroid, contentDescription = null, tint = BrushedGold) },
                            isError = formState.brandError != null,
                            supportingText = formState.brandError?.let { { Text(it) } },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
                            colors = fieldColors,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("booking_brand_input")
                        )
                    }

                    // Phone Model
                    OutlinedTextField(
                        value = formState.phoneModel,
                        onValueChange = onModelChange,
                        label = { Text("Phone Model *") },
                        placeholder = { Text("e.g. iPhone 15 Pro, Galaxy S24, Redmi Note 13") },
                        leadingIcon = { Icon(Icons.Rounded.Smartphone, contentDescription = null, tint = BrushedGold) },
                        isError = formState.modelError != null,
                        supportingText = formState.modelError?.let { { Text(it) } },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
                        colors = fieldColors,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("booking_model_input")
                    )

                    // Repair Problem Dropdown + Editable
                    Box(modifier = Modifier.fillMaxWidth()) {
                        OutlinedTextField(
                            value = formState.repairProblem,
                            onValueChange = onProblemChange,
                            label = { Text("Repair Problem *") },
                            placeholder = { Text("Select or type issue") },
                            leadingIcon = { Icon(Icons.Rounded.Build, contentDescription = null, tint = BrushedGold) },
                            trailingIcon = {
                                Icon(
                                    imageVector = Icons.Rounded.KeyboardArrowDown,
                                    contentDescription = "Choose repair service",
                                    tint = BrushedGold,
                                    modifier = Modifier
                                        .clickable { showProblemDropdown = true }
                                        .padding(8.dp)
                                )
                            },
                            isError = formState.problemError != null,
                            supportingText = formState.problemError?.let { { Text(it) } },
                            singleLine = true,
                            colors = fieldColors,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("booking_problem_input")
                        )
                        DropdownMenu(
                            expanded = showProblemDropdown,
                            onDismissRequest = { showProblemDropdown = false }
                        ) {
                            ShopRepository.services.forEach { srv ->
                                DropdownMenuItem(
                                    text = { Text(srv.title) },
                                    onClick = {
                                        onProblemChange(srv.title)
                                        showProblemDropdown = false
                                    }
                                )
                            }
                        }
                    }

                    // Preferred Date
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "Preferred Booking Date *",
                            style = MaterialTheme.typography.labelMedium,
                            color = BrushedGold
                        )
                        val todayText = remember {
                            SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())
                        }
                        val tomorrowText = remember {
                            val cal = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, 1) }
                            SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(cal.time)
                        }
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            FilterChip(
                                selected = formState.preferredDate == todayText,
                                onClick = { onDateChange(todayText) },
                                label = { Text("Today") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = BrushedGold,
                                    selectedLabelColor = ObsidianBlack,
                                    containerColor = MidnightNavy
                                )
                            )
                            FilterChip(
                                selected = formState.preferredDate == tomorrowText,
                                onClick = { onDateChange(tomorrowText) },
                                label = { Text("Tomorrow") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = BrushedGold,
                                    selectedLabelColor = ObsidianBlack,
                                    containerColor = MidnightNavy
                                )
                            )
                            OutlinedButton(
                                onClick = { showDatePicker = true },
                                border = BorderStroke(1.dp, BrushedGold.copy(alpha = 0.7f)),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = BrushedGold),
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("booking_pick_date_button")
                            ) {
                                Icon(Icons.Rounded.CalendarToday, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Calendar")
                            }
                        }
                        OutlinedTextField(
                            value = formState.preferredDate,
                            onValueChange = onDateChange,
                            label = { Text("Selected Date") },
                            readOnly = true,
                            isError = formState.dateError != null,
                            supportingText = formState.dateError?.let { { Text(it) } },
                            colors = fieldColors,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { showDatePicker = true }
                                .testTag("booking_date_field")
                        )
                    }

                    // Preferred Time
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Preferred Booking Time *",
                                style = MaterialTheme.typography.labelMedium,
                                color = BrushedGold
                            )
                            TextButton(
                                onClick = { showTimePicker = true },
                                modifier = Modifier.testTag("booking_custom_time_btn")
                            ) {
                                Icon(Icons.Rounded.AccessTime, contentDescription = null, tint = BrushedGold, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Custom Time", color = BrushedGold)
                            }
                        }
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ShopRepository.timeSlots.forEach { slot ->
                                FilterChip(
                                    selected = formState.preferredTime == slot,
                                    onClick = { onTimeChange(slot) },
                                    label = { Text(slot) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = BrushedGold,
                                        selectedLabelColor = ObsidianBlack,
                                        containerColor = MidnightNavy
                                    )
                                )
                            }
                        }
                        if (formState.preferredTime.isNotBlank()) {
                            Text(
                                text = "Selected Slot: ${formState.preferredTime}",
                                style = MaterialTheme.typography.labelMedium,
                                color = BrightGold
                            )
                        }
                        formState.timeError?.let {
                            Text(text = it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                        }
                    }

                    // Additional Message
                    OutlinedTextField(
                        value = formState.additionalMessage,
                        onValueChange = onMessageChange,
                        label = { Text("Additional Message (Optional)") },
                        placeholder = { Text("Any liquid spill history, data backup note, or accessory request") },
                        leadingIcon = { Icon(Icons.Rounded.Notes, contentDescription = null, tint = BrushedGold) },
                        minLines = 2,
                        maxLines = 4,
                        colors = fieldColors,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("booking_message_input")
                    )

                    // Submit Button
                    Button(
                        onClick = {
                            val booking = onSubmitBooking()
                            if (booking != null) {
                                latestSubmitted = booking
                                IntentHelpers.openWhatsApp(
                                    context = context,
                                    phoneNumber = ShopRepository.PRIMARY_PHONE,
                                    message = booking.whatsappMessage
                                )
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = WhatsAppGreen,
                            contentColor = ObsidianBlack
                        ),
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("booking_submit_button")
                    ) {
                        Icon(Icons.Rounded.Chat, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "SUBMIT BOOKING ON WHATSAPP",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        if (submittedBookings.isNotEmpty()) {
            item {
                GoldSectionHeader(
                    eyebrow = "Session Tickets",
                    title = "Recent Booking Requests",
                    modifier = Modifier.widthIn(max = 760.dp)
                )
            }
            items(submittedBookings, key = { it.referenceId }) { ticket ->
                BookingConfirmationBanner(
                    booking = ticket,
                    onSendWhatsAppPrimary = {
                        IntentHelpers.openWhatsApp(context, ShopRepository.PRIMARY_PHONE, ticket.whatsappMessage)
                    },
                    onSendWhatsAppSecondary = {
                        IntentHelpers.openWhatsApp(context, ShopRepository.SECONDARY_PHONE, ticket.whatsappMessage)
                    },
                    modifier = Modifier.widthIn(max = 760.dp)
                )
            }
        }

        item {
            BrandedFooter(
                onOpenIdCard = onOpenIdCard,
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }
    }

    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(initialSelectedDateMillis = System.currentTimeMillis())
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let { millis ->
                        val formatted = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(millis))
                        onDateChange(formatted)
                    }
                    showDatePicker = false
                }) {
                    Text("Confirm", color = BrushedGold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    if (showTimePicker) {
        val cal = Calendar.getInstance()
        val timePickerState = rememberTimePickerState(
            initialHour = cal.get(Calendar.HOUR_OF_DAY),
            initialMinute = cal.get(Calendar.MINUTE),
            is24Hour = false
        )
        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            containerColor = DeepNavySurface,
            title = { Text("Select Preferred Time", color = BrushedGold) },
            text = { TimePicker(state = timePickerState) },
            confirmButton = {
                TextButton(onClick = {
                    val hour24 = timePickerState.hour
                    val minute = timePickerState.minute
                    val amPm = if (hour24 >= 12) "PM" else "AM"
                    val hour12 = when {
                        hour24 == 0 -> 12
                        hour24 > 12 -> hour24 - 12
                        else -> hour24
                    }
                    onTimeChange(String.format(Locale.getDefault(), "%02d:%02d %s", hour12, minute, amPm))
                    showTimePicker = false
                }) {
                    Text("Apply", color = BrushedGold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showTimePicker = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
private fun BookingConfirmationBanner(
    booking: SubmittedBooking,
    onSendWhatsAppPrimary: () -> Unit,
    onSendWhatsAppSecondary: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = WhatsAppDarkGreen.copy(alpha = 0.72f),
        border = BorderStroke(1.dp, WhatsAppGreen.copy(alpha = 0.65f))
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = WhatsAppGreen)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Booking Ticket Ready • ${booking.referenceId}",
                    style = MaterialTheme.typography.titleMedium,
                    color = WhatsAppGreen,
                    fontWeight = FontWeight.Bold
                )
            }
            Text(
                text = "${booking.customerName} (${booking.mobileNumber})\n${booking.phoneBrand} ${booking.phoneModel} — ${booking.repairProblem}\nSlot: ${booking.preferredDate} at ${booking.preferredTime}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            HorizontalDivider(color = WhatsAppGreen.copy(alpha = 0.25f))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onSendWhatsAppPrimary,
                    colors = ButtonDefaults.buttonColors(containerColor = WhatsAppGreen, contentColor = ObsidianBlack),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                ) {
                    Text("Send to 6363076905", style = MaterialTheme.typography.labelMedium)
                }
                OutlinedButton(
                    onClick = onSendWhatsAppSecondary,
                    border = BorderStroke(1.dp, WhatsAppGreen),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = WhatsAppGreen),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                ) {
                    Text("Alt: 9019551243", style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}

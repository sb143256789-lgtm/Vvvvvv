package com.example

import com.example.data.ShopRepository
import com.example.model.GalleryCategory
import com.example.viewmodel.ShopViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ShopViewModelTest {

    @Test
    fun `booking validation rejects missing fields and invalid mobile number`() {
        val vm = ShopViewModel()
        vm.updateCustomerName("A")
        vm.updateMobileNumber("12345")

        val result = vm.validateAndCreateBooking()
        assertNull(result)

        val state = vm.bookingForm.value
        assertNotNull(state.nameError)
        assertNotNull(state.mobileError)
        assertNotNull(state.brandError)
        assertNotNull(state.modelError)
        assertNotNull(state.problemError)
    }

    @Test
    fun `valid booking creates whatsapp ticket and clears form`() {
        val vm = ShopViewModel()
        vm.updateCustomerName("Rohan Sharma")
        vm.updateMobileNumber("9876543210")
        vm.updatePhoneBrand("Apple")
        vm.updatePhoneModel("iPhone 15 Pro")
        vm.updateRepairProblem("Display Replacement")
        vm.updatePreferredDate("20 Dec 2026")
        vm.updatePreferredTime("10:00 AM - 12:00 PM")
        vm.updateAdditionalMessage("Need original OLED")

        val booking = vm.validateAndCreateBooking()
        assertNotNull(booking)
        assertTrue(booking!!.referenceId.startsWith("SKM-"))
        assertTrue(booking.whatsappMessage.contains("Rohan Sharma"))
        assertTrue(booking.whatsappMessage.contains("9876543210"))
        assertTrue(booking.whatsappMessage.contains("iPhone 15 Pro"))
        assertTrue(booking.whatsappMessage.contains("Display Replacement"))
        assertEquals(1, vm.submittedBookings.value.size)
        assertEquals("", vm.bookingForm.value.customerName)
    }

    @Test
    fun `repository contains all 11 services and 7 gallery categories`() {
        assertEquals(11, ShopRepository.services.size)
        assertEquals(7, GalleryCategory.entries.count { it != GalleryCategory.ALL })
    }
}

package com.example.util

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.example.data.ShopRepository
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

object IntentHelpers {

    fun dialPhone(context: Context, phoneNumber: String) {
        val clean = phoneNumber.filter { it.isDigit() }
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$clean"))
        safeStartActivity(context, intent, "No dialer app available")
    }

    fun openWhatsApp(
        context: Context,
        phoneNumber: String = ShopRepository.PRIMARY_PHONE,
        message: String = "Hello ${ShopRepository.SHOP_NAME}, I would like to enquire about a mobile repair."
    ) {
        val digits = phoneNumber.filter { it.isDigit() }
        val intlPhone = if (digits.length == 10) "91$digits" else digits
        val encoded = URLEncoder.encode(message, StandardCharsets.UTF_8.toString())
        val url = "https://wa.me/$intlPhone?text=$encoded"
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        safeStartActivity(context, intent, "Unable to open WhatsApp or browser")
    }

    fun sendEmail(
        context: Context,
        email: String = ShopRepository.EMAIL_ADDRESS,
        subject: String = "Mobile Repair Enquiry - ${ShopRepository.SHOP_NAME}",
        body: String = "Hello ${ShopRepository.TECHNICIAN_NAME},\n\nI would like to enquire about mobile repair services.\n\nDevice:\nIssue:\nContact Number:"
    ) {
        val uri = Uri.parse(
            "mailto:$email?subject=${Uri.encode(subject)}&body=${Uri.encode(body)}"
        )
        val intent = Intent(Intent.ACTION_SENDTO, uri)
        safeStartActivity(context, intent, "No email app configured on this device")
    }

    fun openGoogleMaps(context: Context, query: String = ShopRepository.SHOP_NAME) {
        val geoUri = Uri.parse("geo:0,0?q=${Uri.encode(query)}")
        val mapIntent = Intent(Intent.ACTION_VIEW, geoUri)
        try {
            context.startActivity(mapIntent)
        } catch (_: Exception) {
            val webIntent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://www.google.com/maps/search/?api=1&query=${Uri.encode(query)}")
            )
            safeStartActivity(context, webIntent, "Unable to open Google Maps")
        }
    }

    fun openSocialUrl(context: Context, url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        safeStartActivity(context, intent, "Unable to open link")
    }

    fun shareTechnicianIdCard(context: Context) {
        val shareText = buildString {
            appendLine("━━━━━━━━━━━━━━━━━━━━━━━━")
            appendLine("   ${ShopRepository.SHOP_NAME}")
            appendLine("   ${ShopRepository.SHOP_TAGLINE}")
            appendLine("━━━━━━━━━━━━━━━━━━━━━━━━")
            appendLine("Expert Technician: ${ShopRepository.TECHNICIAN_NAME}")
            appendLine("ID No: ${ShopRepository.TECHNICIAN_ID}")
            appendLine("Specialty: Chip-Level, CPU Reballing, OLED Display & Software")
            appendLine("Call / WhatsApp: +91 ${ShopRepository.PRIMARY_PHONE}")
            appendLine("Alternate No: +91 ${ShopRepository.SECONDARY_PHONE}")
            appendLine("Email: ${ShopRepository.EMAIL_ADDRESS}")
            appendLine("━━━━━━━━━━━━━━━━━━━━━━━━")
        }
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "${ShopRepository.SHOP_NAME} - Technician ID Card")
            putExtra(Intent.EXTRA_TEXT, shareText)
        }
        val chooser = Intent.createChooser(sendIntent, "Share Technician ID Photocard")
        safeStartActivity(context, chooser, "Unable to share ID card")
    }

    private fun safeStartActivity(context: Context, intent: Intent, errorMessage: String) {
        try {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
        } catch (_: Exception) {
            Toast.makeText(context, errorMessage, Toast.LENGTH_SHORT).show()
        }
    }
}

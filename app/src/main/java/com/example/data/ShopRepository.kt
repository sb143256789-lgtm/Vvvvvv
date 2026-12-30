package com.example.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BatteryChargingFull
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.DeveloperBoard
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.Power
import androidx.compose.material.icons.rounded.SettingsApplications
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material.icons.rounded.SignalCellularAlt
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material.icons.rounded.WaterDrop
import com.example.R
import com.example.model.BusinessHour
import com.example.model.CustomerReview
import com.example.model.FaqItem
import com.example.model.GalleryCategory
import com.example.model.GalleryItem
import com.example.model.RepairService
import com.example.model.ServicePricingItem
import java.util.Calendar

object ShopRepository {

    const val SHOP_NAME = "SHREE KRISHNA MOBILE"
    const val SHOP_TAGLINE = "Your Trusted Mobile Repairing Center"
    const val SHOP_SUBTITLE = "Professional Mobile Repairing & Sales Center"
    const val TECHNICIAN_NAME = "SACHIN BAGALI"
    const val TECHNICIAN_ID = "SKM-TECH-001"
    const val TECHNICIAN_ROLE = "Master Chip-Level Technician & Proprietor"
    const val PRIMARY_PHONE = "6363076905"
    const val SECONDARY_PHONE = "9019551243"
    const val EMAIL_ADDRESS = "bagalisachin259@gmail.com"
    const val FOOTER_MOTTO = "Quality Service | Trusted Repairs | Customer Satisfaction"

    val popularBrands = listOf(
        "Apple", "Samsung", "OnePlus", "Xiaomi / Redmi", "Vivo", "Oppo", "Realme", "Motorola", "Nothing"
    )

    val timeSlots = listOf(
        "10:00 AM - 12:00 PM",
        "12:30 PM - 02:30 PM",
        "03:00 PM - 05:30 PM",
        "06:00 PM - 08:30 PM"
    )

    val services = listOf(
        RepairService(
            id = "srv_mobile_repair",
            title = "Mobile Phone Repairing",
            subtitle = "Complete hardware & software diagnostics for all Android & iPhone models.",
            turnaround = "Same Day",
            startingPrice = "₹299+",
            warranty = "90 Days Warranty",
            icon = Icons.Rounded.Build,
            isFeatured = true
        ),
        RepairService(
            id = "srv_display",
            title = "Display Replacement",
            subtitle = "Original AMOLED, OLED & Super Retina display replacement with TrueTone calibration.",
            turnaround = "45–90 Mins",
            startingPrice = "₹1,499+",
            warranty = "6 Months Warranty",
            icon = Icons.Rounded.PhoneAndroid,
            isFeatured = true
        ),
        RepairService(
            id = "srv_touch",
            title = "Touch Screen Repair",
            subtitle = "OCA glass lamination and touch digitizer restoration preserving original OLED panels.",
            turnaround = "2 Hours",
            startingPrice = "₹799+",
            warranty = "90 Days Warranty",
            icon = Icons.Rounded.TouchApp
        ),
        RepairService(
            id = "srv_battery",
            title = "Battery Replacement",
            subtitle = "High-capacity zero-cycle genuine batteries with safe thermal adhesive sealing.",
            turnaround = "30 Mins",
            startingPrice = "₹699+",
            warranty = "6 Months Warranty",
            icon = Icons.Rounded.BatteryChargingFull
        ),
        RepairService(
            id = "srv_charging",
            title = "Charging Problem Repair",
            subtitle = "USB-C / Lightning port replacement, fast-charging IC fix, and flex cable servicing.",
            turnaround = "45 Mins",
            startingPrice = "₹399+",
            warranty = "90 Days Warranty",
            icon = Icons.Rounded.Power
        ),
        RepairService(
            id = "srv_motherboard",
            title = "Motherboard Repair",
            subtitle = "Dead phone recovery, short-circuit tracing, PMIC & power rail micro-soldering.",
            turnaround = "1–2 Days",
            startingPrice = "₹1,199+",
            warranty = "90 Days Warranty",
            icon = Icons.Rounded.DeveloperBoard,
            isFeatured = true
        ),
        RepairService(
            id = "srv_cpu_ic",
            title = "CPU Reballing & IC Replacement",
            subtitle = "Microscope-guided BGA CPU/RAM reballing, UFS storage, audio & display IC replacement.",
            turnaround = "1–3 Days",
            startingPrice = "₹1,999+",
            warranty = "90 Days Warranty",
            icon = Icons.Rounded.Memory,
            isFeatured = true
        ),
        RepairService(
            id = "srv_software",
            title = "Software Installation & Flashing",
            subtitle = "Official firmware flashing, bootloop recovery, OS upgrades, and data backup solutions.",
            turnaround = "30–60 Mins",
            startingPrice = "₹299+",
            warranty = "Service Guarantee",
            icon = Icons.Rounded.SettingsApplications
        ),
        RepairService(
            id = "srv_network",
            title = "Network & Signal Issues",
            subtitle = "Baseband repair, No Service / SIM detection fix, Wi-Fi & 5G antenna restoration.",
            turnaround = "2–4 Hours",
            startingPrice = "₹699+",
            warranty = "90 Days Warranty",
            icon = Icons.Rounded.SignalCellularAlt
        ),
        RepairService(
            id = "srv_water",
            title = "Water Damage Repair",
            subtitle = "Ultrasonic motherboard cleaning, corrosion removal, and board-level component rescue.",
            turnaround = "4–24 Hours",
            startingPrice = "₹599+",
            warranty = "Diagnostic Report",
            icon = Icons.Rounded.WaterDrop
        ),
        RepairService(
            id = "srv_accessories",
            title = "Mobile Accessories & Sales",
            subtitle = "Certified fast chargers, MagSafe & rugged cases, tempered glass, and quality smartphones.",
            turnaround = "In-Store",
            startingPrice = "₹149+",
            warranty = "Brand Warranty",
            icon = Icons.Rounded.ShoppingBag
        )
    )

    val pricingList = listOf(
        ServicePricingItem(
            id = "p1",
            serviceName = "Display & OLED Replacement",
            tierDescription = "Original OEM / Service Pack / Premium OLED",
            priceRange = "₹1,499 – ₹18,500",
            duration = "45–90 Mins",
            warrantyNote = "Up to 6 Months"
        ),
        ServicePricingItem(
            id = "p2",
            serviceName = "OCA Broken Glass Restoration",
            tierDescription = "Keep original display while replacing cracked top glass",
            priceRange = "₹799 – ₹4,500",
            duration = "2 Hours",
            warrantyNote = "90 Days"
        ),
        ServicePricingItem(
            id = "p3",
            serviceName = "Genuine Battery Replacement",
            tierDescription = "100% Health cell with cycle verification",
            priceRange = "₹699 – ₹3,499",
            duration = "30 Mins",
            warrantyNote = "6 Months"
        ),
        ServicePricingItem(
            id = "p4",
            serviceName = "Charging Port & Fast Charge IC",
            tierDescription = "Sub-board or precision USB-C / Lightning jack",
            priceRange = "₹399 – ₹1,899",
            duration = "45 Mins",
            warrantyNote = "90 Days"
        ),
        ServicePricingItem(
            id = "p5",
            serviceName = "CPU Reballing & Dead Phone Recovery",
            tierDescription = "Dual-layer & BGA micro-soldering under stereo microscope",
            priceRange = "₹1,999 – ₹5,500",
            duration = "1–3 Days",
            warrantyNote = "90 Days"
        ),
        ServicePricingItem(
            id = "p6",
            serviceName = "Software Flashing & Bootloop Fix",
            tierDescription = "Official firmware flash & data-safe diagnostics",
            priceRange = "₹299 – ₹999",
            duration = "45 Mins",
            warrantyNote = "Verified Boot"
        ),
        ServicePricingItem(
            id = "p7",
            serviceName = "Water Damage Ultrasonic Recovery",
            tierDescription = "Chemical bath + short circuit isolation",
            priceRange = "₹599 – ₹2,999",
            duration = "Same / Next Day",
            warrantyNote = "No Fix, Low Fee"
        )
    )

    val galleryItems = listOf(
        GalleryItem(
            id = "g1",
            title = "BGA CPU Reballing & Micro-Soldering",
            category = GalleryCategory.CPU_MOTHERBOARD,
            caption = "High-precision Snapdragon & Apple A-Series CPU reballing under trinocular microscope.",
            techSpecs = "Temp: 345°C • Stencil: 0.12mm BGA • Flux: Lead-Free",
            imageRes = R.drawable.img_cpu_reballing
        ),
        GalleryItem(
            id = "g2",
            title = "Flagship Motherboard Diagnostics",
            category = GalleryCategory.MOBILE_REPAIR,
            caption = "Thermal imaging and DC power supply current profiling to isolate hidden motherboard shorts.",
            techSpecs = "4K Scope • DC Rail Profiling • Zero-Loss Data Focus",
            imageRes = R.drawable.img_hero_motherboard
        ),
        GalleryItem(
            id = "g3",
            title = "OLED Display & Frame Assembly",
            category = GalleryCategory.DISPLAY,
            caption = "Dust-free OLED replacement with multimeter rail check and water-resistant frame sealing.",
            techSpecs = "TrueTone Preserved • 120Hz Tested • OEM Seal",
            imageRes = R.drawable.img_display_repair
        ),
        GalleryItem(
            id = "g4",
            title = "Technician SACHIN BAGALI at Workbench",
            category = GalleryCategory.TECHNICIAN,
            caption = "Lead chip-level technician Sachin Bagali inspecting a multi-layer smartphone logic board.",
            techSpecs = "ID: SKM-TECH-001 • 10+ Years Hardware Lab Experience",
            imageRes = R.drawable.img_technician_sachin
        ),
        GalleryItem(
            id = "g5",
            title = "Shree Krishna Mobile Showroom & Lab",
            category = GalleryCategory.SHOP_INTERIOR,
            caption = "Clean ESD-safe repair workstation alongside curated smartphones and genuine accessories.",
            techSpecs = "ESD Safe Bench • Live Repair Counter • Accessories Hub",
            imageRes = R.drawable.img_shop_interior
        ),
        GalleryItem(
            id = "g6",
            title = "Official Firmware Flashing & OS Tuning",
            category = GalleryCategory.SOFTWARE,
            caption = "Dead-boot recovery, IMEI/baseband restoration, and official firmware upgrades without bloat.",
            techSpecs = "EDL / DFU Recovery • Encrypted Backup • Verified Build",
            imageRes = R.drawable.img_hero_motherboard
        ),
        GalleryItem(
            id = "g7",
            title = "Shattered Screen to Factory Finish",
            category = GalleryCategory.BEFORE_AFTER,
            caption = "Before & After transformation: crushed OLED panel restored to flawless edge-to-edge clarity.",
            techSpecs = "Turnaround: 60 Mins • Touch & FaceID 100% Working",
            imageRes = R.drawable.img_display_repair,
            isBeforeAfter = true,
            beforeSummary = "Cracked Gorilla Glass, dead touch & black ink bleed across left frame",
            afterSummary = "Original 120Hz AMOLED calibrated, dust-sealed & oleophobic coated"
        ),
        GalleryItem(
            id = "g8",
            title = "Dead Water-Logged Board Rescue",
            category = GalleryCategory.BEFORE_AFTER,
            caption = "Before & After logic board restoration after severe liquid spill and charging IC short.",
            techSpecs = "Ultrasonic Cleaned • PMIC Replaced • All Customer Data Saved",
            imageRes = R.drawable.img_cpu_reballing,
            isBeforeAfter = true,
            beforeSummary = "No power, 0.85A full VBAT short & heavy green corrosion near PMIC",
            afterSummary = "Clean rails, charging IC replaced & 100% data + fast charging restored"
        )
    )

    val initialReviews = listOf(
        CustomerReview(
            id = "r1",
            customerName = "Rohan Kulkarni",
            deviceModel = "iPhone 14 Pro",
            repairType = "Display Replacement",
            rating = 5,
            comment = "Sachin sir replaced my broken OLED within 1 hour with original TrueTone working. Very honest pricing and clean showroom.",
            dateLabel = "2 days ago"
        ),
        CustomerReview(
            id = "r2",
            customerName = "Priya Deshmukh",
            deviceModel = "Poco X3 Pro",
            repairType = "CPU Reballing",
            rating = 5,
            comment = "My phone went completely dead with all my family photos inside. Other shops gave up, but Shree Krishna Mobile reballed the CPU and saved everything!",
            dateLabel = "1 week ago"
        ),
        CustomerReview(
            id = "r3",
            customerName = "Amit Patil",
            deviceModel = "Samsung Galaxy S23",
            repairType = "Water Damage Repair",
            rating = 5,
            comment = "Dropped my phone in rain water. Ultrasonic cleaning and charging IC repair fixed it on the same day. Highly trusted center.",
            dateLabel = "2 weeks ago"
        ),
        CustomerReview(
            id = "r4",
            customerName = "Sneha Joshi",
            deviceModel = "OnePlus 11R",
            repairType = "Battery & Charging Port",
            rating = 5,
            comment = "SuperVOOC fast charging stopped working. Replaced the charging port in 40 minutes while I waited. Super polite service.",
            dateLabel = "1 month ago"
        )
    )

    val faqs = listOf(
        FaqItem(
            id = "f1",
            question = "How long does a screen or battery replacement take?",
            answer = "Most display, touch glass, battery, and charging port replacements are completed within 30 to 90 minutes on the same day so you don't have to stay without your phone."
        ),
        FaqItem(
            id = "f2",
            question = "Will my personal data remain safe during repair?",
            answer = "Yes. For hardware repairs like display, battery, charging, and motherboard/CPU recovery, we never wipe your storage. For software flashing, we always advise and assist with data backup first."
        ),
        FaqItem(
            id = "f3",
            question = "Do you provide a warranty on replaced parts and IC repairs?",
            answer = "Yes! Screens and genuine batteries carry up to 6 months replacement warranty against manufacturing defects, and motherboard/IC repairs carry a 90-day service warranty."
        ),
        FaqItem(
            id = "f4",
            question = "What should I do if my phone falls into water?",
            answer = "Do NOT plug in the charger or turn it on. Switch it off immediately if still on, avoid rice bags, and bring it to SHREE KRISHNA MOBILE as soon as possible for ultrasonic cleaning."
        ),
        FaqItem(
            id = "f5",
            question = "How do I confirm my online appointment booking?",
            answer = "Fill in your device details in the Book tab and tap Submit Booking. It opens WhatsApp with your complete booking ticket pre-filled so Sachin Bagali confirms your slot right away."
        )
    )

    val businessHours = listOf(
        BusinessHour("Monday – Saturday", "09:30 AM – 09:00 PM", "Full Lab & Sales Open"),
        BusinessHour("Sunday", "10:30 AM – 06:30 PM", "Express Repairs & Sales")
    )

    fun isShopCurrentlyOpen(): Boolean {
        val cal = Calendar.getInstance()
        val day = cal.get(Calendar.DAY_OF_WEEK)
        val hour = cal.get(Calendar.HOUR_OF_DAY)
        val minute = cal.get(Calendar.MINUTE)
        val totalMinutes = hour * 60 + minute
        return if (day == Calendar.SUNDAY) {
            totalMinutes in (10 * 60 + 30)..(18 * 60 + 30)
        } else {
            totalMinutes in (9 * 60 + 30)..(21 * 60)
        }
    }
}

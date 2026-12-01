package com.bhumiverse3.app

import android.content.ActivityNotFoundException
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.GridLayout
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var english = false

    private data class LandService(
        val mr: String,
        val en: String,
        val subtitleMr: String,
        val subtitleEn: String,
        val icon: String,
        val url: String
    )

    private val services = listOf(
        LandService("डिजिटल ७/१२", "Digital 7/12", "स्वाक्षरीत उतारा मिळवा", "Get digitally signed extract", "७/१२", "https://digitalsatbara.mahabhumi.gov.in/DSLR/"),
        LandService("८-अ उतारा", "8A Extract", "खाते उतारा पाहा", "View account extract", "८अ", "https://digitalsatbara.mahabhumi.gov.in/DSLR/"),
        LandService("भूलेख ७/१२", "Bhulekh 7/12", "ऑनलाइन जमीन नोंद पाहा", "View online land records", "भू", "https://bhulekh.mahabhumi.gov.in/"),
        LandService("ई-फेरफार / स्थिती", "e-Ferfar / Status", "फेरफार अर्जाची माहिती", "Mutation application status", "⇄", "https://digitalsatbara.mahabhumi.gov.in//aaplichawdi//SatBara/SatBarainfo/"),
        LandService("आपली चावडी", "Aapli Chawdi", "गावातील डिजिटल नोटीस", "Village digital notice board", "चौ", "https://echawadi.mahabhumi.gov.in/"),
        LandService("जमीन नकाशा", "Land Map", "गट / सर्वे नकाशा पाहा", "View survey and plot maps", "नक", "https://mahabhunakasha.mahabhumi.gov.in/"),
        LandService("ई-अभिलेख", "e-Records", "जुने अभिलेख शोधा", "Search archived records", "अभि", "https://aapleabhilekh.mahabhumi.gov.in/erecords"),
        LandService("ई-हक्क अर्ज", "e-Hakk Apply", "फेरफारासाठी ऑनलाइन अर्ज", "Apply online for mutation", "अर्ज", "https://pdeigr.maharashtra.gov.in/frmLogin")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        window.statusBarColor = Color.rgb(25, 24, 22)
        window.navigationBarColor = Color.rgb(25, 24, 22)
        renderDashboard()
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()

    private fun rounded(
        color: Int,
        radius: Int = 18,
        stroke: Int = Color.TRANSPARENT
    ): GradientDrawable = GradientDrawable().apply {
        setColor(color)
        cornerRadius = dp(radius).toFloat()
        if (stroke != Color.TRANSPARENT) setStroke(dp(1), stroke)
    }

    private fun label(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false
    ) = TextView(this).apply {
        text = value
        textSize = size
        setTextColor(color)
        if (bold) typeface = Typeface.create("sans-serif", Typeface.BOLD)
    }

    private fun renderDashboard() {
        val page = ScrollView(this).apply {
            isFillViewport = true
            setBackgroundColor(Color.rgb(247, 246, 243))
        }
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(16), dp(18), dp(28))
        }
        page.addView(root)
        setContentView(page)

        val top = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(2), dp(4), dp(2), dp(16))
        }
        val brand = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        brand.addView(label("BHUMIVERSE 3D", 20f, Color.rgb(36, 34, 31), true))
        brand.addView(
            label(
                if (english) "Your land, your digital access"
                else "आपली जमीन • आपला डिजिटल अधिकार",
                12f,
                Color.DKGRAY
            )
        )
        top.addView(brand, LinearLayout.LayoutParams(0, -2, 1f))

        val languageButton = Button(this).apply {
            text = if (english) "मराठी" else "EN"
            textSize = 13f
            isAllCaps = false
            setTextColor(Color.WHITE)
            background = rounded(Color.rgb(44, 42, 38), 24)
            setPadding(dp(14), dp(4), dp(14), dp(4))
            setOnClickListener {
                english = !english
                renderDashboard()
            }
        }
        top.addView(languageButton)
        root.addView(top)

        val hero = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(22), dp(20), dp(22))
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(
                    Color.rgb(255, 151, 36),
                    Color.rgb(222, 82, 12),
                    Color.rgb(155, 53, 12)
                )
            ).apply { cornerRadius = dp(24).toFloat() }
        }
        hero.addView(
            label(
                if (english) "LAND RECORDS, SIMPLIFIED"
                else "जमीन अभिलेख, आता सोप्या पद्धतीने",
                12f,
                Color.WHITE,
                true
            )
        )
        val heroTitle = label(
            if (english) "Your land.\nYour dashboard."
            else "माझी जमीन.\nमाझा डिजिटल डॅशबोर्ड.",
            27f,
            Color.WHITE,
            true
        ).apply { setPadding(0, dp(10), 0, dp(8)) }
        hero.addView(heroTitle)
        hero.addView(
            label(
                if (english)
                    "Access Maharashtra government land-record services from one place."
                else
                    "महाराष्ट्र शासनाच्या जमीन अभिलेख सेवांसाठी एकाच ठिकाणी प्रवेश.",
                14f,
                Color.WHITE
            )
        )
        hero.addView(
            label(
                if (english) "OFFICIAL PORTALS • SECURE REDIRECT"
                else "अधिकृत शासकीय पोर्टल • थेट प्रवेश",
                10f,
                Color.WHITE,
                true
            ).apply { setPadding(0, dp(18), 0, 0) }
        )
        root.addView(
            hero,
            LinearLayout.LayoutParams(-1, -2).apply {
                bottomMargin = dp(22)
            }
        )

        root.addView(
            label(
                if (english) "Land services" else "जमीन सेवा",
                21f,
                Color.rgb(35, 33, 30),
                true
            )
        )
        root.addView(
            label(
                if (english)
                    "Choose a service to continue on its official portal."
                else
                    "पुढे जाण्यासाठी आवश्यक सेवा निवडा.",
                12f,
                Color.rgb(105, 101, 95)
            ).apply { setPadding(0, dp(4), 0, dp(14)) }
        )

        val grid = GridLayout(this).apply { columnCount = 2 }
        services.forEach { service ->
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp(15), dp(15), dp(14), dp(16))
                background = rounded(
                    Color.WHITE,
                    18,
                    Color.rgb(235, 229, 220)
                )
                isClickable = true
                isFocusable = true
                elevation = dp(2).toFloat()
                setOnClickListener { openPortal(service.url) }
            }
            card.addView(
                label(service.icon, 17f, Color.rgb(185, 75, 14), true).apply {
                    gravity = Gravity.CENTER
                    background = GradientDrawable(
                        GradientDrawable.Orientation.TL_BR,
                        intArrayOf(Color.rgb(255, 244, 229), Color.rgb(255, 225, 194))
                    ).apply { cornerRadius = dp(12).toFloat() }
                    elevation = dp(2).toFloat()
                    setPadding(dp(10), dp(8), dp(10), dp(8))
                },
                LinearLayout.LayoutParams(dp(52), dp(44))
            )
            card.addView(
                label(
                    if (english) service.en else service.mr,
                    15f,
                    Color.rgb(43, 40, 36),
                    true
                ).apply { setPadding(0, dp(12), 0, dp(4)) }
            )
            card.addView(
                label(
                    if (english) service.subtitleEn else service.subtitleMr,
                    11f,
                    Color.rgb(111, 105, 97)
                )
            )
            card.addView(
                label(
                    if (english) "OPEN PORTAL  →" else "पोर्टल उघडा  →",
                    10f,
                    Color.rgb(190, 76, 12),
                    true
                ).apply { setPadding(0, dp(12), 0, 0) }
            )
            val params = GridLayout.LayoutParams().apply {
                width = 0
                height = dp(190)
                columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
                setMargins(dp(4), dp(4), dp(4), dp(8))
            }
            grid.addView(card, params)
        }
        root.addView(grid)

        val notice = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(16), dp(16), dp(16))
            background = rounded(
                Color.rgb(255, 247, 236),
                16,
                Color.rgb(242, 218, 190)
            )
        }
        notice.addView(
            label(
                if (english) "Important information" else "महत्त्वाची माहिती",
                14f,
                Color.rgb(110, 54, 18),
                true
            )
        )
        notice.addView(
            label(
                if (english)
                    "Bhumiverse is a convenient gateway. Records, applications, fees and approvals are handled only by the relevant government portal. We do not store your land-record login or OTP."
                else
                    "भूमिव्हर्स हे सेवा प्रवेशासाठीचे माध्यम आहे. उतारे, अर्ज, शुल्क आणि मंजुरी संबंधित शासकीय पोर्टलवरच हाताळले जातात. तुमचा लॉगिन पासवर्ड किंवा OTP आम्ही मागत नाही.",
                12f,
                Color.rgb(96, 75, 57)
            ).apply { setPadding(0, dp(8), 0, 0) }
        )
        root.addView(
            notice,
            LinearLayout.LayoutParams(-1, -2).apply {
                topMargin = dp(14)
            }
        )
        root.addView(
            label("BHUMIVERSE 3D  •  MAHARASHTRA", 10f, Color.GRAY, true).apply {
                gravity = Gravity.CENTER
                setPadding(0, dp(20), 0, 0)
            }
        )
    }

    private fun openPortal(url: String) {
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(
                this,
                if (english) "No browser app found." else "ब्राउझर उपलब्ध नाही.",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}


import android.content.ActivityNotFoundException
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.GridLayout
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var english = false

    private data class LandService(
        val mr: String,
        val en: String,
        val subtitleMr: String,
        val subtitleEn: String,
        val icon: String,
        val url: String
    )

    private val services = listOf(
        LandService("डिजिटल ७/१२", "Digital 7/12", "स्वाक्षरीत उतारा मिळवा", "Get digitally signed extract", "७/१२", "https://digitalsatbara.mahabhumi.gov.in/DSLR"),
        LandService("८-अ उतारा", "8A Extract", "खाते उतारा पाहा", "View account extract", "८अ", "https://digitalsatbara.mahabhumi.gov.in/DSLR"),
        LandService("भूलेख ७/१२", "Bhulekh 7/12", "ऑनलाइन जमीन नोंद पाहा", "View online land records", "भू", "https://bhulekh.mahabhumi.gov.in/"),
        LandService("ई-फेरफार / स्थिती", "e-Ferfar / Status", "फेरफार अर्जाची माहिती", "Mutation application status", "⇄", "https://bhumiabhilekh.maharashtra.gov.in/Services"),
        LandService("आपली चावडी", "Aapli Chawdi", "गावातील डिजिटल नोटीस", "Village digital notice board", "चौ", "https://aapleabhilekh.mahabhumi.gov.in/aaplichawdi"),
        LandService("जमीन नकाशा", "Land Map", "गट / सर्वे नकाशा पाहा", "View survey and plot maps", "नक", "https://mahabhunakasha.mahabhumi.gov.in/bhunaksha"),
        LandService("ई-अभिलेख", "e-Records", "जुने अभिलेख शोधा", "Search archived records", "अभि", "https://bhumiabhilekh.maharashtra.gov.in/Services"),
        LandService("ई-हक्क अर्ज", "e-Hakk Apply", "फेरफारासाठी ऑनलाइन अर्ज", "Apply online for mutation", "अर्ज", "https://bhumiabhilekh.maharashtra.gov.in/Services")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        window.statusBarColor = Color.rgb(25, 24, 22)
        window.navigationBarColor = Color.rgb(25, 24, 22)
        renderDashboard()
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()

    private fun rounded(
        color: Int,
        radius: Int = 18,
        stroke: Int = Color.TRANSPARENT
    ): GradientDrawable = GradientDrawable().apply {
        setColor(color)
        cornerRadius = dp(radius).toFloat()
        if (stroke != Color.TRANSPARENT) setStroke(dp(1), stroke)
    }

    private fun label(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false
    ) = TextView(this).apply {
        text = value
        textSize = size
        setTextColor(color)
        if (bold) typeface = Typeface.create("sans-serif", Typeface.BOLD)
    }

    private fun renderDashboard() {
        val page = ScrollView(this).apply {
            isFillViewport = true
            setBackgroundColor(Color.rgb(247, 246, 243))
        }
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(16), dp(18), dp(28))
        }
        page.addView(root)
        setContentView(page)

        val top = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(2), dp(4), dp(2), dp(16))
        }
        val brand = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        brand.addView(label("BHUMIVERSE 3D", 20f, Color.rgb(36, 34, 31), true))
        brand.addView(
            label(
                if (english) "Your land, your digital access"
                else "आपली जमीन • आपला डिजिटल अधिकार",
                12f,
                Color.DKGRAY
            )
        )
        top.addView(brand, LinearLayout.LayoutParams(0, -2, 1f))

        val languageButton = Button(this).apply {
            text = if (english) "मराठी" else "EN"
            textSize = 13f
            isAllCaps = false
            setTextColor(Color.WHITE)
            background = rounded(Color.rgb(44, 42, 38), 24)
            setPadding(dp(14), dp(4), dp(14), dp(4))
            setOnClickListener {
                english = !english
                renderDashboard()
            }
        }
        top.addView(languageButton)
        root.addView(top)

        val hero = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(22), dp(20), dp(22))
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(
                    Color.rgb(255, 151, 36),
                    Color.rgb(222, 82, 12),
                    Color.rgb(155, 53, 12)
                )
            ).apply { cornerRadius = dp(24).toFloat() }
        }
        hero.addView(
            label(
                if (english) "LAND RECORDS, SIMPLIFIED"
                else "जमीन अभिलेख, आता सोप्या पद्धतीने",
                12f,
                Color.WHITE,
                true
            )
        )
        val heroTitle = label(
            if (english) "Your land.\nYour dashboard."
            else "माझी जमीन.\nमाझा डिजिटल डॅशबोर्ड.",
            27f,
            Color.WHITE,
            true
        ).apply { setPadding(0, dp(10), 0, dp(8)) }
        hero.addView(heroTitle)
        hero.addView(
            label(
                if (english)
                    "Access Maharashtra government land-record services from one place."
                else
                    "महाराष्ट्र शासनाच्या जमीन अभिलेख सेवांसाठी एकाच ठिकाणी प्रवेश.",
                14f,
                Color.WHITE
            )
        )
        hero.addView(
            label(
                if (english) "OFFICIAL PORTALS • SECURE REDIRECT"
                else "अधिकृत शासकीय पोर्टल • थेट प्रवेश",
                10f,
                Color.WHITE,
                true
            ).apply { setPadding(0, dp(18), 0, 0) }
        )
        root.addView(
            hero,
            LinearLayout.LayoutParams(-1, -2).apply {
                bottomMargin = dp(22)
            }
        )

        root.addView(
            label(
                if (english) "Land services" else "जमीन सेवा",
                21f,
                Color.rgb(35, 33, 30),
                true
            )
        )
        root.addView(
            label(
                if (english)
                    "Choose a service to continue on its official portal."
                else
                    "पुढे जाण्यासाठी आवश्यक सेवा निवडा.",
                12f,
                Color.rgb(105, 101, 95)
            ).apply { setPadding(0, dp(4), 0, dp(14)) }
        )

        val grid = GridLayout(this).apply { columnCount = 2 }
        services.forEach { service ->
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp(14), dp(14), dp(12), dp(14))
                background = rounded(
                    Color.WHITE,
                    18,
                    Color.rgb(235, 229, 220)
                )
                isClickable = true
                isFocusable = true
                elevation = dp(2).toFloat()
                setOnClickListener { openPortal(service.url) }
            }
            card.addView(
                label(service.icon, 17f, Color.rgb(185, 75, 14), true).apply {
                    gravity = Gravity.CENTER
                    background = rounded(Color.rgb(255, 239, 222), 12)
                    setPadding(dp(10), dp(8), dp(10), dp(8))
                },
                LinearLayout.LayoutParams(dp(52), dp(44))
            )
            card.addView(
                label(
                    if (english) service.en else service.mr,
                    15f,
                    Color.rgb(43, 40, 36),
                    true
                ).apply { setPadding(0, dp(12), 0, dp(4)) }
            )
            card.addView(
                label(
                    if (english) service.subtitleEn else service.subtitleMr,
                    11f,
                    Color.rgb(111, 105, 97)
                )
            )
            card.addView(
                label(
                    if (english) "OPEN PORTAL  →" else "पोर्टल उघडा  →",
                    10f,
                    Color.rgb(190, 76, 12),
                    true
                ).apply { setPadding(0, dp(12), 0, 0) }
            )
            val params = GridLayout.LayoutParams().apply {
                width = 0
                height = dp(158)
                columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
                setMargins(dp(4), dp(4), dp(4), dp(8))
            }
            grid.addView(card, params)
        }
        root.addView(grid)

        val notice = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(16), dp(16), dp(16))
            background = rounded(
                Color.rgb(255, 247, 236),
                16,
                Color.rgb(242, 218, 190)
            )
        }
        notice.addView(
            label(
                if (english) "Important information" else "महत्त्वाची माहिती",
                14f,
                Color.rgb(110, 54, 18),
                true
            )
        )
        notice.addView(
            label(
                if (english)
                    "Bhumiverse is a convenient gateway. Records, applications, fees and approvals are handled only by the relevant government portal. We do not store your land-record login or OTP."
                else
                    "भूमिव्हर्स हे सेवा प्रवेशासाठीचे माध्यम आहे. उतारे, अर्ज, शुल्क आणि मंजुरी संबंधित शासकीय पोर्टलवरच हाताळले जातात. तुमचा लॉगिन पासवर्ड किंवा OTP आम्ही मागत नाही.",
                12f,
                Color.rgb(96, 75, 57)
            ).apply { setPadding(0, dp(8), 0, 0) }
        )
        root.addView(
            notice,
            LinearLayout.LayoutParams(-1, -2).apply {
                topMargin = dp(14)
            }
        )
        root.addView(
            label("BHUMIVERSE 3D  •  MAHARASHTRA", 10f, Color.GRAY, true).apply {
                gravity = Gravity.CENTER
                setPadding(0, dp(20), 0, 0)
            }
        )
    }

    private fun openPortal(url: String) {
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(
                this,
                if (english) "No browser app found." else "ब्राउझर उपलब्ध नाही.",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}

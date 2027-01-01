package com.genetic.aicrypto

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(24, 30, 24, 30)
        layout.setBackgroundColor(Color.rgb(12, 18, 35))

        val title = TextView(this)
        title.text = "GENETIC AI CRYPTO"
        title.textSize = 26f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "سامانه هوشمند تحلیل ارزهای دیجیتال"
        subtitle.textSize = 18f
        subtitle.setTextColor(Color.LTGRAY)
        subtitle.gravity = Gravity.CENTER

        val info = TextView(this)
        info.text = "\nتحلیل تکنیکال\nبررسی روند بازار\nبررسی حجم معاملات\nپشتیبانی از تمام تایم‌فریم‌ها"
        info.textSize = 17f
        info.setTextColor(Color.WHITE)
        info.gravity = Gravity.CENTER

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(info)

        setContentView(layout)
    }
}

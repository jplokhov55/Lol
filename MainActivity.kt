package com.example.gillamodmenu

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(28), dp(22), dp(22))
            setBackgroundColor(Color.rgb(19, 22, 31))
        }
        val title = TextView(this).apply {
            text = "GILLA VR  •  MOD MENU"
            textSize = 23f; setTextColor(Color.WHITE); gravity = Gravity.CENTER
        }
        page.addView(title, LinearLayout.LayoutParams(-1, dp(58)))
        val subtitle = TextView(this).apply {
            text = "Quest 3S companion prototype\nGame build target: v83"
            textSize = 14f; setTextColor(Color.LTGRAY); gravity = Gravity.CENTER
        }
        page.addView(subtitle, LinearLayout.LayoutParams(-1, dp(54)))
        fun addSwitch(label: String, detail: String) {
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp(14), dp(10), dp(14), dp(10))
                setBackgroundColor(Color.rgb(35, 41, 55))
            }
            val sw = Switch(this).apply {
                text = label; textSize = 17f; setTextColor(Color.WHITE)
                isChecked = false
            }
            val info = TextView(this).apply {
                text = detail; textSize = 12f; setTextColor(Color.LTGRAY)
            }
            row.addView(sw)
            row.addView(info)
            val lp = LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(12) }
            page.addView(row, lp)
            sw.setOnCheckedChangeListener { _, enabled ->
                info.text = if (enabled) "Enabled in prototype UI only — no game connection" else detail
            }
        }
        addSwitch("Long Arms", "Prototype toggle; requires an authorized in-game mod API.")
        addSwitch("Speed Boost", "Prototype toggle; does not change game movement.")
        addSwitch("Duping", "Prototype toggle; does not duplicate game items.")
        val note = TextView(this).apply {
            text = "This app is a standalone menu demo. It does not inject into, modify, or connect to Gilla VR."
            textSize = 13f; setTextColor(Color.rgb(255, 210, 130))
            setPadding(0, dp(12), 0, 0)
        }
        page.addView(note)
        setContentView(ScrollView(this).apply { addView(page) })
    }
}

package com.cobs.balik

import android.Manifest
import android.app.Activity
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.pm.PackageManager
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (Build.VERSION.SDK_INT >= 33 &&
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 1)

        HungerWorker.schedule(this)

        val pad = (24 * resources.displayMetrics.density).toInt()
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(pad, pad, pad, pad)
            setBackgroundColor(Color.parseColor("#FF4FC3F7"))
        }
        val info = TextView(this).apply {
            text = "🐠 Balık Widget\n\nAna ekrana uzun bas → Widget'lar → Balık Widget.\nBildirim iznini vermeyi unutma."
            textSize = 18f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        val pin = Button(this).apply {
            text = "Widget'ı ana ekrana ekle"
            setOnClickListener {
                val m = AppWidgetManager.getInstance(this@MainActivity)
                if (m.isRequestPinAppWidgetSupported) {
                    m.requestPinAppWidget(ComponentName(this@MainActivity, FishWidget::class.java), null, null)
                } else {
                    Toast.makeText(this@MainActivity, "Elle ekle: ana ekrana uzun bas → Widget'lar", Toast.LENGTH_LONG).show()
                }
            }
        }
        root.addView(info)
        root.addView(pin)
        setContentView(root)
    }
}

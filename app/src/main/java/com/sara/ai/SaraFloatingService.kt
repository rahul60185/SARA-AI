package com.sara.ai

import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.os.IBinder
import android.provider.Settings
import android.view.Gravity
import android.view.WindowManager
import android.view.WindowManager.LayoutParams
import android.widget.TextView

class SaraFloatingService : Service() {

    private var windowManager: WindowManager? = null
    private var avatar: TextView? = null

    override fun onStartCommand(
        intent: Intent?,
        flags: Int,
        startId: Int
    ): Int {

        if (!Settings.canDrawOverlays(this)) {
            stopSelf()
            return START_NOT_STICKY
        }

        if (avatar != null) return START_NOT_STICKY

        windowManager = getSystemService(WINDOW_SERVICE)
            as WindowManager

        avatar = TextView(this).apply {
            text = "🔴 SARA\nAI ONLINE"
            textSize = 16f
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(150, 15, 35))
            gravity = Gravity.CENTER
            setPadding(18, 14, 18, 14)
            setOnClickListener {
                stopSelf()
            }
        }

        val params = LayoutParams(
            LayoutParams.WRAP_CONTENT,
            LayoutParams.WRAP_CONTENT,
            LayoutParams.TYPE_APPLICATION_OVERLAY,
            LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.END
            x = 20
            y = 180
        }

        windowManager?.addView(avatar, params)

        return START_NOT_STICKY
    }

    override fun onDestroy() {
        avatar?.let {
            windowManager?.removeView(it)
        }
        avatar = null
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}

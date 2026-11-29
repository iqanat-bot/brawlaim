package com.kai.brawlaim
import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.graphics.Bitmap
import android.graphics.Path
import android.os.Handler
import android.os.Looper
import android.view.accessibility.AccessibilityEvent
import java.util.concurrent.Executors
import kotlin.random.Random

class AimService : AccessibilityService() {
    private var running = true
    private val exec = Executors.newSingleThreadExecutor()
    private val ui = Handler(Looper.getMainLooper())

    override fun onServiceConnected() { loop() }

    private fun loop() {
        if (!running) return
        takeScreenshot(0, exec, object : TakeScreenshotCallback {
            override fun onSuccess(r: ScreenshotResult) {
                val bmp = Bitmap.wrapHardwareBuffer(r.hardwareBuffer, r.colorSpace)
                    ?.copy(Bitmap.Config.ARGB_8888, false)
                r.hardwareBuffer.close()
                if (bmp != null) {
                    val target = AimEngine.findEnemy(bmp)
                    if (target != null) {
                        val jx = Random.nextInt(-10, 11)
                        val jy = Random.nextInt(-10, 11)
                        tap(target[0] + jx, target[1] + jy)
                    }
                }
                ui.postDelayed({ loop() }, (80 + Random.nextInt(120)).toLong())
            }
            override fun onFailure(errorCode: Int) {
                ui.postDelayed({ loop() }, 500)
            }
        })
    }

    private fun tap(x: Int, y: Int) {
        val p = Path().apply { moveTo(x.toFloat(), y.toFloat()) }
        val g = GestureDescription.Builder()
            .addStroke(GestureDescription.StrokeDescription(p, 0, 30))
            .build()
        dispatchGesture(g, null, null)
    }

    override fun onAccessibilityEvent(e: AccessibilityEvent?) {}
    override fun onInterrupt() { running = false }
}

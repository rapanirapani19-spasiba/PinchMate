package com.pinchmate.app

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.graphics.Path
import android.view.accessibility.AccessibilityEvent

class PinchAccessibilityService : AccessibilityService() {

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Placeholder untuk deteksi event layar
    }

    override fun onInterrupt() {
        // Dipanggil saat layanan terganggu
    }

    fun performPinch(centerX: Float, centerY: Float, startRadius: Float, endRadius: Float) {
        val path1 = Path().apply {
            moveTo(centerX - startRadius, centerY)
            lineTo(centerX - endRadius, centerY)
        }
        val path2 = Path().apply {
            moveTo(centerX + startRadius, centerY)
            lineTo(centerX + endRadius, centerY)
        }

        val gesture = GestureDescription.Builder()
            .addStroke(GestureDescription.StrokeDescription(path1, 0L, 250L))
            .addStroke(GestureDescription.StrokeDescription(path2, 0L, 250L))
            .build()

        dispatchGesture(gesture, null, null)
    }
}

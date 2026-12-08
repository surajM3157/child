package com.example.familyguardchild.service

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent


class MyAccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(
        event: AccessibilityEvent?
    ) {
        val packageName = event?.packageName?.toString()

        // Foreground app change handling
    }

    override fun onInterrupt() {
        // Service interrupted
    }
}

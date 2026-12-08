package com.example.familyguardchild.utility.permissions


import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.provider.Settings
import com.example.familyguardchild.service.MyAccessibilityService

object AccessibilityPermission {
    fun isEnabled(context: Context): Boolean {

        val componentName = ComponentName(
            context,
            MyAccessibilityService::class.java
        )

        val enabledServices = Settings.Secure.getString(
            context.contentResolver,
            Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
        ) ?: return false

        return enabledServices.split(":").any { service ->
            ComponentName.unflattenFromString(service) == componentName
        }
    }

    // Open Accessibility Settings
    fun openSettings(context: Context) {
        context.startActivity(
            Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
        )
    }
}

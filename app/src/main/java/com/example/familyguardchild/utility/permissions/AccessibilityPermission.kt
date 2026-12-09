package com.example.familyguardchild.utility.permissions


import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.provider.Settings
import com.example.familyguardchild.service.MyAccessibilityService

object AccessibilityPermission {
    fun isEnabled(context: Context): Boolean {
        return try {
            val componentName = ComponentName(
                context.applicationContext, MyAccessibilityService::class.java
            )

            val enabledServices = Settings.Secure.getString(
                context.applicationContext.contentResolver, Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
            ) ?: return false

            return enabledServices.split(":").any { service ->
                ComponentName.unflattenFromString(service) == componentName
            }
        } catch (_: Exception) {
            false
        }
    }

    // Open Accessibility Settings
    fun openSettings(context: Context) {
        context.startActivity(
            Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
        )
    }
}

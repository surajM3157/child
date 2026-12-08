package com.example.familyguardchild.utility.helper

import android.app.Activity
import android.content.Context
import android.content.Intent
import com.example.familyguardchild.ui.onBoardingModel.activity.UsageSafetyActivity
import com.example.familyguardchild.utility.extension.showToast
import com.example.familyguardchild.utility.permissions.AccessibilityPermission
import com.example.familyguardchild.utility.permissions.OverlayPermission

object PermissionHandler {
    fun handleAccessibilityPermission(context: Context) {
        if (AccessibilityPermission.isEnabled(context)) {
            showToast(context, "Accessibility Permission already enabled")
        } else {
            AccessibilityPermission.openSettings(context)
        }
    }

    fun handleOverlayPermission(context: Context) {
        if (OverlayPermission.isGranted(context)) {
            showToast(context, "Display Over Other Apps already enabled")
        } else {
            OverlayPermission.openSettings(context)
        }
    }

    fun checkPermissionsAndContinue(activity: Activity) {

        val accessibilityGranted = AccessibilityPermission.isEnabled(activity)
        val overlayGranted = OverlayPermission.isGranted(activity)
        if (accessibilityGranted && overlayGranted) {
            activity.startActivity(
                Intent(activity, UsageSafetyActivity::class.java)
            )

        } else {
            val message = when {
                !accessibilityGranted && !overlayGranted -> "Please enable both permissions"
                !accessibilityGranted -> "Please enable Accessibility Permission"
                else -> "Please enable Display Over Other Apps"
            }
            showToast(activity, message)
        }
    }
}

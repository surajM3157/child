package com.example.familyguardchild.utility.permissions

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.pm.PackageManager
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.example.familyguardchild.utility.constants.Count.REQUEST_CAMERA

object CameraPermission {

    fun isGranted(context: Context): Boolean {
        return try {
            ContextCompat.checkSelfPermission(
                context.applicationContext, Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        } catch (_: Exception) {
            false
        }
    }

    fun request(activity: Activity) {
        ActivityCompat.requestPermissions(
            activity, arrayOf(Manifest.permission.CAMERA), REQUEST_CAMERA
        )
    }
}


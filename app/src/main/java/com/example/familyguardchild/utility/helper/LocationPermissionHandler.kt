package com.example.familyguardchild.utility.helper

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.core.app.ActivityCompat
import androidx.core.app.ActivityCompat.requestPermissions
import androidx.core.content.ContextCompat
import com.example.familyguardchild.utility.constants.Count.REQUEST_LOCATION
import com.example.familyguardchild.utility.permissions.PhysicalActivityPermission

object LocationPermissionHandler {

    fun requestLocation(activity: Activity) {

        val fineGranted = ContextCompat.checkSelfPermission(
            activity, Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        val coarseGranted = ContextCompat.checkSelfPermission(
            activity, Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        if (!fineGranted && !coarseGranted) {
            requestPermissions(
                activity, arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                ), REQUEST_LOCATION
            )
        } else {
            handleForegroundGranted(activity)
        }
    }

    fun handlePermissionResult(
        activity: Activity, requestCode: Int, grantResults: IntArray
    ) {
        if (requestCode != REQUEST_LOCATION) return

        val granted = grantResults.any {
            it == PackageManager.PERMISSION_GRANTED
        }
        if (granted) {
            handleForegroundGranted(activity)
        } else {
            showPhysicalActivityPermission(activity)
        }
    }

    private fun handleForegroundGranted(activity: Activity) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            openAppSettings(activity)
        } else if (Build.VERSION.SDK_INT == Build.VERSION_CODES.Q) {
            requestPermissions(
                activity, arrayOf(Manifest.permission.ACCESS_BACKGROUND_LOCATION), REQUEST_LOCATION
            )
        } else {
            showPhysicalActivityPermission(activity)
        }
    }

    private fun showPhysicalActivityPermission(activity: Activity) {
        PhysicalActivityPermission.request(activity)
    }

    private fun openAppSettings(activity: Activity) {
        try {
            val intent = Intent(
                Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                Uri.parse("package:${activity.packageName}")
            )
            activity.startActivity(intent)

        } catch (exception: Exception) {
        }
    }

    fun isGranted(context: Context): Boolean {
        return try {
            val fineGranted = ContextCompat.checkSelfPermission(
                context.applicationContext, Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED

            val coarseGranted = ContextCompat.checkSelfPermission(
                context.applicationContext, Manifest.permission.ACCESS_COARSE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED

            fineGranted || coarseGranted
        } catch (_: Exception) {
            false
        }
    }
}

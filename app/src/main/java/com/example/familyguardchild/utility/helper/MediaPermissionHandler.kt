package com.example.familyguardchild.utility.helper


import android.app.Activity
import android.content.pm.PackageManager
import com.example.familyguardchild.ui.onBoardingModel.popup.LocationPermissionDialog
import com.example.familyguardchild.utility.constants.Count.REQUEST_AUDIO
import com.example.familyguardchild.utility.constants.Count.REQUEST_CAMERA
import com.example.familyguardchild.utility.permissions.AudioPermission
import com.example.familyguardchild.utility.permissions.CameraPermission

object MediaPermissionHandler {
    // Start Camera -> Audio Permission Flow
    fun requestCameraThenAudio(activity: Activity) {
        if (!CameraPermission.isGranted(activity)) {
            CameraPermission.request(activity)
        } else {
            requestAudioIfNeeded(activity)
        }
    }

    // Handle Permission Results
    fun handlePermissionResult(activity: Activity, requestCode: Int, grantResults: IntArray) {
        val granted = grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED
        when (requestCode) {
            REQUEST_CAMERA -> {
                requestAudioIfNeeded(activity)
            }
            REQUEST_AUDIO -> {
                LocationPermissionDialog.show(activity)
            }
        }
    }


    private fun showLocationDialogIfNeeded(activity: Activity) {
        if (!LocationPermissionHandler.isGranted(activity)) {
            LocationPermissionDialog.show(activity)
        }
    }
    private fun requestAudioIfNeeded(activity: Activity) {
        if (!AudioPermission.isGranted(activity)) {
            AudioPermission.request(activity)
        } else {
            showLocationDialogIfNeeded(activity)
        }
    }
}

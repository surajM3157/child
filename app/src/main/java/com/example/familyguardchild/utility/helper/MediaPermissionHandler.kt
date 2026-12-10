package com.example.familyguardchild.utility.helper

import android.app.Activity
import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.example.familyguardchild.ui.onBoardingModel.popup.LocationPermissionDialog
import com.example.familyguardchild.utility.constants.Count.REQUEST_AUDIO
import com.example.familyguardchild.utility.constants.Count.REQUEST_CAMERA
import com.example.familyguardchild.utility.permissions.AudioPermission
import com.example.familyguardchild.utility.permissions.CameraPermission

object MediaPermissionHandler {

    private var locationLauncher: ActivityResultLauncher<Intent>? = null

    // Start Camera -> Audio Permission Flow
    fun requestCameraThenAudio(
        activity: Activity,
        launcher: ActivityResultLauncher<Intent>
    ) {
        this.locationLauncher = launcher

        if (!CameraPermission.isGranted(activity)) {
            CameraPermission.request(activity)
        } else {
            requestAudioIfNeeded(activity)
        }
    }

    // Handle Permission Results
    fun handlePermissionResult(activity: Activity, requestCode: Int, grantResults: IntArray) {
        when (requestCode) {
            REQUEST_CAMERA -> {
                requestAudioIfNeeded(activity)
            }
            REQUEST_AUDIO -> {
                showLocationDialogIfNeeded(activity)
            }
        }
    }

    private fun showLocationDialogIfNeeded(activity: Activity) {
        if (!LocationPermissionHandler.isGranted(activity)) {
            locationLauncher?.let { launcher ->
                LocationPermissionDialog.show(activity, launcher)
            }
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

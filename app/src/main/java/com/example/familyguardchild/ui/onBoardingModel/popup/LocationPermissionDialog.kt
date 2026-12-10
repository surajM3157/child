package com.example.familyguardchild.ui.onBoardingModel.popup

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.view.LayoutInflater
import androidx.activity.result.ActivityResultLauncher
import com.example.familyguardchild.databinding.DialogLocationPermissionBinding
import com.example.familyguardchild.utility.extension.setDialogWidth
import com.example.familyguardchild.utility.helper.LocationPermissionHandler


object LocationPermissionDialog {
    fun show(activity: Activity,
             launcher: ActivityResultLauncher<Intent>) {
        if (activity.isFinishing || activity.isDestroyed) return

        val binding = DialogLocationPermissionBinding.inflate(
            LayoutInflater.from(activity)
        )

        val dialog = AlertDialog.Builder(activity)
            .setView(binding.root)
            .setCancelable(false)
            .create()

        dialog.window?.setBackgroundDrawableResource(
            android.R.color.transparent
        )

        binding.btnLocationOk.setOnClickListener {
            dialog.dismiss()
            LocationPermissionHandler.requestLocation(activity,launcher)
        }

        dialog.show()
        dialog.setDialogWidth(activity)
    }
}

package com.example.familyguardchild.ui.onBoardingModel.popup


import android.app.Activity
import android.app.AlertDialog
import android.app.Dialog
import android.view.LayoutInflater
import com.example.familyguardchild.databinding.DialogAccessibilityPermissionBinding
import com.example.familyguardchild.utility.extension.setDialogWidth

object AccessibilityPermissionDialog {
    fun show(
        activity: Activity, onAllow: () -> Unit, onNotNow: () -> Unit
    ) {
        val dialog = Dialog(activity)
        val binding = DialogAccessibilityPermissionBinding.inflate(
            activity.layoutInflater
        )

        dialog.setContentView(binding.root)
        dialog.setCancelable(false)

        binding.btnAllow.setOnClickListener {
            dialog.dismiss()
            onAllow()
        }

        binding.tvNotNow.setOnClickListener {
            dialog.dismiss()
            onNotNow()
        }
        dialog.window?.setBackgroundDrawableResource(
            android.R.color.transparent
        )
        dialog.show()
    }
}

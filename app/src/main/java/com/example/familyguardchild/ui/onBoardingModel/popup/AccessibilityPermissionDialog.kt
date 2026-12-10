
package com.example.familyguardchild.ui.onBoardingModel.popup

import android.app.Activity
import android.app.Dialog
import com.example.familyguardchild.databinding.DialogAccessibilityPermissionBinding
import com.example.familyguardchild.utility.extension.startCountdown

object AccessibilityPermissionDialog {

    fun show(
        activity: Activity,
        onAllow: () -> Unit
    ) {
        val dialog = Dialog(activity)

        val binding = DialogAccessibilityPermissionBinding.inflate(
            activity.layoutInflater
        )

        dialog.setContentView(binding.root)
        dialog.setCancelable(false)

        dialog.window?.setBackgroundDrawableResource(
            android.R.color.transparent
        )

        dialog.show()

        // Set dialog width if required
        // dialog.setDialogWidth()

        val countDownTimer = binding.btnAllow.startCountdown(
            seconds = 5,
            countdownText = "Allow",
            finalText = "Allow"
        )

        binding.btnAllow.setOnClickListener {
            if (binding.btnAllow.isEnabled) {
                countDownTimer.cancel()
                dialog.dismiss()
                onAllow()
            }
        }

        dialog.setOnDismissListener {
            countDownTimer.cancel()
        }
    }
}

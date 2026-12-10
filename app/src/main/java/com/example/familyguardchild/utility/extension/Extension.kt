package com.example.familyguardchild.utility.extension

import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.view.WindowManager
import android.widget.Toast


import android.os.CountDownTimer
import android.widget.TextView

fun showToast(context: Context, message: String) {
    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
}

fun AlertDialog.setDialogWidth(
    activity: Activity,
    widthPercent: Float = 0.75f
) {
    window?.apply {
        setBackgroundDrawableResource(android.R.color.transparent)

        val params = attributes
        params.width =
            (activity.resources.displayMetrics.widthPixels * widthPercent).toInt()
        params.height = WindowManager.LayoutParams.WRAP_CONTENT

        attributes = params
    }
}



fun TextView.startCountdown(
    seconds: Int = 5,
    countdownText: String = "Allow",
    finalText: String = "Allow",
    disabledAlpha: Float = 0.5f,
    enabledAlpha: Float = 1.0f,
    onFinish: (() -> Unit)? = null
): CountDownTimer {

    isEnabled = false
    isClickable = false
    alpha = disabledAlpha
    text = "$countdownText - $seconds"

    return object : CountDownTimer(seconds * 1000L, 1000L) {

        override fun onTick(millisUntilFinished: Long) {
            val remainingSeconds = (millisUntilFinished + 999) / 1000
            text = "$countdownText - $remainingSeconds"
        }

        override fun onFinish() {
            text = finalText
            isEnabled = true
            isClickable = true
            alpha = enabledAlpha
            onFinish?.invoke()
        }

    }.start()
}

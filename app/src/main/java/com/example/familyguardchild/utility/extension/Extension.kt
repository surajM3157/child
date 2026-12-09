package com.example.familyguardchild.utility.extension

import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.view.WindowManager
import android.widget.Toast

fun showToast(context: Context, message: String) {
    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
}

fun AlertDialog.setDialogWidth(
    activity: Activity,
    widthPercent: Float = 0.85f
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
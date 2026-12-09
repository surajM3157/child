package com.example.familyguardchild.ui.onBoardingModel.activity

import android.view.View
import com.example.familyguardchild.R
import com.example.familyguardchild.baseBind.BaseBindActivity
import com.example.familyguardchild.databinding.ActivityDevicePermisionBinding
import com.example.familyguardchild.ui.onBoardingModel.popup.AccessibilityPermissionDialog
import com.example.familyguardchild.utility.helper.LocationPermissionHandler
import com.example.familyguardchild.utility.helper.MediaPermissionHandler
import com.example.familyguardchild.utility.helper.PermissionHandler
import com.example.familyguardchild.utility.permissions.AccessibilityPermission
import com.example.familyguardchild.utility.permissions.OverlayPermission

class DevicePermissionActivity : BaseBindActivity<ActivityDevicePermisionBinding>() {

    override fun getViewBinding() = ActivityDevicePermisionBinding.inflate(layoutInflater)

    override fun initView() {

        MediaPermissionHandler.requestCameraThenAudio(this)
        setupClickListeners()
        updatePermissionStatus()
    }

    private fun setupClickListeners() {
        binding.ivBack.setOnClickListener {
            finish()
        }


        binding.switchAccessibility.setOnClickListener {

            if (!AccessibilityPermission.isEnabled(this)) {
                AccessibilityPermissionDialog.show(this, onAllow = {
                    PermissionHandler.handleAccessibilityPermission(this)
                }, onNotNow = {
                    binding.llAccessibility.visibility = View.GONE
                })
            } else {
                updatePermissionStatus()
            }
        }


        binding.switchDisplayOver.setOnClickListener {
            PermissionHandler.handleOverlayPermission(this)
        }

        binding.btnConfirmPermissions.setOnClickListener {
            PermissionHandler.checkPermissionsAndContinue(this)
        }
    }

    private fun updatePermissionStatus() {

        val accessibilityGranted = AccessibilityPermission.isEnabled(this)
        val overlayGranted = OverlayPermission.isGranted(this)

        binding.switchAccessibility.setImageResource(
            if (accessibilityGranted) R.drawable.ic_toggle_on
            else R.drawable.ic_toggle
        )

        binding.switchDisplayOver.setImageResource(
            if (overlayGranted) R.drawable.ic_toggle_on
            else R.drawable.ic_toggle
        )
    }

    override fun onResume() {
        super.onResume()
        updatePermissionStatus()
    }


    override fun onRequestPermissionsResult(
        requestCode: Int, permissions: Array<out String>, grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(
            requestCode, permissions, grantResults
        )

        MediaPermissionHandler.handlePermissionResult(
            this, requestCode, grantResults
        )

        LocationPermissionHandler.handlePermissionResult(
            this, requestCode, grantResults
        )
    }
}

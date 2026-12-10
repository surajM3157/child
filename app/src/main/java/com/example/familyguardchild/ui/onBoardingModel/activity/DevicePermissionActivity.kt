package com.example.familyguardchild.ui.onBoardingModel.activity

import android.content.Intent
import android.provider.Settings
import android.util.Log
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import com.example.familyguardchild.R
import com.example.familyguardchild.baseBind.BaseBindActivity
import com.example.familyguardchild.databinding.ActivityDevicePermisionBinding
import com.example.familyguardchild.ui.onBoardingModel.popup.AccessibilityPermissionDialog
import com.example.familyguardchild.utility.helper.LocationPermissionHandler
import com.example.familyguardchild.utility.helper.MediaPermissionHandler
import com.example.familyguardchild.utility.helper.PermissionHandler
import com.example.familyguardchild.utility.permissions.AccessibilityPermission
import com.example.familyguardchild.utility.permissions.OverlayPermission
import com.example.familyguardchild.utility.permissions.PhysicalActivityPermission

class DevicePermissionActivity : BaseBindActivity<ActivityDevicePermisionBinding>() {

    private val accessibilityLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->

        if (AccessibilityPermission.isEnabled(this)) {
            Log.d("Accessibility", "Permission Granted")
            updatePermissionStatus()
            updatePermissionVisibility()
        } else {
            Log.d("Accessibility", "Permission Not Granted")
            updatePermissionStatus()
        }
    }


    private val locationLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (LocationPermissionHandler.isBackgroundGranted(this)) {
            Log.d("LocationPermission", "Background Location Permission Granted (Allow all the time)")
            PhysicalActivityPermission.request(this)
            updatePermissionStatus()
        } else if (LocationPermissionHandler.isGranted(this)) {
            Log.d("LocationPermission", "Only Foreground Location Granted (While using the app)")
            PhysicalActivityPermission.request(this)
            updatePermissionStatus()
        } else {
            Log.d("LocationPermission", "Location Permission Not Granted")
            updatePermissionStatus()
        }
    }


    override fun getViewBinding() = ActivityDevicePermisionBinding.inflate(layoutInflater)

    override fun initView() {

        MediaPermissionHandler.requestCameraThenAudio(this,locationLauncher)
        setupClickListeners()
        updatePermissionStatus()
    }

    private fun setupClickListeners() {
        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.switchAccessibility.setOnClickListener {
            if (!AccessibilityPermission.isEnabled(this)) {
                AccessibilityPermissionDialog.show(this) {
                    val intent = Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
                    accessibilityLauncher.launch(intent)
                }

            } else {
                updatePermissionStatus()
            }
        }
        /** binding.switchAccessibility.setOnClickListener {
        if (!AccessibilityPermission.isEnabled(this)) {
        AccessibilityPermissionDialog.show(this, onAllow = {
        PermissionHandler.handleAccessibilityPermission(this)
        })
        } else {
        updatePermissionStatus()
        }
        }*/


        binding.switchDisplayOver.setOnClickListener {
            PermissionHandler.handleOverlayPermission(this)
        }

        binding.btnConfirmPermissions.setOnClickListener {
            PermissionHandler.checkPermissionsAndContinue(this)
        }
    }

    private fun updatePermissionVisibility() {

        val accessibilityGranted = AccessibilityPermission.isEnabled(this)
        val overlayGranted = OverlayPermission.isGranted(this)

        // Accessibility ON hone par complete card hide
        binding.llUsageLimit.visibility = if (accessibilityGranted) View.GONE else View.VISIBLE

        // Display Over ON hone par uski row hide
        binding.llDisplayOtherApp.visibility = if (overlayGranted) View.GONE else View.VISIBLE

        // Toggle images update
        binding.switchAccessibility.setImageResource(
            if (accessibilityGranted) R.drawable.ic_toggle_on
            else R.drawable.ic_toggle
        )

        binding.switchDisplayOver.setImageResource(
            if (overlayGranted) R.drawable.ic_toggle_on
            else R.drawable.ic_toggle
        )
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


    override fun onResume() {
        super.onResume()
        updatePermissionStatus()
        updatePermissionVisibility()
        if (AccessibilityPermission.isEnabled(this)) {
//            AccessibilityGuideOverlay.hide()
        }
    }
}

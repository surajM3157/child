package com.example.familyguardchild.ui.onBoardingModel.activity

import android.content.Intent
import com.example.familyguardchild.baseBind.BaseBindActivity
import com.example.familyguardchild.databinding.ActivityOnBoradingBinding

class OnBoardingActivity : BaseBindActivity<ActivityOnBoradingBinding>() {
    override fun getViewBinding() = ActivityOnBoradingBinding.inflate(layoutInflater)

    override fun initView() {
        binding.btnGetStarted.setOnClickListener {
            startActivity(Intent(this, DevicePermissionActivity::class.java))
        }
        binding.tvSetUpWithParent.setOnClickListener {
            startActivity(Intent(this, DevicePermissionActivity::class.java))
        }
    }
}

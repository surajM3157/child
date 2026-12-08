package com.example.familyguardchild.ui.onBoardingModel.activity

import android.content.Intent
import com.example.familyguardchild.baseBind.BaseBindActivity
import com.example.familyguardchild.databinding.ActivityUsageSafetyBinding

class UsageSafetyActivity : BaseBindActivity<ActivityUsageSafetyBinding>() {
    override fun getViewBinding() = ActivityUsageSafetyBinding.inflate(layoutInflater)

    override fun initView() {
        binding.tvSkip.setOnClickListener {
            startActivity(Intent(this, HideAppActivity::class.java))
            finish()
        }
    }
}

package com.example.familyguardchild.ui.onBoardingModel.activity

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.familyguardchild.R
import com.example.familyguardchild.baseBind.BaseBindActivity
import com.example.familyguardchild.databinding.ActivityHideAppBinding

class HideAppActivity : BaseBindActivity<ActivityHideAppBinding>(){
    override fun getViewBinding() = ActivityHideAppBinding.inflate(layoutInflater)

    override fun initView() {
        binding.btnKeepIcon.setOnClickListener {
            startActivity(Intent(this, SetupCompletedActivity::class.java))
            finish()
        }
    }

}
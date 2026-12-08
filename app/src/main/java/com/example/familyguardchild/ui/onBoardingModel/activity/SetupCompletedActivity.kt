package com.example.familyguardchild.ui.onBoardingModel.activity

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.familyguardchild.R
import com.example.familyguardchild.baseBind.BaseBindActivity
import com.example.familyguardchild.databinding.ActivitySetupCompletedBinding
import com.example.familyguardchild.ui.mainModel.activity.MainActivity

class SetupCompletedActivity : BaseBindActivity<ActivitySetupCompletedBinding>() {
    override fun getViewBinding() = ActivitySetupCompletedBinding.inflate(layoutInflater)
    override fun initView() {

        binding.btnGoHome.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }
    }
}
package com.example.mishop

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.mishop.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvRole.text = "Role: ${BuildConfig.APP_ROLE}"
    }
}

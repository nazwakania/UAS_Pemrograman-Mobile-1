package com.utb.aplukasiuaspm1

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val logo = findViewById<View>(R.id.logo)
        val title = findViewById<TextView>(R.id.textView)
        val author = findViewById<TextView>(R.id.tvAuthor)

        // Initial state
        logo.alpha = 0f
        logo.scaleX = 0.5f
        logo.scaleY = 0.5f
        title.translationY = 100f
        title.alpha = 0f
        author.alpha = 0f

        // Animation
        logo.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(1500)
            .setInterpolator(AccelerateDecelerateInterpolator())
            .start()

        title.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(1000)
            .setStartDelay(500)
            .start()
            
        author.animate()
            .alpha(1f)
            .setDuration(1000)
            .setStartDelay(1000)
            .start()

        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }, 4000) // Changed to 4 seconds
    }
}
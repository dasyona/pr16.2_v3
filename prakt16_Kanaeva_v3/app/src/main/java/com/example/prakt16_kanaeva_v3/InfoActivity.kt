package com.example.prakt16_kanaeva_v3

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton

class InfoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_info)

        findViewById<AppCompatButton>(R.id.btnLogout).setOnClickListener {
            // Возврат на главный экран
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}
package com.example.prakt16_kanaeva_v3

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton

class MainActivity : AppCompatActivity() {

    private lateinit var prefs: SharedPreferences
    private lateinit var editPin: EditText
    private lateinit var btnConfirm: AppCompatButton
    private lateinit var textHint: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        prefs = getSharedPreferences("app_prefs", MODE_PRIVATE)
        editPin = findViewById(R.id.editPin)
        btnConfirm = findViewById(R.id.btnConfirm)
        textHint = findViewById(R.id.textHint)

        // Проверяем, есть ли уже сохраненный ПИН
        if (prefs.contains("pin_code")) {
            textHint.text = getString(R.string.enter_saved_pin)
        } else {
            textHint.text = getString(R.string.create_pin)
        }
    }

    fun onPinConfirm(view: android.view.View) {
        val pin = editPin.text.toString()

        if (pin.length != 4) {
            Toast.makeText(this, "ПИН-код должен содержать 4 цифры", Toast.LENGTH_SHORT).show()
            return
        }

        if (prefs.contains("pin_code")) {
            // Режим входа: проверяем ПИН
            val savedPin = prefs.getString("pin_code", "")
            if (pin == savedPin) {
                startActivity(Intent(this, InfoActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Неверный ПИН-код", Toast.LENGTH_SHORT).show()
            }
        } else {
            // Первый запуск: сохраняем ПИН
            prefs.edit().putString("pin_code", pin).apply()
            Toast.makeText(this, "ПИН-код сохранен!", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, InfoActivity::class.java))
            finish()
        }
    }
}
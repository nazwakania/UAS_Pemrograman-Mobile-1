package com.utb.aplukasiuaspm1

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.method.PasswordTransformationMethod
import android.view.WindowManager
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // Step 1: Force disable security flags before anything else
        window.clearFlags(WindowManager.LayoutParams.FLAG_SECURE)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        // Step 2: Sembunyikan teks password secara manual lewat kode (Dots)
        // Ini lebih aman buat screenshot di Vivo daripada pakai inputType="textPassword" di XML
        etPassword.transformationMethod = PasswordTransformationMethod.getInstance()

        btnLogin.setOnClickListener {
            // Step 3: Sembunyikan keyboard & lepas kursor secara paksa
            etUsername.clearFocus()
            etPassword.clearFocus()
            hideKeyboard()
            
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Harap isi semua field!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (username == "Nazwa" && password == "123") {
                Toast.makeText(this, "Login Berhasil, Halo Nazwa!", Toast.LENGTH_LONG).show()
                
                Handler(Looper.getMainLooper()).postDelayed({
                    val intent = Intent(this, MainActivity::class.java)
                    intent.putExtra("USERNAME", username)
                    startActivity(intent)
                    finish()
                }, 2000)
            } else {
                Toast.makeText(this, "Login Gagal! Username atau Password Salah", Toast.LENGTH_LONG).show()
            }
        }
    }

    override fun onResume() {
        super.onResume()
        // Pastikan flag dimatikan lagi saat aplikasi kembali fokus
        window.clearFlags(WindowManager.LayoutParams.FLAG_SECURE)
    }

    private fun hideKeyboard() {
        val view = this.currentFocus
        if (view != null) {
            val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(view.windowToken, 0)
        }
    }
}
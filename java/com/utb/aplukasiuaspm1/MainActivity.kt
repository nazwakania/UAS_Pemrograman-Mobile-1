package com.utb.aplukasiuaspm1

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        val btnLogout = findViewById<ImageButton>(R.id.btnLogout)
        val btnHistory = findViewById<ImageButton>(R.id.btnHistory)
        
        tvWelcome.text = "Halo, Nazwa!"

        btnLogout.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }

        btnHistory.setOnClickListener {
            startActivity(Intent(this, OrderHistoryActivity::class.java))
        }

        // Setup All Cards
        setupFoodCard(R.id.cardSeblak, "Seblak Pedas", R.drawable.seblak, 
            "Mood booster banget! Pedasnya bikin melek dan semangat lagi. ✨", 
            "Kaya karbohidrat dan protein dari toppingnya. Pedasnya bantu metabolisme!")
            
        setupFoodCard(R.id.cardCimol, "Cimol Kenyal", R.drawable.cimol, 
            "Camilan aesthetic peneman nugas. Teksturnya gemoy banget! ☁️", 
            "Sumber energi instan buat otak yang lagi capek nugas.")
            
        setupFoodCard(R.id.cardBakso, "Bakso Spesial", R.drawable.bakso, 
            "Pelukan hangat di mangkuk. Kuahnya kaldu banget, bikin nyaman. 🍲", 
            "Tinggi protein hewani dan zat besi untuk kekuatan tubuh.")
            
        setupFoodCard(R.id.cardNasiGoreng, "Nasi Goreng", R.drawable.nasi_goreng, 
            "The king of comfort food. Wanginya bikin mood langsung naik! 🍳", 
            "Karbohidrat kompleks yang kasih energi tahan lama seharian.")
            
        setupFoodCard(R.id.cardSate, "Sate Ayam", R.drawable.sate, 
            "Aroma bakarnya itu lho, menggoda iman banget. Manis gurih! 🍢", 
            "Sumber protein tinggi untuk pembentukan otot dan regenerasi sel.")
            
        setupFoodCard(R.id.cardCireng, "Cireng Rujak", R.drawable.cireng, 
            "Crunchy di luar, soft di dalam. Cocolannya bikin merem melek! 🌶️", 
            "Camilan menyenangkan yang bantu naikin mood (mood stabilizer).")
            
        setupFoodCard(R.id.cardMinuman, "Minuman Segar", R.drawable.jus_mangga, 
            "Kesegaran hakiki! Warna kuningnya secerah hariku. 🥭", 
            "Kaya vitamin C dan antioksidan buat kulit glowing dan imun kuat.")
    }

    private fun setupFoodCard(id: Int, name: String, image: Int, reason: String, benefit: String) {
        findViewById<MaterialCardView>(id).setOnClickListener {
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("FOOD_NAME", name)
            intent.putExtra("FOOD_IMAGE", image)
            intent.putExtra("FOOD_REASON", reason)
            intent.putExtra("FOOD_BENEFIT", benefit)
            startActivity(intent)
        }
    }
}
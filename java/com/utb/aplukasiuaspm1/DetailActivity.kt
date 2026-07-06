package com.utb.aplukasiuaspm1

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val ivDetailFood = findViewById<ImageView>(R.id.ivDetailFood)
        val tvDetailName = findViewById<TextView>(R.id.tvDetailName)
        val tvDetailReason = findViewById<TextView>(R.id.tvDetailReason)
        val tvDetailBenefit = findViewById<TextView>(R.id.tvDetailBenefit)
        val ratingBar = findViewById<RatingBar>(R.id.ratingBar)
        val btnOrder = findViewById<Button>(R.id.btnOrder)
        val btnBack = findViewById<Button>(R.id.btnBack)

        val foodName = intent.getStringExtra("FOOD_NAME")
        val foodImage = intent.getIntExtra("FOOD_IMAGE", android.R.drawable.ic_menu_gallery)
        val foodReason = intent.getStringExtra("FOOD_REASON")
        val foodBenefit = intent.getStringExtra("FOOD_BENEFIT")

        tvDetailName.text = foodName
        ivDetailFood.setImageResource(foodImage)
        tvDetailReason.text = foodReason
        tvDetailBenefit.text = foodBenefit
        
        // Special case for top best
        if (foodName == "Seblak Pedas" || foodName == "Cimol Kenyal" || foodName == "Bakso Spesial") {
            ratingBar.rating = 5.0f
        } else {
            ratingBar.rating = 4.5f
        }

        btnOrder.setOnClickListener {
            val days = arrayOf("Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu", "Minggu")
            AlertDialog.Builder(this)
                .setTitle("Pilih Hari untuk List Mingguan")
                .setItems(days) { _, which ->
                    val selectedDay = days[which]
                    OrderHistoryActivity.addFoodToSchedule(selectedDay, foodName ?: "Makanan")
                    Toast.makeText(this, "Berhasil ditambahkan ke hari $selectedDay!", Toast.LENGTH_SHORT).show()
                    finish()
                }
                .show()
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}
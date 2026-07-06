package com.utb.aplukasiuaspm1

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class OrderHistoryActivity : AppCompatActivity() {

    companion object {
        private val weeklySchedule = mutableMapOf<String, MutableList<String>>()

        fun addFoodToSchedule(day: String, food: String) {
            if (!weeklySchedule.containsKey(day)) {
                weeklySchedule[day] = mutableListOf()
            }
            weeklySchedule[day]?.add(food)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_history)

        val rv = findViewById<RecyclerView>(R.id.rvOrderHistory)
        val tvEmpty = findViewById<TextView>(R.id.tvEmpty)

        val tableData = prepareTableData()

        if (tableData.all { it.second.isEmpty() }) {
            tvEmpty.visibility = View.VISIBLE
        } else {
            tvEmpty.visibility = View.GONE
            rv.layoutManager = LinearLayoutManager(this)
            rv.adapter = ScheduleTableAdapter(tableData)
        }
    }

    private fun prepareTableData(): List<Pair<String, String>> {
        val days = arrayOf("Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu", "Minggu")
        return days.map { day ->
            val foods = weeklySchedule[day] ?: emptyList<String>()
            Pair(day, foods.joinToString("\n"))
        }
    }

    class ScheduleTableAdapter(private val items: List<Pair<String, String>>) : RecyclerView.Adapter<ScheduleTableAdapter.ViewHolder>() {
        
        class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val tvDay: TextView = view.findViewById(android.R.id.text1)
            val tvFood: TextView = view.findViewById(android.R.id.text2)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val context = parent.context
            val outerLayout = LinearLayout(context).apply {
                orientation = LinearLayout.VERTICAL
                layoutParams = ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
                setBackgroundColor(Color.WHITE) // Ensure white background for items
            }

            val rowLayout = LinearLayout(context).apply {
                orientation = LinearLayout.HORIZONTAL
                val p = 12.dpToPx(context)
                val pt = 16.dpToPx(context)
                setPadding(p, pt, p, pt)
            }

            val tv1 = TextView(context).apply {
                id = android.R.id.text1
                layoutParams = LinearLayout.LayoutParams(100.dpToPx(context), ViewGroup.LayoutParams.WRAP_CONTENT)
                setTextColor(Color.BLACK) // Explicit black text
                setTypeface(null, android.graphics.Typeface.BOLD)
            }

            val tv2 = TextView(context).apply {
                id = android.R.id.text2
                layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
                setTextColor(Color.parseColor("#333333")) // Explicit dark grey text
            }

            rowLayout.addView(tv1)
            rowLayout.addView(tv2)

            val border = View(context).apply {
                layoutParams = ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 1.dpToPx(context))
                setBackgroundColor(Color.parseColor("#DDDDDD"))
            }
            
            outerLayout.addView(rowLayout)
            outerLayout.addView(border)

            return ViewHolder(outerLayout)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val item = items[position]
            holder.tvDay.text = item.first
            holder.tvFood.text = if (item.second.isEmpty()) "-" else item.second
        }

        override fun getItemCount() = items.size

        private fun Int.dpToPx(context: android.content.Context): Int = 
            (this * context.resources.displayMetrics.density).toInt()
    }
}
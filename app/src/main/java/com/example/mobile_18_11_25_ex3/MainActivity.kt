package com.example.mobile_18_11_25_ex3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Tạo dữ liệu giả Dummy Data
        val listSuggested = listOf(
            AppModel("Function…", "Action", "4.8", R.drawable.liqi),
            AppModel("League of Legend", "Role Playing", "4.8", R.drawable.lol),
            AppModel("MLBB", "Strategy", "4.8", R.drawable.mlbb)
        )

        val listRecommended = listOf(
            AppModel("Liên Quân", "Action", "4.8", R.drawable.liqi),
            AppModel("League of Legend", "Action", "4.8", R.drawable.lol),
            AppModel("MLBB", "Action", "4.8", R.drawable.mlbb)
        )

        // Setup RecyclerView DỌC (Suggested)
        val rvSuggested = findViewById<RecyclerView>(R.id.rvSuggested)
        rvSuggested.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        rvSuggested.adapter = SuggestedAdapter(listSuggested) // Nhớ tạo adapter này nhé

        // Setup RecyclerView NGANG (Recommended)
        val rvRecommended = findViewById<RecyclerView>(R.id.rvRecommended)
        rvRecommended.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvRecommended.adapter = RecommendedAdapter(listRecommended)
    }
}
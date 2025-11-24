package com.example.mobile_18_11_25_ex3

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SuggestedAdapter(private val list: List<AppModel>) :
    RecyclerView.Adapter<SuggestedAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.imgApp)
        val name: TextView = view.findViewById(R.id.tvAppName)
        val desc: TextView = view.findViewById(R.id.tvAppDesc)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // Trỏ vào layout item_suggested
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_suggested, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.name.text = item.name
        holder.img.setImageResource(item.imageRes)

        // Ghép chuỗi mô tả
        holder.desc.text = "${item.category} • ${item.rating}★"
    }

    override fun getItemCount() = list.size
}
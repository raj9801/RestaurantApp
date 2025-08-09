package com.raj.restaurantapp

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.raj.restaurantapp.DishAdapter.DishViewHolder
import java.util.Locale

class DishAdapter(private val context: Context?, private val dishes: Array<Dish>) :
    RecyclerView.Adapter<DishViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DishViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_card, parent, false)
        return DishViewHolder(view)
    }

    override fun onBindViewHolder(holder: DishViewHolder, position: Int) {
        val dish = dishes[position]
        holder.title.text = dish.title
        holder.description.text = dish.description
        holder.price.text =
            String.format(Locale.getDefault(), "$%.2f", dish.price / 100.0)
    }

    override fun getItemCount(): Int {
        return dishes.size
    }

    class DishViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var title: TextView = itemView.findViewById(R.id.dishTitle)
        var description: TextView = itemView.findViewById(R.id.dishDescription)
        var price: TextView = itemView.findViewById(R.id.dishPrice)
    }
}
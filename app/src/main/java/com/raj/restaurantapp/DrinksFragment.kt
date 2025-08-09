package com.raj.restaurantapp

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.Toolbar
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class DrinksFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_drinks, container, false)

        // Set up toolbar with back button
        val toolbar = view.findViewById<Toolbar>(R.id.toolbar_drinks)
        toolbar.title = "Drinks"
        toolbar.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material)
        toolbar.setNavigationOnClickListener { v: View? ->
            val intent = Intent(activity, MenuActivity::class.java)
            startActivity(intent)
            requireActivity().finish()
        }

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerview_drinks)

        val dishes = arrayOf(
            Dish("Fresh Mango Smoothie", "Blended mango and yogurt smoothie", 599),
            Dish("Spiced Tamarind Cooler", "Sweet and tangy tamarind cooler", 499),
            Dish("Mint Lemonade", "Lemonade with crushed mint leaves", 399),
            Dish("Coconut Water", "Chilled natural coconut water", 299),
            Dish("Mulberry Iced Tea", "Brewed tea with mulberry flavor", 399),
            Dish("Cucumber Basil Refresher", "Cool cucumber and basil mix", 449),
            Dish("Watermelon Cooler", "Cold watermelon juice", 349),
            Dish("Ginger Pear Fizz", "Fizzy pear drink with ginger", 499),
            Dish("Orange Carrot Detox", "Orange juice blended with carrots", 399),
            Dish("Lychee Mint Frappe", "Frappe with lychee and mint", 599),
            Dish("Pomegranate Sparkler", "Sparkling pomegranate soda", 449),
            Dish("Peach and Lime Tea", "Iced tea with peach and lime", 399),
            Dish("Rose Sherbet", "Sweet drink infused with rose petals", 449),
            Dish("Cranberry Apple Juice", "Tart juice with cranberry and apple", 349),
            Dish("Mango Lassi", "Sweet and creamy mango yogurt drink", 499)
        )

        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = DishAdapter(context, dishes)

        return view
    }
}

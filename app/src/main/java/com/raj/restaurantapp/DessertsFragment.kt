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

class DessertsFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_desserts, container, false)

        val toolbar = view.findViewById<Toolbar>(R.id.toolbar_desserts)
        toolbar.title = "Desserts"
        toolbar.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material)
        toolbar.setNavigationOnClickListener { v: View? ->
            val intent = Intent(activity, MenuActivity::class.java)
            startActivity(intent)
            requireActivity().finish()
        }

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerview_desserts)

        val dishes = arrayOf(
            Dish("Coconut Mousse Cake", "Delicate coconut mousse dessert", 799),
            Dish("Chocolate Lava Tart", "Gooey chocolate tart with soft center", 899),
            Dish("Pineapple Upside-down Cake", "Caramelized pineapple cake", 849),
            Dish("Avocado Lime Cheesecake", "Smooth cheesecake with avocado and lime", 999),
            Dish("Berry Panna Cotta", "Italian dessert with mixed berries", 899),
            Dish("Apple Cinnamon Crumble", "Warm apple dessert with crumb topping", 749),
            Dish("Banana Coconut Fritters", "Sweet banana fritters in coconut oil", 799),
            Dish("Lemon Poppy Cake", "Moist cake with lemon and poppy seeds", 849),
            Dish("Carrot and Walnut Halwa", "Indian sweet with carrots and nuts", 899),
            Dish("Dates and Almond Pie", "Nutty pie with dates and almond filling", 949),
            Dish("Mint Chocolate Pudding", "Chilled chocolate pudding with mint", 799),
            Dish("Rice and Mango Kheer", "Indian rice dessert with mango", 799),
            Dish("Fig and Honey Tart", "Shortcrust tart with figs and honey", 899),
            Dish("Cinnamon Apple Roses", "Apple slices baked into rose shapes", 899),
            Dish("Choco Pistachio Ice Cream", "Homemade chocolate ice cream with pistachios", 899)
        )

        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = DishAdapter(context, dishes)

        return view
    }
}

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

class MainsFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_main_course, container, false)

        // Set up toolbar with back navigation
        val toolbar = view.findViewById<Toolbar>(R.id.toolbar_mains)
        toolbar.title = "Main Courses"
        toolbar.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material)
        toolbar.setNavigationOnClickListener { v: View? ->
            val intent = Intent(activity, MenuActivity::class.java)
            startActivity(intent)
            requireActivity().finish()
        }

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerview_mains)

        val dishes = arrayOf(
            Dish(
                "Thai Basil and Mulberry Salad",
                "Fresh Thai basil with mulberries and nuts",
                1499
            ),
            Dish(
                "Onion and Apple Ciabatta",
                "Warm ciabatta with caramelized onion and apple",
                1299
            ),
            Dish("Onion and Olive Bread", "Crunchy bread with baby onion and olive", 1199),
            Dish("Onion and Mustard Soup", "Smooth soup made with onion and mustard", 1299),
            Dish("Samphire and Rocket Salad", "Sea vegetable salad with fresh rocket", 1199),
            Dish("Aubergine and Egg Sushi", "Sushi with grilled aubergine and egg", 1499),
            Dish(
                "Chickpea and Cabbage Parcels",
                "Cabbage wraps filled with chickpea stuffing",
                999
            ),
            Dish("Pasta and Broccoli Soup", "Soup with pasta and soft broccoli florets", 1099),
            Dish("Pear and Chestnut Curry", "Spicy curry with pears and roasted chestnuts", 1399),
            Dish(
                "Coriander and Peppercorn Gyoza",
                "Pan-fried dumplings with coriander filling",
                1299
            ),
            Dish("Pumpkin and Sage Lasagna", "Layered lasagna with creamy pumpkin", 1399),
            Dish(
                "Zucchini Stuffed with Couscous",
                "Baked zucchini filled with herbed couscous",
                1249
            ),
            Dish("Tofu and Bell Pepper Stir Fry", "Crispy tofu in spicy pepper sauce", 1349),
            Dish("Grilled Polenta with Beans", "Polenta slices with spicy bean mix", 1399),
            Dish("Sweet Potato and Spinach Curry", "Rich curry with sweet potato and greens", 1199)
        )

        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = DishAdapter(context, dishes)

        return view
    }
}

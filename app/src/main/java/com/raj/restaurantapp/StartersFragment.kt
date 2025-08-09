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

class StartersFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_starters, container, false)

        // Set up toolbar with back button
        val toolbar = view.findViewById<Toolbar>(R.id.toolbar_starters)
        toolbar.title = "Starters"
        toolbar.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material)
        toolbar.setNavigationOnClickListener { v: View? ->
            val intent = Intent(activity, MenuActivity::class.java)
            startActivity(intent)
            requireActivity().finish()
        }

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerview_starters)

        val dishes = arrayOf(
            Dish("Melon and lemon soup", "Fresh melon and lemon combined into creamy soup", 1199),
            Dish(
                "Coconut and chocolate mousse",
                "A creamy mousse made with fresh coconut and milk chocolate",
                899
            ),
            Dish(
                "Spinach and cabbage wontons",
                "Thin wonton cases stuffed with fresh spinach and chinese cabbage",
                799
            ),
            Dish(
                "Broccoli and cucumber soup",
                "Fresh broccoli and cucumber combined into creamy soup",
                899
            ),
            Dish(
                "Chilli and aubergine dip",
                "A dip made from scotch bonnet chilli and fresh aubergine",
                999
            ),
            Dish(
                "Chickpea and chilli gyoza",
                "Thin pastry cases stuffed with fresh chickpea and green chilli",
                699
            ),
            Dish(
                "Sprout and pineapple soup",
                "Fresh sprout and pineapple combined into creamy soup",
                899
            ),
            Dish("Egusi and borscht soup", "Egusi and borscht combined into creamy soup", 1299),
            Dish(
                "Mushroom and tofu maki",
                "Sushi rolls filled with seasoned tofu and earthy mushrooms",
                1199
            ),
            Dish(
                "Egg and avocado uramaki",
                "Inside-out sushi with creamy avocado and seasoned egg",
                899
            ),
            Dish(
                "Aubergine and egg sushi",
                "Sushi rolls with soft-boiled egg and grilled aubergine",
                999
            ),
            Dish(
                "Artichoke and mustard soup",
                "Velvety soup with tender artichokes and a hint of mustard",
                999
            ),
            Dish(
                "Peppercorn and tamarind soup",
                "A spicy and tangy broth with crushed peppercorns and tamarind",
                899
            ),
            Dish(
                "Parsley and celeriac parcels",
                "Delicate pastry parcels filled with parsley and celeriac",
                999
            ),
            Dish(
                "Pasta and broccoli soup",
                "A hearty soup with soft pasta and steamed broccoli",
                899
            ),
            Dish(
                "Potato and courgette soup",
                "Creamy soup made with fresh potatoes and green courgette",
                899
            ),
            Dish(
                "Chickpea and cabbage parcels",
                "Savory parcels packed with chickpeas and shredded cabbage",
                899
            ),
            Dish(
                "Coriander and peppercorn gyoza",
                "Steamed dumplings stuffed with coriander and crushed peppercorn",
                799
            ),
            Dish(
                "Pear and chestnut soup",
                "A sweet and nutty soup made with fresh pears and roasted chestnuts",
                1099
            ),
            Dish(
                "Pesto and garam masala parcels",
                "Crispy parcels with a fusion filling of pesto and garam masala",
                999
            )
        )

        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = DishAdapter(context, dishes)

        return view
    }
}

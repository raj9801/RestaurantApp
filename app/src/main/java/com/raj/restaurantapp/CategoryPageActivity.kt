package com.raj.restaurantapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.navigation.NavigationBarView
import com.raj.restaurantapp.databinding.ActivityCategoryPageBinding

class CategoryPageActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCategoryPageBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCategoryPageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.bottomNav.setOnItemSelectedListener(navListener)

        val page = intent.getStringExtra("category")
        binding.bottomNav.selectedItemId = when (page) {
            "mains" -> R.id.nav_mains
            "desserts" -> R.id.nav_desserts
            "drinks" -> R.id.nav_drinks
            "starters" -> R.id.nav_starters
            else -> R.id.nav_starters
        }
    }

    private val navListener = NavigationBarView.OnItemSelectedListener { item ->
        val selectedFragment: Fragment = when (item.itemId) {
            R.id.nav_mains -> MainsFragment()
            R.id.nav_desserts -> DessertsFragment()
            R.id.nav_drinks -> DrinksFragment()
            R.id.nav_starters -> StartersFragment()
            else -> StartersFragment()
        }

        supportFragmentManager.beginTransaction()
            .replace(R.id.category_fragment_container, selectedFragment)
            .commit()

        true
    }
}

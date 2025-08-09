package com.raj.restaurantapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.raj.restaurantapp.databinding.ActivityMenuBinding

class MenuActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMenuBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)


        setupCardClicks()
    }

    private fun setupCardClicks() {
        binding.cardStarters.setOnClickListener {
            openCategory("starters")
        }
        binding.cardMains.setOnClickListener {
            openCategory("mains")
        }
        binding.cardDesserts.setOnClickListener {
            openCategory("desserts")
        }
        binding.cardDrinks.setOnClickListener {
            openCategory("drinks")
        }
    }

    private fun openCategory(category: String) {
        val intent = Intent(this, CategoryPageActivity::class.java).apply {
            putExtra("category", category)
        }
        startActivity(intent)
    }
}

package com.raj.restaurantapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.raj.restaurantapp.databinding.ActivityContactBinding

class ContactActivity : AppCompatActivity() {
    private lateinit var binding: ActivityContactBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityContactBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup custom toolbar with back button
        val toolbar = binding.toolbarContact
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Contact Us"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        toolbar.setNavigationOnClickListener {
            // Go back to MainActivity
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        binding.tvName.text = "Raj Patel"
        binding.tvContact.text = "Address: 13 Van Street, Winnipeg, MB \n\n" +
                "Email: raj.patel@gmail.com \n\n" +
                "Contact: +1-204-555-1234"

        binding.btnMakeReservation.setOnClickListener {
            startActivity(Intent(this, MakeReservationActivity::class.java))
        }
    }
}

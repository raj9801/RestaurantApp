package com.raj.restaurantapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.raj.restaurantapp.databinding.ActivityReservationPreviewBinding

class ReservationPreviewActivity : AppCompatActivity() {
    private lateinit var binding: ActivityReservationPreviewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReservationPreviewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup custom toolbar with back button
        val toolbar = binding.toolbarReservationPreview
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Reservation Preview"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        toolbar.setNavigationOnClickListener {
            // Go back to MakeReservationActivity
            val intent = Intent(this, MakeReservationActivity::class.java)
            startActivity(intent)
            finish()
        }


        val date = intent.getStringExtra("date")
        val time = intent.getStringExtra("time")
        val guests = intent.getStringExtra("guests")

        val reservation = Reservation(date ?: "", time ?: "", guests ?: "")
        binding.tvDetails.text = "Date: $date\n\nTime: $time\n\nGuests: $guests"

        binding.btnConfirm.setOnClickListener {
            ReservationManager.setReservation(reservation)
            startActivity(Intent(this, ProfileActivity::class.java))
            finish()
        }
    }
}

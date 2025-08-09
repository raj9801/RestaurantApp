package com.raj.restaurantapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.raj.restaurantapp.databinding.ActivityProfileBinding

class ProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup custom toolbar with back button
        val toolbar = binding.toolbarProfile
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Profile"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        toolbar.setNavigationOnClickListener {
            // Go back to MainActivity
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        // User Info
        val fullName = "Raj Patel"
        val studentId = "653725368"
        val phone = "+1 (204) 426-6253"
        val email = "raj.patel@vsjw.com"

        binding.tvFullName.text = "Name: $fullName"
        binding.tvStudentId.text = "Student ID: $studentId"
        binding.tvContact.text = "Phone: $phone\n\nEmail: $email"

        // Reservation Info
        val reservation = ReservationManager.getReservation()

        binding.tvReservationDetails.text = if (reservation != null) {
            "Upcoming Reservation:\n\nDate: ${reservation.date}\nTime: ${reservation.time}\nGuests: ${reservation.guests}"
        } else {
            "No upcoming reservations"
        }
    }
}

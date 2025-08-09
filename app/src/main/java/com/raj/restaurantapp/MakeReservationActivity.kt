package com.raj.restaurantapp

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.raj.restaurantapp.databinding.ActivityMakeReservationBinding

class MakeReservationActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMakeReservationBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMakeReservationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup custom toolbar with back button
        val toolbar = binding.toolbarMakeReservation
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Make a Reservation"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        toolbar.setNavigationOnClickListener {
            // Go back to ContactActivity
            val intent = Intent(this, ContactActivity::class.java)
            startActivity(intent)
            finish()
        }


        val times = listOf("12:00 PM", "1:00 PM", "6:00 PM", "7:00 PM", "8:00 PM")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, times)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerTime.adapter = adapter

        binding.btnPreview.setOnClickListener {
            val date = binding.datePicker.dayOfMonth.toString() + "/" +
                    (binding.datePicker.month + 1) + "/" +
                    binding.datePicker.year
            val time = binding.spinnerTime.selectedItem.toString()
            val guests = binding.etGuests.text.toString()

            val intent = Intent(this, ReservationPreviewActivity::class.java).apply {
                putExtra("date", date)
                putExtra("time", time)
                putExtra("guests", guests)
            }
            startActivity(intent)
        }
    }
}

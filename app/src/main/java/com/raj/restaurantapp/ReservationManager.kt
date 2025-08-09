package com.raj.restaurantapp

object ReservationManager {
    private var reservation: Reservation? = null

    fun setReservation(r: Reservation) {
        reservation = r
    }

    fun getReservation(): Reservation? = reservation
}

package com.raj.restaurantapp

class Dish(val title: String, val description: String, val price: Int) {
    override fun toString(): String {
        return """
            $title
            Price: ${"$"}${String.format("%.2f", price / 100.0)}
            """.trimIndent()
    }
}







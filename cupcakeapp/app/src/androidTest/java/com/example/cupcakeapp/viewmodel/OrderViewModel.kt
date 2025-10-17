package com.example.cupcakeapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class OrderViewModel : ViewModel() {

    var quantity: Int = 0
        private set

    var flavor: String = ""
        private set

    var date: String = ""
        private set

    fun setQuantity(newQuantity: Int) { quantity = newQuantity }
    fun setFlavor(newFlavor: String) { flavor = newFlavor }
    fun setDate(newDate: String) { date = newDate }

    fun resetOrder() {
        quantity = 0
        flavor = ""
        date = ""
    }

    fun getPickupOptions(): List<String> {
        val options = mutableListOf<String>()
        val calendar = Calendar.getInstance()

        repeat(4) {
            val formatted = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                .format(calendar.time)
            options.add(formatted)
            calendar.add(Calendar.DATE, 1)
        }
        return options
    }

    fun getOrderSummary(): String =
        "Order Summary:\n" +
                "Quantity: $quantity\n" +
                "Flavor: $flavor\n" +
                "Pickup Date: $date"
}

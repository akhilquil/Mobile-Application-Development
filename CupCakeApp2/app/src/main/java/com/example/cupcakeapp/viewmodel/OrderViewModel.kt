package com.example.cupcakeapp.viewmodel

import android.annotation.SuppressLint
import android.icu.util.Calendar
import androidx.lifecycle.ViewModel
import java.text.SimpleDateFormat
import java.util.Locale

class OrderViewModel: ViewModel() {
    var quantity:Int=0
        private set
    var flavor:String=""
        private set
    fun setQuantity(newQuantity:Int){
        quantity=newQuantity

    }
    fun setFlavor(newFlavor:String){
        flavor=newFlavor

    }
    fun resetOrder(){
        quantity=0
        flavor=""
        date=""
    }
    var date:String=""
        private set
    fun setDate(newDate:String){
        date=newDate
    }
    @SuppressLint("SimpleDateFormat", "WeekBasedYear")
    fun getPickupOptions():List<String>{
        var options=mutableListOf<String>()
        var calender= Calendar.getInstance()
        repeat(4){
            var formatted= SimpleDateFormat("dd-MM-YYYY", Locale.getDefault()).format(calender.time)
            options.add(formatted)
            calender.add(Calendar.DATE,1)
        }
        return options

    }
    fun getOrderSummary():String="Order Summary\n"+"Quantity:+$quantity"+
            "\nFlavor:$flavor"+"\nDate:$date"
}
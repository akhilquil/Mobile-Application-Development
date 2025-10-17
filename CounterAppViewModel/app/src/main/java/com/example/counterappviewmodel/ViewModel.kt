package com.example.counterappviewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CounterViewModel : ViewModel(){
    //declare private counter variable
    private var __counter = MutableLiveData<Int>(0)
    //convert counter var to readonly type variable with the help of livedata
    val counter: LiveData<Int> = __counter
    //define increment method
    fun increment()
    {
        __counter.value =(__counter.value ?:0)+1
    }
    fun decrement()
    {
        __counter.value=(__counter.value?:0)-1
    }
    fun reset()
    {
        __counter.value=0
    }
}
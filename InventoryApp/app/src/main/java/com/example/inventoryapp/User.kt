package com.example.inventoryapp

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "CSEH")//table name :CSEH
data class User(
    @PrimaryKey(autoGenerate = true)
    val uId: Int=0,
    val userName:String,val userPhone:String
)
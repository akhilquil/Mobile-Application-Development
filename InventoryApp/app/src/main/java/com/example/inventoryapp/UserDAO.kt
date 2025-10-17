package com.example.inventoryapp

import androidx.room.Dao
import androidx.room.Insert
//@Dao marks an interface as a Data Access Object for Room.
@Dao
interface UserDAO {
    @Insert //inert user to database
    suspend fun insert(user: User)
}
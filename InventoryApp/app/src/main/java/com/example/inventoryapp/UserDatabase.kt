package com.example.inventoryapp

import android.content.Context
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.Room
@Database(entities = [User::class], version = 1)
abstract class UserDatabase: RoomDatabase(){
    abstract fun userDAO(): UserDAO
    companion object{
        private var INSTANCE: UserDatabase?=null
        fun getInstance(context: Context): UserDatabase{
            return INSTANCE ?:synchronized(this){
                val instance=Room.databaseBuilder(context.applicationContext,
                    UserDatabase::class.java,"ram_db").build()//name of the SQLite database
                INSTANCE=instance
                instance
            }
        }
    }
}
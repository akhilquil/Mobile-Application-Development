package com.example.dwellingimplementation

import kotlin.math.pow


open class Dwelling(val residents:Int){
    open val buildingMaterial="Unknown"
    open val capacity=0
    fun hasRoom():Boolean{
        return residents<capacity
    }
}

class SquareCabin(residents: Int,val length:Double): Dwelling(residents){
    override val buildingMaterial="Wood"
    override val capacity=6
    fun floorArea():Double{
        return length*length
    }

}

open class RoundHut(residents: Int,val radius: Double): Dwelling(residents){
    override  val buildingMaterial="Straw"
    override val capacity=4
    open fun floorArea(): Double{
        return Math.PI* radius.pow(2.0)
    }

}

class RoundTower(residents: Int,radius: Double,val floors:Int): RoundHut(residents,radius){
    override val buildingMaterial="Stone"
    override val capacity=floors*4
    override fun floorArea():Double{
        return super.floorArea()*floors
    }

}

fun main(){
    val square= SquareCabin(5,60.0)
    val hut= RoundHut(5,25.0)
    val tower= RoundTower(20,35.0,4)
    with(square){
        println("Capacity is $capacity")
        println("Building Material is $buildingMaterial")
        println("Floor Area is ${floorArea()}")
        println("Has Room: ${hasRoom()}")
    }
    println()
    println()
    with(hut){
        println("Capacity is $capacity")
        println("Building Material is $buildingMaterial")
        println("Floor Area is ${floorArea()}")
        println("Has Room: ${hasRoom()}")
    }
    println()
    println()
    with(tower){
        println("Capacity is $capacity")
        println("Building Material is $buildingMaterial")
        println("Floor Area is ${floorArea()}")
        println("Has Room: ${hasRoom()}")
    }



}


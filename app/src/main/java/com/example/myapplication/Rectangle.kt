package com.example.myapplication

class Rectangle(var a:Double,var b:Double):Form() {
    override fun Calculerperimetre(): Double {
        return  2 * (a + b)
        TODO("Not yet implemented")
    }

    override fun CalculerSuperficie(): Double {
        return a * b
        TODO("Not yet implemented")
    }
}


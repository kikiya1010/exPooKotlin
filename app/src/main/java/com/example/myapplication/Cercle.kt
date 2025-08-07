package com.example.myapplication

class Cercle(var a :Double):Form() , IColorier {
    override fun Calculerperimetre(): Double {
        return  Math.PI *( a * a)
        TODO("Not yet implemented")
    }

    override fun CalculerSuperficie(): Double {
        return  2 * (Math.PI * a)
        TODO("Not yet implemented")
    }

    override fun colorierForm(): String {
        return " La couleur Rouge pour la cercle"

        TODO("Not yet implemented")
    }
}

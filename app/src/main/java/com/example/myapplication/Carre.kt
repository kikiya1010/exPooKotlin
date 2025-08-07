package com.example.myapplication

class Carre(var a : Double):Form(), IColorier {
    override fun Calculerperimetre(): Double {
        return  a * 4

        TODO("Not yet implemented")
    }

    override fun CalculerSuperficie(): Double {
        return  a * a
        TODO("Not yet implemented")
    }

    override fun colorierForm(): String {
        return " La couleur Noir pour le carré"
        TODO("Not yet implemented")
    }
}

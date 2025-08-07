package com.example.myapplication

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        var c1 = Carre(7.0)
        var c2 = Carre(15.0)
        var r1 = Rectangle(2.00,4.00)
        var r2 = Rectangle(7.00,5.00)
        var c = Cercle(9.00)


        var listform = ArrayList<Form>()
        listform.add(c1)
        listform.add(c2)
        listform.add(r1)
        listform.add(r2)
        listform.add(c)


        for(i in 0..4){
            println(listform[i].Calculerperimetre())
            println(listform[i].CalculerSuperficie())
        }

        var a1 = Artiste("Artiste1")
        var a2 = Artiste("Artiste2")
        var a3 = Artiste("Artiste3")
        var a4 = Artiste("Artiste4")

        var listColoriage = ArrayList<IColorier>()
        listColoriage.add(a1)
        listColoriage.add(a2)
        listColoriage.add(a3)
        listColoriage.add(a4)

        for (i in 0..3){
            println(listColoriage[i].colorierForm())
        }
}}
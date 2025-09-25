package com.example.triangulo4amvp.View

import com.example.triangulo4amvp.Contract.Triangulocontract
import com.example.triangulo4amvp.Contract.rectanguloContrato
import com.example.triangulo4amvp.Presenter.clsRectanguloPresentar


class clsRectanguloVision: rectanguloContrato.RectanguloVista{

    private lateinit var presenter : rectanguloContrato.RectanguloPresenter

    fun setPresenter(presentador: rectanguloContrato.RectanguloPresenter){
        presenter=presentador
    }

    fun inicio(){
        println("--- Calculadora de Rectangulos ---")
        println("Captura el lado 1 del rectangulo")
        val l1 =readln().toFloat()
        println("Captura el lado 2 del rectangulo")
        val l2 =readln().toFloat()

        println("--- Menu de opciones...")
        println("[1]    Calcular el Area...")
        println("[2]    Calcular el Perimetro...")
        println("Elije una opcion...")
        val op=readln().toString()

        when(op){
            "1"->presenter.CalculaArea(l1,l2)
            "2"->presenter.CalculaPerimetro(l1,l2)
        }
    }

    override fun ShowArea(Area: Float) {
        println("El area del rectangulo es : ${Area} m2")
    }

    override fun ShowPerimetro(Perimetro: Float) {
        println("El perimetro del rectangulo es : ${Perimetro}")
    }

    override fun ShowError() {
        println("El rectangulo ingresado no es correcto segun sus lados")
    }
}
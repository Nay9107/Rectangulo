package com.example.rectangulo
import com.example.triangulo4amvp.Presenter.clsRectanguloPresentar
import com.example.triangulo4amvp.Presenter.cls_TrianguloPresenter
import com.example.triangulo4amvp.View.clsRectanguloVision
import com.example.triangulo4amvp.View.cls_TrianguloView

fun main(){
    println("Menu...")
    println("1.- Calculadora Triangulos.")
    println("2.- Calculadora Rectangulos.")
    println("Elije una opcion...")
    val op=readln().toString()

    when (op){
        "1"->{
            val vista= cls_TrianguloView()
            val presenter= cls_TrianguloPresenter(vista)
            vista.setPresenter(presenter)
            vista.inicio()
        }
        "2"->{
            val vista= clsRectanguloVision()
            val presenter= clsRectanguloPresentar(vista)
            vista.setPresenter(presenter)
            vista.inicio()
        }
    }
}
package com.example.triangulo4amvp.Presenter

import com.example.triangulo4amvp.Contract.Triangulocontract
import com.example.triangulo4amvp.Contract.rectanguloContrato
import com.example.triangulo4amvp.Model.Cls_TrianguloModel
import com.example.triangulo4amvp.Model.clsRectanguloModel

class clsRectanguloPresentar(private  val vista: rectanguloContrato.RectanguloVista): rectanguloContrato.RectanguloPresenter {

    private val modelo: rectanguloContrato.RectanguloModelo= clsRectanguloModel()

    override fun CalculaArea(lado1: Float, lado2: Float) {
        if(modelo.VerificarRectangulo(lado1,lado2)){
            val a=modelo.CalcularArea(lado1,lado2)
            vista.ShowArea(a)
        }else{
            vista.ShowError()
        }
    }

    override fun CalculaPerimetro(lado1: Float, lado2: Float) {
        if(modelo.VerificarRectangulo(lado1,lado2)){
            val p=modelo.CalcualrPerimetro(lado1,lado2)
            vista.ShowPerimetro(p)
        }else{
            vista.ShowError()
        }
    }
}
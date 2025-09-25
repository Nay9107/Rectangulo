package com.example.triangulo4amvp.Contract

interface rectanguloContrato {

    interface RectanguloModelo{
        fun CalcularArea(lado1: Float, lado2:Float): Float
        fun CalcualrPerimetro(lado1: Float,lado2: Float): Float
        fun VerificarRectangulo(lado1: Float,lado2: Float): Boolean
    }
    interface RectanguloPresenter{
        fun CalculaArea(lado1: Float,lado2: Float):float
        fun CalculaPerimetro(lado1: Float, lado2: Float):float
    }
    interface RectanguloVista{
        //fun ShowMenu()
        fun ShowArea(Area: Float)
        fun ShowPerimetro(Perimetro: Float)
        fun ShowError()
    }
}
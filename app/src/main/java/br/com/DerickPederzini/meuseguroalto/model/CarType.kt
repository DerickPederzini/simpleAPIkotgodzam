package br.com.DerickPederzini.meuseguroalto.model

enum class CarType (
    val label: String,
    val fator: Double
) {
    CAR("Carro", 1.00),
    MOTO("Moto", 2.00),
    TRUCK("Caminhão", 1.50)
}
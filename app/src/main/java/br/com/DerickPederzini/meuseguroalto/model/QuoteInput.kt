package br.com.DerickPederzini.meuseguroalto.model

data class QuoteInput (
    var text: String = "",
    var email: String = "",
    var phone: String = "",
    val carInsuranceType: CarInsurancePlan = CarInsurancePlan.STANDARD,
    val carType: CarType = CarType.CAR
)
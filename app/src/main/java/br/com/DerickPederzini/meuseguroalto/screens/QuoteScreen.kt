package br.com.DerickPederzini.meuseguroalto.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import br.com.DerickPederzini.meuseguroalto.model.CarInsurancePlan
import br.com.DerickPederzini.meuseguroalto.ui.components.forms.QuoteForm
import br.com.DerickPederzini.meuseguroalto.model.QuoteInput

@Composable
fun QuoteScreen(modifier: Modifier = Modifier) {
    var input by rememberSaveable(
        stateSaver = Saver(
            save = {
                listOf(
                    it.text,
                    it.email,
                    it.phone,
                    it.carInsuranceType,
                    it.carType
                )
            },
            restore = {
                QuoteInput(
                    text = it[0] as String,
                    email = it[1] as String,
                    phone = it[2] as String,
                    carInsuranceType = CarInsurancePlan.entries[it[3] as Int]
                )
            })
    ) { mutableStateOf(QuoteInput(text = "", email = "", phone = "")) }

    QuoteForm(
        state = input,
        onChange = { input = it },
        modifier = modifier
    )
}

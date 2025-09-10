package br.com.DerickPederzini.meuseguroalto.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import br.com.DerickPederzini.meuseguroalto.components.forms.QuoteForm
import br.com.DerickPederzini.meuseguroalto.model.QuoteInput

@Composable
fun QuoteScreen(modifier: Modifier = Modifier) {
    var input by rememberSaveable(
        stateSaver = Saver(
            save = {
                listOf(
                    it.text,
                    it.email
                )
            },
            restore = {
                QuoteInput(
                    text = it[0],
                    email = it[1]
                )
            })
    ) { mutableStateOf(QuoteInput(text = "", email = "")) }

    QuoteForm(
        state = input,
        onChange = { input = it },
        modifier = modifier
    )
}

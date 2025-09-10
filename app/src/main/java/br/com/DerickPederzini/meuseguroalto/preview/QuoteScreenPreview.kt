package br.com.DerickPederzini.meuseguroalto.preview

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import br.com.DerickPederzini.meuseguroalto.screens.QuoteScreen
import br.com.DerickPederzini.meuseguroalto.ui.theme.MeuSeguroAltoTheme

@Composable
fun QuoteScreenPreview (modifier: Modifier = Modifier){
    MeuSeguroAltoTheme {
        QuoteScreen()
    }
}
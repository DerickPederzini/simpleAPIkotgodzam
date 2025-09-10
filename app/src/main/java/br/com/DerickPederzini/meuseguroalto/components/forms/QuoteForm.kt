package br.com.DerickPederzini.meuseguroalto.components.forms

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.PersonOutline
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import br.com.DerickPederzini.meuseguroalto.R
import br.com.DerickPederzini.meuseguroalto.components.forms.input.CustomTextInput
import br.com.DerickPederzini.meuseguroalto.components.forms.label.CustomLabel
import br.com.DerickPederzini.meuseguroalto.model.QuoteInput

@Composable
fun QuoteForm(
    state: QuoteInput,
    onChange: (QuoteInput) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            . fillMaxWidth()
            . verticalScroll(rememberScrollState ())
            . padding(16.dp),
        verticalArrangement = Arrangement.spacedBy( 16.dp)
    ) {
        CustomLabel (
            stringResource (R.string.label_customer_data)
        )
        CustomTextInput(
            value = state.text,
            onValueChange = { onChange(state.copy(text = it))
            },
            leadingIcon = Icons.Default.PersonOutline,
            label = stringResource(R.string.label_name)
        )
        CustomLabel (
            stringResource (R.string.label_email)
        )
        CustomTextInput(
            value = state.email,
            onValueChange = { onChange(state.copy(email = it))
            },
            leadingIcon = Icons.Default.Email,
            label = stringResource(R.string.label_email),
            keyboardType = KeyboardType.Email
        )

    }
}
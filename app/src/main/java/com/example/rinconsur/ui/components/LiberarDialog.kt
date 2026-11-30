package com.example.rinconsur.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rinconsur.R
import com.example.rinconsur.model.MAX_PRENDAS
import com.example.rinconsur.model.MIN_PRENDAS
import com.example.rinconsur.ui.theme.Blanco
import com.example.rinconsur.ui.theme.TextoOscuro
import com.example.rinconsur.ui.theme.TextoSuave
import com.example.rinconsur.ui.theme.VerdeBoton

@Composable
fun LiberarDialog(
    visible: Boolean,
    numero: Int,
    prendasIniciales: Int,
    onConfirmarLiberacion: () -> Unit,
    onActualizarPrendas: (Int) -> Unit,
    onCancelar: () -> Unit
) {
    var prendas by remember { mutableStateOf(value = MIN_PRENDAS) }
    LaunchedEffect(key1 = visible, key2 = prendasIniciales) {
        if (visible) prendas = prendasIniciales.coerceIn(MIN_PRENDAS, MAX_PRENDAS)
    }
    DialogoAnimado(visible = visible, onDismiss = onCancelar) {
        val radio = dimensionResource(id = R.dimen.radio_dialogo)
        val altoBoton = dimensionResource(id = R.dimen.alto_boton)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 28.dp),
            shape = RoundedCornerShape(size = radio),
            colors = CardDefaults.cardColors(containerColor = Blanco),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier.padding(all = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(space = 12.dp)
            ) {
                Text(
                    text = stringResource(id = R.string.liberar_titulo, numero),
                    color = TextoOscuro,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Modificar prendas o liberar probador",
                    color = TextoSuave,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center
                )
                StepperNumero(
                    valor = prendas,
                    onMenos = { prendas = (prendas - 1).coerceIn(MIN_PRENDAS, MAX_PRENDAS) },
                    onMas = { prendas = (prendas + 1).coerceIn(MIN_PRENDAS, MAX_PRENDAS) }
                )
                Button(
                    onClick = { onActualizarPrendas(prendas) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(height = altoBoton),
                    shape = RoundedCornerShape(percent = 50),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = VerdeBoton,
                        contentColor = Blanco
                    )
                ) {
                    Text(text = "Actualizar Prendas")
                }
                OutlinedButton(
                    onClick = onConfirmarLiberacion,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(height = altoBoton),
                    shape = RoundedCornerShape(percent = 50),
                    border = BorderStroke(width = 1.dp, color = MaterialTheme.colorScheme.error),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) {
                    Text(text = stringResource(id = R.string.confirmar_liberacion))
                }
                OutlinedButton(
                    onClick = onCancelar,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(height = altoBoton),
                    shape = RoundedCornerShape(percent = 50),
                    border = BorderStroke(width = 1.dp, color = TextoOscuro),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = TextoOscuro)
                ) {
                    Text(text = stringResource(id = R.string.cancelar))
                }
            }
        }
    }
}

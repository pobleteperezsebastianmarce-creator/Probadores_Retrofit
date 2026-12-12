package com.example.rinconsur.ui.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import com.example.rinconsur.data.model.UsoProbadorDto
import com.example.rinconsur.model.Trabajador
import com.example.rinconsur.model.formatoTiempo
import com.example.rinconsur.viewmodel.UsoProbadorAgrupado
import com.example.rinconsur.ui.theme.FondoClaro
import androidx.compose.ui.window.Dialog
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rinconsur.R
import com.example.rinconsur.data.model.InformeDto
import com.example.rinconsur.ui.theme.Blanco
import com.example.rinconsur.ui.theme.BordeSuave
import com.example.rinconsur.ui.theme.TextoOscuro
import com.example.rinconsur.ui.theme.TextoSuave
import com.example.rinconsur.ui.theme.VerdeBoton
import com.example.rinconsur.viewmodel.AvisoAdmin
import com.example.rinconsur.viewmodel.AdminTab
import com.example.rinconsur.viewmodel.AdminUiState
import com.example.rinconsur.viewmodel.AdminViewModel
import com.example.rinconsur.viewmodel.RangoFechaFiltro
import com.example.rinconsur.viewmodel.VentanaHorariaFiltro
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun TabAgregarTiendas(
    estado: AdminUiState,
    viewModel: AdminViewModel
) {
    val altoBoton = dimensionResource(id = R.dimen.alto_boton)
    var menuCategoriaAbierto by remember { mutableStateOf(value = false) }

    Column(verticalArrangement = Arrangement.spacedBy(space = 12.dp)) {
        CampoAdmin(
            valor = estado.nombreTienda,
            etiqueta = stringResource(id = R.string.nombre_tienda),
            error = estado.errorNombreTienda,
            onCambio = viewModel::onNombreTiendaChange
        )

        Text(
            text = stringResource(id = R.string.categoria_tienda),
            color = TextoSuave,
            fontSize = 14.sp
        )

        ExposedDropdownMenuBox(
            expanded = menuCategoriaAbierto,
            onExpandedChange = { menuCategoriaAbierto = it }
        ) {
            OutlinedTextField(
                value = estado.categoriaTienda,
                onValueChange = {},
                readOnly = true,
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = menuCategoriaAbierto)
                },
                modifier = Modifier
                    .menuAnchor(
                        type = MenuAnchorType.PrimaryNotEditable,
                        enabled = true
                    )
                    .fillMaxWidth(),
                shape = RoundedCornerShape(size = 10.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Blanco,
                    unfocusedContainerColor = Blanco,
                    focusedTextColor = TextoOscuro,
                    unfocusedTextColor = TextoOscuro,
                    focusedBorderColor = TextoOscuro,
                    unfocusedBorderColor = BordeSuave,
                    focusedTrailingIconColor = TextoOscuro,
                    unfocusedTrailingIconColor = TextoOscuro
                )
            )
            ExposedDropdownMenu(
                expanded = menuCategoriaAbierto,
                onDismissRequest = { menuCategoriaAbierto = false }
            ) {
                estado.categoriasDisponibles.forEach { cat ->
                    DropdownMenuItem(
                        text = { Text(text = cat) },
                        onClick = {
                            viewModel.onCategoriaTiendaChange(valor = cat)
                            menuCategoriaAbierto = false
                        }
                    )
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(id = R.string.tiene_probadores),
                fontWeight = FontWeight.SemiBold,
                color = TextoOscuro,
                modifier = Modifier.weight(weight = 1f)
            )
            Switch(
                checked = estado.tieneProbadoresTienda,
                onCheckedChange = viewModel::onTieneProbadoresTiendaChange,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Blanco,
                    checkedTrackColor = VerdeBoton
                )
            )
        }

        Button(
            onClick = viewModel::crearTienda,
            modifier = Modifier
                .fillMaxWidth()
                .height(height = altoBoton),
            shape = RoundedCornerShape(percent = 50),
            colors = ButtonDefaults.buttonColors(
                containerColor = VerdeBoton,
                contentColor = Blanco
            )
        ) {
            Text(text = stringResource(id = R.string.agregar_tienda_btn))
        }

        Text(
            text = stringResource(id = R.string.tiendas_titulo),
            color = TextoOscuro,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(top = 12.dp)
        )

        CampoBusqueda(
            query = estado.busquedaTienda,
            placeholder = stringResource(id = R.string.buscar_tiendas),
            onQueryChange = viewModel::onBusquedaTiendaChange
        )

        val lista = estado.tiendasFiltradas

        if (lista.isEmpty()) {
            Text(
                text = if (estado.busquedaTienda.isNotBlank()) {
                    stringResource(id = R.string.sin_busqueda_resultados)
                } else {
                    stringResource(id = R.string.sin_tiendas)
                },
                color = TextoSuave,
                fontSize = 14.sp
            )
        } else {
            lista.forEach { tienda ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(size = 14.dp),
                    colors = CardDefaults.cardColors(containerColor = Blanco),
                    border = BorderStroke(width = 1.dp, color = BordeSuave)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(all = 14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(weight = 1f)) {
                            Text(
                                text = tienda.nombre,
                                fontWeight = FontWeight.Bold,
                                color = TextoOscuro
                            )
                            Spacer(modifier = Modifier.height(height = 2.dp))
                            Text(
                                text = "Categoría: ${tienda.categoria}",
                                color = TextoSuave,
                                fontSize = 13.sp
                            )
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(onClick = { viewModel.onAbrirEditarTienda(tienda) }) {
                                Icon(
                                    imageVector = Icons.Default.Edit,
                                    contentDescription = "Editar tienda",
                                    tint = VerdeBoton,
                                    modifier = Modifier.size(size = 20.dp)
                                )
                            }
                            IconButton(onClick = { viewModel.eliminarTienda(tienda) }) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = stringResource(id = R.string.eliminar_tienda),
                                    tint = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.size(size = 20.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun DialogoEditarTienda(
    estado: AdminUiState,
    onNombreChange: (String) -> Unit,
    onCategoriaChange: (String) -> Unit,
    onTieneProbadoresChange: (Boolean) -> Unit,
    onGuardar: () -> Unit,
    onDismiss: () -> Unit
) {
    var menuCategoriaAbierto by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Editar Tienda",
                fontWeight = FontWeight.Bold,
                color = TextoOscuro
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(space = 10.dp)) {
                CampoAdmin(
                    valor = estado.nombreTiendaEdit,
                    etiqueta = "Nombre de Tienda",
                    error = estado.errorNombreTiendaEdit,
                    onCambio = onNombreChange
                )

                Text(
                    text = "Categoría",
                    fontSize = 12.sp,
                    color = TextoSuave
                )
                ExposedDropdownMenuBox(
                    expanded = menuCategoriaAbierto,
                    onExpandedChange = { menuCategoriaAbierto = it }
                ) {
                    OutlinedTextField(
                        value = estado.categoriaTiendaEdit,
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = menuCategoriaAbierto) },
                        modifier = Modifier.menuAnchor(type = MenuAnchorType.PrimaryNotEditable, enabled = true).fillMaxWidth(),
                        shape = RoundedCornerShape(size = 8.dp),
                        colors = coloresCampoSelect()
                    )
                    ExposedDropdownMenu(
                        expanded = menuCategoriaAbierto,
                        onDismissRequest = { menuCategoriaAbierto = false }
                    ) {
                        estado.categoriasDisponibles.forEach { cat ->
                            DropdownMenuItem(
                                text = { Text(text = cat) },
                                onClick = {
                                    onCategoriaChange(cat)
                                    menuCategoriaAbierto = false
                                }
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Tiene Probadores", color = TextoOscuro)
                    Switch(
                        checked = estado.tieneProbadoresTiendaEdit,
                        onCheckedChange = onTieneProbadoresChange,
                        colors = SwitchDefaults.colors(checkedThumbColor = Blanco, checkedTrackColor = VerdeBoton)
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onGuardar,
                colors = ButtonDefaults.buttonColors(containerColor = VerdeBoton)
            ) {
                Text(text = "Guardar", color = Blanco)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(text = "Cancelar", color = TextoSuave)
            }
        },
        containerColor = Blanco
    )
}

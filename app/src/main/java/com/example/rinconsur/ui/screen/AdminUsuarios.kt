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


@Composable
internal fun TabCrearUsuarios(
    estado: AdminUiState,
    viewModel: AdminViewModel
) {
    val altoBoton = dimensionResource(id = R.dimen.alto_boton)

    Column(verticalArrangement = Arrangement.spacedBy(space = 12.dp)) {
        CampoAdmin(
            valor = estado.nombreWorker,
            etiqueta = stringResource(id = R.string.nombre_trabajador),
            error = estado.errorNombreWorker,
            onCambio = viewModel::onNombreWorkerChange
        )

        CampoAdmin(
            valor = estado.apellidoWorker,
            etiqueta = stringResource(id = R.string.apellido_trabajador),
            error = estado.errorApellidoWorker,
            onCambio = viewModel::onApellidoWorkerChange
        )

        CampoAdmin(
            valor = estado.usuarioWorker,
            etiqueta = stringResource(id = R.string.usuario),
            error = estado.errorUsuarioWorker,
            onCambio = viewModel::onUsuarioWorkerChange,
            pista = if (!estado.usuarioEditadoManualmente && estado.usuarioWorker.isNotBlank()) {
                "Autogenerado con 2 primeras letras del nombre + apellido"
            } else {
                null
            }
        )

        CampoAdmin(
            valor = estado.claveWorker,
            etiqueta = stringResource(id = R.string.contrasena_provisoria),
            error = estado.errorClaveWorker,
            esClave = true,
            onCambio = viewModel::onClaveWorkerChange
        )

        if (estado.esSuperAdmin) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(weight = 1f)) {
                    Text(
                        text = stringResource(id = R.string.es_administrador),
                        fontWeight = FontWeight.SemiBold,
                        color = TextoOscuro
                    )
                    Text(
                        text = stringResource(id = R.string.es_administrador_desc),
                        fontSize = 12.sp,
                        color = TextoSuave
                    )
                }
                Switch(
                    checked = estado.esAdminWorker,
                    onCheckedChange = viewModel::onEsAdminWorkerChange,
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Blanco,
                        checkedTrackColor = VerdeBoton
                    )
                )
            }
        }

        Button(
            onClick = viewModel::crearTrabajador,
            modifier = Modifier
                .fillMaxWidth()
                .height(height = altoBoton),
            shape = RoundedCornerShape(percent = 50),
            colors = ButtonDefaults.buttonColors(
                containerColor = VerdeBoton,
                contentColor = Blanco
            )
        ) {
            Text(text = stringResource(id = R.string.crear_trabajador))
        }

        Text(
            text = stringResource(id = R.string.trabajadores_titulo),
            color = TextoOscuro,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(top = 12.dp)
        )

        CampoBusqueda(
            query = estado.busquedaWorker,
            placeholder = stringResource(id = R.string.buscar_trabajadores),
            onQueryChange = viewModel::onBusquedaWorkerChange
        )

        val lista = estado.trabajadoresFiltrados

        if (lista.isEmpty()) {
            Text(
                text = if (estado.busquedaWorker.isNotBlank()) {
                    stringResource(id = R.string.sin_busqueda_resultados)
                } else {
                    stringResource(id = R.string.sin_trabajadores)
                },
                color = TextoSuave,
                fontSize = 14.sp
            )
        } else {
            lista.forEach { trabajador ->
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
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(space = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (trabajador.nombre.isNotBlank() || trabajador.apellido.isNotBlank()) {
                                        "${trabajador.nombre} ${trabajador.apellido}".trim()
                                    } else {
                                        trabajador.usuario
                                    },
                                    fontWeight = FontWeight.Bold,
                                    color = TextoOscuro
                                )
                                if (trabajador.esAdminRol()) {
                                    Text(
                                        text = stringResource(id = R.string.rol_admin_badge),
                                        fontSize = 11.sp,
                                        color = VerdeBoton,
                                        fontWeight = FontWeight.Bold
                                    )
                                } else {
                                    Text(
                                        text = stringResource(id = R.string.rol_trabajador_badge),
                                        fontSize = 11.sp,
                                        color = TextoSuave,
                                        fontWeight = FontWeight.Normal
                                    )
                                }
                                if (trabajador.claveProvisoria) {
                                    Text(
                                        text = stringResource(id = R.string.clave_provisoria_badge),
                                        fontSize = 11.sp,
                                        color = MaterialTheme.colorScheme.error,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(height = 2.dp))
                            Text(
                                text = "Usuario: ${trabajador.usuario}",
                                color = TextoSuave,
                                fontSize = 13.sp
                            )
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(onClick = { viewModel.onAbrirEditarTrabajador(trabajador) }) {
                                Icon(
                                    imageVector = Icons.Default.Edit,
                                    contentDescription = "Editar usuario",
                                    tint = VerdeBoton,
                                    modifier = Modifier.size(size = 20.dp)
                                )
                            }
                            if (trabajador.id > 0) {
                                IconButton(onClick = { viewModel.eliminarTrabajador(trabajador) }) {
                                    Icon(
                                        imageVector = Icons.Default.Delete,
                                        contentDescription = stringResource(id = R.string.eliminar_trabajador),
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
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun DialogoEditarTrabajador(
    estado: AdminUiState,
    onNombreChange: (String) -> Unit,
    onApellidoChange: (String) -> Unit,
    onUsuarioChange: (String) -> Unit,
    onClaveChange: (String) -> Unit,
    onTiendaChange: (String) -> Unit,
    onEsAdminChange: (Boolean) -> Unit,
    onGuardar: () -> Unit,
    onDismiss: () -> Unit
) {
    var menuTiendaAbierto by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Editar Usuario",
                fontWeight = FontWeight.Bold,
                color = TextoOscuro
            )
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(space = 10.dp),
                modifier = Modifier.verticalScroll(rememberScrollState())
            ) {
                CampoAdmin(
                    valor = estado.nombreEdit,
                    etiqueta = "Nombre",
                    error = estado.errorNombreEdit,
                    onCambio = onNombreChange
                )
                CampoAdmin(
                    valor = estado.apellidoEdit,
                    etiqueta = "Apellido",
                    error = estado.errorApellidoEdit,
                    onCambio = onApellidoChange
                )
                CampoAdmin(
                    valor = estado.usuarioEdit,
                    etiqueta = "Usuario",
                    error = estado.errorUsuarioEdit,
                    onCambio = onUsuarioChange
                )
                CampoAdmin(
                    valor = estado.claveEdit,
                    etiqueta = "Contraseña",
                    error = estado.errorClaveEdit,
                    esClave = true,
                    onCambio = onClaveChange
                )

                Text(
                    text = "Tienda",
                    fontSize = 12.sp,
                    color = TextoSuave,
                    modifier = Modifier.padding(top = 4.dp)
                )
                ExposedDropdownMenuBox(
                    expanded = menuTiendaAbierto,
                    onExpandedChange = { menuTiendaAbierto = it }
                ) {
                    OutlinedTextField(
                        value = estado.tiendaEdit.ifBlank { "Seleccionar Tienda" },
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = menuTiendaAbierto) },
                        modifier = Modifier.menuAnchor(type = MenuAnchorType.PrimaryNotEditable, enabled = true).fillMaxWidth(),
                        shape = RoundedCornerShape(size = 8.dp),
                        colors = coloresCampoSelect()
                    )
                    ExposedDropdownMenu(
                        expanded = menuTiendaAbierto,
                        onDismissRequest = { menuTiendaAbierto = false }
                    ) {
                        estado.tiendas.forEach { tienda ->
                            DropdownMenuItem(
                                text = { Text(text = tienda.nombre) },
                                onClick = {
                                    onTiendaChange(tienda.nombre)
                                    menuTiendaAbierto = false
                                }
                            )
                        }
                    }
                }

                if (estado.esSuperAdmin) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "Es Administrador", color = TextoOscuro)
                        Switch(
                            checked = estado.esAdminEdit,
                            onCheckedChange = onEsAdminChange,
                            colors = SwitchDefaults.colors(checkedThumbColor = Blanco, checkedTrackColor = VerdeBoton)
                        )
                    }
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

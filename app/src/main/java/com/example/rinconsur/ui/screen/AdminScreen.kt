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
fun AdminScreen(
    viewModel: AdminViewModel,
    onCerrarSesion: () -> Unit
) {
    val estado by viewModel.estado.collectAsState()
    val padding = dimensionResource(id = R.dimen.padding_pantalla)

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(state = rememberScrollState())
                .padding(horizontal = padding, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(space = 16.dp)
        ) {
            Text(
                text = stringResource(id = R.string.admin_titulo),
                style = MaterialTheme.typography.headlineMedium,
                color = TextoOscuro,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            )

            TabRow(
                selectedTabIndex = estado.tabActual.ordinal,
                containerColor = Blanco,
                contentColor = TextoOscuro,
                indicator = { tabPositions ->
                    if (estado.tabActual.ordinal < tabPositions.size) {
                        TabRowDefaults.SecondaryIndicator(
                            Modifier.tabIndicatorOffset(tabPositions[estado.tabActual.ordinal]),
                            color = VerdeBoton
                        )
                    }
                }
            ) {
                Tab(
                    selected = estado.tabActual == AdminTab.USUARIOS,
                    onClick = { viewModel.onTabChange(tab = AdminTab.USUARIOS) },
                    text = {
                        Text(
                            text = stringResource(id = R.string.tab_crear_usuarios),
                            fontWeight = if (estado.tabActual == AdminTab.USUARIOS) FontWeight.Bold else FontWeight.Normal,
                            color = if (estado.tabActual == AdminTab.USUARIOS) TextoOscuro else TextoSuave,
                            fontSize = 13.sp
                        )
                    }
                )
                Tab(
                    selected = estado.tabActual == AdminTab.TIENDAS,
                    onClick = { viewModel.onTabChange(tab = AdminTab.TIENDAS) },
                    text = {
                        Text(
                            text = stringResource(id = R.string.tab_agregar_tiendas),
                            fontWeight = if (estado.tabActual == AdminTab.TIENDAS) FontWeight.Bold else FontWeight.Normal,
                            color = if (estado.tabActual == AdminTab.TIENDAS) TextoOscuro else TextoSuave,
                            fontSize = 13.sp
                        )
                    }
                )
                Tab(
                    selected = estado.tabActual == AdminTab.INFORMES,
                    onClick = { viewModel.onTabChange(tab = AdminTab.INFORMES) },
                    text = {
                        Text(
                            text = stringResource(id = R.string.tab_informes),
                            fontWeight = if (estado.tabActual == AdminTab.INFORMES) FontWeight.Bold else FontWeight.Normal,
                            color = if (estado.tabActual == AdminTab.INFORMES) TextoOscuro else TextoSuave,
                            fontSize = 13.sp
                        )
                    }
                )
            }

            when (estado.tabActual) {
                AdminTab.USUARIOS -> TabCrearUsuarios(estado = estado, viewModel = viewModel)
                AdminTab.TIENDAS -> TabAgregarTiendas(estado = estado, viewModel = viewModel)
                AdminTab.INFORMES -> TabInformes(estado = estado, viewModel = viewModel)
            }

            Spacer(modifier = Modifier.height(height = 12.dp))

            TextButton(
                onClick = onCerrarSesion,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = stringResource(id = R.string.cerrar_sesion), color = TextoSuave)
            }
        }
        AvisosAdmin(estado = estado, viewModel = viewModel)

        if (estado.trabajadorAEditar != null) {
            DialogoEditarTrabajador(
                estado = estado,
                onNombreChange = viewModel::onNombreEditChange,
                onApellidoChange = viewModel::onApellidoEditChange,
                onUsuarioChange = viewModel::onUsuarioEditChange,
                onClaveChange = viewModel::onClaveEditChange,
                onTiendaChange = viewModel::onTiendaEditChange,
                onEsAdminChange = viewModel::onEsAdminEditChange,
                onGuardar = viewModel::guardarEdicionTrabajador,
                onDismiss = viewModel::onCerrarEditarTrabajador
            )
        }

        if (estado.tiendaAEditar != null) {
            DialogoEditarTienda(
                estado = estado,
                onNombreChange = viewModel::onNombreTiendaEditChange,
                onCategoriaChange = viewModel::onCategoriaTiendaEditChange,
                onTieneProbadoresChange = viewModel::onTieneProbadoresTiendaEditChange,
                onGuardar = viewModel::guardarEdicionTienda,
                onDismiss = viewModel::onCerrarEditarTienda
            )
        }
    }
}

@Composable
private fun AvisosAdmin(
    estado: AdminUiState,
    viewModel: AdminViewModel
) {
    when (estado.aviso) {
        AvisoAdmin.USUARIO_AGREGADO -> DialogoAceptar(
            texto = stringResource(id = R.string.usuario_agregado),
            onAceptar = viewModel::cerrarAviso
        )
        AvisoAdmin.TIENDA_CREADA -> DialogoAceptar(
            texto = stringResource(id = R.string.tienda_creada),
            onAceptar = viewModel::cerrarAviso
        )
        AvisoAdmin.USUARIO_ELIMINADO -> DialogoAceptar(
            texto = stringResource(id = R.string.usuario_eliminado),
            onAceptar = viewModel::cerrarAviso
        )
        AvisoAdmin.TIENDA_ELIMINADA -> DialogoAceptar(
            texto = stringResource(id = R.string.tienda_eliminada),
            onAceptar = viewModel::cerrarAviso
        )
        AvisoAdmin.CONFIRMAR_ELIMINAR_USUARIO -> AlertDialog(
            onDismissRequest = {},
            text = {
                Text(
                    text = stringResource(id = R.string.confirmar_eliminar_usuario),
                    color = TextoOscuro
                )
            },
            confirmButton = {
                TextButton(onClick = viewModel::confirmarEliminarTrabajador) {
                    Text(text = stringResource(id = R.string.eliminar))
                }
            },
            dismissButton = {
                TextButton(onClick = viewModel::cancelarEliminarTrabajador) {
                    Text(text = stringResource(id = R.string.cancelar))
                }
            }
        )
        AvisoAdmin.CONFIRMAR_ELIMINAR_TIENDA -> AlertDialog(
            onDismissRequest = {},
            text = {
                Text(
                    text = stringResource(id = R.string.confirmar_eliminar_tienda),
                    color = TextoOscuro
                )
            },
            confirmButton = {
                TextButton(onClick = viewModel::confirmarEliminarTienda) {
                    Text(text = stringResource(id = R.string.eliminar))
                }
            },
            dismissButton = {
                TextButton(onClick = viewModel::cancelarEliminarTienda) {
                    Text(text = stringResource(id = R.string.cancelar))
                }
            }
        )
        null -> Unit
    }
}

@Composable
private fun DialogoAceptar(
    texto: String,
    onAceptar: () -> Unit
) {
    AlertDialog(
        onDismissRequest = {},
        text = {
            Text(
                text = texto,
                color = TextoOscuro
            )
        },
        confirmButton = {
            TextButton(onClick = onAceptar) {
                Text(text = stringResource(id = R.string.aceptar))
            }
        }
    )
}

@Composable
private fun TabCrearUsuarios(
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
private fun TabAgregarTiendas(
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
private fun TabInformes(
    estado: AdminUiState,
    viewModel: AdminViewModel
) {
    var subTabInformes by remember { mutableStateOf(value = 0) } // 0 = Turnos, 1 = Tiempo Real, 2 = Conteo
    var menuTiendaGlobalAbierto by remember { mutableStateOf(value = false) }

    Column(verticalArrangement = Arrangement.spacedBy(space = 12.dp)) {
        // Selector Global de Tienda
        Column {
            Text(
                text = stringResource(id = R.string.filtro_tienda),
                fontSize = 12.sp,
                color = TextoSuave
            )
            ExposedDropdownMenuBox(
                expanded = menuTiendaGlobalAbierto,
                onExpandedChange = { menuTiendaGlobalAbierto = it }
            ) {
                OutlinedTextField(
                    value = estado.filtroTiendaInforme,
                    onValueChange = {},
                    readOnly = true,
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = menuTiendaGlobalAbierto) },
                    modifier = Modifier.menuAnchor(type = MenuAnchorType.PrimaryNotEditable, enabled = true).fillMaxWidth(),
                    shape = RoundedCornerShape(size = 8.dp),
                    colors = coloresCampoSelect()
                )
                ExposedDropdownMenu(
                    expanded = menuTiendaGlobalAbierto,
                    onDismissRequest = { menuTiendaGlobalAbierto = false }
                ) {
                    estado.opcionesTiendasFiltro.forEach { opción ->
                        DropdownMenuItem(
                            text = { Text(text = opción) },
                            onClick = {
                                viewModel.onFiltroTiendaInformeChange(valor = opción)
                                menuTiendaGlobalAbierto = false
                            }
                        )
                    }
                }
            }
        }

        // Selector de 3 Pestañas Internas
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Button(
                onClick = { subTabInformes = 0 },
                modifier = Modifier.weight(weight = 1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (subTabInformes == 0) VerdeBoton else Blanco,
                    contentColor = if (subTabInformes == 0) Blanco else TextoOscuro
                ),
                border = if (subTabInformes == 0) null else BorderStroke(width = 1.dp, color = BordeSuave),
                shape = RoundedCornerShape(percent = 50)
            ) {
                Text(text = "Turnos", fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
            Button(
                onClick = { subTabInformes = 1 },
                modifier = Modifier.weight(weight = 1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (subTabInformes == 1) VerdeBoton else Blanco,
                    contentColor = if (subTabInformes == 1) Blanco else TextoOscuro
                ),
                border = if (subTabInformes == 1) null else BorderStroke(width = 1.dp, color = BordeSuave),
                shape = RoundedCornerShape(percent = 50)
            ) {
                Text(text = "Tiempo Real", fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
            Button(
                onClick = { subTabInformes = 2 },
                modifier = Modifier.weight(weight = 1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (subTabInformes == 2) VerdeBoton else Blanco,
                    contentColor = if (subTabInformes == 2) Blanco else TextoOscuro
                ),
                border = if (subTabInformes == 2) null else BorderStroke(width = 1.dp, color = BordeSuave),
                shape = RoundedCornerShape(percent = 50)
            ) {
                Text(text = "Conteo", fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
        }

        when (subTabInformes) {
            0 -> TabInformesTurnos(estado = estado, viewModel = viewModel)
            1 -> TabTiempoReal(estado = estado)
            2 -> TabConteoProbadores(estado = estado)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TabInformesTurnos(
    estado: AdminUiState,
    viewModel: AdminViewModel
) {
    var menuTrabajadorAbierto by remember { mutableStateOf(value = false) }
    var menuFechaAbierto by remember { mutableStateOf(value = false) }
    var menuVentanaAbierto by remember { mutableStateOf(value = false) }

    Column(verticalArrangement = Arrangement.spacedBy(space = 12.dp)) {
        Text(
            text = "Filtros de Búsqueda",
            style = MaterialTheme.typography.titleMedium,
            color = TextoOscuro
        )

        // Filtro Trabajador (la tienda ya está global arriba)
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = stringResource(id = R.string.filtro_trabajador),
                fontSize = 12.sp,
                color = TextoSuave
            )
            ExposedDropdownMenuBox(
                expanded = menuTrabajadorAbierto,
                onExpandedChange = { menuTrabajadorAbierto = it }
            ) {
                OutlinedTextField(
                    value = estado.filtroTrabajadorInforme,
                    onValueChange = {},
                    readOnly = true,
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = menuTrabajadorAbierto) },
                    modifier = Modifier.menuAnchor(type = MenuAnchorType.PrimaryNotEditable, enabled = true).fillMaxWidth(),
                    shape = RoundedCornerShape(size = 8.dp),
                    colors = coloresCampoSelect()
                )
                ExposedDropdownMenu(
                    expanded = menuTrabajadorAbierto,
                    onDismissRequest = { menuTrabajadorAbierto = false }
                ) {
                    estado.opcionesTrabajadoresFiltro.forEach { opción ->
                        DropdownMenuItem(
                            text = { Text(text = opción) },
                            onClick = {
                                viewModel.onFiltroTrabajadorInformeChange(valor = opción)
                                menuTrabajadorAbierto = false
                            }
                        )
                    }
                }
            }
        }

        // Filtro Fecha & Ventana Horaria
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(space = 8.dp)
        ) {
            Column(modifier = Modifier.weight(weight = 1f)) {
                Text(
                    text = stringResource(id = R.string.filtro_rango_fecha),
                    fontSize = 12.sp,
                    color = TextoSuave
                )
                ExposedDropdownMenuBox(
                    expanded = menuFechaAbierto,
                    onExpandedChange = { menuFechaAbierto = it }
                ) {
                    OutlinedTextField(
                        value = textoRango(rango = estado.filtroRangoFecha),
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = menuFechaAbierto) },
                        modifier = Modifier.menuAnchor(type = MenuAnchorType.PrimaryNotEditable, enabled = true).fillMaxWidth(),
                        shape = RoundedCornerShape(size = 8.dp),
                        colors = coloresCampoSelect()
                    )
                    ExposedDropdownMenu(
                        expanded = menuFechaAbierto,
                        onDismissRequest = { menuFechaAbierto = false }
                    ) {
                        RangoFechaFiltro.values().forEach { rango ->
                            DropdownMenuItem(
                                text = { Text(text = textoRango(rango = rango)) },
                                onClick = {
                                    viewModel.onFiltroRangoFechaChange(rango = rango)
                                    menuFechaAbierto = false
                                }
                            )
                        }
                    }
                }
            }

            Column(modifier = Modifier.weight(weight = 1f)) {
                Text(
                    text = stringResource(id = R.string.filtro_ventana_horaria),
                    fontSize = 12.sp,
                    color = TextoSuave
                )
                ExposedDropdownMenuBox(
                    expanded = menuVentanaAbierto,
                    onExpandedChange = { menuVentanaAbierto = it }
                ) {
                    OutlinedTextField(
                        value = textoVentana(ventana = estado.filtroVentanaHoraria),
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = menuVentanaAbierto) },
                        modifier = Modifier.menuAnchor(type = MenuAnchorType.PrimaryNotEditable, enabled = true).fillMaxWidth(),
                        shape = RoundedCornerShape(size = 8.dp),
                        colors = coloresCampoSelect()
                    )
                    ExposedDropdownMenu(
                        expanded = menuVentanaAbierto,
                        onDismissRequest = { menuVentanaAbierto = false }
                    ) {
                        VentanaHorariaFiltro.values().forEach { ventana ->
                            DropdownMenuItem(
                                text = { Text(text = textoVentana(ventana = ventana)) },
                                onClick = {
                                    viewModel.onFiltroVentanaHorariaChange(ventana = ventana)
                                    menuVentanaAbierto = false
                                }
                            )
                        }
                    }
                }
            }
        }

        // Resumen Totales
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(size = 16.dp),
            colors = CardDefaults.cardColors(containerColor = Blanco),
            border = BorderStroke(width = 1.dp, color = BordeSuave)
        ) {
            Column(modifier = Modifier.padding(all = 16.dp)) {
                Text(
                    text = stringResource(id = R.string.totales_filtrados),
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = TextoOscuro,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    ItemMetricaTotal(
                        titulo = stringResource(id = R.string.total_personas),
                        valor = estado.totalPersonasFiltrado.toString()
                    )
                    ItemMetricaTotal(
                        titulo = stringResource(id = R.string.total_probadores_usados),
                        valor = estado.totalUsadosFiltrado.toString()
                    )
                    ItemMetricaTotal(
                        titulo = stringResource(id = R.string.total_excesos),
                        valor = estado.totalExcesosFiltrado.toString()
                    )
                }
            }
        }

        val lista = estado.informesFiltrados
        var informeSeleccionado by remember { mutableStateOf<InformeDto?>(null) }

        if (lista.isEmpty()) {
            Text(
                text = if (estado.informes.isEmpty()) {
                    stringResource(id = R.string.sin_informes_registrados)
                } else {
                    stringResource(id = R.string.sin_informes_filtrados)
                },
                color = TextoSuave,
                fontSize = 14.sp,
                modifier = Modifier.padding(top = 8.dp)
            )
        } else {
            lista.forEach { informe ->
                TarjetaInformeAdmin(
                    informe = informe,
                    onClick = { informeSeleccionado = informe }
                )
            }
        }

        informeSeleccionado?.let { informe ->
            DialogoDetalleInforme(
                informe = informe,
                todosLosInformes = estado.informes,
                usosProbadores = estado.usosProbadores,
                onDismiss = { informeSeleccionado = null }
            )
        }
    }
}

@Composable
private fun TabTiempoReal(estado: AdminUiState) {
    val usosFiltrados = if (estado.filtroTiendaInforme == "Todas") {
        estado.usosProbadores
    } else {
        estado.usosProbadores.filter { it.tienda.equals(estado.filtroTiendaInforme, ignoreCase = true) }
    }

    Column(verticalArrangement = Arrangement.spacedBy(space = 12.dp)) {
        Text(
            text = "Historial de Uso de Probadores (Tiempo Real)",
            style = MaterialTheme.typography.titleMedium,
            color = TextoOscuro,
            fontWeight = FontWeight.Bold
        )

        if (usosFiltrados.isEmpty()) {
            Text(
                text = "Aún no hay registros de probadores liberados para esta tienda.",
                color = TextoSuave,
                fontSize = 14.sp
            )
        } else {
            usosFiltrados.forEach { uso ->
                TarjetaUsoProbador(uso = uso)
            }
        }
    }
}

@Composable
private fun TabConteoProbadores(estado: AdminUiState) {
    Column(verticalArrangement = Arrangement.spacedBy(space = 12.dp)) {
        Text(
            text = "Conteo de Usos por Probador (por Tienda)",
            style = MaterialTheme.typography.titleMedium,
            color = TextoOscuro,
            fontWeight = FontWeight.Bold
        )

        if (estado.usosAgrupadosPorProbador.isEmpty()) {
            Text(
                text = "Aún no hay registros de probadores para contar.",
                color = TextoSuave,
                fontSize = 14.sp
            )
        } else {
            estado.usosAgrupadosPorProbador.forEach { agrupado ->
                TarjetaUsoAgrupado(agrupado = agrupado)
            }
        }
    }
}

@Composable
private fun TarjetaUsoAgrupado(agrupado: UsoProbadorAgrupado) {
    val tiempoPromedioTexto = formatoTiempo(agrupado.tiempoPromedioMillis)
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
            Column {
                Text(
                    text = "Probador #${agrupado.numeroProbador}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = TextoOscuro
                )
                Text(
                    text = "Tienda: ${agrupado.tienda}",
                    fontSize = 12.sp,
                    color = VerdeBoton,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "${agrupado.cantidadUsos} usos",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = VerdeBoton
                )
                Text(
                    text = "Promedio: $tiempoPromedioTexto",
                    fontSize = 11.sp,
                    color = TextoSuave
                )
            }
        }
    }
}

@Composable
private fun ItemMetricaTotal(titulo: String, valor: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = valor, fontWeight = FontWeight.Bold, fontSize = 20.sp, color = VerdeBoton)
        Text(text = titulo, fontSize = 11.sp, color = TextoSuave, textAlign = TextAlign.Center)
    }
}

@Composable
private fun TarjetaInformeAdmin(informe: InformeDto, onClick: () -> Unit) {
    val formatoFecha = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
    val fechaTexto = formatoFecha.format(Date(informe.fechaMillis))

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(size = 14.dp),
        colors = CardDefaults.cardColors(containerColor = Blanco),
        border = BorderStroke(width = 1.dp, color = BordeSuave)
    ) {
        Column(modifier = Modifier.padding(all = 14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = fechaTexto,
                    fontSize = 12.sp,
                    color = TextoSuave,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "${informe.tienda} - ${informe.seccion}",
                    fontSize = 11.sp,
                    color = VerdeBoton,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(height = 6.dp))
            Text(
                text = "Trabajador: ${informe.nombreTrabajador.ifBlank { informe.usuario }}",
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = TextoOscuro
            )
            Spacer(modifier = Modifier.height(height = 8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Personas: ${informe.personasIngresaron}",
                    fontSize = 13.sp,
                    color = TextoOscuro
                )
                Text(
                    text = "Usados: ${informe.probadoresUsados}",
                    fontSize = 13.sp,
                    color = TextoOscuro
                )
                Text(
                    text = "Excesos: ${informe.excesosTiempo}",
                    fontSize = 13.sp,
                    color = if (informe.excesosTiempo > 0) MaterialTheme.colorScheme.error else TextoOscuro
                )
            }
        }
    }
}

@Composable
private fun textoRango(rango: RangoFechaFiltro): String = when (rango) {
    RangoFechaFiltro.TODOS -> stringResource(id = R.string.opcion_todos)
    RangoFechaFiltro.HOY -> stringResource(id = R.string.rango_hoy)
    RangoFechaFiltro.ULTIMOS_7_DIAS -> stringResource(id = R.string.rango_ultimos_7)
    RangoFechaFiltro.ULTIMOS_30_DIAS -> stringResource(id = R.string.rango_ultimos_30)
}

@Composable
private fun textoVentana(ventana: VentanaHorariaFiltro): String = when (ventana) {
    VentanaHorariaFiltro.TODO_EL_DIA -> stringResource(id = R.string.ventana_todo_dia)
    VentanaHorariaFiltro.MANANA_08_14 -> stringResource(id = R.string.ventana_manana)
    VentanaHorariaFiltro.TARDE_14_20 -> stringResource(id = R.string.ventana_tarde)
    VentanaHorariaFiltro.NOCHE_20_08 -> stringResource(id = R.string.ventana_noche)
}

@Composable
private fun coloresCampoSelect() = OutlinedTextFieldDefaults.colors(
    focusedContainerColor = Blanco,
    unfocusedContainerColor = Blanco,
    focusedTextColor = TextoOscuro,
    unfocusedTextColor = TextoOscuro,
    focusedBorderColor = TextoOscuro,
    unfocusedBorderColor = BordeSuave,
    focusedTrailingIconColor = TextoOscuro,
    unfocusedTrailingIconColor = TextoOscuro
)

@Composable
private fun CampoBusqueda(
    query: String,
    placeholder: String,
    onQueryChange: (String) -> Unit
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        placeholder = { Text(text = placeholder) },
        singleLine = true,
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = placeholder,
                tint = TextoSuave,
                modifier = Modifier.size(size = 20.dp)
            )
        },
        trailingIcon = {
            if (query.isNotBlank()) {
                IconButton(onClick = { onQueryChange("") }) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = stringResource(id = R.string.limpiar_busqueda),
                        tint = TextoSuave,
                        modifier = Modifier.size(size = 18.dp)
                    )
                }
            }
        },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(size = 10.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Blanco,
            unfocusedContainerColor = Blanco,
            focusedBorderColor = TextoOscuro,
            unfocusedBorderColor = BordeSuave,
            cursorColor = TextoOscuro,
            focusedTextColor = TextoOscuro,
            unfocusedTextColor = TextoOscuro
        )
    )
}

@Composable
private fun CampoAdmin(
    valor: String,
    etiqueta: String,
    error: String?,
    onCambio: (String) -> Unit,
    esClave: Boolean = false,
    pista: String? = null
) {
    OutlinedTextField(
        value = valor,
        onValueChange = onCambio,
        label = { Text(text = etiqueta) },
        singleLine = true,
        isError = error != null,
        supportingText = {
            if (error != null) {
                Text(text = error, color = MaterialTheme.colorScheme.error)
            } else if (pista != null) {
                Text(text = pista, color = TextoSuave, fontSize = 11.sp)
            }
        },
        visualTransformation = if (esClave) {
            PasswordVisualTransformation()
        } else {
            VisualTransformation.None
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = if (esClave) KeyboardType.Password else KeyboardType.Text
        ),
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(size = 10.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = TextoOscuro,
            unfocusedBorderColor = TextoOscuro.copy(alpha = 0.35f),
            focusedLabelColor = TextoOscuro,
            unfocusedLabelColor = TextoSuave,
            cursorColor = TextoOscuro,
            focusedTextColor = TextoOscuro,
            unfocusedTextColor = TextoOscuro
        )
    )
}

@Composable
private fun TarjetaUsoProbador(uso: UsoProbadorDto) {
    val formatoFecha = SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault())
    val fechaTexto = formatoFecha.format(Date(uso.fechaMillis))
    val duracionTexto = formatoTiempo(uso.duracionMillis)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(size = 14.dp),
        colors = CardDefaults.cardColors(containerColor = Blanco),
        border = BorderStroke(width = 1.dp, color = BordeSuave)
    ) {
        Column(modifier = Modifier.padding(all = 14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Probador #${uso.numeroProbador}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = TextoOscuro
                )
                Text(
                    text = fechaTexto,
                    fontSize = 12.sp,
                    color = TextoSuave
                )
            }
            Spacer(modifier = Modifier.height(height = 6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Prendas: ${uso.prendas}",
                    fontSize = 13.sp,
                    color = TextoOscuro
                )
                Text(
                    text = "Tiempo: $duracionTexto",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (uso.sePasoTiempo) MaterialTheme.colorScheme.error else VerdeBoton
                )
                Text(
                    text = if (uso.sePasoTiempo) "Exceso" else "A tiempo",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (uso.sePasoTiempo) MaterialTheme.colorScheme.error else VerdeBoton
                )
            }
            Spacer(modifier = Modifier.height(height = 4.dp))
            Text(
                text = "Usuario: ${uso.usuario} | ${uso.tienda} (${uso.seccion})",
                fontSize = 11.sp,
                color = TextoSuave
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DialogoEditarTrabajador(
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DialogoEditarTienda(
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

private fun obtenerUsosDelInforme(
    informe: InformeDto,
    todosLosInformes: List<InformeDto>,
    usosProbadores: List<UsoProbadorDto>
): List<UsoProbadorDto> {
    val informesAnteriores = todosLosInformes.filter { inf ->
        inf.id != informe.id &&
                inf.usuario.equals(informe.usuario, ignoreCase = true) &&
                inf.tienda.equals(informe.tienda, ignoreCase = true) &&
                inf.fechaMillis < informe.fechaMillis
    }
    val inicioTurnoMillis = informesAnteriores.maxOfOrNull { it.fechaMillis } ?: (informe.fechaMillis - 24 * 60 * 60 * 1000L)

    val usosRango = usosProbadores.filter { uso ->
        uso.tienda.equals(informe.tienda, ignoreCase = true) &&
                uso.usuario.equals(informe.usuario, ignoreCase = true) &&
                uso.fechaMillis <= informe.fechaMillis &&
                uso.fechaMillis > inicioTurnoMillis
    }.sortedByDescending { it.fechaMillis }

    val usosFinales = if (usosRango.isNotEmpty()) {
        usosRango
    } else {
        usosProbadores.filter { uso ->
            uso.tienda.equals(informe.tienda, ignoreCase = true) &&
                    uso.fechaMillis <= informe.fechaMillis &&
                    uso.fechaMillis > inicioTurnoMillis
        }.sortedByDescending { it.fechaMillis }
    }

    return usosFinales.take(informe.probadoresUsados)
}

@Composable
private fun DialogoDetalleInforme(
    informe: InformeDto,
    todosLosInformes: List<InformeDto>,
    usosProbadores: List<UsoProbadorDto>,
    onDismiss: () -> Unit
) {
    val formatoFecha = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
    val fechaTexto = formatoFecha.format(Date(informe.fechaMillis))

    val usosDelInforme = obtenerUsosDelInforme(informe, todosLosInformes, usosProbadores)

    Dialog(onDismissRequest = onDismiss) {
        val radio = dimensionResource(id = R.dimen.radio_dialogo)
        val altoBoton = dimensionResource(id = R.dimen.alto_boton)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(size = radio),
            colors = CardDefaults.cardColors(containerColor = Blanco),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(all = 20.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(space = 10.dp)
            ) {
                Text(
                    text = "Detalle del Turno",
                    color = TextoOscuro,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = fechaTexto,
                    color = TextoSuave,
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(height = 4.dp))

                Card(
                    colors = CardDefaults.cardColors(containerColor = FondoClaro),
                    shape = RoundedCornerShape(size = 12.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(text = "Trabajador: ${informe.nombreTrabajador.ifBlank { informe.usuario }}", fontWeight = FontWeight.Bold, color = TextoOscuro, fontSize = 14.sp)
                        Text(text = "Tienda: ${informe.tienda}", color = VerdeBoton, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        Text(text = "Sección: ${informe.seccion}", color = TextoOscuro, fontSize = 13.sp)
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(text = "Personas: ${informe.personasIngresaron}", fontSize = 13.sp, color = TextoOscuro)
                            Text(text = "Usados: ${informe.probadoresUsados}", fontSize = 13.sp, color = TextoOscuro)
                            Text(text = "Excesos: ${informe.excesosTiempo}", fontSize = 13.sp, color = if (informe.excesosTiempo > 0) MaterialTheme.colorScheme.error else TextoOscuro)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(height = 4.dp))

                Text(
                    text = "Probadores Utilizados en el Turno",
                    style = MaterialTheme.typography.titleSmall,
                    color = TextoOscuro,
                    fontWeight = FontWeight.Bold
                )

                if (usosDelInforme.isEmpty()) {
                    Text(
                        text = "No hay registros detallados de probadores para este turno.",
                        color = TextoSuave,
                        fontSize = 13.sp
                    )
                } else {
                    usosDelInforme.forEach { uso ->
                        TarjetaUsoProbadorCompacta(uso = uso)
                    }
                }

                Spacer(modifier = Modifier.height(height = 8.dp))

                Button(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(height = altoBoton),
                    shape = RoundedCornerShape(percent = 50),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = VerdeBoton,
                        contentColor = Blanco
                    )
                ) {
                    Text(text = "Cerrar")
                }
            }
        }
    }
}

@Composable
private fun TarjetaUsoProbadorCompacta(uso: UsoProbadorDto) {
    val formatoHora = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
    val horaTexto = formatoHora.format(Date(uso.fechaMillis))
    val duracionTexto = formatoTiempo(uso.duracionMillis)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(size = 10.dp),
        colors = CardDefaults.cardColors(containerColor = Blanco),
        border = BorderStroke(width = 1.dp, color = BordeSuave)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Probador #${uso.numeroProbador}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = TextoOscuro
                )
                Text(
                    text = "Hora: $horaTexto | Prendas: ${uso.prendas}",
                    fontSize = 11.sp,
                    color = TextoSuave
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = duracionTexto,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (uso.sePasoTiempo) MaterialTheme.colorScheme.error else VerdeBoton
                )
                Text(
                    text = if (uso.sePasoTiempo) "Exceso" else "A tiempo",
                    fontSize = 10.sp,
                    color = if (uso.sePasoTiempo) MaterialTheme.colorScheme.error else TextoSuave
                )
            }
        }
    }
}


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

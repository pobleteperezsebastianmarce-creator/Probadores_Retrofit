package com.example.rinconsur

import com.example.rinconsur.model.Probador
import com.example.rinconsur.model.RelojTurno
import com.example.rinconsur.model.Validaciones
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ValidacionesTest {

    @Test
    fun campoVacio_devuelveElMensaje() {
        val mensaje = Validaciones.campoObligatorio("   ", "obligatorio")
        assertEquals("obligatorio", mensaje)
    }

    @Test
    fun campoConTexto_noDevuelveError() {
        val mensaje = Validaciones.campoObligatorio("falabella", "obligatorio")
        assertNull(mensaje)
    }

    @Test
    fun clavesDistintas_marcanElErrorDeConfirmacion() {
        val (nueva, confirmar) = Validaciones.clavesNuevas(
            nueva = "654321",
            confirmar = "123456",
            claveActual = "111111",
            obligatorio = "obligatorio",
            igualProvisoria = "igual",
            noCoinciden = "no coinciden"
        )
        assertNull(nueva)
        assertEquals("no coinciden", confirmar)
    }

    @Test
    fun reloj_marcaExcesoCuandoSuperaElLimite() {
        val ocupado = Probador(
            numero = 2,
            ocupado = true,
            inicioUsoMillis = 1_000L,
            alertaEnviada = false
        )
        val resultado = RelojTurno.evaluar(
            ahora = 11_000L,
            turnoActivo = true,
            probadores = listOf(ocupado),
            limiteMillis = 5_000L
        )
        assertEquals(1, resultado.excesosNuevos)
        assertEquals(true, resultado.probadores.first().enExceso)
    }

    @Test
    fun reloj_sinTurnoActivo_noMarcaExceso() {
        val ocupado = Probador(
            numero = 2,
            ocupado = true,
            inicioUsoMillis = 1_000L,
            alertaEnviada = false
        )
        val resultado = RelojTurno.evaluar(
            ahora = 11_000L,
            turnoActivo = false,
            probadores = listOf(ocupado),
            limiteMillis = 5_000L
        )
        assertEquals(0, resultado.excesosNuevos)
        assertEquals(false, resultado.probadores.first().enExceso)
    }
}

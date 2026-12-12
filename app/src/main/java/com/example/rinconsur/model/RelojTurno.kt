package com.example.rinconsur.model

data class ResultadoReloj(
    val probadores: List<Probador>,
    val excesosNuevos: Int,
    val excedidos: List<Pair<Int, Long>>
)

object RelojTurno {

    fun evaluar(
        ahora: Long,
        turnoActivo: Boolean,
        probadores: List<Probador>,
        limiteMillis: Long
    ): ResultadoReloj {
        if (!turnoActivo) {
            return ResultadoReloj(probadores, 0, emptyList())
        }
        var excesos = 0
        val excedidos = mutableListOf<Pair<Int, Long>>()
        val rooms = probadores.map { probador ->
            val inicio = probador.inicioUsoMillis
            if (probador.ocupado && inicio != null && !probador.alertaEnviada) {
                val transcurrido = ahora - inicio
                if (transcurrido >= limiteMillis) {
                    excesos += 1
                    excedidos += probador.numero to transcurrido
                    probador.copy(enExceso = true, alertaEnviada = true)
                } else {
                    probador
                }
            } else {
                probador
            }
        }
        return ResultadoReloj(rooms, excesos, excedidos)
    }
}

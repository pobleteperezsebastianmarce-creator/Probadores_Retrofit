package com.example.rinconsur.model

object Validaciones {

    fun campoObligatorio(valor: String, mensaje: String): String? =
        if (valor.isBlank()) mensaje else null

    fun clavesNuevas(
        nueva: String,
        confirmar: String,
        claveActual: String,
        obligatorio: String,
        igualProvisoria: String,
        noCoinciden: String
    ): Pair<String?, String?> {
        val errNueva = campoObligatorio(nueva, obligatorio)
        val errConfirmar = campoObligatorio(confirmar, obligatorio)
        if (errNueva != null || errConfirmar != null) {
            return errNueva to errConfirmar
        }
        if (nueva == claveActual) {
            return igualProvisoria to null
        }
        if (nueva != confirmar) {
            return null to noCoinciden
        }
        return null to null
    }
}

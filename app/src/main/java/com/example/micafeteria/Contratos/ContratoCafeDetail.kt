package com.example.micafeteria.Contratos

import com.example.micafeteria.Modelos.VariedadCafe

interface ContratoCafeDetail {
    interface Vista {
        fun mostrarDetallesCafe(cafe: VariedadCafe)
        fun mostrarTotal(total: String)
        fun mostrarError(mensaje: String)
        fun ocultarError()
    }

    interface Presentador {
        fun onViewCreated(cafeId: Int)
        fun onCantidadCambiada(cantidadTexto: String)
        fun onDestroy()
    }
}
package com.example.micafeteria.Contratos

interface ContratoCafeMain {
    interface Vista {
        fun mostrarNombresCafes(nombres: List<String>)
        fun navegarADetalles(cafeId: Int)
    }

    interface Presentador {
        fun onViewCreated()
        fun onCafeSeleccionado(posicion: Int)
        fun onVerDetallesClick()
        fun onDestroy()
    }
}
package com.example.micafeteria.Presentadores

import com.example.micafeteria.Contratos.ContratoCafeMain
import com.example.micafeteria.Modelos.CafeRepository
import com.example.micafeteria.Modelos.VariedadCafe

class CafeMainPresenter(val vista: ContratoCafeMain.Vista) : ContratoCafeMain.Presentador {

    val modelo = CafeRepository()
    private var cafes: List<VariedadCafe> = emptyList()
    private var cafeSeleccionadoId: Int? = null

    override fun onViewCreated() {
        cafes = modelo.obtenerVariedadesDeCafe()
        val nombres = cafes.map { it.nombre }
        vista.mostrarNombresCafes(nombres)

        if (cafes.isNotEmpty()) {
            cafeSeleccionadoId = cafes[0].id
        }
    }

    override fun onCafeSeleccionado(posicion: Int) {
        if (posicion in cafes.indices) {
            cafeSeleccionadoId = cafes[posicion].id
        }
    }

    override fun onVerDetallesClick() {
        cafeSeleccionadoId?.let { id ->
            vista.navegarADetalles(id)
        }
    }

    override fun onDestroy() {
        // No hay nada que limpiar
    }
}
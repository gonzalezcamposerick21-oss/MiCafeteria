package com.example.micafeteria.Presentadores

import com.example.micafeteria.Contratos.ContratoCafeDetail
import com.example.micafeteria.Modelos.CafeRepository
import com.example.micafeteria.Modelos.VariedadCafe

class CafeDetailPresenter(val vista: ContratoCafeDetail.Vista) : ContratoCafeDetail.Presentador {

    val modelo = CafeRepository()
    private var cafeActual: VariedadCafe? = null

    override fun onViewCreated(cafeId: Int) {
        cafeActual = modelo.obtenerCafePorId(cafeId)
        cafeActual?.let { cafe ->
            vista.mostrarDetallesCafe(cafe)
            vista.mostrarTotal("$0.00")
        }
    }

    override fun onCantidadCambiada(cantidadTexto: String) {
        val cafe = cafeActual ?: return

        if (cantidadTexto.isEmpty()) {
            vista.ocultarError()
            vista.mostrarTotal("$0.00")
            return
        }

        val cantidad = cantidadTexto.toIntOrNull() ?: 0

        if (cantidad > cafe.stock) {
            vista.mostrarError("Stock insuficiente. Máximo: ${cafe.stock}")
            vista.mostrarTotal("$0.00")
        } else if (cantidad < 0) {
            vista.mostrarError("La cantidad debe ser mayor a 0")
            vista.mostrarTotal("$0.00")
        } else {
            vista.ocultarError()
            val total = cantidad * cafe.precio
            vista.mostrarTotal(String.format("$%.2f", total))
        }
    }

    override fun onDestroy() {
        // No hay nada que limpiar
    }
}
package com.example.micafeteria.Vistas

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.micafeteria.Contratos.ContratoCafeDetail
import com.example.micafeteria.Modelos.VariedadCafe
import com.example.micafeteria.Presentadores.CafeDetailPresenter
import com.example.micafeteria.R

class DetailActivity : AppCompatActivity(), ContratoCafeDetail.Vista {

    companion object {
        const val EXTRA_CAFE_ID = "EXTRA_CAFE_ID"
    }

    lateinit var tvNombre: TextView
    lateinit var tvDescripcion: TextView
    lateinit var tvPrecio: TextView
    lateinit var tvStock: TextView
    lateinit var etCantidad: EditText
    lateinit var tvTotal: TextView
    lateinit var tvError: TextView
    lateinit var presentador: ContratoCafeDetail.Presentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Inicializar vistas
        tvNombre = findViewById(R.id.tvNombre)
        tvDescripcion = findViewById(R.id.tvDescripcion)
        tvPrecio = findViewById(R.id.tvPrecio)
        tvStock = findViewById(R.id.tvStock)
        etCantidad = findViewById(R.id.etCantidad)
        tvTotal = findViewById(R.id.tvTotal)
        tvError = findViewById(R.id.tvError)

        // Inicializar presentador
        presentador = CafeDetailPresenter(this)

        // Configurar listener para el EditText
        etCantidad.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                presentador.onCantidadCambiada(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        // Obtener el ID del café desde el Intent
        val cafeId = intent.getIntExtra(EXTRA_CAFE_ID, -1)
        if (cafeId != -1) {
            presentador.onViewCreated(cafeId)
        } else {
            // Si no se recibe un ID válido, mostrar error
            tvNombre.text = "Error"
            tvDescripcion.text = "No se pudo cargar el café"
        }
    }

    override fun mostrarDetallesCafe(cafe: VariedadCafe) {
        tvNombre.text = cafe.nombre
        tvDescripcion.text = cafe.descripcion
        tvPrecio.text = "Precio: $${String.format("%.2f", cafe.precio)}"
        tvStock.text = "Stock disponible: ${cafe.stock}"
    }

    override fun mostrarTotal(total: String) {
        tvTotal.text = "Total a Pagar: $total"
    }

    override fun mostrarError(mensaje: String) {
        tvError.text = mensaje
        tvError.visibility = View.VISIBLE
    }

    override fun ocultarError() {
        tvError.visibility = View.GONE
    }

    override fun onDestroy() {
        presentador.onDestroy()
        super.onDestroy()
    }
}
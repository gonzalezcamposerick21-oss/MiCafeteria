package com.example.micafeteria.Vistas

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import com.example.micafeteria.Contratos.ContratoCafeMain
import com.example.micafeteria.Presentadores.CafeMainPresenter
import com.example.micafeteria.R

class MainActivity : AppCompatActivity(), ContratoCafeMain.Vista {

    lateinit var spinnerCafes: Spinner
    lateinit var btnVerDetalles: Button
    lateinit var presentador: ContratoCafeMain.Presentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spinnerCafes = findViewById(R.id.spinnerCafes)
        btnVerDetalles = findViewById(R.id.btnVerDetalles)

        presentador = CafeMainPresenter(this)

        btnVerDetalles.setOnClickListener {
            presentador.onVerDetallesClick()
        }

        presentador.onViewCreated()
    }

    override fun mostrarNombresCafes(nombres: List<String>) {
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            nombres
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCafes.adapter = adapter

        spinnerCafes.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                presentador.onCafeSeleccionado(position)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                // No hacer nada
            }
        }
    }

    override fun navegarADetalles(cafeId: Int) {
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra(DetailActivity.EXTRA_CAFE_ID, cafeId)
        startActivity(intent)
    }

    override fun onDestroy() {
        presentador.onDestroy()
        super.onDestroy()
    }
}
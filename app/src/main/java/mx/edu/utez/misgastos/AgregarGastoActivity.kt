package mx.edu.utez.misgastos

import android.app.Activity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast

class AgregarGastoActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar)

        val edtDescripcion = findViewById<EditText>(R.id.edtDescripcion)
        val edtMonto = findViewById<EditText>(R.id.edtMonto)
        val spnCategoria = findViewById<Spinner>(R.id.spnCategoria)

        spnCategoria.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, Gastos.categorias)

        findViewById<Button>(R.id.btnGuardar).setOnClickListener {
            val descripcion = edtDescripcion.text.toString().trim()
            val monto = edtMonto.text.toString().toDoubleOrNull()

            if (descripcion.isEmpty() || monto == null || monto <= 0) {
                Toast.makeText(this, R.string.datos_invalidos, Toast.LENGTH_SHORT).show()
            } else {
                Gastos.agregar(descripcion, monto, spnCategoria.selectedItem.toString())
                Gastos.guardar(this)
                finish()
            }
        }

        findViewById<Button>(R.id.btnCancelar).setOnClickListener { finish() }
    }
}

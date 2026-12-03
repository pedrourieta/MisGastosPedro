package mx.edu.utez.misgastos

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import java.util.Locale

class MainActivity : Activity() {

    private lateinit var txtTotal: TextView
    private lateinit var txtResumen: TextView
    private lateinit var lista: ListView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        txtTotal = findViewById(R.id.txtTotal)
        txtResumen = findViewById(R.id.txtResumen)
        lista = findViewById(R.id.listaGastos)

        Gastos.cargar(this)

        findViewById<Button>(R.id.btnAgregar).setOnClickListener {
            startActivity(Intent(this, AgregarGastoActivity::class.java))
        }

        lista.setOnItemLongClickListener { _, _, posicion, _ ->
            AlertDialog.Builder(this)
                .setTitle(R.string.eliminar_titulo)
                .setMessage(Gastos.descripciones[posicion])
                .setPositiveButton(R.string.eliminar) { _, _ ->
                    Gastos.eliminar(posicion)
                    Gastos.guardar(this)
                    mostrar()
                }
                .setNegativeButton(R.string.cancelar, null)
                .show()
            true
        }
    }

    override fun onResume() {
        super.onResume()
        mostrar()
    }

    private fun mostrar() {
        txtTotal.text = formato(Gastos.total())

        val resumen = StringBuilder()
        for (categoria in Gastos.categorias) {
            val suma = Gastos.totalPorCategoria(categoria)
            if (suma > 0) resumen.append(categoria).append(": ").append(formato(suma)).append("   ")
        }
        txtResumen.text = if (resumen.isEmpty()) getString(R.string.sin_gastos) else resumen.toString()

        val filas = ArrayList<String>()
        for (i in Gastos.descripciones.indices) {
            filas.add(Gastos.descripciones[i] + "  (" + Gastos.tipos[i] + ")\n" + formato(Gastos.montos[i]))
        }
        lista.adapter = ArrayAdapter(this, R.layout.item_gasto, filas)
    }

    private fun formato(cantidad: Double): String = String.format(Locale.US, "$%,.2f", cantidad)
}

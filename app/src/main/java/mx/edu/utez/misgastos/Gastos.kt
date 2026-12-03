package mx.edu.utez.misgastos

import android.content.Context

object Gastos {
    val categorias = arrayOf("Comida", "Transporte", "Servicios", "Escuela", "Otros")
    val descripciones = ArrayList<String>()
    val montos = ArrayList<Double>()
    val tipos = ArrayList<String>()

    fun agregar(descripcion: String, monto: Double, categoria: String) {
        descripciones.add(descripcion)
        montos.add(monto)
        tipos.add(categoria)
    }

    fun eliminar(posicion: Int) {
        descripciones.removeAt(posicion)
        montos.removeAt(posicion)
        tipos.removeAt(posicion)
    }

    fun total(): Double = montos.sum()

    fun totalPorCategoria(categoria: String): Double {
        var suma = 0.0
        for (i in tipos.indices) {
            if (tipos[i] == categoria) suma += montos[i]
        }
        return suma
    }

    // Guarda los gastos en el dispositivo; la app no envía datos a internet
    fun guardar(context: Context) {
        val texto = StringBuilder()
        for (i in descripciones.indices) {
            texto.append(descripciones[i]).append(";").append(montos[i]).append(";").append(tipos[i]).append("\n")
        }
        context.getSharedPreferences("gastos", Context.MODE_PRIVATE).edit()
            .putString("lista", texto.toString()).apply()
    }

    fun cargar(context: Context) {
        descripciones.clear(); montos.clear(); tipos.clear()
        val texto = context.getSharedPreferences("gastos", Context.MODE_PRIVATE).getString("lista", "") ?: ""
        for (linea in texto.lines()) {
            val partes = linea.split(";")
            if (partes.size == 3) agregar(partes[0], partes[1].toDouble(), partes[2])
        }
    }
}

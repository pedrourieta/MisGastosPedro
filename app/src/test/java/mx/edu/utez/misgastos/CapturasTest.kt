package mx.edu.utez.misgastos

import android.app.Activity
import android.graphics.Bitmap
import android.graphics.Canvas
import android.widget.EditText
import android.widget.Spinner
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import java.io.File
import java.io.FileOutputStream

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [35], qualifiers = "w360dp-h640dp-xxhdpi")
class CapturasTest {

    private fun capturar(activity: Activity, nombre: String) {
        val ancho = activity.resources.displayMetrics.widthPixels
        val alto = activity.resources.displayMetrics.heightPixels
        val vista = activity.window.decorView
        vista.measure(
            android.view.View.MeasureSpec.makeMeasureSpec(ancho, android.view.View.MeasureSpec.EXACTLY),
            android.view.View.MeasureSpec.makeMeasureSpec(alto, android.view.View.MeasureSpec.EXACTLY)
        )
        vista.layout(0, 0, ancho, alto)
        val bitmap = Bitmap.createBitmap(ancho, alto, Bitmap.Config.ARGB_8888)
        vista.draw(Canvas(bitmap))
        val carpeta = File("build/capturas")
        carpeta.mkdirs()
        FileOutputStream(File(carpeta, "$nombre.png")).use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
    }

    @Test
    fun calculaTotales() {
        Gastos.descripciones.clear(); Gastos.montos.clear(); Gastos.tipos.clear()
        Gastos.agregar("Comida", 120.0, "Comida")
        Gastos.agregar("Camión", 30.0, "Transporte")
        Gastos.agregar("Tacos", 80.0, "Comida")
        assertEquals(230.0, Gastos.total(), 0.001)
        assertEquals(200.0, Gastos.totalPorCategoria("Comida"), 0.001)
    }

    @Test
    fun pantallaVacia() {
        val activity = Robolectric.buildActivity(MainActivity::class.java).setup().get()
        capturar(activity, "01_inicio_vacio")
    }

    @Test
    fun pantallaConGastos() {
        val activity = Robolectric.buildActivity(MainActivity::class.java).setup().get()
        Gastos.agregar("Despensa semanal", 845.50, "Comida")
        Gastos.agregar("Recarga de tarjeta de transporte", 120.00, "Transporte")
        Gastos.agregar("Pago de internet", 399.00, "Servicios")
        Gastos.agregar("Copias e impresiones", 65.00, "Escuela")
        Gastos.agregar("Comida en la universidad", 95.00, "Comida")
        Gastos.guardar(activity)
        val activity2 = Robolectric.buildActivity(MainActivity::class.java).setup().get()
        capturar(activity2, "02_inicio_gastos")
    }

    @Test
    fun pantallaAgregar() {
        val activity = Robolectric.buildActivity(AgregarGastoActivity::class.java).setup().get()
        activity.findViewById<EditText>(R.id.edtDescripcion).setText("Pago de luz")
        activity.findViewById<EditText>(R.id.edtMonto).setText("350.00")
        activity.findViewById<Spinner>(R.id.spnCategoria).setSelection(2)
        capturar(activity, "03_agregar_gasto")
    }
}

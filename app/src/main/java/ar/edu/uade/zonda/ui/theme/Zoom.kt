package ar.edu.uade.zonda.ui.theme

import android.content.res.Configuration
import kotlin.math.roundToInt

/**
 * Cuánto se agranda toda la app: la letra, los botones, los íconos y los márgenes juntos, como si el
 * teléfono fuera más angosto. Con 1,15 un teléfono de 432 dp de ancho (el moto g9 plus) dibuja la app
 * como uno de 376 dp, que es un ancho que la app ya soporta. Con 1 la app queda como antes.
 */
const val ZOOM_DE_LA_APP = 1.15f

/** Un extra solo para la letra, encima del zoom y del tamaño de letra del sistema (RNF09). Con 1 no cambia nada. */
const val LETRA_EXTRA = 1f

/**
 * La configuración del teléfono con el zoom de la app. Se aplica a la Activity entera (MainActivity) y
 * no desde el tema: las hojas inferiores, los diálogos y los menús son ventanas aparte que leen la
 * densidad de la configuración, y un `LocalDensity` del tema no les llega.
 */
fun Configuration.conZoom(zoom: Float = ZOOM_DE_LA_APP, letra: Float = LETRA_EXTRA): Configuration =
    Configuration(this).also { ampliada ->
        ampliada.densityDpi = (densityDpi * zoom).roundToInt()
        ampliada.fontScale = fontScale * letra
    }

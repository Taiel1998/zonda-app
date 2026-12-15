package ar.edu.uade.zonda.ui.theme

import android.content.res.Configuration
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** El zoom de la app: agranda todo junto desde la configuración de la Activity y no toca la del teléfono. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class ZoomTest {

    private val delTelefono = Configuration().apply {
        densityDpi = 400
        fontScale = 1.3f
    }

    @Test
    fun `el zoom agranda la densidad y respeta la letra del sistema`() {
        val ampliada = delTelefono.conZoom(zoom = 1.15f, letra = 1f)

        assertEquals(460, ampliada.densityDpi)
        assertEquals(1.3f, ampliada.fontScale, 0.001f)
        // La del teléfono queda como estaba: el zoom es una copia.
        assertEquals(400, delTelefono.densityDpi)
    }

    @Test
    fun `el extra de letra se suma al tamano de letra del sistema`() {
        assertEquals(1.43f, delTelefono.conZoom(zoom = 1f, letra = 1.1f).fontScale, 0.001f)
        assertEquals(400, delTelefono.conZoom(zoom = 1f, letra = 1.1f).densityDpi)
    }

    @Test
    fun `con uno y uno la app queda como antes`() {
        val igual = delTelefono.conZoom(zoom = 1f, letra = 1f)

        assertEquals(400, igual.densityDpi)
        assertEquals(1.3f, igual.fontScale, 0.001f)
    }
}

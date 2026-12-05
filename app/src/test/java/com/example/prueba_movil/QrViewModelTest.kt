package com.example.prueba_movil

import com.example.prueba_movil.ui.venta.QrViewModel
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.nulls.shouldBeNull
import io.kotest.matchers.shouldBe

class QrViewModelTest : StringSpec({

    "onQrDetected almacena el contenido leído y clearResult lo limpia" {
        val qrViewModel = QrViewModel()

        qrViewModel.qrResult.value.shouldBeNull()

        qrViewModel.onQrDetected("""{"categoria":"SALUD","monto":"25000"}""")
        qrViewModel.qrResult.value?.content shouldBe """{"categoria":"SALUD","monto":"25000"}"""

        qrViewModel.clearResult()
        qrViewModel.qrResult.value.shouldBeNull()
    }
})
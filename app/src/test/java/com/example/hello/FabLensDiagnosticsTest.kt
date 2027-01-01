package com.example.hello

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * FAB 透鏡診斷模式判斷測試。AGSL/Haze 本體無法喺 JVM 單測，
 * 但「邊種 API/建立結果/Haze 區域組合對應邊個模式」由呢度把關。
 */
class FabLensDiagnosticsTest {

    private fun snap(
        api: Int = 34,
        supported: Boolean = api >= 33,
        created: Boolean = false,
        error: String? = null,
        areas: Int = -1,
    ) = FabLensDiagnostics.Snapshot(
        api = api,
        agslSupported = supported,
        effectCreated = created,
        errorClass = error,
        hazeAreas = areas,
    )

    @Test
    fun lowApi_isOpticalFallback_evenIfFlagSaysCreated() {
        val s = snap(api = 31, supported = false, created = true, areas = 1)
        assertEquals(FabLensDiagnostics.Mode.OPTICAL_FALLBACK, resolveFabLensMode(s))
    }

    @Test
    fun api32_isOpticalFallback_becauseRuntimeShaderNeeds33() {
        val s = snap(api = 32, supported = false)
        assertEquals(FabLensDiagnostics.Mode.OPTICAL_FALLBACK, resolveFabLensMode(s))
    }

    @Test
    fun agslError_takesPrecedenceOverCreatedFlag() {
        val s = snap(api = 34, created = false, error = "RuntimeShaderException")
        assertEquals(FabLensDiagnostics.Mode.AGSL_ERROR, resolveFabLensMode(s))
    }

    @Test
    fun createdWithHazeAreas_isRealRefraction() {
        val s = snap(created = true, areas = 1)
        assertEquals(FabLensDiagnostics.Mode.AGSL_HAZE, resolveFabLensMode(s))
    }

    @Test
    fun createdButZeroHazeAreas_isNoHazeInput() {
        val s = snap(created = true, areas = 0)
        assertEquals(FabLensDiagnostics.Mode.AGSL_NO_HAZE_AREA, resolveFabLensMode(s))
    }

    @Test
    fun createdButHazeUnknown_isPending() {
        val s = snap(created = true, areas = -1)
        assertEquals(FabLensDiagnostics.Mode.PENDING, resolveFabLensMode(s))
    }

    @Test
    fun notCreatedOnHighApi_isOpticalFallback() {
        val s = snap(api = 34, created = false)
        assertEquals(FabLensDiagnostics.Mode.OPTICAL_FALLBACK, resolveFabLensMode(s))
    }

    @Test
    fun detail_containsApiAndMode() {
        val s = snap(api = 31, supported = false)
        val detail = s.detail
        assert(detail.contains("API 31"))
        assert(detail.contains("光學降級"))
    }
}

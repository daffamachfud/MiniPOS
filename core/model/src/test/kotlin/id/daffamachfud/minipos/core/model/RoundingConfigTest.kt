package id.daffamachfud.minipos.core.model

import org.junit.Assert.assertEquals
import org.junit.Test

class RoundingConfigTest {
    @Test
    fun default_isNearestWithUnit100() {
        val config = RoundingConfig()

        assertEquals(RoundingMode.NEAREST, config.mode)
        assertEquals(100L, config.unit)
    }

    @Test
    fun acceptsUpDownAndNoneModes() {
        assertEquals(RoundingMode.UP, RoundingConfig(mode = RoundingMode.UP, unit = 1_000).mode)
        assertEquals(RoundingMode.DOWN, RoundingConfig(mode = RoundingMode.DOWN, unit = 1_000).mode)
        assertEquals(RoundingMode.NONE, RoundingConfig(mode = RoundingMode.NONE, unit = 1_000).mode)
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsZeroUnit() {
        RoundingConfig(mode = RoundingMode.UP, unit = 0)
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsNegativeUnit() {
        RoundingConfig(mode = RoundingMode.DOWN, unit = -100)
    }
}

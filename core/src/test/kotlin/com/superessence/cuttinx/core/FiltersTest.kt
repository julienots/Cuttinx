package com.superessence.cuttinx.core

import com.superessence.cuttinx.core.effects.EffectRegistry
import com.superessence.cuttinx.core.effects.Filters
import com.superessence.cuttinx.core.effects.Presets
import com.superessence.cuttinx.core.model.EffectInstance
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class FiltersTest {
    private val eclat = Presets.builtIn.first { it.name == "Éclat" }
    private val glacier = Presets.builtIn.first { it.name == "Glacier" }
    private val polar = Presets.builtIn.first { it.name == "Polar" }
    private val handAdjust = EffectInstance("fx_hand", "adjust", EffectRegistry["adjust"]!!.defaults() + ("exposure" to 0.5))

    @Test fun choosingAnotherFilterReplacesItInsteadOfStacking() {
        var fx = Filters.apply(listOf(handAdjust), eclat)
        fx = Filters.apply(fx, polar)
        fx = Filters.apply(fx, glacier)
        assertEquals(glacier.id, Filters.active(fx))
        assertEquals(glacier.effects.size, fx.count { it.filter != null })
        assertTrue(fx.none { it.filter == eclat.id || it.filter == polar.id })
        // the hand-made adjustment is untouched
        assertEquals(handAdjust, fx.single { it.filter == null })
    }

    @Test fun similarFiltersKeepTheirIdsSoThePreviewUpdatesLive() {
        val a = Filters.apply(emptyList(), eclat)
        val b = Filters.apply(a, glacier) // both are a single "adjust"
        assertEquals(a.map { it.id }, b.map { it.id })
    }

    @Test fun strengthScalesTowardsNeutral() {
        val full = Filters.apply(emptyList(), glacier)
        val half = Filters.withAmount(full, glacier, 0.5)
        assertEquals(full.map { it.id }, half.map { it.id })
        assertEquals(-0.25, half.single().params["temperature"]!!, 1e-9)
        assertEquals(0.5, Filters.amount(half), 1e-9)
        val none = Filters.withAmount(full, glacier, 0.0)
        assertTrue(none.none { it.enabled })
        val back = Filters.withAmount(none, glacier, 1.0)
        assertEquals(-0.5, back.single().params["temperature"]!!, 1e-9)
    }

    @Test fun removingTheFilterKeepsHandMadeEffects() {
        val fx = Filters.apply(listOf(handAdjust), polar)
        val stripped = Filters.strip(fx)
        assertEquals(listOf(handAdjust), stripped)
        assertNull(Filters.active(stripped))
    }
}

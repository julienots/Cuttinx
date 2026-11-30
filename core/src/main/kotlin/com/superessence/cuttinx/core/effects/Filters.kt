package com.superessence.cuttinx.core.effects

import com.superessence.cuttinx.core.model.EffectInstance
import com.superessence.cuttinx.core.util.Ids

/**
 * Filters work like in the mobile editors people know: a plan carries ONE filter at a time.
 * Choosing another filter replaces it (it never piles up on the previous one), the effects and
 * adjustments added by hand stay untouched, and the strength of the filter is a single slider.
 */
object Filters {
    /** Parameters that set how strong an effect is (scaled towards 0 by the strength slider). */
    private val AMOUNT_KEYS = setOf("amount", "intensity", "opacity", "mix", "strength")
    /** Effects whose default values are neutral: every slider is scaled towards its default. */
    private val NEUTRAL_DEFAULTS = setOf("adjust", "lift_gamma_gain")

    /** Id of the filter carried by [effects], if any. */
    fun active(effects: List<EffectInstance>): String? = effects.firstOrNull { it.filter != null }?.filter

    /** Strength (0..1) of the filter carried by [effects]. */
    fun amount(effects: List<EffectInstance>): Double = effects.firstOrNull { it.filter != null }?.filterAmount ?: 1.0

    /** [effects] without their filter (hand-made effects and adjustments kept, in order). */
    fun strip(effects: List<EffectInstance>): List<EffectInstance> = effects.filter { it.filter == null }

    /** Parameters of a preset effect at strength [k] (1 = as designed, 0 = no visible change). */
    fun scaled(fx: EffectInstance, k: Double): Map<String, Double> {
        val def = EffectRegistry[fx.effectId] ?: return fx.params
        if (k >= 0.999) return fx.params
        return fx.params.mapValues { (key, v) ->
            val pd = def.param(key) ?: return@mapValues v
            if (pd.type != ParamType.SLIDER) return@mapValues v
            val neutral = when {
                fx.effectId in NEUTRAL_DEFAULTS -> pd.default
                key in AMOUNT_KEYS -> 0.0.coerceIn(pd.min, pd.max)
                else -> return@mapValues v
            }
            (neutral + (v - neutral) * k).coerceIn(pd.min, pd.max)
        }
    }

    /**
     * Effects of [current] with [preset] as their filter at strength [k], replacing any previous
     * filter at the same place in the list. Instance ids of the previous filter are reused when the
     * effect types match, so switching between similar filters updates the preview live.
     */
    fun apply(current: List<EffectInstance>, preset: EffectPreset, k: Double = 1.0): List<EffectInstance> {
        val old = current.filter { it.filter != null }
        val reusable = old.toMutableList()
        val fresh = preset.effects.map { src ->
            val reuse = reusable.firstOrNull { it.effectId == src.effectId }?.also { reusable.remove(it) }
            src.copy(id = reuse?.id ?: Ids.new("fx"), params = scaled(src, k), enabled = k > 0.01, filter = preset.id, filterAmount = k)
        }
        // the filter goes where the previous one was (before hand-made effects added later), else at the start
        val at = current.indexOfFirst { it.filter != null }.let { if (it < 0) 0 else current.take(it).count { e -> e.filter == null } }
        val kept = strip(current)
        return kept.take(at) + fresh + kept.drop(at)
    }

    /** Changes only the strength of the filter of [current] (same ids: applied live, no reload). */
    fun withAmount(current: List<EffectInstance>, preset: EffectPreset, k: Double): List<EffectInstance> {
        val mine = current.filter { it.filter == preset.id }
        if (mine.size != preset.effects.size || mine.zip(preset.effects).any { (a, b) -> a.effectId != b.effectId }) return apply(current, preset, k)
        var i = 0
        return current.map { fx ->
            if (fx.filter != preset.id) fx
            else { val src = preset.effects[i++]; fx.copy(params = scaled(src, k), enabled = k > 0.01, filterAmount = k) }
        }
    }
}

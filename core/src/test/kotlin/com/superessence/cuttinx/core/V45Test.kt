package com.superessence.cuttinx.core

import com.superessence.cuttinx.core.create.*
import com.superessence.cuttinx.core.effects.EffectCategory
import com.superessence.cuttinx.core.effects.EffectRegistry
import com.superessence.cuttinx.core.model.*
import com.superessence.cuttinx.core.smart.SmartTools
import org.junit.Assert.*
import org.junit.Test

/** CUTTINX 4.5 : voix off, mot à mot, nouveaux styles et fonds du Studio Script. */
class V45Test {
    private fun base() = Project("p", "", format = ProjectFormat.forAspect(AspectPreset.PORTRAIT_9_16))
    private fun voice(i: Int, s: Double) = MediaAsset("v$i", "file:///v$i.wav", "voix_$i.wav", MediaType.AUDIO, "audio/wav", (s * 1e6).toLong(), hasAudio = true, hasVideo = false)

    @Test fun newStylesHaveExamplesAndRegisteredLooks() {
        for (st in listOf(ScriptStyle.MYSTERY, ScriptStyle.STEPS, ScriptStyle.NEWS)) {
            assertTrue(st.backdrops.all { EffectRegistry[it]?.category == EffectCategory.BACKDROP })
            assertTrue(ScriptStudio.scenes(ScriptStudio.example(st), st).size >= 4)
        }
        assertTrue(EffectRegistry.byCategory(EffectCategory.BACKDROP).size >= 18)
    }

    @Test fun stepsAreNumbered() {
        val s = ScriptStudio.scenes("Café glacé\nRemplis un verre.\nVerse le café. Mélange bien.\n3) Déjà numéroté", ScriptStyle.STEPS)
        assertEquals(listOf("Café glacé", "1. Remplis un verre.", "2. Verse le café.", "Mélange bien.", "3) Déjà numéroté"), s.map { it.text })
    }

    @Test fun voiceOverDrivesTheTimingAndDucksTheMusic() {
        val script = "Mon titre\nUne phrase courte.\nUne autre phrase."
        val n = ScriptStudio.scenes(script, ScriptStyle.FACTS).size
        val voices = listOf(voice(1, 1.0), voice(2, 7.5), null)
        assertEquals(3, n)
        val p = ScriptStudio.build(base(), script, ScriptStyle.FACTS, ScriptOptions(music = T.audio("m", 30.0), voices = voices))
        val vo = p.tracks.filter { it.audioRole == AudioRole.VOICE_OVER }.flatMap { it.clips }.sortedBy { it.startUs }
        assertEquals(2, vo.size)
        val texts = p.tracks.filter { it.kind == TrackKind.TEXT && it.name.startsWith("Script") }.flatMap { it.clips }.sortedBy { it.startUs }
        // each voice starts with its text and is entirely inside it
        assertEquals(texts[0].startUs, vo[0].startUs)
        assertEquals(texts[1].startUs, vo[1].startUs)
        assertEquals(7_500_000L, vo[1].durationUs)
        assertTrue(texts[1].endUs >= vo[1].endUs)
        // the music is lowered under the voice
        val music = p.tracks.first { it.audioRole == AudioRole.MUSIC }.clips
        assertTrue(music.any { it.keyframes.isNotEmpty() })
        assertTrue(p.media.any { it.id == "v2" })
    }

    @Test fun wordByWordRevealsAtReadingSpeed() {
        val p = ScriptStudio.build(base(), "Titre\nVoici une phrase assez longue pour être lue mot à mot.", ScriptStyle.CHILL, ScriptOptions(wordByWord = true))
        val texts = p.tracks.filter { it.kind == TrackKind.TEXT && it.name.startsWith("Script") }.flatMap { it.clips }.sortedBy { it.startUs }
        assertEquals(TextAnimation.KARAOKE, texts[1].text!!.animIn)
        assertTrue(texts[1].text!!.animInUs in 1_000_000..texts[1].durationUs)
        assertNotEquals(TextAnimation.KARAOKE, texts[0].text!!.animIn)     // the title stays a title
    }

    @Test fun everyStyleStillBuilds() {
        for (st in ScriptStyle.entries) {
            val p = ScriptStudio.build(base(), ScriptStudio.example(st), st)
            assertTrue(st.name, SmartTools.mainTrack(p)!!.clips.size >= 4)
        }
    }

    @Test fun whatsNew() = assertEquals("4.5", Releases.current.version)
}

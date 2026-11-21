package com.superessence.cuttinx.desktop.engine

import com.superessence.cuttinx.core.create.VoicePreset
import java.io.File
import java.util.concurrent.TimeUnit

/**
 * Automatic voice-over of the Studio Script on the PC (4.5): Windows' own speech synthesis
 * (System.Speech, offline), driven through PowerShell. A French voice is used when one is installed.
 */
object PcVoice {
    val available: Boolean get() = System.getProperty("os.name").orEmpty().startsWith("Windows")

    /** One WAV per text in [dir] (null where nothing was produced). */
    fun synthesize(texts: List<String>, dir: File, preset: VoicePreset): List<File?> {
        if (!available || texts.isEmpty()) return texts.map { null }
        dir.mkdirs()
        val bom = "﻿"
        val input = File(dir, "textes.txt").apply { writeText(bom + texts.joinToString("\n") { it.replace("\n", " ") }, Charsets.UTF_8) }
        val rate = ((preset.rate - 1.0) * 12).toInt().coerceIn(-10, 10)
        val pitch = "${((preset.pitch - 1.0) * 100).toInt().let { if (it >= 0) "+$it" else "$it" }}%"
        fun ps(s: String) = s.replace("'", "''")
        val script = File(dir, "voix.ps1").apply {
            writeText(bom + """
                Add-Type -AssemblyName System.Speech
                ${'$'}s = New-Object System.Speech.Synthesis.SpeechSynthesizer
                ${'$'}v = ${'$'}s.GetInstalledVoices() | Where-Object { ${'$'}_.Enabled -and ${'$'}_.VoiceInfo.Culture.Name -like 'fr*' } | Select-Object -First 1
                if (${'$'}v) { ${'$'}s.SelectVoice(${'$'}v.VoiceInfo.Name) }
                ${'$'}s.Rate = $rate
                ${'$'}lines = @(Get-Content -LiteralPath '${ps(input.absolutePath)}' -Encoding UTF8)
                for (${'$'}i = 0; ${'$'}i -lt ${'$'}lines.Count; ${'$'}i++) {
                  ${'$'}s.SetOutputToWaveFile((Join-Path '${ps(dir.absolutePath)}' ('voix_' + (${'$'}i + 1) + '.wav')))
                  ${'$'}t = [System.Security.SecurityElement]::Escape(${'$'}lines[${'$'}i])
                  ${'$'}s.SpeakSsml("<speak version='1.0' xmlns='http://www.w3.org/2001/10/synthesis' xml:lang='fr-FR'><prosody pitch='$pitch'>${'$'}t</prosody></speak>")
                }
                ${'$'}s.SetOutputToNull()
            """.trimIndent(), Charsets.UTF_8)
        }
        val proc = ProcessBuilder("powershell", "-NoProfile", "-ExecutionPolicy", "Bypass", "-File", script.absolutePath).redirectErrorStream(true).start()
        proc.inputStream.bufferedReader().readText()
        proc.waitFor(5, TimeUnit.MINUTES)
        return texts.indices.map { i -> File(dir, "voix_${i + 1}.wav").takeIf { it.length() > 1000 } }
    }
}

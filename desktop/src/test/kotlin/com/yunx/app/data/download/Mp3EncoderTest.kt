package com.yunx.app.data.download

import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Assume.assumeTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

class Mp3EncoderTest {
    @get:Rule val tmp = TemporaryFolder()
    @Test fun convertsRealVideoAudioToMp3AndRejectsSilentVideo() = runBlocking {
        val exe = File("/usr/bin/ffmpeg")
        assumeTrue(exe.canExecute())
        fun generate(name: String, audio: Boolean): File {
            val out = File(tmp.root, name)
            val args = mutableListOf(exe.path, "-v", "error", "-f", "lavfi", "-i", "color=size=32x32:rate=10:duration=1")
            if (audio) args.addAll(listOf("-f", "lavfi", "-i", "sine=frequency=440:duration=1", "-c:a", "aac"))
            args.addAll(listOf("-c:v", "mpeg4", "-y", out.path))
            assertEquals(0, ProcessBuilder(args).inheritIO().start().waitFor())
            return out
        }
        val output = File(tmp.root, "result.mp3")
        Mp3Encoder.convert(generate("source.mp4", true), output, exe)
        assertTrue(output.length() > 100)
        assertEquals(0, ProcessBuilder(exe.path, "-v", "error", "-i", output.path, "-f", "null", "-").inheritIO().start().waitFor())
        try {
            Mp3Encoder.convert(generate("silent.mp4", false), output, exe)
            fail("Silent input must not create a fake MP3")
        } catch (_: IllegalStateException) { assertFalse(output.exists()) }
    }
}

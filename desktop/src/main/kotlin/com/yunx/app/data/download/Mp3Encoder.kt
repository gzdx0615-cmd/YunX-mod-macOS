package com.yunx.app.data.download

import com.yunx.app.data.preview.FfplayManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import java.io.File

/** Local conversion; cancellation terminates FFmpeg and removes partial output. */
internal object Mp3Encoder {
    suspend fun convert(input: File, output: File, executable: File? = FfplayManager.locateFfmpeg()) = withContext(Dispatchers.IO) {
        require(input.isFile && input.length() > 0) { "音频源为空" }
        val exe = executable ?: throw IllegalStateException("请先安装 FFmpeg 引擎")
        output.delete()
        val log = File(output.parentFile, "mp3-conversion.log")
        val process = ProcessBuilder(exe.absolutePath, "-nostdin", "-hide_banner", "-loglevel", "error", "-y",
            "-i", input.absolutePath, "-map", "0:a:0", "-vn", "-c:a", "libmp3lame", "-q:a", "2", "-f", "mp3", output.absolutePath)
            .redirectErrorStream(true).redirectOutput(log).start()
        var succeeded = false
        try {
            val deadline = System.nanoTime() + java.util.concurrent.TimeUnit.MINUTES.toNanos(30)
            while (process.isAlive) {
                if (System.nanoTime() > deadline) throw IllegalStateException("MP3 转换超时")
                delay(150)
            }
            if (process.exitValue() != 0 || !output.isFile || output.length() == 0L) {
                throw IllegalStateException("MP3 转换失败：视频可能没有音轨，或 FFmpeg 不支持 MP3 编码")
            }
            succeeded = true
        } finally {
            if (process.isAlive) process.destroyForcibly()
            if (!succeeded) output.delete()
            log.delete()
        }
    }
}

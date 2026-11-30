package com.yunx.app.data.db

import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File
import java.sql.DriverManager

class AudioOutputMigrationTest {
    @get:Rule val tmp = TemporaryFolder()
    @Test fun migratesOldTasksAndPersistsMp3AcrossReopen() = runBlocking {
        val file = File(tmp.root, "tasks.db")
        var db = AppDatabase.openFile(file)
        val old = db.downloadTaskDao().insert(DownloadTaskEntity(url = "https://example.org/video.mp4", fileName = "video.mp4"))
        db.closeForTest()
        DriverManager.getConnection("jdbc:sqlite:${file.path}").use { c -> c.createStatement().use { it.execute("ALTER TABLE download_task DROP COLUMN audioOutput") } }
        db = AppDatabase.openFile(file)
        assertEquals("", db.downloadTaskDao().get(old)!!.audioOutput)
        val id = db.downloadTaskDao().insert(DownloadTaskEntity(url = "https://example.org/audio", fileName = "audio.mp3", audioOutput = "mp3"))
        db.closeForTest()
        db = AppDatabase.openFile(file)
        try { assertEquals("mp3", db.downloadTaskDao().get(id)!!.audioOutput) }
        finally { db.closeForTest() }
    }
}

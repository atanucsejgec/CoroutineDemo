package com.apk.coroutinedemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

// =====================================================
// LESSON: Data class for download task state
// =====================================================
data class DownloadTask(
    val id: Int,
    val fileName: String,
    val totalSize: Int,
    val downloadedSize: Int = 0,
    val status: Status = Status.PENDING
) {
    enum class Status { PENDING, DOWNLOADING, COMPLETED, FAILED }
    val progress: Float get() = downloadedSize.toFloat() / totalSize
}

// =====================================================
// LESSON: Suspend function — can only be called from
//         a coroutine or another suspend function
// =====================================================
suspend fun simulateDownload(
    task: DownloadTask,
    onProgress: (Int) -> Unit
): Boolean {
    val chunkSize = task.totalSize / 10
    for (i in 1..10) {
        // LESSON: delay is a suspend function (non-blocking)
        // Unlike Thread.sleep, it doesn't block the thread
        delay((100L..500L).random())

        // Simulate random failure (10% chance)
        if ((1..100).random() <= 10 && i > 3) {
            return false
        }
        onProgress(chunkSize * i)
    }
    return true
}

// =====================================================
// LESSON: Flow — cold asynchronous stream of values
// =====================================================
fun tickerFlow(intervalMs: Long): Flow<Int> = flow {
    var count = 0
    while (true) {
        emit(count++)          // LESSON: emit sends value to collector
        delay(intervalMs)
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { DownloaderScreen() } }
    }
}

@OptIn(ExperimentalCoroutinesApi::class)
@Composable
fun DownloaderScreen() {
    val tasks = remember {
        mutableStateListOf(
            DownloadTask(1, "photo.jpg", 1000),
            DownloadTask(2, "video.mp4", 5000),
            DownloadTask(3, "document.pdf", 800),
            DownloadTask(4, "music.mp3", 3000),
        )
    }
    var isDownloading by remember { mutableStateOf(false) }
    var elapsedSeconds by remember { mutableIntStateOf(0) }
    var logMessages by remember { mutableStateOf(listOf<String>()) }

    // =====================================================
    // LESSON: Collecting a Flow in Compose
    // =====================================================
    LaunchedEffect(isDownloading) {
        if (isDownloading) {
            tickerFlow(1000L)
                .collect { tick ->     // LESSON: collect — terminal flow operator
                    elapsedSeconds = tick
                }
        }
    }

    // LESSON: Remember coroutine scope for launching coroutines
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Spacer(Modifier.height(32.dp))
        Text("⬇️ Download Manager", fontSize = 24.sp)
        Text("Elapsed: ${elapsedSeconds}s", color = Color.Gray)

        Spacer(Modifier.height(8.dp))

        Button(
            onClick = {
                if (isDownloading) return@Button
                isDownloading = true
                logMessages = listOf("Starting downloads...")

                // =====================================================
                // LESSON: launch — start a new coroutine (fire-and-forget)
                // =====================================================
                scope.launch {
                    // =====================================================
                    // LESSON: async/await — start coroutine that returns value
                    //         They run CONCURRENTLY (in parallel)
                    // =====================================================
                    val deferreds = tasks.mapIndexed { index, task ->
                        async(Dispatchers.IO) {  // LESSON: Dispatchers.IO for I/O work
                            // Update status to DOWNLOADING
                            tasks[index] = task.copy(status = DownloadTask.Status.DOWNLOADING)

                            val success = simulateDownload(task) { downloaded ->
                                // Update on Main thread
                                tasks[index] = tasks[index].copy(downloadedSize = downloaded)
                            }

                            // Update final status
                            tasks[index] = tasks[index].copy(
                                status = if (success) DownloadTask.Status.COMPLETED
                                else DownloadTask.Status.FAILED,
                                downloadedSize = if (success) task.totalSize
                                else tasks[index].downloadedSize
                            )

                            logMessages = logMessages + "${task.fileName}: ${if (success) "✅" else "❌"}"
                            success
                        }
                    }

                    // LESSON: awaitAll waits for ALL async coroutines to finish
                    val results = deferreds.awaitAll()
                    val successCount = results.count { it }
                    logMessages = logMessages + "Done! $successCount/${results.size} succeeded"
                    isDownloading = false
                }
            },
            enabled = !isDownloading
        ) {
            Text(if (isDownloading) "Downloading..." else "Start All Downloads")
        }

        Button(onClick = {
            // Reset all tasks
            val resetTasks = tasks.map {
                it.copy(downloadedSize = 0, status = DownloadTask.Status.PENDING)
            }
            tasks.clear()
            tasks.addAll(resetTasks)
            logMessages = emptyList()
            elapsedSeconds = 0
        }) {
            Text("Reset")
        }

        Spacer(Modifier.height(12.dp))

        // Task progress list
        tasks.forEach { task ->
            Column(modifier = Modifier.padding(vertical = 4.dp)) {
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(task.fileName)
                    Text(
                        when (task.status) {
                            DownloadTask.Status.PENDING -> "⏳"
                            DownloadTask.Status.DOWNLOADING -> "${(task.progress * 100).toInt()}%"
                            DownloadTask.Status.COMPLETED -> "✅"
                            DownloadTask.Status.FAILED -> "❌"
                        }
                    )
                }
                LinearProgressIndicator(
                    progress = { task.progress },
                    modifier = Modifier.fillMaxWidth(),
                    color = when (task.status) {
                        DownloadTask.Status.FAILED -> Color.Red
                        DownloadTask.Status.COMPLETED -> Color.Green
                        else -> MaterialTheme.colorScheme.primary
                    },
                )
            }
        }

        Spacer(Modifier.height(12.dp))
        Text("Log:", fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
        logMessages.forEach { msg -> Text("• $msg", fontSize = 12.sp) }
    }
}
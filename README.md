
<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=gradient&customColorList=6,12,20&height=220&section=header&text=⬇️%20Coroutine%20Demo&fontSize=55&fontColor=fff&animation=twinkling&fontAlignY=38&desc=Async%20Downloads%20%7C%20Flows%20%7C%20Coroutines%20in%20Action&descAlignY=62&descColor=fff" />

<br/>

[![Typing SVG](https://readme-typing-svg.demolab.com?font=Fira+Code&size=20&pause=1000&color=79C6FF&center=true&vCenter=true&width=700&lines=⬇️+Simulate+Concurrent+File+Downloads;🌊+Kotlin+Flow+%7C+Coroutines+%7C+async%2Fawait;🚀+launch+%7C+async+%7C+Dispatchers.IO;🎨+Built+with+Jetpack+Compose+%26+Material+3;✨+Modern+%7C+Reactive+%7C+Concurrent+Android+App)](https://git.io/typing-svg)

<br/>

[![Platform](https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://android.com)
[![Kotlin](https://img.shields.io/badge/Kotlin-1.9+-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-UI-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)](https://developer.android.com/jetpack/compose)
[![Coroutines](https://img.shields.io/badge/Coroutines-Async-FF6B6B?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org/docs/coroutines-overview.html)
[![Material 3](https://img.shields.io/badge/Material%203-Design-757575?style=for-the-badge&logo=materialdesign&logoColor=white)](https://m3.material.io)
[![License: MIT](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)](LICENSE)
[![Stars](https://img.shields.io/github/stars/atanucsejgec/CoroutineDemo?style=for-the-badge&color=yellow)](https://github.com/atanucsejgec/CoroutineDemo/stargazers)
[![Issues](https://img.shields.io/github/issues/atanucsejgec/CoroutineDemo?style=for-the-badge&color=red)](https://github.com/atanucsejgec/CoroutineDemo/issues)
[![Last Commit](https://img.shields.io/github/last-commit/atanucsejgec/CoroutineDemo?style=for-the-badge&color=brightgreen)](https://github.com/atanucsejgec/CoroutineDemo/commits)

<br/>

> ⬇️ **Coroutine Demo** is a hands-on Android app that simulates **concurrent file downloads**
> using Kotlin **Coroutines**, **Flow**, `async/await`, and `Dispatchers` —
> all rendered beautifully with **Jetpack Compose** and **Material 3**.

<br/>

[📲 Download App](#-download) • [🚀 Getting Started](#️-getting-started) • [✨ Features](#-features) • [📚 Key Concepts](#-key-concepts-learned) • [🏗️ Architecture](#️-architecture) • [🤝 Contribute](#-contributing)

</div>

---

## 📖 Table of Contents

- [📌 About](#-about)
- [📲 Download](#-download)
- [📸 Screenshots](#-screenshots)
- [✨ Features](#-features)
- [📚 Key Concepts Learned](#-key-concepts-learned)
- [🛠️ Tech Stack](#️-tech-stack)
- [🏗️ Architecture](#️-architecture)
- [⚙️ Getting Started](#️-getting-started)
- [🧪 Running Tests](#-running-tests)
- [📦 Project Structure](#-project-structure)
- [🗺️ Roadmap](#️-roadmap)
- [🤝 Contributing](#-contributing)
- [👥 Contributors](#-contributors)
- [📄 License](#-license)
- [📬 Contact](#-contact)

---

## 📌 About

**Coroutine Demo** is an interactive Android application that simulates **downloading multiple
files concurrently** — showcasing the full power of Kotlin **Coroutines** and **Flow** in a
real-world UI context.

Each "file" (photo, video, document, music) downloads independently and in parallel, with
live progress bars, status indicators, an elapsed timer, and a real-time activity log — all
updating reactively without blocking the UI thread.

This project is a **deep-dive showcase** of modern asynchronous Android development using:

- 🔀 **Kotlin Coroutines** — `launch`, `async`, `await`, `awaitAll`
- 🌊 **Kotlin Flow** — cold streams, `emit`, `collect`, `tickerFlow`
- 🧵 **Coroutine Dispatchers** — `Dispatchers.IO` for background work
- ⏸️ **Suspend Functions** — non-blocking `delay`, progress callbacks
- 🎨 **Jetpack Compose** — fully reactive, declarative UI
- 📦 **Compose State APIs** — `mutableStateListOf`, `mutableStateOf`, `LaunchedEffect`

### 🎯 Who Is This For?

| Audience | Benefit |
|---|---|
| 🧵 Coroutine Learners | See `launch`, `async`, `await` working side-by-side |
| 🌊 Flow Explorers | Understand cold streams, `emit` and `collect` in context |
| 🎨 Compose Enthusiasts | Real-world reactive state updates via `mutableStateListOf` |
| 📚 Kotlin Intermediate Devs | Bridge the gap between theory and production patterns |
| 🧪 Concurrency Students | Watch true parallel execution through download simulation |

---

## 📲 Download

<div align="center">

[![Download APK](https://img.shields.io/badge/⬇️%20Download%20APK-Latest%20Release-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://drive.google.com/file/d/1OT8zJ87dtMYvSmR9IZ3lMpEmMsaIHfRZ/view?usp=sharing)
[![Play Store](https://img.shields.io/badge/🛒%20Play%20Store-Coming%20Soon-FFCA28?style=for-the-badge&logo=googleplay&logoColor=black)](#)

</div>

---

## 📸 Screenshots

> 💡 Watch all four files download simultaneously with live progress bars and a real-time log.

<div align="center">

<table>
  <tr>
    <td align="center"><b>Idle State</b></td>
    <td align="center"><b>Downloading</b></td>
    <td align="center"><b>Completed</b></td>
  </tr>
  <tr>
    <td>
      <img width="300" alt="Calculator Screen" src="https://github.com/user-attachments/assets/2049027b-d8fe-4b3a-8b1a-24befb288d82"/>
    </td>
    <td>
      <img width="300" alt="Calculator Screen" src="https://github.com/user-attachments/assets/b0a12a8f-b4d2-4630-8641-599142e2b354"/>
    </td>
    <td>
         <img width="300" alt="Calculator Screen" src="https://github.com/user-attachments/assets/3732da7e-a081-4764-bcd6-aa7dfdfc5f5e"/>
   </td>
  </tr>
</table>

</div>

---

## ✨ Features

<table>
  <tr>
    <td>🔀 <b>Concurrent Downloads</b></td>
    <td>All four files download <b>simultaneously</b> using <code>async/awaitAll</code> — true parallel execution</td>
  </tr>
  <tr>
    <td>📊 <b>Live Progress Bars</b></td>
    <td>Each file shows a real-time <code>LinearProgressIndicator</code> updating chunk by chunk</td>
  </tr>
  <tr>
    <td>⏱️ <b>Elapsed Timer</b></td>
    <td>A live seconds counter powered by <b>Kotlin Flow</b> (<code>tickerFlow</code>) ticks every second</td>
  </tr>
  <tr>
    <td>🎲 <b>Random Failure Simulation</b></td>
    <td>10% chance of failure per chunk after chunk 3 — simulates real-world network unreliability</td>
  </tr>
  <tr>
    <td>📋 <b>Real-Time Activity Log</b></td>
    <td>Each download result is appended live to an on-screen log with ✅ / ❌ indicators</td>
  </tr>
  <tr>
    <td>🔁 <b>Reset & Retry</b></td>
    <td>One-tap reset returns all tasks to <code>PENDING</code> state — ready to run again</td>
  </tr>
  <tr>
    <td>🎨 <b>Status-Aware Colors</b></td>
    <td>Progress bars turn <b>green</b> on success and <b>red</b> on failure automatically</td>
  </tr>
  <tr>
    <td>🧵 <b>Non-Blocking UI</b></td>
    <td>All async work runs on <code>Dispatchers.IO</code> — the main thread stays completely free</td>
  </tr>
  <tr>
    <td>🌊 <b>Cold Flow Timer</b></td>
    <td>The ticker only runs while <code>isDownloading</code> is true — perfectly lifecycle-aware</td>
  </tr>
  <tr>
    <td>🏛️ <b>Single Activity Architecture</b></td>
    <td>Entire app lives in <code>MainActivity.kt</code> — clean and focused codebase</td>
  </tr>
</table>

---

## 📚 Key Concepts Learned

> 💡 This project was built as a **hands-on coroutines learning experience**.
> Here are every core concept explored and demonstrated through this app:

---

### 🧵 1. Coroutines — What They Are

A **coroutine** is a piece of code that can be **suspended and resumed** without blocking
the thread it runs on. Unlike `Thread.sleep()`, a suspended coroutine frees up its thread
for other work.

```kotlin
// ❌ Blocks the thread — no other work can happen on this thread
Thread.sleep(500)

// ✅ Suspends the coroutine — thread is free for other coroutines
delay(500)
```

| Concept | Thread | Coroutine |
|---|---|---|
| Blocking | Freezes the entire thread | Only suspends itself |
| Memory | Expensive (~1MB each) | Lightweight (~few KB) |
| Quantity | Hundreds max | Thousands easily |
| Switching | OS context switch | Compiler-managed |

---

### 🚀 2. `launch` — Fire-and-Forget Coroutine

`launch` starts a new coroutine and **does not return a result**. It's used for
side-effects like updating UI or starting downloads.

```kotlin
scope.launch {
    // Runs asynchronously — does not block the caller
    simulateDownload(task) { progress ->
        tasks[index] = tasks[index].copy(downloadedSize = progress)
    }
}
```

| Property | Value |
|---|---|
| Returns | `Job` (a handle to cancel it) |
| Result | None — fire and forget |
| Use Case | Starting work that updates state |
| Blocks caller? | ❌ No |

---

### ⚡ 3. `async` / `await` — Concurrent Work With Results

`async` starts a coroutine that **returns a value** wrapped in a `Deferred<T>`.
Calling `.await()` suspends until the result is ready.

```kotlin
val deferreds = tasks.mapIndexed { index, task ->
    async(Dispatchers.IO) {          // Start all downloads concurrently
        simulateDownload(task) { downloaded ->
            tasks[index] = tasks[index].copy(downloadedSize = downloaded)
        }
    }
}

// awaitAll() suspends until EVERY async block finishes
val results: List<Boolean> = deferreds.awaitAll()
```

```
Time →
Task 1: ████████████░░ ✅
Task 2: ████░░░░░░░░░░ ❌  ← All running IN PARALLEL
Task 3: ██████████████ ✅
Task 4: ████████░░░░░░ ✅
         ↑ awaitAll() resumes here, once ALL are done
```

| API | Returns | Waits for result? |
|---|---|---|
| `launch {}` | `Job` | ❌ No |
| `async {}` | `Deferred<T>` | ⏳ Only on `.await()` |
| `awaitAll()` | `List<T>` | ✅ Waits for ALL |

---

### ⏸️ 4. Suspend Functions — Non-Blocking Pause Points

A `suspend` function can **pause execution** without blocking its thread.
It can only be called from a coroutine or another suspend function.

```kotlin
suspend fun simulateDownload(
    task: DownloadTask,
    onProgress: (Int) -> Unit
): Boolean {
    val chunkSize = task.totalSize / 10
    for (i in 1..10) {
        delay((100L..500L).random())   // ← suspend point: pauses, frees thread
        if ((1..100).random() <= 10 && i > 3) return false
        onProgress(chunkSize * i)
    }
    return true
}
```

| Rule | Detail |
|---|---|
| Keyword | `suspend` before `fun` |
| Call site | Must be inside a coroutine or suspend fun |
| Thread | Does NOT block the thread while paused |
| `delay()` | The canonical suspend function — replaces `Thread.sleep` |

---

### 🧭 5. Coroutine Dispatchers — Which Thread Runs the Work?

Dispatchers control **which thread pool** a coroutine runs on.

```kotlin
async(Dispatchers.IO) {
    // Runs on a background thread pool optimised for I/O
    simulateDownload(task) { downloaded ->
        tasks[index] = tasks[index].copy(downloadedSize = downloaded)
    }
}
```

| Dispatcher | Thread Pool | Best For |
|---|---|---|
| `Dispatchers.Main` | Android main/UI thread | UI updates, Compose state |
| `Dispatchers.IO` | Shared background pool (up to 64 threads) | Network, file, database |
| `Dispatchers.Default` | CPU-core-count threads | Heavy CPU computation |
| `Dispatchers.Unconfined` | No specific thread | Rare special cases |

> 💡 In this app, downloads run on `Dispatchers.IO` but state updates
> (`tasks[index] = ...`) safely trigger Compose recomposition because
> `mutableStateListOf` is thread-safe for reads/writes from any thread.

---

### 🌊 6. Kotlin Flow — Cold Asynchronous Streams

A **Flow** is a cold stream that emits multiple values over time.
"Cold" means it only starts when a collector subscribes.

```kotlin
// PRODUCER — emits an incrementing counter every intervalMs milliseconds
fun tickerFlow(intervalMs: Long): Flow<Int> = flow {
    var count = 0
    while (true) {
        emit(count++)        // Send value to collector
        delay(intervalMs)   // Wait before next emission
    }
}

// CONSUMER — collects emitted values and updates UI state
tickerFlow(1000L)
    .collect { tick ->
        elapsedSeconds = tick
    }
```

```
tickerFlow(1000L)
    │
    ├── emit(0) ──→ collect → elapsedSeconds = 0  → UI shows "0s"
    ├── delay(1000ms)
    ├── emit(1) ──→ collect → elapsedSeconds = 1  → UI shows "1s"
    ├── delay(1000ms)
    ├── emit(2) ──→ collect → elapsedSeconds = 2  → UI shows "2s"
    └── ... (until isDownloading becomes false)
```

| Concept | Description |
|---|---|
| `flow { }` | Builder block — defines what the flow emits |
| `emit(value)` | Sends a value downstream to the collector |
| `collect { }` | Terminal operator — receives and processes each emitted value |
| Cold stream | Starts fresh for each collector — no shared state |

---

### 🔁 7. `LaunchedEffect` — Coroutine Tied to Compose Lifecycle

`LaunchedEffect` launches a coroutine that is **scoped to the composable's lifecycle**.
It re-launches automatically whenever its **key** changes.

```kotlin
LaunchedEffect(isDownloading) {       // Re-runs whenever isDownloading changes
    if (isDownloading) {
        tickerFlow(1000L)
            .collect { tick ->
                elapsedSeconds = tick
            }
    }
}
```

| Property | Detail |
|---|---|
| Key | Restarts the coroutine when the key value changes |
| Lifecycle | Cancelled automatically when composable leaves composition |
| Use Case | Side effects tied to composable state (timers, animations, fetches) |
| `isDownloading = false` | `LaunchedEffect` re-runs → `if` is false → flow stops |

---

### 🗂️ 8. `rememberCoroutineScope` — Coroutines in Event Handlers

`rememberCoroutineScope` gives you a `CoroutineScope` you can use
**outside** of `LaunchedEffect` — perfect for button click handlers.

```kotlin
val scope = rememberCoroutineScope()

Button(onClick = {
    scope.launch {          // ✅ Safe to launch from onClick
        val deferreds = tasks.mapIndexed { index, task ->
            async(Dispatchers.IO) { simulateDownload(task) { ... } }
        }
        deferreds.awaitAll()
    }
})
```

| API | When to Use |
|---|---|
| `LaunchedEffect` | Side effects triggered by state changes inside composition |
| `rememberCoroutineScope` | Coroutines started from user events (clicks, gestures) |

---

### 📦 9. `data class` + `copy()` — Immutable State Updates

The `DownloadTask` data class represents each file's state. Compose needs
**new object references** to detect changes — `copy()` makes this clean.

```kotlin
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

// ✅ Creates a new object with only downloadedSize changed
tasks[index] = tasks[index].copy(downloadedSize = downloaded)
```

| Feature | Benefit |
|---|---|
| `data class` | Auto-generates `equals`, `hashCode`, `copy`, `toString` |
| `copy()` | Creates a modified clone — original is untouched |
| Immutable fields (`val`) | Prevents accidental mutation — safe across threads |
| Computed property | `progress` auto-calculates from `downloadedSize / totalSize` |

---

### ⚡ 10. `mutableStateListOf` — Reactive List in Compose

`mutableStateListOf` is a Compose-observable list — any change to its
elements **automatically triggers recomposition** of dependent UI.

```kotlin
val tasks = remember {
    mutableStateListOf(
        DownloadTask(1, "photo.jpg",    1000),
        DownloadTask(2, "video.mp4",    5000),
        DownloadTask(3, "document.pdf",  800),
        DownloadTask(4, "music.mp3",    3000),
    )
}

// Replacing an element notifies Compose to recompose
tasks[index] = tasks[index].copy(status = DownloadTask.Status.DOWNLOADING)
```

| API | Observable? | Use Case |
|---|---|---|
| `mutableStateOf(list)` | ✅ Only on reassignment | Replace entire list |
| `mutableStateListOf(...)` | ✅ On any element change | Modify individual items |

---

### 🗂️ Summary — All Concepts at a Glance

| # | Concept | Where Used in Code |
|---|---|---|
| 1 | Coroutines basics | All async download logic in `scope.launch {}` |
| 2 | `launch` | Starting the outer download orchestration coroutine |
| 3 | `async` / `awaitAll` | Running all 4 downloads concurrently, collecting results |
| 4 | Suspend functions | `simulateDownload()`, `delay()` inside download loop |
| 5 | `Dispatchers.IO` | Background thread pool for each `async` download block |
| 6 | Kotlin Flow | `tickerFlow()` emitting elapsed seconds every 1000ms |
| 7 | `LaunchedEffect` | Collecting ticker flow, restarts when `isDownloading` changes |
| 8 | `rememberCoroutineScope` | Launching downloads from the Button's `onClick` handler |
| 9 | `data class` + `copy()` | Immutable task state updates triggering Compose recomposition |
| 10 | `mutableStateListOf` | Observable task list — individual item updates recompose UI |

---

## 🛠️ Tech Stack

<div align="center">

[![My Skills](https://skillicons.dev/icons?i=kotlin,androidstudio,gradle,git,github&theme=dark)](https://skillicons.dev)

</div>

<br/>

| Category | Technology | Purpose |
|---|---|---|
| 🌐 **Language** | Kotlin 1.9+ | Primary programming language |
| 🧵 **Async** | Kotlinx Coroutines | `launch`, `async`, `await`, `Flow` |
| 🎨 **UI Framework** | Jetpack Compose | Declarative modern UI toolkit |
| 🖌️ **Design System** | Material 3 | Components, theming & color |
| 🧠 **State Management** | `mutableStateListOf`, `mutableStateOf` | Reactive UI state |
| 🔁 **Lifecycle Coroutines** | `LaunchedEffect`, `rememberCoroutineScope` | Compose-safe async |
| 🏛️ **Architecture** | Single Activity + Compose | Minimal, focused structure |
| 🔧 **Build System** | Gradle (Kotlin DSL) | Build and dependency automation |

---

## 🏗️ Architecture

Coroutine Demo follows a **Compose-first, coroutines-powered architecture** — all logic
lives inside the composable, orchestrated through Compose state and coroutine scopes.

### 📐 Architecture Diagram

```mermaid
graph TB
    subgraph UI["🎨 UI Layer (Jetpack Compose)"]
        MA[MainActivity.kt]
        DS[DownloaderScreen Composable]
        PB[LinearProgressIndicator × 4]
        BTN[Start Button]
        RST[Reset Button]
        LOG[Log Messages Text]
        TMR[Elapsed Timer Text]
    end

    subgraph State["⚡ State Layer (Compose State APIs)"]
        TL[mutableStateListOf — tasks: DownloadTask × 4]
        IS[mutableStateOf — isDownloading: Boolean]
        ES[mutableIntStateOf — elapsedSeconds: Int]
        LM[mutableStateOf — logMessages: List String]
    end

    subgraph Async["🧵 Coroutine Layer"]
        LE[LaunchedEffect — isDownloading key]
        SC[rememberCoroutineScope]
        TF[tickerFlow — Cold Flow — 1000ms interval]
        LCH[scope.launch — outer download job]
        ASY[async × 4 — Dispatchers.IO — parallel downloads]
        AWA[awaitAll — collects all results]
    end

    subgraph Logic["🧮 Domain Logic"]
        DT[DownloadTask data class]
        SD[simulateDownload suspend fun]
        PR[progress computed property]
        ST[Status enum — PENDING DOWNLOADING COMPLETED FAILED]
    end

    MA --> DS
    DS --> PB & BTN & RST & LOG & TMR
    DS --> State
    TL --> PB
    IS --> BTN
    ES --> TMR
    LM --> LOG
    BTN --> SC --> LCH --> ASY --> SD
    SD --> TL
    ASY --> AWA --> IS & LM
    LE --> TF --> ES
    IS --> LE
    DT --> ST & PR
```

### 🔄 Concurrent Download Flow

```mermaid
sequenceDiagram
    participant User as 👤 User
    participant UI as 🎨 Compose UI
    participant Scope as 🧵 CoroutineScope
    participant IO as ⚙️ Dispatchers.IO
    participant SD as 📄 simulateDownload()

    User->>UI: Taps "Start All Downloads"
    UI->>Scope: scope.launch { }
    Scope->>IO: async { } × 4 — all launched simultaneously

    par Parallel Downloads
        IO->>SD: simulateDownload(photo.jpg)
        IO->>SD: simulateDownload(video.mp4)
        IO->>SD: simulateDownload(document.pdf)
        IO->>SD: simulateDownload(music.mp3)
    end

    loop Every chunk (×10 per file)
        SD->>UI: onProgress(chunkSize × i) → tasks[i].copy(downloadedSize)
        UI->>UI: Recompose → LinearProgressIndicator updates
    end

    SD-->>IO: returns true / false (10% failure chance)
    IO-->>Scope: awaitAll() collects all results
    Scope->>UI: logMessages updated, isDownloading = false
    UI->>User: ✅ / ❌ Results shown in log
```

### 🌊 Flow Timer Lifecycle

```mermaid
sequenceDiagram
    participant IS as ⚡ isDownloading State
    participant LE as 🔁 LaunchedEffect
    participant TF as 🌊 tickerFlow
    participant UI as 🎨 Elapsed Timer Text

    IS->>LE: isDownloading = true → LaunchedEffect relaunches
    LE->>TF: tickerFlow(1000L).collect { }
    loop Every 1 second
        TF->>LE: emit(0), emit(1), emit(2)...
        LE->>UI: elapsedSeconds = tick → Recompose
        UI->>UI: Text("Elapsed: Xs") updates
    end
    IS->>LE: isDownloading = false → LaunchedEffect relaunches
    LE->>TF: if(isDownloading) is false → collect never called
    TF->>TF: Flow cancelled — no more emissions
```

### 🧱 Layer Responsibilities

| Layer | Component | Responsibility |
|---|---|---|
| **UI** | `DownloaderScreen` | Renders task list, progress bars, timer, log |
| **State** | `mutableStateListOf`, `mutableStateOf` | Holds reactive task list and UI flags |
| **Async — Events** | `rememberCoroutineScope` | Launches downloads from button click |
| **Async — Effects** | `LaunchedEffect` | Runs Flow ticker tied to `isDownloading` |
| **Concurrency** | `async` + `Dispatchers.IO` | Runs all 4 downloads in parallel |
| **Domain** | `DownloadTask`, `simulateDownload` | Data model and business simulation logic |
| **Streaming** | `tickerFlow` | Cold Flow producing elapsed-second ticks |

---

## ⚙️ Getting Started

### Prerequisites

- ✅ Android Studio **Giraffe** or newer
- ✅ JDK **17+**
- ✅ Android device or emulator running **API 24+** (Android 7.0)
- ✅ Kotlin **1.9.0+**
- ✅ `kotlinx-coroutines-android` dependency in `build.gradle`

### Installation

**1. Clone the repository**

```bash
git clone https://github.com/atanucsejgec/CoroutineDemo.git
cd CoroutineDemo
```

**2. Open in Android Studio**

```
File → Open → Select the cloned CoroutineDemo folder
```

**3. Verify Coroutines Dependency in `build.gradle.kts`**

```kotlin
dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
    // Compose BOM and other deps...
}
```

**4. Sync Gradle**

```bash
./gradlew build
```

**5. Run the App**

```bash
# Via terminal
./gradlew installDebug

# Or press Shift + F10 in Android Studio
```

> 💡 No API keys or external configurations needed — just clone and run!

---

## 🧪 Running Tests

```bash
# ✅ Run all Unit Tests
./gradlew test

# ✅ Run Instrumented UI Tests (requires connected device or emulator)
./gradlew connectedAndroidTest

# ✅ Run with verbose output for debugging
./gradlew test --info
```

### Suggested Test Cases

| Test | Type | What to Verify |
|---|---|---|
| `simulateDownload` returns `true` on success | Unit | Progress reaches `totalSize` |
| `simulateDownload` returns `false` on failure | Unit | Status set to `FAILED` |
| `DownloadTask.progress` calculation | Unit | `downloadedSize / totalSize` is correct |
| All 4 tasks complete concurrently | Instrumented | `awaitAll` collects 4 results |
| Reset button clears all state | Instrumented | All tasks back to `PENDING` |
| Ticker increments each second | Unit | `tickerFlow(1000)` emits 0,1,2... |

---

## 📦 Project Structure

```
📦 com.apk.coroutinedemo
│
├── 📄 MainActivity.kt                  # 🏠 App entry point + full UI + coroutine logic
│   │
│   ├── 📊 DownloadTask (data class)    # Domain model for each file download
│   │   ├── Status enum                 #   PENDING | DOWNLOADING | COMPLETED | FAILED
│   │   └── progress (computed val)     #   downloadedSize / totalSize → Float 0..1
│   │
│   ├── 🔀 simulateDownload()           # Suspend function — simulates chunked download
│   │   ├── delay() — non-blocking      #   Pauses coroutine without blocking thread
│   │   ├── Random failure logic        #   10% chance of failure after chunk 3
│   │   └── onProgress callback         #   Reports each chunk back to UI
│   │
│   ├── 🌊 tickerFlow()                 # Cold Flow — emits Int every intervalMs
│   │   ├── flow { } builder            #   Defines emission logic
│   │   └── emit(count++)               #   Sends incrementing value to collector
│   │
│   └── 🎨 DownloaderScreen()           # Main Composable — full UI
│       ├── mutableStateListOf(tasks)   #   Reactive list of DownloadTask objects
│       ├── mutableStateOf(isDownloading)  # Controls button + flow lifecycle
│       ├── mutableIntStateOf(elapsed)  #   Elapsed seconds from Flow
│       ├── mutableStateOf(logMessages) #   Appended result log
│       ├── LaunchedEffect(isDownloading)  # Collects tickerFlow while downloading
│       ├── rememberCoroutineScope()    #   Scope for button-click coroutines
│       ├── scope.launch { }            #   Outer coroutine — orchestrates downloads
│       ├── async(Dispatchers.IO) × 4  #   Parallel download coroutines
│       ├── awaitAll()                  #   Waits for all 4 to finish
│       ├── LinearProgressIndicator     #   Per-task progress bar
│       └── Status-aware colors         #   Green ✅ / Red ❌ / Primary ⬇️
│
└── 📂 ui/theme/
    ├── 🎨 Color.kt                     # Material 3 color palette
    ├── 🔤 Typography.kt                # Text styles
    └── 🖌️ Theme.kt                    # App theme setup
```

---

## 🗺️ Roadmap

```mermaid
graph LR
    subgraph DONE["✅ Completed"]
        A[Concurrent async Downloads]
        B[Live Progress Bars]
        C[Kotlin Flow Timer]
        D[Random Failure Simulation]
        E[Activity Log]
        F[Reset Functionality]
        G[Status-Aware Colors]
        H[Dispatchers.IO Usage]
    end

    subgraph WIP["🔄 In Progress"]
        I[Unit Test Coverage]
        J[Instrumented UI Tests]
    end

    subgraph PLAN["📋 Planned"]
        K[Individual Cancel per Download]
        L[Retry Failed Downloads Only]
        M[ViewModel + StateFlow Migration]
        N[Real HTTP Downloads via Ktor]
        O[Download Queue with Priority]
        P[Notification Progress Updates]
    end

    DONE --> WIP --> PLAN
```

| Status | Feature |
|---|---|
| ✅ Done | Concurrent downloads with `async` + `awaitAll` |
| ✅ Done | Live per-file `LinearProgressIndicator` |
| ✅ Done | Cold Flow elapsed-time ticker |
| ✅ Done | Random failure simulation (10% per chunk) |
| ✅ Done | Real-time activity log with ✅ / ❌ |
| ✅ Done | One-tap reset to `PENDING` state |
| ✅ Done | Status-aware progress bar colors |
| ✅ Done | `Dispatchers.IO` for all background work |
| 🔄 In Progress | Unit test coverage for domain logic |
| 🔄 In Progress | Compose UI instrumented tests |
| 📋 Planned | Cancel individual in-progress downloads |
| 📋 Planned | Retry only failed tasks |
| 📋 Planned | Migrate to `ViewModel` + `StateFlow` |
| 📋 Planned | Real network downloads via Ktor or OkHttp |
| 💡 Idea | Priority download queue management |
| 💡 Idea | Notification-based progress reporting |

---

## 🤝 Contributing

Contributions are **always welcome**! 🚀

```mermaid
gitGraph
   commit id: "Initial Commit"
   branch feature/CancelDownload
   checkout feature/CancelDownload
   commit id: "Add cancel per task"
   commit id: "Write coroutine cancel tests"
   checkout main
   merge feature/CancelDownload id: "Merge PR ✅"
   commit id: "Release 🚀"
```

**Steps to Contribute:**

1. **Fork** the project

2. **Create** your feature branch
   ```bash
   git checkout -b feature/AmazingFeature
   ```

3. **Commit** your changes using Conventional Commits
   ```bash
   git commit -m "feat: add cancel individual download support"
   ```

4. **Push** to your branch
   ```bash
   git push origin feature/AmazingFeature
   ```

5. **Open** a Pull Request 🎉

### 📋 Commit Convention

| Prefix | Purpose | Example |
|---|---|---|
| `feat:` | New feature | `feat: add retry failed downloads` |
| `fix:` | Bug fix | `fix: progress exceeds 100% on fast network` |
| `refactor:` | Code refactor | `refactor: extract download logic to ViewModel` |
| `test:` | Add/update tests | `test: add unit test for simulateDownload` |
| `docs:` | Documentation update | `docs: update coroutine concepts in README` |
| `chore:` | Config or build changes | `chore: update coroutines version to 1.8` |
| `style:` | UI or styling tweaks | `style: update failed state color to deep red` |

### 📋 Contribution Guidelines

- Follow **Kotlin coding conventions** throughout
- Write **unit tests** for any new logic added
- Keep Composables **small, focused and reusable**
- Follow **Material 3** guidelines for any UI changes
- Use **structured concurrency** — never launch unscoped coroutines
- Follow **conventional commits** for all commit messages
- Update **README** for any structural or feature changes

---

## 👥 Contributors

<div align="center">

[![Contributors](https://contrib.rocks/image?repo=atanucsejgec/CoroutineDemo)](https://github.com/atanucsejgec/CoroutineDemo/graphs/contributors)

*Made with [contrib.rocks](https://contrib.rocks)*

</div>

---

## 📄 License

Distributed under the **MIT License**. See [`LICENSE`](LICENSE) for full details.

```
MIT License

Copyright (c) 2024 Atanu Biswas

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in
all copies or substantial portions of the Software.
```

---

## 📬 Contact

<div align="center">

**Atanu Biswas**

[![GitHub](https://img.shields.io/badge/GitHub-atanucsejgec-181717?style=for-the-badge&logo=github)](https://github.com/atanucsejgec)
[![Project](https://img.shields.io/badge/Project-CoroutineDemo-79C6FF?style=for-the-badge&logo=android)](https://github.com/atanucsejgec/CoroutineDemo)

📌 **Project Link:** [https://github.com/atanucsejgec/CoroutineDemo](https://github.com/atanucsejgec/CoroutineDemo)

</div>

---

<div align="center">

### ⭐ If this Coroutine Demo levelled up your async skills, drop a Star — it really means a lot! ⭐

<img src="https://capsule-render.vercel.app/api?type=waving&color=gradient&customColorList=6,12,20&height=120&section=footer"/>

</div>

package com.example.hello

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.FileProvider
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.File
import java.net.HttpURLConnection
import java.net.URL

// =========================================================
//  ★ GitHub 自動更新（獨立檔案，唔怕被誤刪）
// =========================================================

/** ⚠️ 改呢度做你自己嘅 repo，例如 "joashliu/HelloApk" */
private const val GITHUB_REPO = "joashliu/HelloApk"

data class GitHubRelease(
    val version: String,
    val body: String,
    val downloadUrl: String
)

sealed class ReleaseResult {
    data class Success(val release: GitHubRelease) : ReleaseResult()
    data class Failure(val reason: String) : ReleaseResult()
}

suspend fun checkLatestRelease(repoPath: String = GITHUB_REPO): ReleaseResult =
    withContext(Dispatchers.IO) {
        try {
            val conn = URL("https://api.github.com/repos/$repoPath/releases/latest")
                .openConnection() as HttpURLConnection
            conn.requestMethod = "GET"
            conn.setRequestProperty("Accept", "application/vnd.github.v3+json")
            conn.setRequestProperty("User-Agent", "LedgerApp")
            conn.connectTimeout = 10000
            conn.readTimeout = 10000
            try {
                val code = conn.responseCode
                if (code == 404) return@withContext ReleaseResult.Failure("Repo 唔存在或係私有 (404)")
                if (code == 403) return@withContext ReleaseResult.Failure("GitHub API 限流 (403)")
                if (code != 200) return@withContext ReleaseResult.Failure("HTTP $code")

                val json = JSONObject(conn.inputStream.bufferedReader().readText())
                val tagName = json.optString("tag_name", "")
                val body = json.optString("body", "")
                val assets = json.optJSONArray("assets")

                if (tagName.isBlank()) {
                    return@withContext ReleaseResult.Failure("Release 冇 tag_name")
                }
                if (assets == null || assets.length() == 0) {
                    return@withContext ReleaseResult.Failure("Release「$tagName」冇任何附件")
                }

                var apkUrl = ""
                val names = StringBuilder()
                for (i in 0 until assets.length()) {
                    val asset = assets.getJSONObject(i)
                    val name = asset.optString("name", "")
                    if (names.isNotEmpty()) names.append(", ")
                    names.append(name)
                    if (name.endsWith(".apk", ignoreCase = true)) {
                        apkUrl = asset.optString("browser_download_url", "")
                    }
                }
                if (apkUrl.isBlank()) {
                    return@withContext ReleaseResult.Failure(
                        "Release「$tagName」冇 .apk 附件（現有：$names）"
                    )
                }
                ReleaseResult.Success(
                    GitHubRelease(version = tagName, body = body, downloadUrl = apkUrl)
                )
            } finally {
                conn.disconnect()
            }
        } catch (e: Exception) {
            ReleaseResult.Failure("網絡錯誤：${e.message}")
        }
    }

fun isNewerVersion(latest: String, current: String): Boolean {
    val l = latest.removePrefix("v").split(".").mapNotNull { it.toIntOrNull() }
    val c = current.removePrefix("v").split(".").mapNotNull { it.toIntOrNull() }
    for (i in 0 until maxOf(l.size, c.size)) {
        val lv = l.getOrElse(i) { 0 }
        val cv = c.getOrElse(i) { 0 }
        if (lv > cv) return true
        if (lv < cv) return false
    }
    return false
}

fun getCurrentVersion(context: Context): String = try {
    context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: "1.0"
} catch (_: Exception) { "1.0" }

suspend fun downloadApk(context: Context, url: String, fileName: String): File? =
    withContext(Dispatchers.IO) {
        try {
            val conn = URL(url).openConnection() as HttpURLConnection
            conn.connectTimeout = 15000
            conn.readTimeout = 30000
            try {
                if (conn.responseCode != 200) return@withContext null
                val apkDir = File(context.cacheDir, "apk").apply { mkdirs() }
                val apkFile = File(apkDir, fileName)
                conn.inputStream.use { input ->
                    apkFile.outputStream().use { output -> input.copyTo(output) }
                }
                apkFile
            } finally {
                conn.disconnect()
            }
        } catch (_: Exception) {
            null
        }
    }

fun installApk(context: Context, apkFile: File) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        if (!context.packageManager.canRequestPackageInstalls()) {
            val intent = Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES).apply {
                data = Uri.parse("package:${context.packageName}")
            }
            context.startActivity(intent)
            Toast.makeText(context, "請允許安裝未知來源應用後重試", Toast.LENGTH_LONG).show()
            return
        }
    }
    val apkUri = FileProvider.getUriForFile(
        context, "${context.packageName}.fileprovider", apkFile
    )
    val installIntent = Intent(Intent.ACTION_VIEW).apply {
        setDataAndType(apkUri, "application/vnd.android.package-archive")
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }
    context.startActivity(installIntent)
}

// =========================================================
//  ★ State holder（俾 MainApp 用）
// =========================================================
class GitHubUpdateState {
    var isChecking by mutableStateOf(false)
        internal set
    var pendingRelease by mutableStateOf<GitHubRelease?>(null)
        internal set

    fun triggerCheck(context: Context, scope: CoroutineScope) {
        if (isChecking) return
        isChecking = true
        scope.launch {
            try {
                when (val result = checkLatestRelease(GITHUB_REPO)) {
                    is ReleaseResult.Success -> {
                        val currentVer = getCurrentVersion(context)
                        if (isNewerVersion(result.release.version, currentVer)) {
                            pendingRelease = result.release
                        } else {
                            Toast.makeText(
                                context,
                                "已是最新版本（App：$currentVer，GitHub：${result.release.version}）",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
                    is ReleaseResult.Failure -> {
                        Toast.makeText(
                            context,
                            "檢查失敗：${result.reason}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            } finally {
                isChecking = false
            }
        }
    }
}

@Composable
fun rememberGitHubUpdateState(): GitHubUpdateState =
    remember { GitHubUpdateState() }

// =========================================================
//  ★ 更新 Dialog（俾 MainApp 直接 call）
// =========================================================
@Composable
fun GitHubUpdateDialog(state: GitHubUpdateState) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    state.pendingRelease?.let { release ->
        AlertDialog(
            onDismissRequest = { state.pendingRelease = null },
            title = {
                Text(
                    "發現新版本 ${release.version}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp
                )
            },
            text = {
                Column(
                    Modifier
                        .fillMaxWidth()
                        .heightIn(max = 300.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    Text(
                        release.body.ifBlank { "（此版本沒有提供更新說明）" },
                        fontSize = 13.sp
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    scope.launch {
                        val apk = downloadApk(context, release.downloadUrl, "update.apk")
                        if (apk != null) {
                            state.pendingRelease = null
                            installApk(context, apk)
                        } else {
                            Toast.makeText(context, "下載失敗，請檢查網絡", Toast.LENGTH_SHORT).show()
                        }
                    }
                }) {
                    Text("立即更新", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { state.pendingRelease = null }) {
                    Text("稍後")
                }
            },
            shape = RoundedCornerShape(20.dp)
        )
    }
}

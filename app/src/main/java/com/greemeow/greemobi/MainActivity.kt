package com.greemeow.greemobi

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import org.json.JSONObject

class MainActivity : Activity() {
    private lateinit var desktop: WebView
    private val openFileRequest = 4102

    @Suppress("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(12, 18, 30)
        window.navigationBarColor = android.graphics.Color.rgb(12, 18, 30)

        desktop = WebView(this).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.allowFileAccess = true
            settings.allowContentAccess = false
            settings.allowFileAccessFromFileURLs = false
            settings.allowUniversalAccessFromFileURLs = false
            webViewClient = WebViewClient()
            webChromeClient = WebChromeClient()
            addJavascriptInterface(GreemojiBridge(), "Greemobi")
            loadUrl("file:///android_asset/desktop.html")
        }
        setContentView(desktop)
    }

    inner class GreemojiBridge {
        @JavascriptInterface
        fun chooseFile() {
            runOnUiThread {
                val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                    addCategory(Intent.CATEGORY_OPENABLE)
                    type = "*/*"
                }
                startActivityForResult(intent, openFileRequest)
            }
        }

        @JavascriptInterface
        fun requestOverlayPermission() {
            runOnUiThread {
                if (Settings.canDrawOverlays(this@MainActivity)) {
                    desktop.evaluateJavascript("window.onOverlayPermission(true)", null)
                } else {
                    val intent = Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                    startActivity(intent)
                }
            }
        }

        @JavascriptInterface
        fun deviceInfo(): String {
            return JSONObject().apply {
                put("android", android.os.Build.VERSION.RELEASE ?: "unknown")
                put("sdk", android.os.Build.VERSION.SDK_INT)
                put("model", android.os.Build.MODEL ?: "Android device")
                put("abi", android.os.Build.SUPPORTED_ABIS.firstOrNull() ?: "unknown")
                put("overlay", Settings.canDrawOverlays(this@MainActivity))
            }.toString()
        }
    }

    @Deprecated("Deprecated in Android API Activity; retained for Android 10 compatibility")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == openFileRequest && resultCode == RESULT_OK) {
            val uri = data?.data ?: return
            val name = queryDisplayName(uri)
            val safeName = JSONObject.quote(name)
            desktop.evaluateJavascript("window.onFileChosen($safeName)", null)
        }
    }

    private fun queryDisplayName(uri: Uri): String {
        var result = "Selected file"
        contentResolver.query(uri, arrayOf(android.provider.OpenableColumns.DISPLAY_NAME), null, null, null)
            ?.use { cursor ->
                if (cursor.moveToFirst()) {
                    val index = cursor.getColumnIndex(android.provider.OpenableColumns.DISPLAY_NAME)
                    if (index >= 0) result = cursor.getString(index) ?: result
                }
            }
        return result
    }

    @Deprecated("Deprecated in Android API; retained for Android 10 compatibility")
    override fun onBackPressed() {
        desktop.evaluateJavascript("window.handleAndroidBack()", null)
    }
}

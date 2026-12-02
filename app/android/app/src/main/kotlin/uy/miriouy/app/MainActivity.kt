package uy.miriouy.app

import android.os.Build
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.plugin.common.MethodChannel

class MainActivity : FlutterActivity() {
    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)
        // Solo la versión de Android, para el reporte de problemas. Nada del modelo ni de identificadores.
        MethodChannel(flutterEngine.dartExecutor.binaryMessenger, "uy.miriouy.app/sistema")
            .setMethodCallHandler { call, result ->
                if (call.method == "versionAndroid") {
                    result.success("${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT})")
                } else {
                    result.notImplemented()
                }
            }
    }
}

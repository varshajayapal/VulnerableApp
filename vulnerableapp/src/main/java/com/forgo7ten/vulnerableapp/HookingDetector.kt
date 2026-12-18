package com.forgo7ten.vulnerableapp

object HookingDetector {
    private val HOOK_PACKAGES = listOf("de.robv.android.xposed.installer", "com.saurik.substrate", "com.topjohnwu.magisk")
    private val MAPS_MARKERS = listOf("XposedBridge.jar", "com.saurik.substrate", "frida")

    fun isMapsContaminated(): Boolean = try {
        java.io.BufferedReader(java.io.FileReader("/proc/${android.os.Process.myPid()}/maps")).useLines {
            lines -> lines.any { line -> MAPS_MARKERS.any { line.contains(it, ignoreCase = true) } }
        }
    } catch (e: Exception) { false }

    fun isHookingPackageInstalled(context: android.content.Context): Boolean =
        HOOK_PACKAGES.any { pkg ->
            try { context.packageManager.getApplicationInfo(pkg, 0); true } catch (e: Exception) { false }
        }

    fun isFridaServerListening(): Boolean = try {
        java.net.Socket().use { it.connect(java.net.InetSocketAddress("127.0.0.1", 27042), 50) }
        true
    } catch (e: Exception) { false }

    fun isHooked(context: android.content.Context): Boolean =
        isMapsContaminated() || isHookingPackageInstalled(context) || isFridaServerListening()
}

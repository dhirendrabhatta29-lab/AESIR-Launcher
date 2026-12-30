package app.aesir.motion

import io.github.libxposed.api.XposedModule
import io.github.libxposed.api.XposedModuleInterface.PackageReadyParam

/** Optional modern libxposed entry point. Target-specific hooks are added only after device mapping. */
class MotionEntry : XposedModule() {
    override fun onPackageReady(param: PackageReadyParam) {
        when (param.packageName) {
            "com.sec.android.app.launcher", "com.android.systemui" -> Unit
            else -> return
        }
    }
}

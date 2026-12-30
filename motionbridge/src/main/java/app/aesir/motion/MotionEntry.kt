package app.aesir.motion

import android.graphics.RectF
import android.util.Log
import io.github.libxposed.api.XposedInterface.Hooker
import io.github.libxposed.api.XposedModule
import io.github.libxposed.api.XposedModuleInterface.PackageReadyParam
import java.lang.reflect.Method

/** Optional One UI Home transition adjustment; the launcher app never depends on this module. */
class MotionEntry : XposedModule() {
    override fun onPackageReady(param: PackageReadyParam) {
        if (param.packageName != ONE_UI_HOME) return

        try {
            val runner = Class.forName(SPRING_RUNNER, false, param.classLoader)
            val onUpdate: Method = runner.getDeclaredMethod("onUpdate", RectF::class.java, Float::class.javaPrimitiveType)
            hook(onUpdate)
                .setId("aesir.oneui.spring-progress.v1")
                .intercept(Hooker { chain ->
                    val progress = chain.getArg(1) as? Float
                    if (progress == null || !progress.isFinite() || progress <= 0f || progress >= 1f) {
                        chain.proceed()
                    } else {
                        // A restrained smoothstep blend keeps the spring endpoints intact and
                        // softens the middle of the window morph without changing frame pacing.
                        val smooth = progress * progress * (3f - 2f * progress)
                        val adjusted = progress + (smooth - progress) * PROGRESS_BLEND
                        chain.proceed(arrayOf(chain.getArg(0), adjusted))
                    }
                })
            log(Log.INFO, TAG, "One UI Home spring progress hook installed")
        } catch (error: Throwable) {
            log(Log.WARN, TAG, "One UI Home spring runner unavailable; leaving stock transition", error)
        }
    }

    private companion object {
        const val TAG = "AESIRMotion"
        const val ONE_UI_HOME = "com.sec.android.app.launcher"
        const val SPRING_RUNNER =
            "com.honeyspace.transition.anim.floating.animator.SpringAnimPlayer\$SpringAnimRunner"
        const val PROGRESS_BLEND = 0.14f
    }
}

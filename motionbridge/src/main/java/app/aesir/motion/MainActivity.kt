package app.aesir.motion

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(TextView(this).apply {
            text = "AESIR Motion Bridge\n\nOptional One UI hooks are isolated from AESIR Launcher. Hook behavior is being mapped against this phone before any system animation is changed."
            textSize = 18f
            setPadding(48, 72, 48, 48)
        })
    }
}

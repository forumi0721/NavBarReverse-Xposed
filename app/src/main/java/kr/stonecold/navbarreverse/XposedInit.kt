package kr.stonecold.navbarreverse

import android.util.Log
import io.github.libxposed.api.XposedModule
import io.github.libxposed.api.XposedModuleInterface.PackageReadyParam

class XposedInit : XposedModule() {
    override fun onPackageReady(param: PackageReadyParam) {
        if (param.packageName != "com.android.systemui") return
        val classNames = listOf(
            "com.android.systemui.statusbar.phone.NavigationBarInflaterView",
            "com.android.systemui.navigationbar.NavigationBarInflaterView"
        )
        val method = classNames.firstNotNullOfOrNull { name ->
            runCatching { Class.forName(name, false, param.classLoader).getDeclaredMethod("getDefaultLayout") }.getOrNull()
        } ?: run {
            log(Log.WARN, "NavBarReverse", "Navigation bar layout method not found")
            return
        }
        runCatching {
            method.isAccessible = true
            hook(method).intercept { chain ->
                val original = chain.proceed()
                if (original is String) reverseNavBarLayout(original) else original
            }
        }.onFailure { log(Log.ERROR, "NavBarReverse", "Unable to install navigation bar hook: $it") }
    }
}

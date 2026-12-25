package app.morphe.patches.hami.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

internal object Constants {
    val COMPATIBILITY_HAMI = Compatibility(
        name = "Hami Video",
        packageName = "com.cht.ottPlayer",
        apkFileType = ApkFileType.APK,
        appIconColor = 0x005AAA,
        signatures = setOf(
            // 由 Hami Video 7.12.1032 官方 APK 簽名證書 DER 計出嘅 SHA-256（2026-12-25 核實；舊值 6c86dadb… 同證書對唔上，已更正）。
            // 作用：只准 patch 真正由 Hami 官方簽名嘅 APK。
            "0897412ef9c9d775b02f41ba6b47155bea1cd9f3adfc8caeeb365be77a4447f7"
        ),
        targets = listOf(
            AppTarget(
                version = "7.12.1032",
                versionCode = 1032,
                minSdk = 25
            )
        )
    )
}

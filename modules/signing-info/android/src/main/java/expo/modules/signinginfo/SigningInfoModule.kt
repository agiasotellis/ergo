package expo.modules.signinginfo

import android.content.pm.PackageManager
import android.content.pm.Signature
import android.os.Build
import io.github.expo.modules.v2.ExpoModule
import io.github.expo.modules.v2.JS
import io.github.expo.modules.v2.Module
import io.github.expo.modules.v2.react.androidContext
import java.security.MessageDigest

/** Reports the SHA-1 fingerprints of the certificates this installed app is signed with. */
@ExpoModule("SigningInfo")
class SigningInfoModule : Module() {
  @JS
  fun getSigningSha1(): List<String> {
    val pm = androidContext.packageManager
    val name = androidContext.packageName
    val signatures: Array<Signature> = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
      val info = pm.getPackageInfo(name, PackageManager.GET_SIGNING_CERTIFICATES).signingInfo
      when {
        info == null -> emptyArray()
        info.hasMultipleSigners() -> info.apkContentsSigners
        else -> info.signingCertificateHistory
      }
    } else {
      @Suppress("DEPRECATION")
      pm.getPackageInfo(name, PackageManager.GET_SIGNATURES).signatures ?: emptyArray()
    }
    return signatures.map { sig ->
      MessageDigest.getInstance("SHA-1").digest(sig.toByteArray()).joinToString(":") { "%02X".format(it) }
    }.distinct()
  }
}

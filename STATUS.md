# Android build 56: success

Disk: /dev/mapper/cow-root  145G   55G   90G  39% /

- Commit: ade63d96b258d1044f8e0eb746e59d921447457e
- Run: https://github.com/agiasotellis/ergo/actions/runs/47089061018
- Release: https://github.com/agiasotellis/ergo/releases/tag/build-56

| Step | Result |
|---|---|
| install | success |
| typecheck | success |
| prebuild | success |
| gradle | success |
| collect | success |
| launch test | success |
| release | success |

Files:
    total 269788
    drwxr-xr-x  2 runner runner      4096 Dec  3 11:02 .
    drwxr-xr-x 16 runner runner      4096 Dec  3 11:02 ..
    -rw-r--r--  1 runner runner 103506899 Dec  3 11:02 ergo-1.0.0-build56.aab
    -rw-r--r--  1 runner runner 172737572 Dec  3 11:02 ergo-1.0.0-build56.apk

## Launch test
```
APP_RUNNING after ~70s
=== crash / fatal ===
12-03 11:04:40.634 D/AndroidRuntime( 4191): >>>>>> START com.android.internal.os.RuntimeInit uid 2000 <<<<<<
12-03 11:04:40.638 I/AndroidRuntime( 4191): Using default boot image
12-03 11:04:40.638 I/AndroidRuntime( 4191): Leaving lock profiling enabled
12-03 11:04:40.782 D/AndroidRuntime( 4191): Calling main entry com.android.commands.monkey.Monkey
12-03 11:04:40.869 I/AndroidRuntime( 4191): VM exiting with result code 0.

=== React Native / Expo ===
12-03 11:05:22.235 W/PeoplePU( 5045): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 11:05:22.235 W/PeoplePU( 5045): Caused by: android.os.RemoteException: Remote stack trace:
12-03 11:05:22.235 W/PeoplePU( 5045): java.lang.IllegalArgumentException: Unknown component: ComponentInfo{com.google.android.syncadapters.contacts/com.google.android.syncadapters.contacts.ContactsSyncAdapterService}
12-03 11:05:22.235 W/PeoplePU( 5045): 	at android.os.Parcel.createExceptionOrNull(Parcel.java:3061)
12-03 11:05:22.235 W/PeoplePU( 5045): 	at android.os.Parcel.createException(Parcel.java:3041)
12-03 11:05:22.235 W/PeoplePU( 5045): 	at android.os.Parcel.readException(Parcel.java:3024)
12-03 11:05:22.235 W/PeoplePU( 5045): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 11:05:22.236 W/PeoplePU( 5045): java.lang.IllegalArgumentException: Unknown component: ComponentInfo{com.google.android.syncadapters.contacts/com.google.android.syncadapters.contacts.ProxyGalProvider}
12-03 11:05:22.236 W/PeoplePU( 5045): 	at android.os.Parcel.createExceptionOrNull(Parcel.java:3061)
12-03 11:05:22.236 W/PeoplePU( 5045): 	at android.os.Parcel.createException(Parcel.java:3041)
12-03 11:05:22.236 W/PeoplePU( 5045): 	at android.os.Parcel.readException(Parcel.java:3024)
12-03 11:05:22.236 W/PeoplePU( 5045): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 11:05:22.285 E/PhoneInterfaceManager( 1041): isVoNrEnabled: CommandException: com.android.internal.telephony.CommandException: REQUEST_NOT_SUPPORTED
12-03 11:05:22.285 E/PhoneInterfaceManager( 1041): isVoNrEnabled: CommandException: com.android.internal.telephony.CommandException: REQUEST_NOT_SUPPORTED
12-03 11:05:22.381 E/SystemServiceRegistry( 5306): android.os.ServiceManager$ServiceNotFoundException: No service published for: ethernet
12-03 11:05:22.393 W/BaseSearchIndex( 5306): Error initial controller
12-03 11:05:23.707 W/Vision  ( 5045): Error loading optional module com.google.android.gms.vision.ocr: ahbb: No acceptable module com.google.android.gms.vision.ocr found. Local version is 0 and remote version is 0.
12-03 11:05:23.723 W/Vision  ( 5045): Error loading optional module com.google.android.gms.vision.ocr: ahbb: No acceptable module com.google.android.gms.vision.ocr found. Local version is 0 and remote version is 0.
12-03 11:05:23.755 W/NetworkScheduler( 4958): java.lang.IllegalArgumentException: Only the following extra parameter types are supported: Integer, Long, Double, String, Boolean, and nested Bundles with the same restrictions.
12-03 11:05:24.296 E/HardwareInfoFeatureProviderImpl( 5306): java.lang.NumberFormatException: For input string: "E"
12-03 11:05:24.305 W/BaseSearchIndex( 5306): Error initial controller
12-03 11:05:24.319 E/HardwareInfoFeatureProviderImpl( 5306): java.lang.NumberFormatException: For input string: "E"
12-03 11:05:24.356 W/BaseSearchIndex( 5306): Error initial controller
12-03 11:05:24.391 W/BaseSearchIndex( 5306): Error initial controller
12-03 11:05:24.425 E/A       ( 1701): onError
12-03 11:05:24.427 E/cr_CronetUrlRequestContext( 1701): Exception in upload method
12-03 11:05:24.427 E/cr_CronetUrlRequestContext( 1701): com.google.android.apps.gsa.shared.r.d: Error code: 262182
12-03 11:05:24.537 W/CorpusConfigHelper( 1701): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 11:05:24.537 W/CorpusConfigHelper( 1701): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
12-03 11:05:24.681 W/PeoplePU( 5045): java.lang.IllegalArgumentException: Unknown component: ComponentInfo{com.google.android.syncadapters.contacts/com.google.android.syncadapters.contacts.ContactsSyncAdapterService}
12-03 11:05:24.681 W/PeoplePU( 5045): 	at android.os.Parcel.createExceptionOrNull(Parcel.java:3061)
12-03 11:05:24.681 W/PeoplePU( 5045): 	at android.os.Parcel.createException(Parcel.java:3041)
12-03 11:05:24.681 W/PeoplePU( 5045): 	at android.os.Parcel.readException(Parcel.java:3024)
12-03 11:05:24.681 W/PeoplePU( 5045): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 11:05:24.681 W/PeoplePU( 5045): Caused by: android.os.RemoteException: Remote stack trace:
12-03 11:05:24.683 W/PeoplePU( 5045): java.lang.IllegalArgumentException: Unknown component: ComponentInfo{com.google.android.syncadapters.contacts/com.google.android.syncadapters.contacts.ContactsSyncAdapterService}
12-03 11:05:24.683 W/PeoplePU( 5045): 	at android.os.Parcel.createExceptionOrNull(Parcel.java:3061)
12-03 11:05:24.683 W/PeoplePU( 5045): 	at android.os.Parcel.createException(Parcel.java:3041)
12-03 11:05:24.683 W/PeoplePU( 5045): 	at android.os.Parcel.readException(Parcel.java:3024)
12-03 11:05:24.683 W/PeoplePU( 5045): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 11:05:24.683 W/PeoplePU( 5045): java.lang.IllegalArgumentException: Unknown component: ComponentInfo{com.google.android.syncadapters.contacts/com.google.android.syncadapters.contacts.ProxyGalProvider}
12-03 11:05:24.683 W/PeoplePU( 5045): 	at android.os.Parcel.createExceptionOrNull(Parcel.java:3061)
12-03 11:05:24.683 W/PeoplePU( 5045): 	at android.os.Parcel.createException(Parcel.java:3041)
12-03 11:05:24.683 W/PeoplePU( 5045): 	at android.os.Parcel.readException(Parcel.java:3024)
12-03 11:05:24.683 W/PeoplePU( 5045): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 11:05:24.726 W/CorpusConfigHelper( 1701): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 11:05:24.726 W/CorpusConfigHelper( 1701): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
12-03 11:05:24.854 W/CorpusConfigHelper( 1701): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 11:05:24.854 W/CorpusConfigHelper( 1701): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
12-03 11:05:24.866 E/PhoneInterfaceManager( 1041): isVoNrEnabled: CommandException: com.android.internal.telephony.CommandException: REQUEST_NOT_SUPPORTED
12-03 11:05:24.866 E/PhoneInterfaceManager( 1041): isVoNrEnabled: CommandException: com.android.internal.telephony.CommandException: REQUEST_NOT_SUPPORTED
12-03 11:05:24.985 E/SystemServiceRegistry( 5306): android.os.ServiceManager$ServiceNotFoundException: No service published for: ethernet
12-03 11:05:25.015 W/BaseSearchIndex( 5306): Error initial controller
12-03 11:05:33.239 W/AsyncOperation( 4958): OperationException[Status{statusCode=Configuration snapshot too large. See go/ph-configuration-snapshot-too-large. Config package: com.google.android.apps.messaging#com.google.android.apps.messaging, resolution=null}]
12-03 11:05:33.359 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@a16e116} with executor MoreExecutors.directExecutor()
12-03 11:05:33.359 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:33.359 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@691a484} with executor MoreExecutors.directExecutor()
12-03 11:05:33.359 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:33.359 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@617f8a2} with executor MoreExecutors.directExecutor()
12-03 11:05:33.359 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:33.359 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@9c684f0} with executor MoreExecutors.directExecutor()
12-03 11:05:33.359 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:33.359 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@220fcee} with executor MoreExecutors.directExecutor()
12-03 11:05:33.359 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:33.360 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@627001c} with executor MoreExecutors.directExecutor()
12-03 11:05:33.360 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:33.360 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@9a3f9fa} with executor MoreExecutors.directExecutor()
12-03 11:05:33.360 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:33.373 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@d6936b4} with executor MoreExecutors.directExecutor()
12-03 11:05:33.373 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:33.375 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@4d3ce52} with executor MoreExecutors.directExecutor()
12-03 11:05:33.375 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:33.375 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@a533fd9} with executor MoreExecutors.directExecutor()
12-03 11:05:33.375 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:33.376 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@dbbd07f} with executor MoreExecutors.directExecutor()
12-03 11:05:33.376 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:33.376 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@faf0095} with executor MoreExecutors.directExecutor()
12-03 11:05:33.376 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:33.381 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@146f59b} with executor MoreExecutors.directExecutor()
12-03 11:05:33.381 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:33.382 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@2dcbc7c} with executor MoreExecutors.directExecutor()
12-03 11:05:33.382 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:36.750 W/CorpusConfigHelper( 1701): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 11:05:36.750 W/CorpusConfigHelper( 1701): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
12-03 11:05:36.801 E/HardwareInfoFeatureProviderImpl( 5306): java.lang.NumberFormatException: For input string: "E"
12-03 11:05:36.804 E/HardwareInfoFeatureProviderImpl( 5306): java.lang.NumberFormatException: For input string: "E"
12-03 11:05:36.831 W/BaseSearchIndex( 5306): Error initial controller
12-03 11:05:36.874 W/BaseSearchIndex( 5306): Error initial controller
12-03 11:05:36.947 W/BaseSearchIndex( 5306): Error initial controller
12-03 11:05:37.071 W/CorpusConfigHelper( 1701): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 11:05:37.071 W/CorpusConfigHelper( 1701): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
12-03 11:05:37.211 W/PeoplePU( 5045): java.lang.IllegalArgumentException: Unknown component: ComponentInfo{com.google.android.syncadapters.contacts/com.google.android.syncadapters.contacts.ContactsSyncAdapterService}
12-03 11:05:37.211 W/PeoplePU( 5045): 	at android.os.Parcel.createExceptionOrNull(Parcel.java:3061)
12-03 11:05:37.211 W/PeoplePU( 5045): 	at android.os.Parcel.createException(Parcel.java:3041)
12-03 11:05:37.211 W/PeoplePU( 5045): 	at android.os.Parcel.readException(Parcel.java:3024)
12-03 11:05:37.211 W/PeoplePU( 5045): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 11:05:37.211 W/PeoplePU( 5045): Caused by: android.os.RemoteException: Remote stack trace:
12-03 11:05:37.213 W/PeoplePU( 5045): java.lang.IllegalArgumentException: Unknown component: ComponentInfo{com.google.android.syncadapters.contacts/com.google.android.syncadapters.contacts.ContactsSyncAdapterService}
12-03 11:05:37.213 W/PeoplePU( 5045): 	at android.os.Parcel.createExceptionOrNull(Parcel.java:3061)
12-03 11:05:37.213 W/PeoplePU( 5045): 	at android.os.Parcel.createException(Parcel.java:3041)
12-03 11:05:37.213 W/PeoplePU( 5045): 	at android.os.Parcel.readException(Parcel.java:3024)
12-03 11:05:37.213 W/PeoplePU( 5045): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 11:05:37.234 W/PeoplePU( 5045): java.lang.IllegalArgumentException: Unknown component: ComponentInfo{com.google.android.syncadapters.contacts/com.google.android.syncadapters.contacts.ProxyGalProvider}
12-03 11:05:37.234 W/PeoplePU( 5045): 	at android.os.Parcel.createExceptionOrNull(Parcel.java:3061)
12-03 11:05:37.234 W/PeoplePU( 5045): 	at android.os.Parcel.createException(Parcel.java:3041)
12-03 11:05:37.234 W/PeoplePU( 5045): 	at android.os.Parcel.readException(Parcel.java:3024)
12-03 11:05:37.234 W/PeoplePU( 5045): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 11:05:37.257 W/CorpusConfigHelper( 1701): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 11:05:37.257 W/CorpusConfigHelper( 1701): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
12-03 11:05:37.389 W/Vision  ( 5045): Error loading optional module com.google.android.gms.vision.ocr: ahbb: No acceptable module com.google.android.gms.vision.ocr found. Local version is 0 and remote version is 0.
12-03 11:05:37.401 W/Vision  ( 5045): Error loading optional module com.google.android.gms.vision.ocr: ahbb: No acceptable module com.google.android.gms.vision.ocr found. Local version is 0 and remote version is 0.
12-03 11:05:37.443 W/NetworkScheduler( 4958): java.lang.IllegalArgumentException: Only the following extra parameter types are supported: Integer, Long, Double, String, Boolean, and nested Bundles with the same restrictions.
12-03 11:05:37.450 E/PhoneInterfaceManager( 1041): isVoNrEnabled: CommandException: com.android.internal.telephony.CommandException: REQUEST_NOT_SUPPORTED
12-03 11:05:37.450 E/PhoneInterfaceManager( 1041): isVoNrEnabled: CommandException: com.android.internal.telephony.CommandException: REQUEST_NOT_SUPPORTED
12-03 11:05:37.550 E/SystemServiceRegistry( 5306): android.os.ServiceManager$ServiceNotFoundException: No service published for: ethernet
12-03 11:05:37.557 W/BaseSearchIndex( 5306): Error initial controller
12-03 11:05:38.040 E/d       ( 1701): RuntimeException while executing runnable cb{com.google.apps.tiktok.tracing.ej@fed1f8f} with executor MoreExecutors.directExecutor()
12-03 11:05:38.040 E/d       ( 1701): java.lang.NullPointerException: Attempt to read from field 'java.lang.String com.google.android.libraries.mdi.download.ae.b' on a null object reference in method 'void com.google.android.libraries.mdi.download.h.bq.gH(java.lang.Object)'
12-03 11:05:38.075 E/d       ( 1701): RuntimeException while executing runnable cb{com.google.apps.tiktok.tracing.ej@68c0dbd} with executor MoreExecutors.directExecutor()
12-03 11:05:38.075 E/d       ( 1701): java.lang.NullPointerException: Attempt to read from field 'java.lang.String com.google.android.libraries.mdi.download.ae.b' on a null object reference in method 'void com.google.android.libraries.mdi.download.h.bq.gH(java.lang.Object)'
12-03 11:05:38.118 E/d       ( 1701): RuntimeException while executing runnable cb{com.google.apps.tiktok.tracing.ej@11072b3} with executor MoreExecutors.directExecutor()
12-03 11:05:38.118 E/d       ( 1701): java.lang.NullPointerException: Attempt to read from field 'java.lang.String com.google.android.libraries.mdi.download.ae.b' on a null object reference in method 'void com.google.android.libraries.mdi.download.h.bq.gH(java.lang.Object)'
12-03 11:05:38.972 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@a612deb} with executor MoreExecutors.directExecutor()
12-03 11:05:38.972 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:38.973 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@d49e1} with executor MoreExecutors.directExecutor()
12-03 11:05:38.973 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:38.973 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@a22bdc7} with executor MoreExecutors.directExecutor()
12-03 11:05:38.973 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:38.973 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@f1d7992} with executor MoreExecutors.directExecutor()
12-03 11:05:38.973 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:38.974 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@478c760} with executor MoreExecutors.directExecutor()
12-03 11:05:38.974 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:38.974 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@c159cde} with executor MoreExecutors.directExecutor()
12-03 11:05:38.974 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:38.974 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@992f98c} with executor MoreExecutors.directExecutor()
12-03 11:05:38.974 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:47.578 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@5817e11} with executor MoreExecutors.directExecutor()
12-03 11:05:47.578 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:47.578 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@4910577} with executor MoreExecutors.directExecutor()
12-03 11:05:47.578 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:47.578 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@3eeea4d} with executor MoreExecutors.directExecutor()
12-03 11:05:47.578 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:47.578 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@8868213} with executor MoreExecutors.directExecutor()
12-03 11:05:47.578 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:47.578 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@34cde49} with executor MoreExecutors.directExecutor()
12-03 11:05:47.578 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:47.578 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@84d2c6f} with executor MoreExecutors.directExecutor()
12-03 11:05:47.578 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
12-03 11:05:47.578 E/ctbc    ( 5389): RuntimeException while executing runnable ctdz{cnpz@47c1605} with executor MoreExecutors.directExecutor()
12-03 11:05:47.578 E/ctbc    ( 5389): java.lang.NullPointerException: Attempt to read from field 'java.lang.String cayk.b' on a null object reference in method 'void ccdw.b(java.lang.Object)'
```

## Other steps (tail)
```
npm warn deprecated uuid@7.0.3: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated eslint@9.39.5: This version is no longer supported. Please see https://eslint.org/version-support for other options.

added 845 packages, and audited 846 packages in 10s

180 packages are looking for funding
  run `npm fund` for details

19 vulnerabilities (14 moderate, 4 high, 1 critical)

To address issues that do not require attention, run:
  npm audit fix

To address all issues (including breaking changes), run:
  npm audit fix --force

Run `npm audit` for details.
- Creating native directory (./android)
✔ Created native directory
- Updating package.json
✔ Updated package.json | no changes
- Running prebuild
✔ Finished prebuild
keystore sha256: 119e896ee5b2afd0  size: 4322
lengths: store_pw=28 alias=11 key_pw=28
	 SHA1: 93:3A:08:AD:39:71:83:9D:66:7F:79:10:D7:54:0A:FE:26:40:2D:C4
	 SHA256: 00:38:A8:32:2C:3B:F4:D1:A2:0E:1F:EC:8C:D4:56:3A:9D:88:0B:5E:5A:D7:16:CF:D4:17:75:9D:CC:EE:7C:AE
KEYSTORE_OK
Build outputs:
android/app/build/outputs/bundle/release/app-release.aab
android/app/build/outputs/apk/release/app-release.apk
total 269784
drwxr-xr-x  2 runner runner      4096 Dec  3 11:02 .
drwxr-xr-x 16 runner runner      4096 Dec  3 11:02 ..
-rw-r--r--  1 runner runner 103506899 Dec  3 11:02 ergo-1.0.0-build56.aab
-rw-r--r--  1 runner runner 172737572 Dec  3 11:02 ergo-1.0.0-build56.apk
```

## Gradle
```
1151:w: file:///home/runner/work/ergo/ergo/android/app/src/main/java/com/agiasotellis/ergo/MainActivity.kt:40:20 'constructor(activity: ReactActivity, mainComponentName: String, fabricEnabled: Boolean): DefaultReactActivityDelegate' is deprecated. Creating DefaultReactActivityDelegate with flags is deprecated.
1187:BUILD SUCCESSFUL in 15m 53s
---
> Task :expo:generateReleaseLintModel
> Task :expo:extractReleaseAnnotations
> Task :expo:mergeReleaseGeneratedProguardFiles
> Task :expo:mergeReleaseConsumerProguardFiles
> Task :expo:mergeReleaseJavaResource
> Task :expo:syncReleaseLibJars
> Task :expo:bundleReleaseLocalLintAar
> Task :expo:lintVitalAnalyzeRelease SKIPPED
> Task :expo:generateReleaseLintVitalModel
> Task :expo:bundleReleaseAar
> Task :expo:assembleRelease
> Task :react-native-reanimated:buildCMakeRelWithDebInfo[x86][reanimated]
> Task :react-native-reanimated:buildCMakeRelWithDebInfo[x86_64][reanimated]
> Task :react-native-reanimated:externalNativeBuildRelease
> Task :react-native-reanimated:prefabReleasePackage
> Task :react-native-reanimated:compileReleaseKotlin FROM-CACHE
> Task :react-native-reanimated:compileReleaseJavaWithJavac FROM-CACHE
> Task :react-native-reanimated:bundleLibCompileToJarRelease
> Task :react-native-reanimated:bundleLibRuntimeToDirRelease
> Task :react-native-reanimated:mergeReleaseNativeLibs
> Task :react-native-reanimated:bundleLibRuntimeToJarRelease
> Task :react-native-reanimated:processReleaseJavaRes
> Task :react-native-reanimated:createFullJarRelease
> Task :react-native-reanimated:copyReleaseJniLibsProjectOnly
> Task :react-native-reanimated:generateReleaseLintModel
> Task :react-native-reanimated:checkReleaseAarMetadata
> Task :react-native-reanimated:extractReleaseAnnotations FROM-CACHE
> Task :react-native-reanimated:mergeReleaseGeneratedProguardFiles
> Task :react-native-reanimated:mergeReleaseConsumerProguardFiles
> Task :react-native-reanimated:mergeReleaseJavaResource
> Task :react-native-reanimated:syncReleaseLibJars FROM-CACHE
> Task :react-native-reanimated:lintVitalAnalyzeRelease SKIPPED
> Task :react-native-reanimated:generateReleaseLintVitalModel
> Task :react-native-reanimated:stripReleaseDebugSymbols
> Task :react-native-reanimated:mergeReleaseResources FROM-CACHE
> Task :react-native-reanimated:copyReleaseJniLibsProjectAndLocalJars
> Task :react-native-reanimated:verifyReleaseResources FROM-CACHE
> Task :react-native-reanimated:bundleReleaseLocalLintAar
> Task :react-native-gesture-handler:buildCMakeRelWithDebInfo[arm64-v8a]
> Task :react-native-gesture-handler:buildCMakeRelWithDebInfo[armeabi-v7a]
> Task :react-native-reanimated:bundleReleaseAar
> Task :react-native-reanimated:assembleRelease
> Task :react-native-gesture-handler:buildCMakeRelWithDebInfo[x86]
> Task :app:buildCMakeRelWithDebInfo[arm64-v8a]
> Task :react-native-gesture-handler:buildCMakeRelWithDebInfo[x86_64]
> Task :react-native-gesture-handler:compileReleaseKotlin FROM-CACHE
> Task :react-native-gesture-handler:compileReleaseJavaWithJavac FROM-CACHE
> Task :react-native-gesture-handler:bundleLibCompileToJarRelease
> Task :react-native-gesture-handler:bundleLibRuntimeToJarRelease
> Task :react-native-gesture-handler:bundleLibRuntimeToDirRelease
> Task :react-native-gesture-handler:processReleaseJavaRes
> Task :react-native-gesture-handler:createFullJarRelease
> Task :react-native-gesture-handler:mergeReleaseNativeLibs
> Task :react-native-gesture-handler:generateReleaseLintModel
> Task :react-native-gesture-handler:extractReleaseAnnotations FROM-CACHE
> Task :react-native-gesture-handler:mergeReleaseGeneratedProguardFiles
> Task :react-native-gesture-handler:mergeReleaseConsumerProguardFiles
> Task :react-native-gesture-handler:mergeReleaseJavaResource
> Task :react-native-gesture-handler:syncReleaseLibJars FROM-CACHE
> Task :react-native-gesture-handler:stripReleaseDebugSymbols
> Task :react-native-gesture-handler:lintVitalAnalyzeRelease SKIPPED
> Task :react-native-gesture-handler:generateReleaseLintVitalModel
> Task :react-native-gesture-handler:copyReleaseJniLibsProjectAndLocalJars
> Task :react-native-gesture-handler:bundleReleaseLocalLintAar
> Task :react-native-gesture-handler:copyReleaseJniLibsProjectOnly
> Task :react-native-gesture-handler:bundleReleaseAar
> Task :react-native-gesture-handler:assembleRelease
> Task :app:buildCMakeRelWithDebInfo[armeabi-v7a]
> Task :app:buildCMakeRelWithDebInfo[x86]
> Task :app:buildCMakeRelWithDebInfo[x86_64]

> Task :app:compileReleaseKotlin
w: file:///home/runner/work/ergo/ergo/android/app/src/main/java/com/agiasotellis/ergo/MainActivity.kt:40:20 'constructor(activity: ReactActivity, mainComponentName: String, fabricEnabled: Boolean): DefaultReactActivityDelegate' is deprecated. Creating DefaultReactActivityDelegate with flags is deprecated.

> Task :app:mergeReleaseNativeLibs
> Task :app:stripReleaseDebugSymbols
> Task :app:compileReleaseJavaWithJavac
> Task :app:dexBuilderRelease
> Task :app:mergeReleaseGlobalSynthetics FROM-CACHE
> Task :app:generateReleaseLintVitalReportModel
> Task :app:processReleaseJavaRes
> Task :app:mergeReleaseJavaResource
> Task :app:extractReleaseNativeSymbolTables
> Task :app:mergeReleaseNativeDebugMetadata
> Task :app:lintVitalAnalyzeRelease
> Task :app:lintVitalReportRelease
> Task :app:lintVitalRelease
> Task :app:mergeDexRelease
> Task :app:buildReleasePreBundle
> Task :app:compileReleaseArtProfile
> Task :app:packageReleaseBundle
> Task :app:packageRelease
> Task :app:createReleaseApkListingFileRedirect
> Task :app:assembleRelease
> Task :app:signReleaseBundle
> Task :app:produceReleaseBundleIdeListingFile
> Task :app:createReleaseBundleListingFileRedirect
> Task :app:bundleRelease
gradle/actions: Writing build results to /home/runner/work/_temp/.gradle-actions/build-results/gradle-1796294818114.json

[Incubating] Problems report is available at: file:///home/runner/work/ergo/ergo/android/build/reports/problems/problems-report.html

Deprecated Gradle features were used in this build, making it incompatible with Gradle 10.

You can use '--warning-mode all' to show the individual deprecation warnings and determine if they come from your own scripts or plugins.

For more on this, please refer to https://docs.gradle.org/9.4.1/userguide/command_line_interface.html#sec:command_line_warnings in the Gradle documentation.

BUILD SUCCESSFUL in 15m 53s
855 actionable tasks: 571 executed, 284 from cache
Cacheable calls:   1448 / 1472 (98.37%)
  Hits:               0 / 1448 ( 0.00%)
    Direct:           0
    Preprocessed:     0
  Misses:          1448 / 1448 (100.0%)
Uncacheable calls:   24 / 1472 ( 1.63%)
Local storage:
  Cache size (GB):  0.6 /  3.0 (19.32%)
  Hits:               0 / 1448 ( 0.00%)
  Misses:          1448 / 1448 (100.0%)
```

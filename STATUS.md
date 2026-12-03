# Android build 55: success

Disk: /dev/mapper/cow-root  145G   53G   92G  37% /

- Commit: ade63d96b258d1044f8e0eb746e59d921447457e
- Run: https://github.com/agiasotellis/ergo/actions/runs/47089049433
- Release: https://github.com/agiasotellis/ergo/releases/tag/build-55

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
    total 105032
    drwxr-xr-x  2 runner runner      4096 Dec  3 10:49 .
    drwxr-xr-x 16 runner runner      4096 Dec  3 10:49 ..
    -rw-r--r--  1 runner runner 107540748 Dec  3 10:49 ergo-1.0.0-build55.apk

## Launch test
```
APP_RUNNING after ~70s
=== crash / fatal ===
12-03 10:51:08.230 D/AndroidRuntime( 3943): >>>>>> START com.android.internal.os.RuntimeInit uid 2000 <<<<<<
12-03 10:51:08.234 I/AndroidRuntime( 3943): Using default boot image
12-03 10:51:08.234 I/AndroidRuntime( 3943): Leaving lock profiling enabled
12-03 10:51:08.414 D/AndroidRuntime( 3943): Calling main entry com.android.commands.monkey.Monkey
12-03 10:51:08.613 I/AndroidRuntime( 3943): VM exiting with result code 0.

=== React Native / Expo ===
12-03 10:51:40.031 E/AmbientMusicServiceMana( 1629): Caused by: java.lang.reflect.InvocationTargetException
12-03 10:51:40.031 E/AmbientMusicServiceMana( 1629): Caused by: java.lang.IllegalStateException: No underlying SoundTriggerModule available
12-03 10:51:40.264 W/CorpusConfigHelper( 1744): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 10:51:40.264 W/CorpusConfigHelper( 1744): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
12-03 10:51:40.379 W/CorpusConfigHelper( 1744): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 10:51:40.379 W/CorpusConfigHelper( 1744): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
12-03 10:51:40.717 W/CorpusConfigHelper( 1744): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 10:51:40.717 W/CorpusConfigHelper( 1744): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
12-03 10:51:40.992 W/CorpusConfigHelper( 1744): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 10:51:40.992 W/CorpusConfigHelper( 1744): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
12-03 10:51:41.275 W/CorpusConfigHelper( 1744): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 10:51:41.275 W/CorpusConfigHelper( 1744): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
12-03 10:51:41.577 W/Looper  ( 1391): java.lang.RuntimeException: Handler (acdu) {d60a87e} sendMessageAtTime() called with no mQueue
12-03 10:51:41.614 E/AppOps  (  523): java.lang.SecurityException: Specified package "android" under uid 10180 but it is not
12-03 10:51:41.618 E/AppOps  (  523): java.lang.SecurityException: Specified package "android" under uid 10180 but it is not
12-03 10:51:41.618 E/AppOps  (  523): java.lang.SecurityException: Specified package "android" under uid 10180 but it is not
12-03 10:51:41.618 E/AppOps  (  523): java.lang.SecurityException: Specified package "android" under uid 10180 but it is not
12-03 10:51:41.716 W/CorpusConfigHelper( 1744): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 10:51:41.716 W/CorpusConfigHelper( 1744): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
12-03 10:51:41.767 W/ModernMediaScanner( 1608): Failed to visit /data/data/com.android.providers.downloads/cache/08202014-metadata.txt: java.nio.file.NoSuchFileException: /data/data/com.android.providers.downloads/cache/08202014-metadata.txt
12-03 10:51:41.811 W/ModernMediaScanner( 1608): Failed to visit /data/data/com.android.providers.downloads/cache/08202014-pins.txt: java.nio.file.NoSuchFileException: /data/data/com.android.providers.downloads/cache/08202014-pins.txt
12-03 10:51:41.839 W/CorpusConfigHelper( 1744): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 10:51:41.839 W/CorpusConfigHelper( 1744): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
12-03 10:51:41.885 E/AppOps  (  523): java.lang.SecurityException: Specified package "android" under uid 10180 but it is not
12-03 10:51:41.887 E/AppOps  (  523): java.lang.SecurityException: Specified package "android" under uid 10180 but it is not
12-03 10:51:41.888 E/AppOps  (  523): java.lang.SecurityException: Specified package "android" under uid 10180 but it is not
12-03 10:51:41.888 E/AppOps  (  523): java.lang.SecurityException: Specified package "android" under uid 10180 but it is not
12-03 10:51:42.000 W/ModernMediaScanner( 1608): Failed to visit /data/data/com.android.providers.downloads/cache/ifw-empty-metadata.txt: java.nio.file.NoSuchFileException: /data/data/com.android.providers.downloads/cache/ifw-empty-metadata.txt
12-03 10:51:42.002 W/ModernMediaScanner( 1608): Failed to visit /data/data/com.android.providers.downloads/cache/ifw-empty.xml: java.nio.file.NoSuchFileException: /data/data/com.android.providers.downloads/cache/ifw-empty.xml
12-03 10:51:42.044 W/ActivityManager(  523): Exception when unbinding service com.google.android.gms/.chimera.PersistentApiService
12-03 10:51:42.044 W/ActivityManager(  523): android.os.DeadObjectException
12-03 10:51:42.044 W/ActivityManager(  523): Scheduling restart of crashed service com.google.android.gms/.nearby.exposurenotification.WakeUpService in 31000ms for connection
12-03 10:51:42.056 W/ActivityManager(  523): Scheduling restart of crashed service com.google.android.gms/.nearby.exposurenotification.service.ExposureNotificationInternalService in 80988ms for start-requested
12-03 10:51:42.057 W/ActivityManager(  523): Scheduling restart of crashed service com.google.android.gms/.nearby.exposurenotification.service.ExposureMatchingService in 220988ms for start-requested
12-03 10:51:42.080 W/GmsClient( 2130): android.os.DeadObjectException
12-03 10:51:42.236 W/ModernMediaScanner( 1608): Failed to visit /data/data/com.android.providers.downloads/cache/09252026-sms-denylist-metadata.txt: java.nio.file.NoSuchFileException: /data/data/com.android.providers.downloads/cache/09252026-sms-denylist-metadata.txt
12-03 10:51:42.246 W/ModernMediaScanner( 1608): Failed to visit /data/data/com.android.providers.downloads/cache/09252026-sms-denylist.txt: java.nio.file.NoSuchFileException: /data/data/com.android.providers.downloads/cache/09252026-sms-denylist.txt
12-03 10:51:42.279 W/ModernMediaScanner( 1608): Failed to visit /data/data/com.android.providers.downloads/cache/model.smfb.metadata: java.nio.file.NoSuchFileException: /data/data/com.android.providers.downloads/cache/model.smfb.metadata
12-03 10:51:42.289 W/ModernMediaScanner( 1608): Failed to visit /data/data/com.android.providers.downloads/cache/model.smfb: java.nio.file.NoSuchFileException: /data/data/com.android.providers.downloads/cache/model.smfb
12-03 10:51:42.723 W/ActivityManager(  523): android.os.DeadObjectException
12-03 10:51:42.742 W/ModernMediaScanner( 1608): Failed to visit /data/data/com.android.providers.downloads/cache/en.fb.metadata: java.nio.file.NoSuchFileException: /data/data/com.android.providers.downloads/cache/en.fb.metadata
12-03 10:51:42.761 W/ModernMediaScanner( 1608): Failed to visit /data/data/com.android.providers.downloads/cache/en.fb: java.nio.file.NoSuchFileException: /data/data/com.android.providers.downloads/cache/en.fb
12-03 10:51:42.774 W/CorpusConfigHelper( 1744): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 10:51:42.774 W/CorpusConfigHelper( 1744): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
12-03 10:51:42.839 W/ModernMediaScanner( 1608): Failed to visit /data/data/com.android.providers.downloads/cache/en.model.metadata: java.nio.file.NoSuchFileException: /data/data/com.android.providers.downloads/cache/en.model.metadata
12-03 10:51:42.856 W/ModernMediaScanner( 1608): Failed to visit /data/data/com.android.providers.downloads/cache/en.model: java.nio.file.NoSuchFileException: /data/data/com.android.providers.downloads/cache/en.model
12-03 10:51:43.227 W/ConfigFileUtils( 5311): Failed to read asset ChimeraModuleSetList.pb: java.io.FileNotFoundException: ChimeraModuleSetList.pb
12-03 10:51:43.243 W/GmsPipelineLogger( 5237): java.lang.NullPointerException
12-03 10:51:43.658 I/SemanticLocation( 5237): java.io.FileNotFoundException: /data/user/0/com.google.android.gms/files/model_bundle_metadata.pb: open failed: ENOENT (No such file or directory)
12-03 10:51:43.658 I/SemanticLocation( 5237): Caused by: android.system.ErrnoException: open failed: ENOENT (No such file or directory)
12-03 10:51:43.828 W/Conscrypt( 5237): Could not set socket write timeout: java.net.SocketException: Socket closed
12-03 10:51:44.031 I/SemanticLocation( 5237): java.io.FileNotFoundException: /data/user/0/com.google.android.gms/files/model_bundle_metadata.pb: open failed: ENOENT (No such file or directory)
12-03 10:51:44.031 I/SemanticLocation( 5237): Caused by: android.system.ErrnoException: open failed: ENOENT (No such file or directory)
12-03 10:51:44.388 W/Conscrypt( 5237): Could not set socket write timeout: java.net.SocketException: Socket closed
12-03 10:51:44.424 E/ChimeraUPLUtils( 5311): Failed to invoke updateComplete: android.os.DeadObjectException
12-03 10:51:44.565 E/ChimeraUPLUtils( 5311): Failed to invoke updateComplete: android.os.DeadObjectException
12-03 10:51:44.596 E/ChimeraUPLUtils( 5311): Failed to invoke updateComplete: android.os.DeadObjectException
12-03 10:51:44.882 W/GLSUser ( 5237): [AppCertManager] Exception while requesting key: 
12-03 10:51:44.882 W/GLSUser ( 5237): java.util.concurrent.ExecutionException: avvw: Parse Proto Exception.
12-03 10:51:44.882 W/GLSUser ( 5237): Caused by: avvw: Parse Proto Exception.
12-03 10:51:44.911 W/Conscrypt( 5237): Could not set socket write timeout: java.net.SocketException: Socket closed
12-03 10:51:45.413 W/Conscrypt( 5237): Could not set socket write timeout: java.net.SocketException: Socket closed
12-03 10:51:47.796 E/AppOps  (  523): java.lang.SecurityException: Specified package "android" under uid 10180 but it is not
12-03 10:51:47.796 E/AppOps  (  523): java.lang.SecurityException: Specified package "android" under uid 10180 but it is not
12-03 10:51:47.796 E/AppOps  (  523): java.lang.SecurityException: Specified package "android" under uid 10180 but it is not
12-03 10:51:47.797 E/AppOps  (  523): java.lang.SecurityException: Specified package "android" under uid 10180 but it is not
12-03 10:51:51.433 E/PhenotypeFlagCommitter( 5311): java.util.concurrent.TimeoutException: Timed out waiting for Task
12-03 10:51:52.268 W/CorpusConfigHelper( 1744): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 10:51:52.268 W/CorpusConfigHelper( 1744): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
12-03 10:51:54.191 W/PhenotypeFlagCommitter( 5237): java.util.concurrent.TimeoutException: Timed out waiting for Task
12-03 10:51:54.663 W/PeoplePU( 5311): java.lang.IllegalArgumentException: Unknown component: ComponentInfo{com.google.android.syncadapters.contacts/com.google.android.syncadapters.contacts.ContactsSyncAdapterService}
12-03 10:51:54.663 W/PeoplePU( 5311): 	at android.os.Parcel.createExceptionOrNull(Parcel.java:3061)
12-03 10:51:54.663 W/PeoplePU( 5311): 	at android.os.Parcel.createException(Parcel.java:3041)
12-03 10:51:54.663 W/PeoplePU( 5311): 	at android.os.Parcel.readException(Parcel.java:3024)
12-03 10:51:54.663 W/PeoplePU( 5311): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 10:51:54.663 W/PeoplePU( 5311): Caused by: android.os.RemoteException: Remote stack trace:
12-03 10:51:54.668 W/PeoplePU( 5311): java.lang.IllegalArgumentException: Unknown component: ComponentInfo{com.google.android.syncadapters.contacts/com.google.android.syncadapters.contacts.ContactsSyncAdapterService}
12-03 10:51:54.668 W/PeoplePU( 5311): 	at android.os.Parcel.createExceptionOrNull(Parcel.java:3061)
12-03 10:51:54.668 W/PeoplePU( 5311): 	at android.os.Parcel.createException(Parcel.java:3041)
12-03 10:51:54.668 W/PeoplePU( 5311): 	at android.os.Parcel.readException(Parcel.java:3024)
12-03 10:51:54.668 W/PeoplePU( 5311): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 10:51:54.680 W/PeoplePU( 5311): java.lang.IllegalArgumentException: Unknown component: ComponentInfo{com.google.android.syncadapters.contacts/com.google.android.syncadapters.contacts.ProxyGalProvider}
12-03 10:51:54.680 W/PeoplePU( 5311): 	at android.os.Parcel.createExceptionOrNull(Parcel.java:3061)
12-03 10:51:54.680 W/PeoplePU( 5311): 	at android.os.Parcel.createException(Parcel.java:3041)
12-03 10:51:54.680 W/PeoplePU( 5311): 	at android.os.Parcel.readException(Parcel.java:3024)
12-03 10:51:54.680 W/PeoplePU( 5311): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 10:51:55.117 E/A       ( 1744): onError
12-03 10:51:55.120 E/cr_CronetUrlRequestContext( 1744): Exception in upload method
12-03 10:51:55.120 E/cr_CronetUrlRequestContext( 1744): com.google.android.apps.gsa.shared.r.d: Error code: 262182
12-03 10:51:55.127 E/cr_CronetUrlRequestContext( 1744): Exception in upload method
12-03 10:51:55.127 E/cr_CronetUrlRequestContext( 1744): com.google.android.apps.gsa.shared.r.d: Error code: 262182
12-03 10:51:55.314 W/BaseSearchIndex( 1029): Error initial controller
12-03 10:51:55.341 E/SystemServiceRegistry( 1029): android.os.ServiceManager$ServiceNotFoundException: No service published for: ethernet
12-03 10:51:55.375 W/BaseSearchIndex( 1029): Error initial controller
12-03 10:51:55.380 E/HardwareInfoFeatureProviderImpl( 1029): java.lang.NumberFormatException: For input string: "E"
12-03 10:51:55.395 W/CorpusConfigHelper( 1744): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 10:51:55.395 W/CorpusConfigHelper( 1744): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
12-03 10:51:55.434 W/BaseSearchIndex( 1029): Error initial controller
12-03 10:51:55.659 W/CorpusConfigHelper( 1744): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 10:51:55.659 W/CorpusConfigHelper( 1744): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
12-03 10:51:55.906 E/PhoneInterfaceManager( 1026): isVoNrEnabled: CommandException: com.android.internal.telephony.CommandException: REQUEST_NOT_SUPPORTED
12-03 10:51:55.907 E/PhoneInterfaceManager( 1026): isVoNrEnabled: CommandException: com.android.internal.telephony.CommandException: REQUEST_NOT_SUPPORTED
12-03 10:51:55.948 W/BaseSearchIndex( 1029): Error initial controller
12-03 10:51:55.955 E/HardwareInfoFeatureProviderImpl( 1029): java.lang.NumberFormatException: For input string: "E"
12-03 10:51:56.240 W/AsyncOperation( 5237): OperationException[Status{statusCode=Stale snapshot for com.google.android.gms.magictether(change count changed - expected 1  but was 0), resolution=null}]
12-03 10:51:56.293 E/dlpn    ( 5237): RuntimeException while executing runnable dlqc{qze@cb30ae3} with executor MoreExecutors.directExecutor()
12-03 10:51:56.293 E/dlpn    ( 5237): java.lang.NullPointerException: Attempt to get length of null array
12-03 10:51:56.387 W/AsyncOperation( 5237): OperationException[Status{statusCode=Stale snapshot for com.google.android.gms.dtdi#com.google.android.gms(change count changed - expected 3  but was 1), resolution=null}]
12-03 10:51:56.473 W/AsyncOperation( 5237): OperationException[Status{statusCode=Stale snapshot for com.google.android.gms.personalsafety(change count changed - expected 1  but was 0), resolution=null}]
12-03 10:51:56.569 W/TapAndPay( 5237): java.lang.NullPointerException: NfcAdapter is null
12-03 10:51:56.761 W/TapAndPay( 5237): java.lang.NullPointerException: NfcAdapter is null
12-03 10:51:56.943 W/Vision  ( 5311): Error loading optional module com.google.android.gms.vision.ocr: ahbb: No acceptable module com.google.android.gms.vision.ocr found. Local version is 0 and remote version is 0.
12-03 10:51:56.950 W/Vision  ( 5311): Error loading optional module com.google.android.gms.vision.ocr: ahbb: No acceptable module com.google.android.gms.vision.ocr found. Local version is 0 and remote version is 0.
12-03 10:51:57.709 W/NetworkScheduler( 5237): java.lang.IllegalArgumentException: Only the following extra parameter types are supported: Integer, Long, Double, String, Boolean, and nested Bundles with the same restrictions.
12-03 10:52:00.347 W/BaseSearchIndex( 1029): Error initial controller
12-03 10:52:00.441 W/BaseSearchIndex( 1029): Error initial controller
12-03 10:52:00.451 E/HardwareInfoFeatureProviderImpl( 1029): java.lang.NumberFormatException: For input string: "E"
12-03 10:52:00.501 E/SystemServiceRegistry( 1029): android.os.ServiceManager$ServiceNotFoundException: No service published for: ethernet
12-03 10:52:00.565 W/BaseSearchIndex( 1029): Error initial controller
12-03 10:52:00.752 W/CorpusConfigHelper( 1744): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 10:52:00.752 W/CorpusConfigHelper( 1744): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
12-03 10:52:00.967 W/CorpusConfigHelper( 1744): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 10:52:00.967 W/CorpusConfigHelper( 1744): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
12-03 10:52:01.019 W/PeoplePU( 5311): java.lang.IllegalArgumentException: Unknown component: ComponentInfo{com.google.android.syncadapters.contacts/com.google.android.syncadapters.contacts.ContactsSyncAdapterService}
12-03 10:52:01.019 W/PeoplePU( 5311): 	at android.os.Parcel.createExceptionOrNull(Parcel.java:3061)
12-03 10:52:01.019 W/PeoplePU( 5311): 	at android.os.Parcel.createException(Parcel.java:3041)
12-03 10:52:01.019 W/PeoplePU( 5311): 	at android.os.Parcel.readException(Parcel.java:3024)
12-03 10:52:01.019 W/PeoplePU( 5311): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 10:52:01.019 W/PeoplePU( 5311): Caused by: android.os.RemoteException: Remote stack trace:
12-03 10:52:01.028 W/PeoplePU( 5311): java.lang.IllegalArgumentException: Unknown component: ComponentInfo{com.google.android.syncadapters.contacts/com.google.android.syncadapters.contacts.ContactsSyncAdapterService}
12-03 10:52:01.028 W/PeoplePU( 5311): 	at android.os.Parcel.createExceptionOrNull(Parcel.java:3061)
12-03 10:52:01.028 W/PeoplePU( 5311): 	at android.os.Parcel.createException(Parcel.java:3041)
12-03 10:52:01.028 W/PeoplePU( 5311): 	at android.os.Parcel.readException(Parcel.java:3024)
12-03 10:52:01.028 W/PeoplePU( 5311): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 10:52:01.031 W/PeoplePU( 5311): java.lang.IllegalArgumentException: Unknown component: ComponentInfo{com.google.android.syncadapters.contacts/com.google.android.syncadapters.contacts.ProxyGalProvider}
12-03 10:52:01.031 W/PeoplePU( 5311): 	at android.os.Parcel.createExceptionOrNull(Parcel.java:3061)
12-03 10:52:01.031 W/PeoplePU( 5311): 	at android.os.Parcel.createException(Parcel.java:3041)
12-03 10:52:01.031 W/PeoplePU( 5311): 	at android.os.Parcel.readException(Parcel.java:3024)
12-03 10:52:01.031 W/PeoplePU( 5311): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 10:52:01.105 E/PhoneInterfaceManager( 1026): isVoNrEnabled: CommandException: com.android.internal.telephony.CommandException: REQUEST_NOT_SUPPORTED
12-03 10:52:01.105 E/PhoneInterfaceManager( 1026): isVoNrEnabled: CommandException: com.android.internal.telephony.CommandException: REQUEST_NOT_SUPPORTED
12-03 10:52:01.165 W/BaseSearchIndex( 1029): Error initial controller
12-03 10:52:01.174 E/HardwareInfoFeatureProviderImpl( 1029): java.lang.NumberFormatException: For input string: "E"
12-03 10:52:04.260 D/SettingsSliceProvider( 1029): java.lang.IllegalStateException: Invalid Slices key from path: wifi_calling
12-03 10:52:13.843 E/d       ( 1744): RuntimeException while executing runnable cb{com.google.apps.tiktok.tracing.ej@9c3d7c5} with executor MoreExecutors.directExecutor()
12-03 10:52:13.843 E/d       ( 1744): java.lang.NullPointerException: Attempt to read from field 'java.lang.String com.google.android.libraries.mdi.download.ae.b' on a null object reference in method 'void com.google.android.libraries.mdi.download.h.bq.gH(java.lang.Object)'
12-03 10:52:13.843 E/d       ( 1744): RuntimeException while executing runnable cb{com.google.apps.tiktok.tracing.ej@b7f151a} with executor MoreExecutors.directExecutor()
12-03 10:52:13.843 E/d       ( 1744): java.lang.NullPointerException: Attempt to read from field 'java.lang.String com.google.android.libraries.mdi.download.ae.b' on a null object reference in method 'void com.google.android.libraries.mdi.download.h.bq.gH(java.lang.Object)'
12-03 10:52:13.844 E/d       ( 1744): RuntimeException while executing runnable cb{com.google.apps.tiktok.tracing.ej@90f2b41} with executor MoreExecutors.directExecutor()
12-03 10:52:13.844 E/d       ( 1744): java.lang.NullPointerException: Attempt to read from field 'java.lang.String com.google.android.libraries.mdi.download.ae.b' on a null object reference in method 'void com.google.android.libraries.mdi.download.h.bq.gH(java.lang.Object)'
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
android/app/build/outputs/apk/release/app-release.apk
total 105032
drwxr-xr-x  2 runner runner      4096 Dec  3 10:49 .
drwxr-xr-x 16 runner runner      4096 Dec  3 10:49 ..
-rw-r--r--  1 runner runner 107540748 Dec  3 10:49 ergo-1.0.0-build55.apk
```

## Gradle
```
1122:w: file:///home/runner/work/ergo/ergo/android/app/src/main/java/com/agiasotellis/ergo/MainActivity.kt:40:20 'constructor(activity: ReactActivity, mainComponentName: String, fabricEnabled: Boolean): DefaultReactActivityDelegate' is deprecated. Creating DefaultReactActivityDelegate with flags is deprecated.
1150:BUILD SUCCESSFUL in 2m 35s
---
> Task :react-native-gesture-handler:compileReleaseJavaWithJavac FROM-CACHE
> Task :react-native-reanimated:generateReleaseLintVitalModel
> Task :react-native-gesture-handler:bundleLibCompileToJarRelease
> Task :react-native-gesture-handler:bundleLibRuntimeToDirRelease
> Task :react-native-gesture-handler:bundleLibRuntimeToJarRelease
> Task :react-native-gesture-handler:copyReleaseJniLibsProjectOnly
> Task :react-native-gesture-handler:processReleaseJavaRes
> Task :react-native-gesture-handler:createFullJarRelease
> Task :react-native-gesture-handler:generateReleaseLintModel
> Task :react-native-gesture-handler:extractReleaseAnnotations FROM-CACHE
> Task :react-native-gesture-handler:mergeReleaseGeneratedProguardFiles
> Task :react-native-gesture-handler:mergeReleaseConsumerProguardFiles
> Task :react-native-gesture-handler:mergeReleaseJavaResource
> Task :react-native-gesture-handler:stripReleaseDebugSymbols
> Task :react-native-gesture-handler:syncReleaseLibJars FROM-CACHE
> Task :react-native-gesture-handler:copyReleaseJniLibsProjectAndLocalJars
> Task :react-native-gesture-handler:generateReleaseLintVitalModel
> Task :react-native-gesture-handler:bundleReleaseLocalLintAar
> Task :react-native-reanimated:bundleReleaseLocalLintAar
> Task :react-native-gesture-handler:lintVitalAnalyzeRelease SKIPPED
> Task :react-native-gesture-handler:bundleReleaseAar
> Task :react-native-gesture-handler:assembleRelease
> Task :app:configureCMakeRelWithDebInfo[arm64-v8a]
> Task :app:buildCMakeRelWithDebInfo[arm64-v8a]
> Task :react-native-reanimated:bundleReleaseAar
> Task :react-native-reanimated:mergeReleaseResources FROM-CACHE
> Task :react-native-reanimated:verifyReleaseResources FROM-CACHE
> Task :react-native-reanimated:assembleRelease
> Task :app:configureCMakeRelWithDebInfo[x86_64]
> Task :app:buildCMakeRelWithDebInfo[x86_64]
> Task :app:generateReleaseResValues
> Task :app:generateReleaseResources FROM-CACHE
> Task :app:processReleaseGoogleServices FROM-CACHE
> Task :app:packageReleaseResources
> Task :app:mergeReleaseNativeLibs
> Task :app:processReleaseNavigationResources FROM-CACHE
> Task :app:javaPreCompileRelease FROM-CACHE
> Task :app:checkReleaseAarMetadata
> Task :app:mapReleaseSourceSetPaths
> Task :app:compileReleaseNavigationResources FROM-CACHE
> Task :app:parseReleaseLocalResources
> Task :app:stripReleaseDebugSymbols
> Task :app:extractReleaseNativeSymbolTables FROM-CACHE
> Task :app:generateReleaseRFile FROM-CACHE
> Task :app:createReleaseCompatibleScreenManifests
> Task :app:extractDeepLinksRelease FROM-CACHE

> Task :app:processReleaseMainManifest
/home/runner/work/ergo/ergo/android/app/src/main/AndroidManifest.xml:6:3-88 Warning:
	uses-permission#android.permission.RECORD_AUDIO was tagged at AndroidManifest.xml:6 to remove other declarations but no other declaration present
/home/runner/work/ergo/ergo/android/app/src/main/AndroidManifest.xml Warning:
	provider#expo.modules.filesystem.FileSystemFileProvider@android:authorities was tagged at AndroidManifest.xml:0 to replace other declarations but no other declaration present
/home/runner/work/ergo/ergo/android/app/src/main/AndroidManifest.xml Warning:
	activity#expo.modules.imagepicker.ExpoCropImageActivity@android:exported was tagged at AndroidManifest.xml:0 to replace other declarations but no other declaration present

> Task :app:expoReleaseOverrideMaxSdkConflicts
[33m---------- Expo Max Sdk Override Plugin ----------[0m
[32m>>> No 'android:maxSdkVersion' conflicts found[0m
[33m--------------------------------------------------[0m

> Task :app:processReleaseManifest
> Task :app:processReleaseManifestForPackage
> Task :app:desugarReleaseFileDependencies FROM-CACHE
> Task :app:mergeReleaseStartupProfile
> Task :app:mergeExtDexRelease FROM-CACHE
> Task :app:mergeReleaseResources
> Task :app:mergeReleaseNativeDebugMetadata
> Task :app:generateReleaseAssets UP-TO-DATE
> Task :app:mergeReleaseArtProfile
> Task :app:mergeReleaseAssets
> Task :app:extractReleaseVersionControlInfo
> Task :app:extractProguardFiles
> Task :app:compressReleaseAssets
> Task :app:collectReleaseDependencies
> Task :app:sdkReleaseDependencyData
> Task :app:validateSigningRelease
> Task :app:writeReleaseAppMetadata
> Task :app:writeReleaseSigningConfigVersions

> Task :app:compileReleaseKotlin
w: file:///home/runner/work/ergo/ergo/android/app/src/main/java/com/agiasotellis/ergo/MainActivity.kt:40:20 'constructor(activity: ReactActivity, mainComponentName: String, fabricEnabled: Boolean): DefaultReactActivityDelegate' is deprecated. Creating DefaultReactActivityDelegate with flags is deprecated.

> Task :app:processReleaseResources
> Task :app:compileReleaseJavaWithJavac
> Task :app:dexBuilderRelease
> Task :app:mergeReleaseGlobalSynthetics FROM-CACHE
> Task :app:generateReleaseLintVitalReportModel
> Task :app:processReleaseJavaRes
> Task :app:mergeReleaseJavaResource
> Task :app:optimizeReleaseResources
> Task :app:lintVitalAnalyzeRelease
> Task :app:lintVitalReportRelease
> Task :app:lintVitalRelease
> Task :app:mergeDexRelease
> Task :app:compileReleaseArtProfile
> Task :app:packageRelease
> Task :app:createReleaseApkListingFileRedirect
> Task :app:assembleRelease
gradle/actions: Writing build results to /home/runner/work/_temp/.gradle-actions/build-results/gradle-1796294806158.json

[Incubating] Problems report is available at: file:///home/runner/work/ergo/ergo/android/build/reports/problems/problems-report.html

Deprecated Gradle features were used in this build, making it incompatible with Gradle 10.

You can use '--warning-mode all' to show the individual deprecation warnings and determine if they come from your own scripts or plugins.

For more on this, please refer to https://docs.gradle.org/9.4.1/userguide/command_line_interface.html#sec:command_line_warnings in the Gradle documentation.

BUILD SUCCESSFUL in 2m 35s
822 actionable tasks: 537 executed, 285 from cache
Cacheable calls:   724 / 736 (98.37%)
  Hits:            724 / 724 (100.0%)
    Direct:        724 / 724 (100.0%)
    Preprocessed:    0 / 724 ( 0.00%)
  Misses:            0 / 724 ( 0.00%)
Uncacheable calls:  12 / 736 ( 1.63%)
Local storage:
  Cache size (GB): 0.3 / 3.0 ( 9.74%)
  Hits:            724 / 724 (100.0%)
  Misses:            0 / 724 ( 0.00%)
```

# Android build 54: success

Disk: /dev/root       145G   57G   88G  40% /

- Commit: c48a642215757704d3f3dd4e16c43d6cb691f21c
- Run: https://github.com/agiasotellis/ergo/actions/runs/47049959073
- Release: https://github.com/agiasotellis/ergo/releases/tag/build-54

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
    total 105028
    drwxr-xr-x  2 runner runner      4096 Dec  3 06:48 .
    drwxr-xr-x 15 runner runner      4096 Dec  3 06:48 ..
    -rw-r--r--  1 runner runner 107539820 Dec  3 06:48 ergo-1.0.0-build54.apk

## Launch test
```
APP_RUNNING after ~70s
=== crash / fatal ===
12-03 06:50:36.485 D/AndroidRuntime( 3837): >>>>>> START com.android.internal.os.RuntimeInit uid 2000 <<<<<<
12-03 06:50:36.488 I/AndroidRuntime( 3837): Using default boot image
12-03 06:50:36.488 I/AndroidRuntime( 3837): Leaving lock profiling enabled
12-03 06:50:36.612 D/AndroidRuntime( 3837): Calling main entry com.android.commands.monkey.Monkey
12-03 06:50:37.015 I/AndroidRuntime( 3837): VM exiting with result code 0.

=== React Native / Expo ===
12-03 06:51:20.353 W/PeoplePU( 1457): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 06:51:20.354 W/PeoplePU( 1457): java.lang.IllegalArgumentException: Unknown component: ComponentInfo{com.google.android.syncadapters.contacts/com.google.android.syncadapters.contacts.ProxyGalProvider}
12-03 06:51:20.354 W/PeoplePU( 1457): 	at android.os.Parcel.createExceptionOrNull(Parcel.java:3061)
12-03 06:51:20.354 W/PeoplePU( 1457): 	at android.os.Parcel.createException(Parcel.java:3041)
12-03 06:51:20.354 W/PeoplePU( 1457): 	at android.os.Parcel.readException(Parcel.java:3024)
12-03 06:51:20.354 W/PeoplePU( 1457): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 06:51:20.436 W/PeoplePU( 1457): java.lang.IllegalArgumentException: Unknown component: ComponentInfo{com.google.android.syncadapters.contacts/com.google.android.syncadapters.contacts.ContactsSyncAdapterService}
12-03 06:51:20.436 W/PeoplePU( 1457): 	at android.os.Parcel.createExceptionOrNull(Parcel.java:3061)
12-03 06:51:20.436 W/PeoplePU( 1457): 	at android.os.Parcel.createException(Parcel.java:3041)
12-03 06:51:20.436 W/PeoplePU( 1457): 	at android.os.Parcel.readException(Parcel.java:3024)
12-03 06:51:20.436 W/PeoplePU( 1457): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 06:51:20.438 W/PeoplePU( 1457): java.lang.IllegalArgumentException: Unknown component: ComponentInfo{com.google.android.syncadapters.contacts/com.google.android.syncadapters.contacts.ContactsSyncAdapterService}
12-03 06:51:20.438 W/PeoplePU( 1457): 	at android.os.Parcel.createExceptionOrNull(Parcel.java:3061)
12-03 06:51:20.438 W/PeoplePU( 1457): 	at android.os.Parcel.createException(Parcel.java:3041)
12-03 06:51:20.438 W/PeoplePU( 1457): 	at android.os.Parcel.readException(Parcel.java:3024)
12-03 06:51:20.438 W/PeoplePU( 1457): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 06:51:20.438 W/PeoplePU( 1457): java.lang.IllegalArgumentException: Unknown component: ComponentInfo{com.google.android.syncadapters.contacts/com.google.android.syncadapters.contacts.ProxyGalProvider}
12-03 06:51:20.438 W/PeoplePU( 1457): 	at android.os.Parcel.createExceptionOrNull(Parcel.java:3061)
12-03 06:51:20.438 W/PeoplePU( 1457): 	at android.os.Parcel.createException(Parcel.java:3041)
12-03 06:51:20.438 W/PeoplePU( 1457): 	at android.os.Parcel.readException(Parcel.java:3024)
12-03 06:51:20.438 W/PeoplePU( 1457): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 06:51:20.455 E/HardwareInfoFeatureProviderImpl( 1053): java.lang.NumberFormatException: For input string: "E"
12-03 06:51:20.507 W/BaseSearchIndex( 1053): Error initial controller
12-03 06:51:20.578 W/BaseSearchIndex( 1053): Error initial controller
12-03 06:51:20.599 W/ModernMediaScanner( 1645): Failed to visit /data/data/com.android.providers.downloads/cache/model.smfb.metadata: java.nio.file.NoSuchFileException: /data/data/com.android.providers.downloads/cache/model.smfb.metadata
12-03 06:51:20.630 W/ModernMediaScanner( 1645): Failed to visit /data/data/com.android.providers.downloads/cache/model.smfb: java.nio.file.NoSuchFileException: /data/data/com.android.providers.downloads/cache/model.smfb
12-03 06:51:21.144 E/PhoneInterfaceManager( 1052): isVoNrEnabled: CommandException: com.android.internal.telephony.CommandException: REQUEST_NOT_SUPPORTED
12-03 06:51:21.144 E/PhoneInterfaceManager( 1052): isVoNrEnabled: CommandException: com.android.internal.telephony.CommandException: REQUEST_NOT_SUPPORTED
12-03 06:51:21.471 W/CorpusConfigHelper( 1746): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 06:51:21.471 W/CorpusConfigHelper( 1746): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
12-03 06:51:22.150 E/A       ( 1746): onError
12-03 06:51:22.151 E/cr_CronetUrlRequestContext( 1746): Exception in upload method
12-03 06:51:22.151 E/cr_CronetUrlRequestContext( 1746): com.google.android.apps.gsa.shared.r.d: Error code: 262182
12-03 06:51:22.273 W/CorpusConfigHelper( 1746): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 06:51:22.273 W/CorpusConfigHelper( 1746): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
12-03 06:51:22.321 W/ModernMediaScanner( 1645): Failed to visit /data/data/com.android.providers.downloads/cache/en.fb.metadata: java.nio.file.NoSuchFileException: /data/data/com.android.providers.downloads/cache/en.fb.metadata
12-03 06:51:22.324 W/ModernMediaScanner( 1645): Failed to visit /data/data/com.android.providers.downloads/cache/en.fb: java.nio.file.NoSuchFileException: /data/data/com.android.providers.downloads/cache/en.fb
12-03 06:51:22.479 W/ModernMediaScanner( 1645): Failed to visit /data/data/com.android.providers.downloads/cache/en.model.metadata: java.nio.file.NoSuchFileException: /data/data/com.android.providers.downloads/cache/en.model.metadata
12-03 06:51:22.491 W/ModernMediaScanner( 1645): Failed to visit /data/data/com.android.providers.downloads/cache/en.model: java.nio.file.NoSuchFileException: /data/data/com.android.providers.downloads/cache/en.model
12-03 06:51:23.771 W/ActivityManager(  523): Exception when unbinding service com.google.android.gms/.nearby.exposurenotification.WakeUpService
12-03 06:51:23.771 W/ActivityManager(  523): android.os.DeadObjectException
12-03 06:51:23.773 W/ActivityManager(  523): Scheduling restart of crashed service com.google.android.gms/.nearby.exposurenotification.service.ExposureMatchingService in 1000ms for start-requested
12-03 06:51:23.775 W/ActivityManager(  523): Scheduling restart of crashed service com.google.android.gms/.nearby.exposurenotification.service.ExposureNotificationInternalService in 110998ms for start-requested
12-03 06:51:24.548 W/ConfigFileUtils( 5859): Failed to read asset ChimeraModuleSetList.pb: java.io.FileNotFoundException: ChimeraModuleSetList.pb
12-03 06:51:24.549 W/AsyncOperation( 5799): OperationException[Status{statusCode=Stale snapshot for com.google.android.gms.trustlet_onbody(change count changed - expected 1  but was 0), resolution=null}]
12-03 06:51:24.752 W/GmsPipelineLogger( 5799): java.lang.NullPointerException
12-03 06:51:25.212 I/SemanticLocation( 5799): java.io.FileNotFoundException: /data/user/0/com.google.android.gms/files/model_bundle_metadata.pb: open failed: ENOENT (No such file or directory)
12-03 06:51:25.212 I/SemanticLocation( 5799): Caused by: android.system.ErrnoException: open failed: ENOENT (No such file or directory)
12-03 06:51:25.253 E/ChimeraUPLUtils( 5859): Failed to invoke updateComplete: android.os.DeadObjectException
12-03 06:51:25.407 E/ChimeraUPLUtils( 5859): Failed to invoke updateComplete: android.os.DeadObjectException
12-03 06:51:25.459 I/SemanticLocation( 5799): java.io.FileNotFoundException: /data/user/0/com.google.android.gms/files/model_bundle_metadata.pb: open failed: ENOENT (No such file or directory)
12-03 06:51:25.459 I/SemanticLocation( 5799): Caused by: android.system.ErrnoException: open failed: ENOENT (No such file or directory)
12-03 06:51:25.594 E/ChimeraUPLUtils( 5859): Failed to invoke updateComplete: android.os.DeadObjectException
12-03 06:51:26.446 W/GLSUser ( 5799): [AppCertManager] Exception while requesting key: 
12-03 06:51:26.446 W/GLSUser ( 5799): java.util.concurrent.ExecutionException: avvw: Parse Proto Exception.
12-03 06:51:26.446 W/GLSUser ( 5799): Caused by: avvw: Parse Proto Exception.
12-03 06:51:26.468 W/Conscrypt( 5799): Could not set socket write timeout: java.net.SocketException: Socket closed
12-03 06:51:26.975 W/Conscrypt( 5799): Could not set socket write timeout: java.net.SocketException: Socket closed
12-03 06:51:28.426 W/AsyncOperation( 5799): OperationException[Status{statusCode=Stale snapshot for com.google.android.libraries.consentverifier#com.google.android.gms(change count changed - expected 4  but was 0), resolution=null}]
12-03 06:51:28.571 E/RecoverySnapshotStorage(  523): Error reading snapshot for 10131 from disk
12-03 06:51:28.571 E/RecoverySnapshotStorage(  523): java.io.FileNotFoundException: /data/system/recoverablekeystore/snapshots/10131.xml: open failed: ENOENT (No such file or directory)
12-03 06:51:28.571 E/RecoverySnapshotStorage(  523): Caused by: android.system.ErrnoException: open failed: ENOENT (No such file or directory)
12-03 06:51:28.576 E/keystore2(  158):     3: Error::Rc(r#SYSTEM_ERROR)
12-03 06:51:28.576 W/RecoverableKeyStoreGms( 5859): [WrappingKeyManager] InternalRecoveryServiceException during wrapping key generation [CONTEXT service_id=172 ]
12-03 06:51:28.576 W/RecoverableKeyStoreGms( 5859): android.security.keystore.recovery.InternalRecoveryServiceException: Failed to import secret key.
12-03 06:51:28.576 W/RecoverableKeyStoreGms( 5859): 	at android.security.keystore.recovery.RecoveryController.wrapUnexpectedServiceSpecificException(RecoveryController.java:783)
12-03 06:51:28.576 W/RecoverableKeyStoreGms( 5859): Caused by: android.os.ServiceSpecificException: Failed to import secret key. (code 22)
12-03 06:51:28.576 W/RecoverableKeyStoreGms( 5859): 	at android.os.Parcel.createExceptionOrNull(Parcel.java:3071)
12-03 06:51:28.576 W/RecoverableKeyStoreGms( 5859): 	at android.os.Parcel.createException(Parcel.java:3041)
12-03 06:51:28.576 W/RecoverableKeyStoreGms( 5859): 	at android.os.Parcel.readException(Parcel.java:3024)
12-03 06:51:28.576 W/RecoverableKeyStoreGms( 5859): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 06:51:28.607 E/dlpn    ( 5799): RuntimeException while executing runnable dlqc{qze@bbc6449} with executor MoreExecutors.directExecutor()
12-03 06:51:28.607 E/dlpn    ( 5799): java.lang.NullPointerException: Attempt to get length of null array
12-03 06:51:28.984 D/SettingsSliceProvider( 1053): java.lang.IllegalStateException: Invalid Slices key from path: wifi_calling
12-03 06:51:29.577 W/PeoplePU( 5859): java.lang.IllegalArgumentException: Unknown component: ComponentInfo{com.google.android.syncadapters.contacts/com.google.android.syncadapters.contacts.ProxyGalProvider}
12-03 06:51:29.577 W/PeoplePU( 5859): 	at android.os.Parcel.createExceptionOrNull(Parcel.java:3061)
12-03 06:51:29.577 W/PeoplePU( 5859): 	at android.os.Parcel.createException(Parcel.java:3041)
12-03 06:51:29.577 W/PeoplePU( 5859): 	at android.os.Parcel.readException(Parcel.java:3024)
12-03 06:51:29.577 W/PeoplePU( 5859): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 06:51:29.577 W/PeoplePU( 5859): Caused by: android.os.RemoteException: Remote stack trace:
12-03 06:51:29.873 I/SemanticLocation( 5799): java.io.FileNotFoundException: /data/user/0/com.google.android.gms/files/model_bundle_metadata.pb: open failed: ENOENT (No such file or directory)
12-03 06:51:29.873 I/SemanticLocation( 5799): Caused by: android.system.ErrnoException: open failed: ENOENT (No such file or directory)
12-03 06:51:29.899 I/SemanticLocation( 5799): java.io.FileNotFoundException: /data/user/0/com.google.android.gms/files/model_bundle_metadata.pb: open failed: ENOENT (No such file or directory)
12-03 06:51:29.899 I/SemanticLocation( 5799): Caused by: android.system.ErrnoException: open failed: ENOENT (No such file or directory)
12-03 06:51:29.947 W/Conscrypt( 5859): Could not set socket write timeout: java.net.SocketException: Socket closed
12-03 06:51:30.044 W/Conscrypt( 5859): Could not set socket write timeout: java.net.SocketException: Socket closed
12-03 06:51:30.557 W/Conscrypt( 5859): Could not set socket write timeout: java.net.SocketException: Socket closed
12-03 06:51:30.739 E/PhenotypeFlagCommitter( 5859): java.util.concurrent.TimeoutException: Timed out waiting for Task
12-03 06:51:31.061 W/Conscrypt( 5859): Could not set socket write timeout: java.net.SocketException: Socket closed
12-03 06:51:35.877 W/AsyncOperation( 5799): OperationException[Status{statusCode=Stale snapshot for com.google.android.libraries.consentverifier#com.google.android.gms(change count changed - expected 4  but was 0), resolution=null}]
12-03 06:51:35.890 W/AsyncOperation( 5799): OperationException[Status{statusCode=Stale snapshot for com.google.android.gms.magictether(change count changed - expected 1  but was 0), resolution=null}]
12-03 06:51:35.891 W/AsyncOperation( 5799): OperationException[Status{statusCode=Stale snapshot for com.google.android.gms.maps#com.google.android.gms(change count changed - expected 5  but was 1), resolution=null}]
12-03 06:51:35.892 W/AsyncOperation( 5799): OperationException[Status{statusCode=Stale snapshot for com.google.android.gms.magictether(change count changed - expected 1  but was 0), resolution=null}]
12-03 06:51:35.898 W/AsyncOperation( 5799): OperationException[Status{statusCode=Stale snapshot for com.google.android.gms.phonesky_recovery(change count changed - expected 1  but was 0), resolution=null}]
12-03 06:51:35.899 W/AsyncOperation( 5799): OperationException[Status{statusCode=Stale snapshot for com.google.android.gms.trustagent.activeunlock.primary#com.google.android.gms(change count changed - expected 3  but was 0), resolution=null}]
12-03 06:51:35.903 W/AsyncOperation( 5799): OperationException[Status{statusCode=Stale snapshot for com.google.android.gms.vision(change count changed - expected 1  but was 0), resolution=null}]
12-03 06:51:37.959 W/PhenotypeFlagCommitter( 5859): java.util.concurrent.TimeoutException: Timed out waiting for Task
12-03 06:51:40.084 W/Vision  ( 5859): Error loading optional module com.google.android.gms.vision.ocr: ahbb: No acceptable module com.google.android.gms.vision.ocr found. Local version is 0 and remote version is 0.
12-03 06:51:40.155 W/Vision  ( 5859): Error loading optional module com.google.android.gms.vision.ocr: ahbb: No acceptable module com.google.android.gms.vision.ocr found. Local version is 0 and remote version is 0.
12-03 06:51:40.306 W/NetworkScheduler( 5799): java.lang.IllegalArgumentException: Only the following extra parameter types are supported: Integer, Long, Double, String, Boolean, and nested Bundles with the same restrictions.
12-03 06:51:40.607 E/d       ( 1746): RuntimeException while executing runnable cb{com.google.apps.tiktok.tracing.ej@b38c54d} with executor MoreExecutors.directExecutor()
12-03 06:51:40.607 E/d       ( 1746): java.lang.NullPointerException: Attempt to read from field 'java.lang.String com.google.android.libraries.mdi.download.ae.b' on a null object reference in method 'void com.google.android.libraries.mdi.download.h.bq.gH(java.lang.Object)'
12-03 06:51:40.617 E/d       ( 1746): RuntimeException while executing runnable cb{com.google.apps.tiktok.tracing.ej@98f5513} with executor MoreExecutors.directExecutor()
12-03 06:51:40.617 E/d       ( 1746): java.lang.NullPointerException: Attempt to read from field 'java.lang.String com.google.android.libraries.mdi.download.ae.b' on a null object reference in method 'void com.google.android.libraries.mdi.download.h.bq.gH(java.lang.Object)'
12-03 06:51:40.728 E/d       ( 1746): RuntimeException while executing runnable cb{com.google.apps.tiktok.tracing.ej@398a01d} with executor MoreExecutors.directExecutor()
12-03 06:51:40.728 E/d       ( 1746): java.lang.NullPointerException: Attempt to read from field 'java.lang.String com.google.android.libraries.mdi.download.ae.b' on a null object reference in method 'void com.google.android.libraries.mdi.download.h.bq.gH(java.lang.Object)'
12-03 06:51:40.913 W/TapAndPay( 5799): java.lang.NullPointerException: NfcAdapter is null
12-03 06:51:44.167 W/PeoplePU( 5859): java.lang.IllegalArgumentException: Unknown component: ComponentInfo{com.google.android.syncadapters.contacts/com.google.android.syncadapters.contacts.ContactsSyncAdapterService}
12-03 06:51:44.167 W/PeoplePU( 5859): 	at android.os.Parcel.createExceptionOrNull(Parcel.java:3061)
12-03 06:51:44.167 W/PeoplePU( 5859): 	at android.os.Parcel.createException(Parcel.java:3041)
12-03 06:51:44.167 W/PeoplePU( 5859): 	at android.os.Parcel.readException(Parcel.java:3024)
12-03 06:51:44.167 W/PeoplePU( 5859): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 06:51:44.167 W/PeoplePU( 5859): Caused by: android.os.RemoteException: Remote stack trace:
12-03 06:51:44.171 W/PeoplePU( 5859): java.lang.IllegalArgumentException: Unknown component: ComponentInfo{com.google.android.syncadapters.contacts/com.google.android.syncadapters.contacts.ContactsSyncAdapterService}
12-03 06:51:44.171 W/PeoplePU( 5859): 	at android.os.Parcel.createExceptionOrNull(Parcel.java:3061)
12-03 06:51:44.171 W/PeoplePU( 5859): 	at android.os.Parcel.createException(Parcel.java:3041)
12-03 06:51:44.171 W/PeoplePU( 5859): 	at android.os.Parcel.readException(Parcel.java:3024)
12-03 06:51:44.171 W/PeoplePU( 5859): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 06:51:44.176 W/PeoplePU( 5859): java.lang.IllegalArgumentException: Unknown component: ComponentInfo{com.google.android.syncadapters.contacts/com.google.android.syncadapters.contacts.ProxyGalProvider}
12-03 06:51:44.176 W/PeoplePU( 5859): 	at android.os.Parcel.createExceptionOrNull(Parcel.java:3061)
12-03 06:51:44.176 W/PeoplePU( 5859): 	at android.os.Parcel.createException(Parcel.java:3041)
12-03 06:51:44.176 W/PeoplePU( 5859): 	at android.os.Parcel.readException(Parcel.java:3024)
12-03 06:51:44.176 W/PeoplePU( 5859): 	at android.os.Parcel.readException(Parcel.java:2966)
12-03 06:51:44.460 W/CorpusConfigHelper( 1746): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 06:51:44.460 W/CorpusConfigHelper( 1746): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
12-03 06:51:44.607 E/SystemServiceRegistry( 1053): android.os.ServiceManager$ServiceNotFoundException: No service published for: ethernet
12-03 06:51:44.716 E/HardwareInfoFeatureProviderImpl( 1053): java.lang.NumberFormatException: For input string: "E"
12-03 06:51:44.901 W/BaseSearchIndex( 1053): Error initial controller
12-03 06:51:44.977 E/HardwareInfoFeatureProviderImpl( 1053): java.lang.NumberFormatException: For input string: "E"
12-03 06:51:45.027 W/BaseSearchIndex( 1053): Error initial controller
12-03 06:51:45.151 W/BaseSearchIndex( 1053): Error initial controller
12-03 06:51:45.164 W/CorpusConfigHelper( 1746): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 06:51:45.164 W/CorpusConfigHelper( 1746): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
12-03 06:51:45.235 W/BaseSearchIndex( 1053): Error initial controller
12-03 06:51:45.696 E/PhoneInterfaceManager( 1052): isVoNrEnabled: CommandException: com.android.internal.telephony.CommandException: REQUEST_NOT_SUPPORTED
12-03 06:51:45.698 E/PhoneInterfaceManager( 1052): isVoNrEnabled: CommandException: com.android.internal.telephony.CommandException: REQUEST_NOT_SUPPORTED
12-03 06:51:45.854 W/CorpusConfigHelper( 1746): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 06:51:45.854 W/CorpusConfigHelper( 1746): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
12-03 06:51:49.665 W/AsyncOperation( 5799): OperationException[Status{statusCode=Stale snapshot for com.google.android.gms.backup(change count changed - expected 5  but was 4), resolution=null}]
12-03 06:51:49.665 W/PhenotypeFlagCommitter( 5799): java.util.concurrent.ExecutionException: aard: 29501: Stale snapshot for com.google.android.gms.backup(change count changed - expected 5  but was 4)
12-03 06:51:49.666 W/PhenotypeCommitHelper( 5799): java.util.concurrent.ExecutionException: aard: 29501: Stale snapshot for com.google.android.gms.backup(change count changed - expected 5  but was 4)
12-03 06:51:50.010 E/SystemServiceRegistry( 1053): android.os.ServiceManager$ServiceNotFoundException: No service published for: ethernet
12-03 06:51:50.031 E/HardwareInfoFeatureProviderImpl( 1053): java.lang.NumberFormatException: For input string: "E"
12-03 06:51:50.056 W/BaseSearchIndex( 1053): Error initial controller
12-03 06:51:50.104 W/BaseSearchIndex( 1053): Error initial controller
12-03 06:51:50.133 E/HardwareInfoFeatureProviderImpl( 1053): java.lang.NumberFormatException: For input string: "E"
12-03 06:51:50.291 W/BaseSearchIndex( 1053): Error initial controller
12-03 06:51:50.375 W/BaseSearchIndex( 1053): Error initial controller
12-03 06:51:50.459 W/CorpusConfigHelper( 1746): android.util.MalformedJsonException: Use JsonReader.setLenient(true) to accept malformed JSON at line 123 column 2
12-03 06:51:50.459 W/CorpusConfigHelper( 1746): 	at android.util.JsonReader.syntaxError(JsonReader.java:1162)
```

## Other steps (tail)
```
npm warn deprecated uuid@7.0.3: uuid@10 and below is no longer supported.  For ESM codebases, update to uuid@latest.  For CommonJS codebases, use uuid@11 (but be aware this version will likely be deprecated in 2028).
npm warn deprecated eslint@9.39.5: This version is no longer supported. Please see https://eslint.org/version-support for other options.

added 845 packages, and audited 846 packages in 54s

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
total 105028
drwxr-xr-x  2 runner runner      4096 Dec  3 06:48 .
drwxr-xr-x 15 runner runner      4096 Dec  3 06:48 ..
-rw-r--r--  1 runner runner 107539820 Dec  3 06:48 ergo-1.0.0-build54.apk
```

## Gradle
```
138:w: file:///home/runner/work/ergo/ergo/node_modules/react-native-worklets/android/build.gradle.kts:162:1: 'fun Project.android(configure: Action<LibraryExtension>): Unit' is deprecated. Replaced by com.android.build.api.dsl.LibraryExtension.
174:w: file:///home/runner/work/ergo/ergo/node_modules/react-native-reanimated/android/build.gradle.kts:168:1: 'fun Project.android(configure: Action<LibraryExtension>): Unit' is deprecated. Replaced by com.android.build.api.dsl.LibraryExtension.
324:Note: Some input files use or override a deprecated API.
325:Note: Recompile with -Xlint:deprecation for details.
326:Note: /home/runner/work/ergo/ergo/node_modules/@react-native-google-signin/google-signin/android/src/main/java/com/reactnativegooglesignin/RNGoogleSigninModule.java uses unchecked or unsafe operations.
327:Note: Recompile with -Xlint:unchecked for details.
358:Note: Some input files use or override a deprecated API.
359:Note: Recompile with -Xlint:deprecation for details.
360:Note: Some input files use unchecked or unsafe operations.
361:Note: Recompile with -Xlint:unchecked for details.
406:w: file:///home/runner/work/ergo/ergo/node_modules/react-native-keyboard-controller/android/src/main/java/com/reactnativekeyboardcontroller/extensions/ReactContext.kt:18:27 'fun getEventDispatcher(context: ReactContext, uiManagerType: Int): EventDispatcher?' is deprecated. UIManagerType is no longer needed.
449:w: file:///home/runner/work/ergo/ergo/node_modules/@maplibre/maplibre-react-native/android/src/main/java/org/maplibre/reactnative/components/AbstractEvent.kt:16:25 'fun receiveEvent(targetTag: Int, eventName: String, params: WritableMap?): Unit' is deprecated. Use [RCTModernEventEmitter.receiveEvent] instead.
475:Note: Some input files use or override a deprecated API.
476:Note: Recompile with -Xlint:deprecation for details.
527:Note: Some input files use or override a deprecated API.
528:Note: Recompile with -Xlint:deprecation for details.
529:Note: /home/runner/work/ergo/ergo/node_modules/@react-native-async-storage/async-storage/android/src/javaPackage/java/com/reactnativecommunity/asyncstorage/AsyncStoragePackage.java uses unchecked or unsafe operations.
530:Note: Recompile with -Xlint:unchecked for details.
541:Note: /home/runner/work/ergo/ergo/node_modules/@react-native-masked-view/masked-view/android/src/main/java/org/reactnative/maskedview/RNCMaskedViewPackage.java uses or overrides a deprecated API.
542:Note: Recompile with -Xlint:deprecation for details.
695:w: file:///home/runner/work/ergo/ergo/node_modules/react-native-screens/android/src/main/java/com/swmansion/rnscreens/RNScreensPackage.kt:83:17 'constructor(name: String, className: String, canOverrideExistingModule: Boolean, needsEagerInit: Boolean, hasConstants: Boolean, isCxxModule: Boolean, isTurboModule: Boolean): ReactModuleInfo' is deprecated. This constructor is deprecated and will be removed in the future. Use ReactModuleInfo(String, String, boolean, boolean, boolean, boolean)].
732:w: file:///home/runner/work/ergo/ergo/node_modules/react-native-screens/android/src/main/java/com/swmansion/rnscreens/gamma/modals/formsheet/FormSheetContentView.kt:39:33 'fun getEventDispatcher(context: ReactContext, uiManagerType: Int): EventDispatcher?' is deprecated. UIManagerType is no longer needed.
800:Note: Some input files use or override a deprecated API.
801:Note: Recompile with -Xlint:deprecation for details.
810:w: file:///home/runner/work/ergo/ergo/node_modules/@expo/dom-webview/android/src/main/java/expo/modules/webview/DomWebView.kt:254:18 'fun executeOnJavaScriptThread(runnable: Runnable): Unit' is deprecated. Use RuntimeContext.schedule instead.
974:w: file:///home/runner/work/ergo/ergo/node_modules/react-native-reanimated/android/src/main/java/com/swmansion/reanimated/NodesManager.kt:58:95 'fun resolveCustomDirectEventName(eventName: String): String?' is deprecated.
975:w: file:///home/runner/work/ergo/ergo/node_modules/react-native-reanimated/android/src/main/java/com/swmansion/reanimated/NodesManager.kt:232:29 'fun receiveEvent(surfaceId: Int, targetTag: Int, eventName: String, canCoalesceEvent: Boolean, customCoalesceKey: Int, params: WritableMap?, category: Int): Unit' is deprecated. Use the overload with eventTimestamp parameter instead.
1326:w: file:///home/runner/work/ergo/ergo/android/app/src/main/java/com/agiasotellis/ergo/MainActivity.kt:40:20 'constructor(activity: ReactActivity, mainComponentName: String, fabricEnabled: Boolean): DefaultReactActivityDelegate' is deprecated. Creating DefaultReactActivityDelegate with flags is deprecated.
1368:BUILD SUCCESSFUL in 20m 31s
---
> Task :react-native-masked-view_masked-view:bundleReleaseAar
> Task :react-native-google-signin_google-signin:verifyReleaseResources
> Task :react-native-google-signin_google-signin:assembleRelease
> Task :react-native-keyboard-controller:verifyReleaseResources
> Task :react-native-keyboard-controller:assembleRelease
> Task :react-native-safe-area-context:bundleReleaseAar
> Task :react-native-masked-view_masked-view:mergeReleaseResources
> Task :react-native-safe-area-context:mergeReleaseResources
> Task :react-native-safe-area-context:verifyReleaseResources
> Task :react-native-safe-area-context:assembleRelease
> Task :react-native-screens:bundleReleaseAar
> Task :react-native-masked-view_masked-view:verifyReleaseResources
> Task :react-native-masked-view_masked-view:assembleRelease
> Task :react-native-svg:bundleReleaseAar
> Task :react-native-svg:mergeReleaseResources
> Task :react-native-screens:mergeReleaseResources
> Task :react-native-svg:verifyReleaseResources
> Task :react-native-svg:assembleRelease
> Task :react-native-reanimated:bundleReleaseAar
> Task :react-native-reanimated:mergeReleaseResources
> Task :react-native-reanimated:verifyReleaseResources
> Task :react-native-reanimated:assembleRelease
> Task :react-native-worklets:bundleReleaseAar
> Task :react-native-screens:verifyReleaseResources
> Task :react-native-screens:assembleRelease
> Task :react-native-worklets:mergeReleaseResources
> Task :react-native-worklets:verifyReleaseResources
> Task :react-native-worklets:assembleRelease
> Task :app:configureCMakeRelWithDebInfo[x86_64]
> Task :app:buildCMakeRelWithDebInfo[x86_64]
> Task :app:generateReleaseResValues
> Task :app:generateReleaseResources
> Task :app:processReleaseGoogleServices
> Task :app:packageReleaseResources
> Task :app:mergeReleaseNativeLibs
> Task :app:processReleaseNavigationResources
> Task :app:javaPreCompileRelease FROM-CACHE
> Task :app:mapReleaseSourceSetPaths
> Task :app:checkReleaseAarMetadata
> Task :app:parseReleaseLocalResources
> Task :app:compileReleaseNavigationResources
> Task :app:stripReleaseDebugSymbols
> Task :app:generateReleaseRFile
> Task :app:createReleaseCompatibleScreenManifests
> Task :app:extractDeepLinksRelease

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
> Task :app:desugarReleaseFileDependencies
> Task :app:mergeReleaseStartupProfile
> Task :app:extractReleaseNativeSymbolTables

> Task :app:compileReleaseKotlin
w: file:///home/runner/work/ergo/ergo/android/app/src/main/java/com/agiasotellis/ergo/MainActivity.kt:40:20 'constructor(activity: ReactActivity, mainComponentName: String, fabricEnabled: Boolean): DefaultReactActivityDelegate' is deprecated. Creating DefaultReactActivityDelegate with flags is deprecated.

> Task :app:mergeReleaseResources
> Task :app:mergeExtDexRelease
> Task :app:compileReleaseJavaWithJavac
> Task :app:mergeReleaseArtProfile
> Task :app:generateReleaseAssets UP-TO-DATE
> Task :app:mergeReleaseNativeDebugMetadata
> Task :app:mergeReleaseAssets
> Task :app:extractReleaseVersionControlInfo
> Task :app:extractProguardFiles
> Task :app:generateReleaseLintVitalReportModel
> Task :app:compressReleaseAssets
> Task :app:processReleaseJavaRes
> Task :app:processReleaseResources
> Task :app:dexBuilderRelease
> Task :app:mergeReleaseGlobalSynthetics
> Task :app:mergeReleaseJavaResource
> Task :app:collectReleaseDependencies
> Task :app:sdkReleaseDependencyData
> Task :app:validateSigningRelease
> Task :app:writeReleaseAppMetadata
> Task :app:writeReleaseSigningConfigVersions
> Task :app:optimizeReleaseResources
> Task :app:lintVitalAnalyzeRelease
> Task :app:lintVitalReportRelease
> Task :app:lintVitalRelease
> Task :app:mergeDexRelease
> Task :app:compileReleaseArtProfile
> Task :app:packageRelease
> Task :app:createReleaseApkListingFileRedirect
> Task :app:assembleRelease
gradle/actions: Writing build results to /home/runner/work/_temp/.gradle-actions/build-results/gradle-1796279301419.json

[Incubating] Problems report is available at: file:///home/runner/work/ergo/ergo/android/build/reports/problems/problems-report.html

Deprecated Gradle features were used in this build, making it incompatible with Gradle 10.

You can use '--warning-mode all' to show the individual deprecation warnings and determine if they come from your own scripts or plugins.

For more on this, please refer to https://docs.gradle.org/9.4.1/userguide/command_line_interface.html#sec:command_line_warnings in the Gradle documentation.

BUILD SUCCESSFUL in 20m 31s
784 actionable tasks: 690 executed, 94 from cache
Cacheable calls:   724 / 736 (98.37%)
  Hits:              0 / 724 ( 0.00%)
    Direct:          0
    Preprocessed:    0
  Misses:          724 / 724 (100.0%)
Uncacheable calls:  12 / 736 ( 1.63%)
Local storage:
  Cache size (GB): 0.3 / 3.0 ( 9.74%)
  Hits:              0 / 724 ( 0.00%)
  Misses:          724 / 724 (100.0%)
```

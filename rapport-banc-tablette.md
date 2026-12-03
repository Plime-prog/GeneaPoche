# Rapport banc tablette
Thu Dec  3 22:41:40 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    468 Dec  3 22:30 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  19446 Dec  3 22:41 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  25172 Dec  3 22:41 /tmp/banc.log
-rw-r--r-- 1 runner runner  13790 Dec  3 22:41 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16549 Dec  3 22:31 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 152803 Dec  3 22:41 /tmp/kotlin-daemon.2026-12-03.22-31-26-531.00.log

== 120 dernieres lignes du log gradle
	at org.gradle.internal.work.DefaultWorkerLeaseService.withLocksAcquired(DefaultWorkerLeaseService.java:290)
	at org.gradle.internal.work.DefaultWorkerLeaseService.withLocks(DefaultWorkerLeaseService.java:282)
	at org.gradle.internal.work.DefaultWorkerLeaseService.runAsWorkerThread(DefaultWorkerLeaseService.java:132)
	at org.gradle.composite.internal.DefaultBuildController.doRun(DefaultBuildController.java:182)
	at org.gradle.composite.internal.DefaultBuildController$BuildOpRunnable.lambda$run$0(DefaultBuildController.java:199)
	at org.gradle.internal.operations.CurrentBuildOperationRef.with(CurrentBuildOperationRef.java:85)
	at org.gradle.composite.internal.DefaultBuildController$BuildOpRunnable.run(DefaultBuildController.java:199)
	at org.gradle.internal.concurrent.ExecutorPolicy$CatchAndRecordFailures.onExecute(ExecutorPolicy.java:65)
	at org.gradle.internal.concurrent.AbstractManagedExecutor$1.run(AbstractManagedExecutor.java:47)
Caused by: org.gradle.api.tasks.VerificationException: There were failing tests. See the report at: file:///home/runner/work/GeneaPoche/GeneaPoche/app/build/reports/androidTests/connected/debug/index.html
	at com.android.build.gradle.internal.tasks.DeviceProviderInstrumentTestTask.run(DeviceProviderInstrumentTestTask.java:463)
	at com.android.build.gradle.internal.tasks.DeviceProviderInstrumentTestTask.doTaskAction(DeviceProviderInstrumentTestTask.java:300)
	at com.android.build.gradle.internal.tasks.NonIncrementalTask$taskAction$$inlined$recordTaskAction$1.invoke(BaseTask.kt:72)
	at com.android.build.gradle.internal.tasks.Blocks.recordSpan(Blocks.java:51)
	at com.android.build.gradle.internal.tasks.NonIncrementalTask.taskAction(NonIncrementalTask.kt:71)
	at org.gradle.internal.reflect.JavaMethod.invoke(JavaMethod.java:125)
	at org.gradle.api.internal.project.taskfactory.StandardTaskAction.doExecute(StandardTaskAction.java:58)
	at org.gradle.api.internal.project.taskfactory.StandardTaskAction.execute(StandardTaskAction.java:51)
	at org.gradle.api.internal.project.taskfactory.StandardTaskAction.execute(StandardTaskAction.java:29)
	at org.gradle.api.internal.tasks.execution.TaskExecution$3.run(TaskExecution.java:268)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$1.execute(DefaultBuildOperationRunner.java:30)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$1.execute(DefaultBuildOperationRunner.java:27)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$2.execute(DefaultBuildOperationRunner.java:67)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$2.execute(DefaultBuildOperationRunner.java:60)
	at org.gradle.internal.operations.DefaultBuildOperationRunner.execute(DefaultBuildOperationRunner.java:167)
	at org.gradle.internal.operations.DefaultBuildOperationRunner.execute(DefaultBuildOperationRunner.java:60)
	at org.gradle.internal.operations.DefaultBuildOperationRunner.run(DefaultBuildOperationRunner.java:48)
	at org.gradle.api.internal.tasks.execution.TaskExecution.executeAction(TaskExecution.java:253)
	at org.gradle.api.internal.tasks.execution.TaskExecution.executeActions(TaskExecution.java:236)
	at org.gradle.api.internal.tasks.execution.TaskExecution.executeWithPreviousOutputFiles(TaskExecution.java:219)
	at org.gradle.api.internal.tasks.execution.TaskExecution.execute(TaskExecution.java:185)
	at org.gradle.internal.execution.steps.ExecuteStep.executeInternal(ExecuteStep.java:167)
	at org.gradle.internal.execution.steps.ExecuteStep.access$000(ExecuteStep.java:47)
	at org.gradle.internal.execution.steps.ExecuteStep$1.call(ExecuteStep.java:137)
	at org.gradle.internal.execution.steps.ExecuteStep$1.call(ExecuteStep.java:134)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$CallableBuildOperationWorker.execute(DefaultBuildOperationRunner.java:210)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$CallableBuildOperationWorker.execute(DefaultBuildOperationRunner.java:205)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$2.execute(DefaultBuildOperationRunner.java:67)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$2.execute(DefaultBuildOperationRunner.java:60)
	at org.gradle.internal.operations.DefaultBuildOperationRunner.execute(DefaultBuildOperationRunner.java:167)
	at org.gradle.internal.operations.DefaultBuildOperationRunner.execute(DefaultBuildOperationRunner.java:60)
	at org.gradle.internal.operations.DefaultBuildOperationRunner.call(DefaultBuildOperationRunner.java:54)
	at org.gradle.internal.execution.steps.ExecuteStep.execute(ExecuteStep.java:134)
	at org.gradle.internal.execution.steps.ExecuteStep$Mutable.execute(ExecuteStep.java:80)
	at org.gradle.internal.execution.steps.CancelExecutionStep.execute(CancelExecutionStep.java:42)
	at org.gradle.internal.execution.steps.TimeoutStep.executeWithoutTimeout(TimeoutStep.java:75)
	at org.gradle.internal.execution.steps.TimeoutStep.execute(TimeoutStep.java:55)
	at org.gradle.internal.execution.steps.PreCreateOutputParentsStep.execute(PreCreateOutputParentsStep.java:51)
	at org.gradle.internal.execution.steps.PreCreateOutputParentsStep.execute(PreCreateOutputParentsStep.java:29)
	at org.gradle.internal.execution.steps.RemovePreviousOutputsStep.executeMutable(RemovePreviousOutputsStep.java:67)
	at org.gradle.internal.execution.steps.RemovePreviousOutputsStep.executeMutable(RemovePreviousOutputsStep.java:39)
	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:26)
	at org.gradle.internal.execution.steps.BroadcastChangingOutputsStep.execute(BroadcastChangingOutputsStep.java:42)
	at org.gradle.internal.execution.steps.BroadcastChangingOutputsStep.execute(BroadcastChangingOutputsStep.java:24)
	at org.gradle.internal.execution.steps.CaptureOutputsAfterExecutionStep.execute(CaptureOutputsAfterExecutionStep.java:69)
	at org.gradle.internal.execution.steps.CaptureOutputsAfterExecutionStep.execute(CaptureOutputsAfterExecutionStep.java:46)
	at org.gradle.internal.execution.steps.ResolveInputChangesStep.executeMutable(ResolveInputChangesStep.java:39)
	at org.gradle.internal.execution.steps.ResolveInputChangesStep.executeMutable(ResolveInputChangesStep.java:28)
	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:26)
	at org.gradle.internal.execution.steps.BuildCacheStep.executeWithoutCache(BuildCacheStep.java:189)
	at org.gradle.internal.execution.steps.BuildCacheStep.lambda$execute$1(BuildCacheStep.java:76)
	at org.gradle.internal.Either$Right.fold(Either.java:176)
	at org.gradle.internal.execution.caching.CachingState.fold(CachingState.java:62)
	at org.gradle.internal.execution.steps.BuildCacheStep.execute(BuildCacheStep.java:74)
	at org.gradle.internal.execution.steps.BuildCacheStep.execute(BuildCacheStep.java:49)
	at org.gradle.internal.execution.steps.StoreExecutionStateStep.executeMutable(StoreExecutionStateStep.java:46)
	at org.gradle.internal.execution.steps.StoreExecutionStateStep.executeMutable(StoreExecutionStateStep.java:35)
	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:26)
	at org.gradle.internal.execution.steps.SkipUpToDateStep.executeBecause(SkipUpToDateStep.java:75)
	at org.gradle.internal.execution.steps.SkipUpToDateStep.lambda$execute$2(SkipUpToDateStep.java:53)
	at org.gradle.internal.execution.steps.SkipUpToDateStep.execute(SkipUpToDateStep.java:53)
	at org.gradle.internal.execution.steps.SkipUpToDateStep.execute(SkipUpToDateStep.java:35)
	at org.gradle.internal.execution.steps.legacy.MarkSnapshottingInputsFinishedStep.execute(MarkSnapshottingInputsFinishedStep.java:37)
	at org.gradle.internal.execution.steps.legacy.MarkSnapshottingInputsFinishedStep.execute(MarkSnapshottingInputsFinishedStep.java:27)
	at org.gradle.internal.execution.steps.ResolveMutableCachingStateStep.executeDelegate(ResolveMutableCachingStateStep.java:70)
	at org.gradle.internal.execution.steps.ResolveMutableCachingStateStep.executeDelegate(ResolveMutableCachingStateStep.java:32)
	at org.gradle.internal.execution.steps.AbstractResolveCachingStateStep.execute(AbstractResolveCachingStateStep.java:69)
	at org.gradle.internal.execution.steps.AbstractResolveCachingStateStep.execute(AbstractResolveCachingStateStep.java:37)
	at org.gradle.internal.execution.steps.ResolveChangesStep.executeMutable(ResolveChangesStep.java:63)
	at org.gradle.internal.execution.steps.ResolveChangesStep.executeMutable(ResolveChangesStep.java:34)
	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:26)
	at org.gradle.internal.execution.steps.ValidateStep$Mutable.executeDelegate(ValidateStep.java:79)
	at org.gradle.internal.execution.steps.ValidateStep$Mutable.executeDelegate(ValidateStep.java:65)
	at org.gradle.internal.execution.steps.ValidateStep.execute(ValidateStep.java:105)
	at org.gradle.internal.execution.steps.ValidateStep$Mutable.execute(ValidateStep.java:65)
	at org.gradle.internal.execution.steps.CaptureMutableStateBeforeExecutionStep.executeMutable(CaptureMutableStateBeforeExecutionStep.java:86)
	at org.gradle.internal.execution.steps.CaptureMutableStateBeforeExecutionStep.execute(CaptureMutableStateBeforeExecutionStep.java:65)
	at org.gradle.internal.execution.steps.CaptureMutableStateBeforeExecutionStep.execute(CaptureMutableStateBeforeExecutionStep.java:45)
	at org.gradle.internal.execution.steps.SkipEmptyMutableWorkStep.executeWithNonEmptySources(SkipEmptyMutableWorkStep.java:210)
	at org.gradle.internal.execution.steps.SkipEmptyMutableWorkStep.executeMutable(SkipEmptyMutableWorkStep.java:85)
	at org.gradle.internal.execution.steps.SkipEmptyMutableWorkStep.executeMutable(SkipEmptyMutableWorkStep.java:53)
	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:26)
	at org.gradle.internal.execution.steps.legacy.MarkSnapshottingInputsStartedStep.execute(MarkSnapshottingInputsStartedStep.java:38)
	at org.gradle.internal.execution.steps.LoadPreviousExecutionStateStep.executeMutable(LoadPreviousExecutionStateStep.java:36)
	at org.gradle.internal.execution.steps.LoadPreviousExecutionStateStep.executeMutable(LoadPreviousExecutionStateStep.java:23)
	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:26)
	at org.gradle.internal.execution.steps.HandleStaleOutputsStep.executeMutable(HandleStaleOutputsStep.java:77)
	at org.gradle.internal.execution.steps.HandleStaleOutputsStep.executeMutable(HandleStaleOutputsStep.java:43)
	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:26)
	at org.gradle.internal.execution.steps.AssignMutableWorkspaceStep.lambda$executeMutable$0(AssignMutableWorkspaceStep.java:34)
	at org.gradle.api.internal.tasks.execution.TaskExecution$4.withWorkspace(TaskExecution.java:314)
	at org.gradle.internal.execution.steps.AssignMutableWorkspaceStep.executeMutable(AssignMutableWorkspaceStep.java:30)
	at org.gradle.internal.execution.steps.AssignMutableWorkspaceStep.executeMutable(AssignMutableWorkspaceStep.java:21)
	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:26)
	at org.gradle.internal.execution.steps.ChoosePipelineStep.execute(ChoosePipelineStep.java:40)
	at org.gradle.internal.execution.steps.ChoosePipelineStep.execute(ChoosePipelineStep.java:23)
	at org.gradle.internal.execution.steps.ExecuteWorkBuildOperationFiringStep.lambda$execute$2(ExecuteWorkBuildOperationFiringStep.java:67)
	at org.gradle.internal.execution.steps.ExecuteWorkBuildOperationFiringStep.execute(ExecuteWorkBuildOperationFiringStep.java:67)
	at org.gradle.internal.execution.steps.ExecuteWorkBuildOperationFiringStep.execute(ExecuteWorkBuildOperationFiringStep.java:39)
	at org.gradle.internal.execution.steps.IdentityCacheStep.execute(IdentityCacheStep.java:46)
	at org.gradle.internal.execution.steps.IdentityCacheStep.execute(IdentityCacheStep.java:34)
	at org.gradle.internal.execution.steps.IdentifyStep.execute(IdentifyStep.java:56)
	at org.gradle.internal.execution.steps.IdentifyStep.execute(IdentifyStep.java:38)
	at org.gradle.internal.execution.impl.DefaultExecutionEngine$1.execute(DefaultExecutionEngine.java:68)
	at org.gradle.api.internal.tasks.execution.DefaultTaskNodeExecutor.doExecute(DefaultTaskNodeExecutor.java:364)
	... 55 more


BUILD FAILED in 10m 38s
68 actionable tasks: 68 executed

== 20 dernieres lignes de etape-emulateur.log
Loading package information...                                                  Loading local repository...                                                     [                                       ] 3% Loading local repository...        [                                       ] 3% Fetch remote repository...         [=                                      ] 3% Fetch remote repository...         [=                                      ] 4% Fetch remote repository...         [=                                      ] 5% Fetch remote repository...         [==                                     ] 5% Fetch remote repository...         [==                                     ] 6% Fetch remote repository...         [==                                     ] 7% Fetch remote repository...         [==                                     ] 7% Computing updates...               [===                                    ] 8% Computing updates...               [===                                    ] 10% Computing updates...              [===                                    ] 10% Installing Android Emulator       [===                                    ] 10% Downloading emulator-linux_x64-169[====                                   ] 10% Downloading emulator-linux_x64-169[====                                   ] 11% Downloading emulator-linux_x64-169[====                                   ] 12% Downloading emulator-linux_x64-169[=====                                  ] 13% Downloading emulator-linux_x64-169[=====                                  ] 14% Downloading emulator-linux_x64-169[=====                                  ] 15% Downloading emulator-linux_x64-169[======                                 ] 15% Downloading emulator-linux_x64-169[======                                 ] 16% Downloading emulator-linux_x64-169[======                                 ] 17% Downloading emulator-linux_x64-169[=======                                ] 18% Downloading emulator-linux_x64-169[=======                                ] 19% Downloading emulator-linux_x64-169[=======                                ] 20% Downloading emulator-linux_x64-169[========                               ] 20% Downloading emulator-linux_x64-169[========                               ] 21% Downloading emulator-linux_x64-169[========                               ] 21% Unzipping...                      [========                               ] 21% Unzipping... emulator/            [========                               ] 21% Unzipping... emulator/resources/  [========                               ] 21% Unzipping... emulator/qsn         [========                               ] 21% Unzipping... emulator/emulator    [========                               ] 21% Unzipping... emulator/netsimd     [========                               ] 22% Unzipping... emulator/netsimd     [========                               ] 22% Unzipping... emulator/bin64/      [========                               ] 22% Unzipping... emulator/qemu/       [========                               ] 22% Unzipping... emulator/NOTICE.txt  [========                               ] 22% Unzipping... emulator/crashpad_han[========                               ] 22% Unzipping... emulator/source.prope[========                               ] 22% Unzipping... emulator/nimble_bridg[========                               ] 22% Unzipping... emulator/LICENSE     [========                               ] 22% Unzipping... emulator/lib/        [========                               ] 22% Unzipping... emulator/qemu-img    [========                               ] 22% Unzipping... emulator/include/    [========                               ] 22% Unzipping... emulator/NOTICE.csv  [========                               ] 22% Unzipping... emulator/lib64/      [========                               ] 22% Unzipping... emulator/emulator-che[========                               ] 22% Unzipping... emulator/crashreport [========                               ] 22% Unzipping... emulator/mksdcard    [========                               ] 22% Unzipping... emulator/resources/To[========                               ] 22% Unzipping... emulator/resources/de[========                               ] 22% Unzipping... emulator/resources/To[========                               ] 22% Unzipping... emulator/resources/de[========                               ] 22% Unzipping... emulator/resources/To[========                               ] 22% Unzipping... emulator/resources/ma[========                               ] 22% Unzipping... emulator/resources/de[========                               ] 22% Unzipping... emulator/resources/sk[========                               ] 22% Unzipping... emulator/resources/de[========                               ] 22% Unzipping... emulator/resources/ma[========                               ] 22% Unzipping... emulator/resources/po[========                               ] 22% Unzipping... emulator/resources/ma[=========                              ] 23% Unzipping... emulator/resources/ma[=========                              ] 23% Unzipping... emulator/resources/sk[=========                              ] 23% Unzipping... emulator/resources/ma[=========                              ] 23% Unzipping... emulator/bin64/e2fsck[=========                              ] 23% Unzipping... emulator/bin64/fsck.e[=========                              ] 23% Unzipping... emulator/bin64/tune2f[=========                              ] 23% Unzipping... emulator/bin64/resize[=========                              ] 23% Unzipping... emulator/bin64/mkfs.e[=========                              ] 23% Unzipping... emulator/qemu/linux-x[=========                              ] 24% Unzipping... emulator/qemu/linux-x[=========                              ] 25% Unzipping... emulator/qemu/linux-x[==========                             ] 25% Unzipping... emulator/qemu/linux-x[==========                             ] 26% Unzipping... emulator/qemu/linux-x[==========                             ] 26% Unzipping... emulator/lib/emulator[==========                             ] 26% Unzipping... emulator/lib/rtc_serv[==========                             ] 26% Unzipping... emulator/lib/advanced[==========                             ] 26% Unzipping... emulator/lib/cmake/  [==========                             ] 26% Unzipping... emulator/lib/emulator[==========                             ] 26% Unzipping... emulator/lib/control_[==========                             ] 26% Unzipping... emulator/lib/emulated[==========                             ] 26% Unzipping... emulator/lib/rtc_serv[==========                             ] 26% Unzipping... emulator/lib/emu-orig[==========                             ] 26% Unzipping... emulator/lib/hardware[==========                             ] 26% Unzipping... emulator/lib/pkgconfi[==========                             ] 26% Unzipping... emulator/lib/pc-bios/[==========                             ] 26% Unzipping... emulator/lib/snapshot[==========                             ] 26% Unzipping... emulator/lib/adb_serv[==========                             ] 26% Unzipping... emulator/lib/hostapd.[==========                             ] 26% Unzipping... emulator/lib/grpc_end[==========                             ] 26% Unzipping... emulator/lib/ca-bundl[==========                             ] 26% Unzipping... emulator/lib/ui_contr[==========                             ] 26% Unzipping... emulator/lib/snapshot[==========                             ] 26% Unzipping... emulator/lib/ice_conf[==========                             ] 26% Unzipping... emulator/lib/libflatb[==========                             ] 26% Unzipping... emulator/lib/emulator[==========                             ] 26% Unzipping... emulator/lib/waterfal[==========                             ] 26% Unzipping... emulator/lib/emulated[==========                             ] 26% Unzipping... emulator/lib/cmake/fl[==========                             ] 26% Unzipping... emulator/lib/pkgconfi[==========                             ] 26% Unzipping... emulator/lib/pc-bios/[==========                             ] 26% Unzipping... emulator/include/flat[==========                             ] 26% Unzipping... emulator/lib64/libgli[==========                             ] 26% Unzipping... emulator/lib64/libpro[==========                             ] 26% Unzipping... emulator/lib64/qt/   [==========                             ] 26% Unzipping... emulator/lib64/liband[==========                             ] 26% Unzipping... emulator/lib64/libgfx[==========                             ] 26% Unzipping... emulator/lib64/gles_l[==========                             ] 26% Unzipping... emulator/lib64/liband[==========                             ] 26% Unzipping... emulator/lib64/vulkan[==========                             ] 26% Unzipping... emulator/lib64/gles_s[==========                             ] 26% Unzipping... emulator/lib64/libemu[==========                             ] 26% Unzipping... emulator/lib64/libpro[==========                             ] 26% Unzipping... emulator/lib64/liband[==========                             ] 26% Unzipping... emulator/lib64/libtcm[==========                             ] 26% Unzipping... emulator/lib64/libima[==========                             ] 26% Unzipping... emulator/lib64/libc++[==========                             ] 26% Unzipping... emulator/lib64/liband[==========                             ] 26% Unzipping... emulator/lib64/libabs[==========                             ] 26% Unzipping... emulator/lib64/gles_a[==========                             ] 26% Unzipping... emulator/lib64/libsha[==========                             ] 26% Unzipping... emulator/lib64/libc++[==========                             ] 26% Unzipping... emulator/lib64/qt/res[==========                             ] 26% Unzipping... emulator/lib64/qt/lib[==========                             ] 26% Unzipping... emulator/lib64/qt/tra[==========                             ] 26% Unzipping... emulator/lib64/qt/plu[==========                             ] 26% Unzipping... emulator/lib64/qt/res[==========                             ] 27% Unzipping... emulator/lib64/qt/res[==========                             ] 27% Unzipping... emulator/lib64/qt/lib[===========                            ] 28% Unzipping... emulator/lib64/qt/lib[===========                            ] 29% Unzipping... emulator/lib64/qt/lib[===========                            ] 30% Unzipping... emulator/lib64/qt/lib[============                           ] 30% Unzipping... emulator/lib64/qt/lib[============                           ] 30% Unzipping... emulator/lib64/qt/tra[============                           ] 30% Unzipping... emulator/lib64/qt/plu[============                           ] 30% Unzipping... emulator/lib64/gles_l[============                           ] 31% Unzipping... emulator/lib64/gles_l[============                           ] 31% Unzipping... emulator/lib64/vulkan[============                           ] 32% Unzipping... emulator/lib64/vulkan[============                           ] 32% Unzipping... emulator/lib64/gles_s[============                           ] 32% Unzipping... emulator/lib64/gles_a[=============                          ] 33% Unzipping... emulator/lib64/gles_a[=====================                  ] 55% Unzipping... emulator/lib64/gles_a[=====================                  ] 55% Installing Google APIs Intel x86_6[=====================                  ] 55% Downloading x86_64-33_r17.zip... e[======================                 ] 55% Downloading x86_64-33_r17.zip... e[======================                 ] 56% Downloading x86_64-33_r17.zip... e[======================                 ] 57% Downloading x86_64-33_r17.zip... e[=======================                ] 58% Downloading x86_64-33_r17.zip... e[=======================                ] 59% Downloading x86_64-33_r17.zip... e[=======================                ] 60% Downloading x86_64-33_r17.zip... e[========================               ] 60% Downloading x86_64-33_r17.zip... e[========================               ] 61% Downloading x86_64-33_r17.zip... e[========================               ] 62% Downloading x86_64-33_r17.zip... e[=========================              ] 63% Downloading x86_64-33_r17.zip... e[=========================              ] 64% Downloading x86_64-33_r17.zip... e[=========================              ] 65% Downloading x86_64-33_r17.zip... e[==========================             ] 65% Downloading x86_64-33_r17.zip... e[==========================             ] 66% Downloading x86_64-33_r17.zip... e[==========================             ] 66% Unzipping... emulator/lib64/gles_a[==========================             ] 66% Unzipping... x86_64/NOTICE.txt    [==========================             ] 66% Unzipping... x86_64/VerifiedBootPa[==========================             ] 66% Unzipping... x86_64/advancedFeatur[==========================             ] 66% Unzipping... x86_64/build.prop    [==========================             ] 66% Unzipping... x86_64/encryptionkey.[==========================             ] 66% Unzipping... x86_64/kernel-ranchu [==========================             ] 66% Unzipping... x86_64/ramdisk.img   [==========================             ] 66% Unzipping... x86_64/source.propert[==========================             ] 66% Unzipping... x86_64/system.img    [==========================             ] 67% Unzipping... x86_64/system.img    [===========================            ] 68% Unzipping... x86_64/system.img    [===========================            ] 69% Unzipping... x86_64/system.img    [===========================            ] 70% Unzipping... x86_64/system.img    [============================           ] 70% Unzipping... x86_64/system.img    [============================           ] 71% Unzipping... x86_64/system.img    [============================           ] 72% Unzipping... x86_64/system.img    [=============================          ] 73% Unzipping... x86_64/system.img    [=============================          ] 74% Unzipping... x86_64/system.img    [=============================          ] 75% Unzipping... x86_64/system.img    [==============================         ] 75% Unzipping... x86_64/system.img    [==============================         ] 76% Unzipping... x86_64/system.img    [==============================         ] 77% Unzipping... x86_64/system.img    [==============================         ] 77% Unzipping... x86_64/userdata.img  [==============================         ] 77% Unzipping... x86_64/vendor.img    [==============================         ] 77% Unzipping... x86_64/data/local.pro[==============================         ] 77% Unzipping... x86_64/data/misc/apns[==============================         ] 77% Unzipping... x86_64/data/misc/emul[==============================         ] 77% Unzipping... x86_64/data/misc/gcec[==============================         ] 77% Unzipping... x86_64/data/misc/mode[==============================         ] 78% Unzipping... x86_64/data/misc/mode[=======================================] 100% Unzipping... x86_64/data/misc/mod

== creation de l'appareil
Loading local repository...                                                     [=========                              ] 25% Loading local repository...       [=========                              ] 25% Fetch remote repository...        [=======================================] 100% Fetch remote repository...       
Auto-selecting single ABI x86_64
Available Android Virtual Devices:
    Name: banc
  Device: pixel_c (Google)
    Path: /home/runner/.android/avd/banc.avd
  Target: Google APIs (Google Inc.)
          Based on: Android 13.0 ("Tiramisu") Tag/ABI: google_apis/x86_64
  Sdcard: 512 MB
accel:
0
KVM (version 12) is installed and usable.
accel
== demarrage
* daemon not running; starting now at tcp:5037
* daemon started successfully
== pret

== 10 dernieres lignes de emulateur.log
INFO         | emulatorSetupEnvironment: Environment scene is not required
USER_INFO    | Emulator is performing a full startup. This may take upto two minutes, or more.
WARNING      | Failed to process .ini file /home/runner/.android/emu-update-last-check.ini for reading.
WARNING      | Failed to process .ini file /home/runner/.android/emu-update-last-check.ini for reading.
INFO         | Boot completed in 42931 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.
ERROR        | Failed to find ColorBuffer: 206
ERROR        | Failed to bind to texture: invalid color buffer.
ERROR        | Failed to find ColorBuffer: 354
ERROR        | Failed to bind to texture: invalid color buffer.

== logcat BANC
--------- beginning of main
12-03 22:33:15.942  6784  6799 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-03 22:33:25.113  6784  6799 I BANC    : DONNEES 5000 personnes ecrites
12-03 22:33:37.051  6784  6799 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1479 ms (duree 11734 ms)
12-03 22:33:40.370  6784  6799 I BANC    : BLOCAGE enregistrement initial : 3319 ms (fini=true)
12-03 22:33:41.371  6784  6799 I BANC    : ETAPE fin du chargement : figeage max 100 ms (duree 4320 ms)
12-03 22:33:42.932  6784  6799 I BANC    : ETAPE onglet Personnes : figeage max 148 ms (duree 1561 ms)
12-03 22:33:44.526  6784  6799 I BANC    : ETAPE recherche : clic dans le champ : figeage max 79 ms (duree 1594 ms)
12-03 22:33:47.292  6784  6799 I BANC    : ETAPE recherche : taper un nom : figeage max 242 ms (duree 2766 ms)
12-03 22:33:49.405  6784  6799 I BANC    : ETAPE recherche : effacer : figeage max 175 ms (duree 2113 ms)
12-03 22:33:51.632  6784  6799 I BANC    : ETAPE recherche : clavier : figeage max 47 ms (duree 2227 ms)
12-03 22:33:53.174  6784  6799 I BANC    : ETAPE recherche : taper un lieu : figeage max 13 ms (duree 1540 ms)
12-03 22:33:54.680  6784  6799 I BANC    : ETAPE recherche : effacer le lieu : figeage max 23 ms (duree 1506 ms)
12-03 22:33:56.329  6784  6799 I BANC    : ETAPE recherche : clavier 2 : figeage max 1 ms (duree 1649 ms)
12-03 22:33:57.937  6784  6799 I BANC    : ETAPE Journal : figeage max 78 ms (duree 1607 ms)
12-03 22:33:57.960  6784  6799 W BANC    : puce introuvable : Stat.
12-03 22:33:59.460  6784  6799 I BANC    : ETAPE Journal : Stat. : figeage max 1 ms (duree 1523 ms)
12-03 22:34:01.023  6784  6799 I BANC    : ETAPE Journal : Synthèse : figeage max 70 ms (duree 1562 ms)
12-03 22:34:02.606  6784  6799 I BANC    : ETAPE Journal : Recherches : figeage max 91 ms (duree 1583 ms)
12-03 22:34:04.181  6784  6799 I BANC    : ETAPE Journal : Priorités : figeage max 26 ms (duree 1574 ms)
12-03 22:34:05.750  6784  6799 I BANC    : ETAPE Journal : Manques : figeage max 175 ms (duree 1569 ms)
12-03 22:34:07.354  6784  6799 I BANC    : ETAPE Journal : Toutes : figeage max 100 ms (duree 1604 ms)
12-03 22:34:08.922  6784  6799 I BANC    : ETAPE Journal : puce Taches : figeage max 289 ms (duree 1568 ms)
12-03 22:34:08.998  6784  6799 W BANC    : duree introuvable : 5 min : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | Que faire en 10 minutes ce soir ? | 5 min | 10 min | 20 min | 30 min | 60 min | Toutes les tâches : 5484 | + Nouvelle tâche | Toutes (5484) | À faire (5484) | En cours (0) | En attente (0) | En retard (0) | 1 | Rechercher l'acte de mariage de LEGRAND Georges | LEGRAND Georges · À faire · priorité normale | Rechercher le conjoint de LEGRAND Georges | Rechercher les enfants de LEGRAND Georges | 6.2.1 | Rechercher l'acte de mariage de GARCIA Charles | GARCIA Charles · À faire · priorité normale | Rechercher le conjoint de GARCIA Charles | Rechercher les enfants de GARCIA Charles | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 10:34
12-03 22:34:10.499  6784  6799 I BANC    : ETAPE taches minutees : 5 min : figeage max 1 ms (duree 1576 ms)
12-03 22:34:12.067  6784  6799 I BANC    : ETAPE taches minutees : 10 min : figeage max 73 ms (duree 1569 ms)
12-03 22:34:13.638  6784  6799 I BANC    : ETAPE taches minutees : 20 min : figeage max 32 ms (duree 1570 ms)
12-03 22:34:15.201  6784  6799 I BANC    : ETAPE taches minutees : 30 min : figeage max 70 ms (duree 1564 ms)
12-03 22:34:16.772  6784  6799 I BANC    : ETAPE taches minutees : 60 min : figeage max 80 ms (duree 1571 ms)
12-03 22:34:18.338  6784  6799 I BANC    : ETAPE taches minutees : 10 min : figeage max 64 ms (duree 1565 ms)
12-03 22:34:34.903  6784  6799 I BANC    : ETAPE taches : defilement : figeage max 130 ms (duree 16565 ms)
12-03 22:34:36.471  6784  6799 I BANC    : ETAPE retour a Personnes : figeage max 75 ms (duree 1568 ms)
12-03 22:34:38.115  6784  6799 I BANC    : ETAPE ouvrir une fiche : figeage max 72 ms (duree 1644 ms)
12-03 22:34:38.150  6784  6799 I BANC    : FICHE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | · | 1 | LEGRAND Georges | 1975 | Fiche | ▾ | 2 | ROUSSEAU Pierre | 1943 · 1 enfant | ⚭ Épouse : ROUSSEL Élisabeth (3) | Enfants (1) | ▸ | 3 | ROUSSEL Élisabeth | 1947 · 1 enfant | 4 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 5 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 6 | ROBERT Auguste | 1919 – 1982 · 2 enfants | 7 | GARCIA Madeleine | 1913 – 1989 · 2 enfants | BERNARD Émile | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 10:34
12-03 22:34:48.670  6784  6799 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 104 ms (duree 10519 ms)
12-03 22:34:57.468  6784  6799 W BANC    : bouton Ajouter un enfant introuvable
12-03 22:34:58.968  6784  6799 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 144 ms (duree 10298 ms)
12-03 22:34:58.974  6784  6799 W BANC    : Saisir un enfant introuvable
12-03 22:35:00.474  6784  6799 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 1 ms (duree 1506 ms)
12-03 22:35:00.610  6784  6799 I BANC    : champs de saisie : 1
12-03 22:35:00.632  6784  6799 W BANC    : Enregistrer introuvable : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | ▸ | 45 | 1829 – 1909 · 1 enfant | Fiche | 46 | ANDRE Marcel | 1826 – 1888 · 1 enfant | 47 | ROUSSEL Pauline | 1828 – 1894 · 1 enfant | 48 | MERCIER Auguste | 1828 – 1921 · 2 enfants | 50 | BERNARD André | 1833 – 1909 · 1 enfant | 51 | GIRARD Suzanne | 1829 – 1895 · 1 enfant | 52 | MARTIN Louis | 1830 – 1887 · 1 enfant | 53 | VINCENT Odette | 1834 – 1915 · 1 enfant | 54 | FOURNIER François | 1828 – 1867 · 1 enfant | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 10:35
12-03 22:35:04.633  6784  6799 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 1 ms (duree 4158 ms)
12-03 22:35:06.138  6784  6799 I BANC    : ETAPE fiche : onglet Biographie : figeage max 1 ms (duree 1505 ms)
12-03 22:35:15.081  6784  6799 W BANC    : bouton Ajouter un evenement introuvable
12-03 22:35:16.582  6784  6799 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 97 ms (duree 10443 ms)
12-03 22:35:16.597  6784  6799 I BANC    : EVENEMENT textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | ▸ | 63 | NICOLAS Claire | 1830 – 1895 · 1 enfant | Fiche | 64 | DURAND Marcel | 1802 – 1851 · 1 enfant | 65 | MERCIER Henriette | 1803 – 1863 · 1 enfant | 66 | ANDRE Marcel | 1799 – 1860 · 1 enfant | 67 | VINCENT Marguerite | 1801 – 1854 · 1 enfant | 68 | BERTRAND Alfred | 1805 – 1853 · 1 enfant | 69 | NICOLAS Anne | 1801 – 1858 · 1 enfant | 70 | PERRIN François | 1805 – 1863 · 1 enfant | 71 | FAURE Marie | 1802 – 1879 · 1 enfant | 72 | PETIT Marcel | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 10:35
12-03 22:35:16.606  6784  6799 W BANC    : puce Mariage introuvable
12-03 22:35:18.107  6784  6799 I BANC    : ETAPE evenement : Mariage : figeage max 1 ms (duree 1509 ms)
12-03 22:35:27.375  6784  6799 W BANC    : Enregistrer introuvable
12-03 22:35:31.375  6784  6799 I BANC    : ETAPE evenement : Enregistrer : figeage max 131 ms (duree 13268 ms)
12-03 22:35:33.919  6784  6799 I BANC    : ETAPE retour : figeage max 338 ms (duree 2543 ms)
12-03 22:35:35.445  6784  6799 I BANC    : ETAPE fiche : onglet Fiche : figeage max 0 ms (duree 1526 ms)
12-03 22:35:37.603  6784  6799 I BANC    : IDENTITE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 10:35
12-03 22:35:39.603  6784  6799 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 227 ms (duree 4158 ms)
12-03 22:35:39.639  6784  6799 W BANC    : bouton Supprimer introuvable
12-03 22:35:42.640  6784  6799 I BANC    : ETAPE suppression : Supprimer : figeage max 1 ms (duree 3036 ms)
12-03 22:35:42.664  6784  6799 I BANC    : SUPPRESSION textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 10:35 | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer
12-03 22:35:42.686  6784  6799 W BANC    : confirmation introuvable
12-03 22:35:50.686  6784  6799 I BANC    : ETAPE suppression : confirmer : figeage max 19 ms (duree 8022 ms)
12-03 22:35:55.698  6784  6799 I BANC    : BLOCAGE enregistrement initial : 5012 ms (fini=true)
12-03 22:35:56.699  6784  6799 I BANC    : ETAPE apres suppression : enregistrement : figeage max 3 ms (duree 6012 ms)
12-03 22:35:58.203  6784  6799 I BANC    : ETAPE Saisie : menu : figeage max 1 ms (duree 1504 ms)
12-03 22:35:58.213  6784  6799 I BANC    : SAISIE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 10:35 | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer
12-03 22:35:58.219  6784  6799 W BANC    : M · Mariage introuvable
12-03 22:35:59.719  6784  6799 I BANC    : ETAPE Saisie : acte de mariage : figeage max 0 ms (duree 1506 ms)
12-03 22:35:59.727  6784  6799 I BANC    : ACTE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 10:35 | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer
12-03 22:36:00.731  6784  6799 I BANC    : ETAPE acte : defilement : figeage max 1 ms (duree 1004 ms)
12-03 22:36:03.278  6784  6799 I BANC    : ETAPE retour du formulaire : figeage max 37 ms (duree 2547 ms)
12-03 22:36:04.892  6784  6799 I BANC    : ETAPE Saisie : retour au menu : figeage max 54 ms (duree 1613 ms)
12-03 22:36:04.906  6784  6799 W BANC    : Source introuvable
12-03 22:36:06.406  6784  6799 I BANC    : ETAPE Saisie : Source : figeage max 1 ms (duree 1514 ms)
12-03 22:36:06.415  6784  6799 I BANC    : SAISIE-SOURCE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie | 10:36
12-03 22:36:07.958  6784  6799 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 22 ms (duree 1543 ms)
12-03 22:36:07.963  6784  6799 W BANC    : Personne complete introuvable
12-03 22:36:09.463  6784  6799 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1505 ms)
12-03 22:36:09.475  6784  6799 I BANC    : PERSONNE-COMPLETE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie | 10:36
12-03 22:36:11.031  6784  6799 I BANC    : ETAPE Sources : menu : figeage max 10 ms (duree 1556 ms)
12-03 22:36:12.610  6784  6799 I BANC    : ETAPE Sources : Nouvelle : figeage max 68 ms (duree 1579 ms)
12-03 22:36:12.632  6784  6799 I BANC    : SOURCE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Carnet de sources | Retour | Nouvelle source | Titre (référence complète) | Suggérer le titre à partir des champs | Type de document | Acte de naissance | Acte de baptême | Acte de mariage | Acte de décès | Acte de sépulture | Recensement | Acte notarié | Registre militaire | Autre document | Commune | Période (1872, 1860-1872) | Dépôt (Archives départementales du Cher...) | Cote (4 E 1234) | Lien Internet (facultatif, jamais nécessaire) | Transcription | Notes | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 10:36
12-03 22:36:17.730  6784  6799 I BANC    : BLOCAGE enregistrement initial : 5097 ms (fini=true)
12-03 22:36:18.212  6784  6799 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-03 22:36:18.240  6784  6799 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-03 22:36:29.782  6784  6799 I BANC    : DONNEES 5000 personnes ecrites
12-03 22:36:39.928  6784  6799 I BANC    : ETAPE demarrage et deverrouillage : figeage max 556 ms (duree 9999 ms)
12-03 22:36:44.995  6784  6799 I BANC    : BLOCAGE enregistrement initial : 5067 ms (fini=true)
12-03 22:36:45.995  6784  6799 I BANC    : ETAPE fin du chargement : figeage max 64 ms (duree 6067 ms)
12-03 22:36:45.999  6784  6799 I BANC    : DONNEES-ILLISIBLES : restauration de la copie .bak
12-03 22:36:47.505  6784  6799 W BANC    : RESTAUR-ATTENTE 0 textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Données illisibles | Fermer | Restaurer la copie .bak | 10:36
12-03 22:37:02.538  6784  6799 W BANC    : RESTAUR-ATTENTE 3 textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Données illisibles | Fermer | Restaurer la copie .bak | 10:37
12-03 22:37:17.572  6784  6799 W BANC    : RESTAUR-ATTENTE 6 textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Données illisibles | Fermer | Restaurer la copie .bak | 10:37
12-03 22:37:32.606  6784  6799 W BANC    : RESTAUR-ATTENTE 9 textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Données illisibles | Fermer | Restaurer la copie .bak | 10:37
12-03 22:37:47.638  6784  6799 W BANC    : RESTAUR-ATTENTE 12 textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Données illisibles | Fermer | Restaurer la copie .bak | 10:37
12-03 22:38:02.676  6784  6799 W BANC    : RESTAUR-ATTENTE 15 textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Données illisibles | Fermer | Restaurer la copie .bak | 10:38
12-03 22:38:17.777  6784  6799 W BANC    : RESTAUR-ATTENTE 18 textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Données illisibles | Fermer | Restaurer la copie .bak | 10:38
12-03 22:38:32.807  6784  6799 W BANC    : RESTAUR-ATTENTE 21 textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Données illisibles | Fermer | Restaurer la copie .bak | 10:38
12-03 22:38:47.839  6784  6799 W BANC    : RESTAUR-ATTENTE 24 textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Données illisibles | Fermer | Restaurer la copie .bak | 10:38
12-03 22:39:02.874  6784  6799 W BANC    : RESTAUR-ATTENTE 27 textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Données illisibles | Fermer | Restaurer la copie .bak | 10:39
12-03 22:39:17.907  6784  6799 W BANC    : RESTAUR-ATTENTE 30 textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Données illisibles | Fermer | Restaurer la copie .bak | 10:39
12-03 22:39:32.935  6784  6799 W BANC    : RESTAUR-ATTENTE 33 textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Données illisibles | Fermer | Restaurer la copie .bak | 10:39
12-03 22:39:47.967  6784  6799 W BANC    : RESTAURATION-KO textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Données illisibles | Fermer | Restaurer la copie .bak | 10:39
12-03 22:39:53.024  6784  6799 I BANC    : BLOCAGE enregistrement initial : 5056 ms (fini=true)
12-03 22:39:53.863  6784  6799 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-03 22:40:04.338  6784  6799 I BANC    : DONNEES 5000 personnes ecrites
12-03 22:40:14.909  6784  6799 I BANC    : ETAPE demarrage et deverrouillage : figeage max 558 ms (duree 10443 ms)
12-03 22:40:20.009  6784  6799 I BANC    : BLOCAGE enregistrement initial : 5100 ms (fini=true)
12-03 22:40:21.009  6784  6799 I BANC    : ETAPE fin du chargement : figeage max 20 ms (duree 6100 ms)
12-03 22:40:21.013  6784  6799 W BANC    : onglet introuvable : Personnes
12-03 22:40:22.513  6784  6799 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1504 ms)
12-03 22:40:22.759  6784  6799 W BANC    : onglet introuvable : Journal
12-03 22:40:24.259  6784  6799 I BANC    : ETAPE onglet Journal : figeage max 1 ms (duree 1746 ms)
12-03 22:40:24.266  6784  6799 W BANC    : onglet introuvable : Arbre
12-03 22:40:25.766  6784  6799 I BANC    : ETAPE onglet Arbre : figeage max 1 ms (duree 1507 ms)
12-03 22:40:25.771  6784  6799 W BANC    : onglet introuvable : Outils
12-03 22:40:27.271  6784  6799 I BANC    : ETAPE onglet Outils : figeage max 1 ms (duree 1505 ms)
12-03 22:40:27.275  6784  6799 W BANC    : onglet introuvable : Sources
12-03 22:40:28.775  6784  6799 I BANC    : ETAPE onglet Sources : figeage max 1 ms (duree 1504 ms)
12-03 22:40:28.780  6784  6799 W BANC    : onglet introuvable : Saisie
12-03 22:40:30.280  6784  6799 I BANC    : ETAPE onglet Saisie : figeage max 1 ms (duree 1505 ms)
12-03 22:40:30.285  6784  6799 W BANC    : onglet introuvable : Personnes
12-03 22:40:31.785  6784  6799 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1505 ms)
12-03 22:40:32.591  6784  6799 W BANC    : liste introuvable
12-03 22:40:33.591  6784  6799 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1806 ms)
12-03 22:40:35.222  6784  6799 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 3 ms (duree 1631 ms)
12-03 22:40:37.780  6784  6799 I BANC    : ETAPE retour : figeage max 1 ms (duree 2558 ms)
12-03 22:40:39.588  6784  6799 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1808 ms)
12-03 22:40:44.046  6784  6799 I BANC    : ETAPE rotation paysage : figeage max 513 ms (duree 4457 ms)
12-03 22:40:45.568  6784  6799 I BANC    : ETAPE onglet Personnes en paysage : figeage max 6 ms (duree 1522 ms)
12-03 22:40:50.033  6784  6799 I BANC    : ETAPE retour portrait : figeage max 406 ms (duree 4465 ms)
12-03 22:40:51.534  6784  6799 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1501 ms)
12-03 22:41:22.214  6784  6799 W BANC    : ecran PIN introuvable
12-03 22:41:24.214  6784  6799 I BANC    : ETAPE saisie du code PIN : figeage max 2 ms (duree 32680 ms)
12-03 22:41:29.274  6784  6799 I BANC    : BLOCAGE enregistrement initial : 5060 ms (fini=true)
12-03 22:41:30.274  6784  6799 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6060 ms)
12-03 22:41:35.362  6784  6799 I BANC    : BLOCAGE enregistrement initial : 5087 ms (fini=true)
12-03 22:41:36.772  6784  6799 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-03T22:41:37" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="500.977" timestamp="2026-12-03T22:41:37" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="182.394" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="215.630">
      <failure>java.lang.AssertionError: retour a l'ecran d'accueil apres restauration impossible
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$2(BancGrosFichierTest.kt:406)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda13.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:66)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:387)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="102.953" />
  </testsuite>
</testsuites>

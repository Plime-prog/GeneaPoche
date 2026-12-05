# Rapport banc tablette
Sat Dec  5 09:25:31 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    468 Dec  5 09:16 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  18370 Dec  5 09:25 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  25171 Dec  5 09:25 /tmp/banc.log
-rw-r--r-- 1 runner runner  13901 Dec  5 09:23 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16549 Dec  5 09:16 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 153022 Dec  5 09:25 /tmp/kotlin-daemon.2026-12-05.09-17-19-962.00.log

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


BUILD FAILED in 8m 36s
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
WARNING      | Failed to process .ini file /home/runner/.android/emu-update-last-check.ini for reading.
WARNING      | Failed to process .ini file /home/runner/.android/emu-update-last-check.ini for reading.
INFO         | Boot completed in 43057 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.
ERROR        | Failed to find ColorBuffer: 209
ERROR        | Failed to bind to texture: invalid color buffer.
ERROR        | Failed to find ColorBuffer: 276
ERROR        | Failed to bind to texture: invalid color buffer.
ERROR        | Failed to find ColorBuffer: 280
ERROR        | Failed to bind to texture: invalid color buffer.

== logcat BANC
--------- beginning of main
12-05 09:19:17.596  6669  6684 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-05 09:19:31.282  6669  6684 I BANC    : DONNEES 5000 personnes ecrites
12-05 09:19:43.120  6669  6684 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1083 ms (duree 11690 ms)
12-05 09:19:46.416  6669  6684 I BANC    : BLOCAGE enregistrement initial : 3295 ms (fini=true)
12-05 09:19:47.416  6669  6684 I BANC    : ETAPE fin du chargement : figeage max 201 ms (duree 4295 ms)
12-05 09:19:49.036  6669  6684 I BANC    : ETAPE onglet Personnes : figeage max 286 ms (duree 1620 ms)
12-05 09:19:50.608  6669  6684 I BANC    : ETAPE recherche : clic dans le champ : figeage max 71 ms (duree 1571 ms)
12-05 09:19:53.028  6669  6684 I BANC    : ETAPE recherche : taper un nom : figeage max 247 ms (duree 2419 ms)
12-05 09:19:55.141  6669  6684 I BANC    : ETAPE recherche : effacer : figeage max 171 ms (duree 2112 ms)
12-05 09:19:57.378  6669  6684 I BANC    : ETAPE recherche : clavier : figeage max 47 ms (duree 2238 ms)
12-05 09:19:58.896  6669  6684 I BANC    : ETAPE recherche : taper un lieu : figeage max 50 ms (duree 1517 ms)
12-05 09:20:00.403  6669  6684 I BANC    : ETAPE recherche : effacer le lieu : figeage max 73 ms (duree 1507 ms)
12-05 09:20:02.028  6669  6684 I BANC    : ETAPE recherche : clavier 2 : figeage max 1 ms (duree 1625 ms)
12-05 09:20:03.691  6669  6684 I BANC    : ETAPE Journal : figeage max 61 ms (duree 1663 ms)
12-05 09:20:05.259  6669  6684 I BANC    : ETAPE Journal : Stat. : figeage max 368 ms (duree 1568 ms)
12-05 09:20:06.831  6669  6684 I BANC    : ETAPE Journal : Synthèse : figeage max 84 ms (duree 1572 ms)
12-05 09:20:08.422  6669  6684 I BANC    : ETAPE Journal : Recherches : figeage max 136 ms (duree 1591 ms)
12-05 09:20:09.997  6669  6684 I BANC    : ETAPE Journal : Priorités : figeage max 106 ms (duree 1575 ms)
12-05 09:20:11.583  6669  6684 I BANC    : ETAPE Journal : Manques : figeage max 204 ms (duree 1587 ms)
12-05 09:20:13.208  6669  6684 I BANC    : ETAPE Journal : Toutes : figeage max 110 ms (duree 1624 ms)
12-05 09:20:14.789  6669  6684 I BANC    : ETAPE Journal : puce Taches : figeage max 385 ms (duree 1581 ms)
12-05 09:20:16.369  6669  6684 I BANC    : ETAPE taches minutees : 5 min : figeage max 52 ms (duree 1580 ms)
12-05 09:20:17.914  6669  6684 I BANC    : ETAPE taches minutees : 10 min : figeage max 6 ms (duree 1546 ms)
12-05 09:20:19.478  6669  6684 I BANC    : ETAPE taches minutees : 20 min : figeage max 55 ms (duree 1563 ms)
12-05 09:20:21.047  6669  6684 I BANC    : ETAPE taches minutees : 30 min : figeage max 42 ms (duree 1569 ms)
12-05 09:20:22.620  6669  6684 I BANC    : ETAPE taches minutees : 60 min : figeage max 55 ms (duree 1572 ms)
12-05 09:20:24.184  6669  6684 I BANC    : ETAPE taches minutees : 10 min : figeage max 12 ms (duree 1563 ms)
12-05 09:20:40.913  6669  6684 I BANC    : ETAPE taches : defilement : figeage max 137 ms (duree 16728 ms)
12-05 09:20:42.480  6669  6684 I BANC    : ETAPE retour a Personnes : figeage max 73 ms (duree 1566 ms)
12-05 09:20:44.127  6669  6684 I BANC    : ETAPE ouvrir une fiche : figeage max 35 ms (duree 1646 ms)
12-05 09:20:44.162  6669  6684 I BANC    : FICHE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | 14.2.1 | MERCIER Jacques · À faire · priorité normale | 14.2.2 | GUERIN René · À faire · priorité normale | 14.2.3 | Rechercher l'acte de mariage de BONNET Henri | BONNET Henri · À faire · priorité normale | Rechercher le conjoint de BONNET Henri | Rechercher les enfants de BONNET Henri | 31 | BERNARD Berthe · À faire · priorité normale | 39 | FAURE Catherine · À faire · priorité normale | 40.2.1.1 | Rechercher l'acte de mariage de MARTIN Suzanne | MARTIN Suzanne · À faire · priorité normale | Rechercher le conjoint de MARTIN Suzanne | Afficher 30 de plus (reste 5454) | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 9:20
12-05 09:20:54.353  6669  6684 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 154 ms (duree 10192 ms)
12-05 09:21:03.145  6669  6684 W BANC    : bouton Ajouter un enfant introuvable
12-05 09:21:04.646  6669  6684 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 144 ms (duree 10292 ms)
12-05 09:21:04.653  6669  6684 W BANC    : Saisir un enfant introuvable
12-05 09:21:06.153  6669  6684 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 1 ms (duree 1507 ms)
12-05 09:21:06.168  6669  6684 I BANC    : champs de saisie : 1
12-05 09:21:06.189  6669  6684 W BANC    : Enregistrer introuvable : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | ▸ | 45 | FRANCOIS Henriette | 1829 – 1909 · 1 enfant | Fiche | 46 | ANDRE Marcel | 1826 – 1888 · 1 enfant | 47 | ROUSSEL Pauline | 1828 – 1894 · 1 enfant | 48 | MERCIER Auguste | 1828 – 1921 · 2 enfants | 49 | ROBERT Marie | 1826 – 1900 · 2 enfants | 50 | BERNARD André | 1833 – 1909 · 1 enfant | 51 | GIRARD Suzanne | 1829 – 1895 · 1 enfant | 52 | MARTIN Louis | 1830 – 1887 · 1 enfant | 53 | VINCENT Odette | 1834 – 1915 · 1 enfant | 54 | FOURNIER François | 1828 – 1867 · 1 enfant | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 9:21
12-05 09:21:10.189  6669  6684 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 1 ms (duree 4037 ms)
12-05 09:21:11.698  6669  6684 I BANC    : ETAPE fiche : onglet Biographie : figeage max 1 ms (duree 1508 ms)
12-05 09:21:20.838  6669  6684 W BANC    : bouton Ajouter un evenement introuvable
12-05 09:21:22.338  6669  6684 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 122 ms (duree 10640 ms)
12-05 09:21:22.356  6669  6684 I BANC    : EVENEMENT textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | ▸ | 63 | NICOLAS Claire | 1830 – 1895 · 1 enfant | Fiche | 64 | DURAND Marcel | 1802 – 1851 · 1 enfant | 65 | MERCIER Henriette | 1803 – 1863 · 1 enfant | 66 | ANDRE Marcel | 67 | VINCENT Marguerite | 1801 – 1854 · 1 enfant | 68 | BERTRAND Alfred | 1805 – 1853 · 1 enfant | 69 | NICOLAS Anne | 1801 – 1858 · 1 enfant | 70 | PERRIN François | 1805 – 1863 · 1 enfant | 71 | FAURE Marie | 1802 – 1879 · 1 enfant | 72 | PETIT Marcel | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 9:21
12-05 09:21:22.370  6669  6684 W BANC    : puce Mariage introuvable
12-05 09:21:23.871  6669  6684 I BANC    : ETAPE evenement : Mariage : figeage max 1 ms (duree 1514 ms)
12-05 09:21:32.697  6669  6684 W BANC    : Enregistrer introuvable
12-05 09:21:36.698  6669  6684 I BANC    : ETAPE evenement : Enregistrer : figeage max 112 ms (duree 12827 ms)
12-05 09:21:39.255  6669  6684 I BANC    : ETAPE retour : figeage max 328 ms (duree 2557 ms)
12-05 09:21:39.261  6669  6684 W BANC    : ETAPE fiche : onglet Fiche : exception androidx.test.uiautomator.StaleObjectException
12-05 09:21:40.761  6669  6684 I BANC    : ETAPE fiche : onglet Fiche : figeage max 1 ms (duree 1506 ms)
12-05 09:21:43.094  6669  6684 I BANC    : IDENTITE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | Que faire en 10 minutes ce soir ? | 5 min | 10 min | Toutes les tâches : 5484 | 9:21
12-05 09:21:45.095  6669  6684 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 276 ms (duree 4334 ms)
12-05 09:21:45.181  6669  6684 W BANC    : bouton Supprimer introuvable
12-05 09:21:48.181  6669  6684 I BANC    : ETAPE suppression : Supprimer : figeage max 2 ms (duree 3087 ms)
12-05 09:21:48.210  6669  6684 I BANC    : SUPPRESSION textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer | 9:21
12-05 09:21:48.216  6669  6684 W BANC    : confirmation introuvable
12-05 09:21:56.216  6669  6684 I BANC    : ETAPE suppression : confirmer : figeage max 1 ms (duree 8006 ms)
12-05 09:22:01.240  6669  6684 I BANC    : BLOCAGE enregistrement initial : 5023 ms (fini=true)
12-05 09:22:02.240  6669  6684 I BANC    : ETAPE apres suppression : enregistrement : figeage max 1 ms (duree 6023 ms)
12-05 09:22:03.744  6669  6684 I BANC    : ETAPE Saisie : menu : figeage max 1 ms (duree 1505 ms)
12-05 09:22:03.752  6669  6684 I BANC    : SAISIE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer | 9:22
12-05 09:22:03.755  6669  6684 W BANC    : M · Mariage introuvable
12-05 09:22:05.256  6669  6684 I BANC    : ETAPE Saisie : acte de mariage : figeage max 1 ms (duree 1503 ms)
12-05 09:22:05.265  6669  6684 I BANC    : ACTE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer | 9:22
12-05 09:22:06.268  6669  6684 I BANC    : ETAPE acte : defilement : figeage max 1 ms (duree 1002 ms)
12-05 09:22:08.817  6669  6684 I BANC    : ETAPE retour du formulaire : figeage max 27 ms (duree 2549 ms)
12-05 09:22:10.412  6669  6684 I BANC    : ETAPE Saisie : retour au menu : figeage max 34 ms (duree 1595 ms)
12-05 09:22:10.426  6669  6684 W BANC    : Source introuvable
12-05 09:22:11.926  6669  6684 I BANC    : ETAPE Saisie : Source : figeage max 1 ms (duree 1513 ms)
12-05 09:22:11.943  6669  6684 I BANC    : SAISIE-SOURCE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie | 9:22
12-05 09:22:13.557  6669  6684 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 17 ms (duree 1614 ms)
12-05 09:22:13.562  6669  6684 W BANC    : Personne complete introuvable
12-05 09:22:15.062  6669  6684 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1504 ms)
12-05 09:22:15.073  6669  6684 I BANC    : PERSONNE-COMPLETE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie | 9:22
12-05 09:22:16.652  6669  6684 I BANC    : ETAPE Sources : menu : figeage max 59 ms (duree 1578 ms)
12-05 09:22:18.211  6669  6684 I BANC    : ETAPE Sources : Nouvelle : figeage max 45 ms (duree 1559 ms)
12-05 09:22:18.254  6669  6684 I BANC    : SOURCE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Carnet de sources | Retour | Nouvelle source | Titre (référence complète) | Suggérer le titre à partir des champs | Type de document | Acte de naissance | Acte de baptême | Acte de mariage | Acte de décès | Acte de sépulture | Recensement | Acte notarié | Registre militaire | Autre document | Commune | Période (1872, 1860-1872) | Dépôt (Archives départementales du Cher...) | Cote (4 E 1234) | Lien Internet (facultatif, jamais nécessaire) | Transcription | Notes | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 9:22
12-05 09:22:23.318  6669  6684 I BANC    : BLOCAGE enregistrement initial : 5064 ms (fini=true)
12-05 09:22:23.828  6669  6684 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-05 09:22:23.838  6669  6684 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-05 09:22:35.232  6669  6684 I BANC    : DONNEES 5000 personnes ecrites
12-05 09:22:35.232  6669  6684 I BANC    : INVENTAIRE[apres preparation test 2] personnes.bin 8647872o t--1796462172s
12-05 09:22:46.549  6669  6684 I BANC    : ETAPE demarrage et deverrouillage : figeage max 689 ms (duree 11179 ms)
12-05 09:22:48.099  6669  6684 I BANC    : BLOCAGE enregistrement initial : 1549 ms (fini=true)
12-05 09:22:49.102  6669  6684 I BANC    : ETAPE fin du chargement : figeage max 116 ms (duree 2553 ms)
12-05 09:22:50.145  6669  6684 I BANC    : ETAPE donnees illisibles : restaurer si present : figeage max 1 ms (duree 1042 ms)
12-05 09:22:50.145  6669  6684 I BANC    : BILAN etape de recuperation exclue : donnees illisibles : restaurer si present = 1 ms
12-05 09:22:51.714  6669  6684 I BANC    : ETAPE Saisie : onglet : figeage max 34 ms (duree 1569 ms)
12-05 09:22:51.728  6669  6684 I BANC    : SAISIE-V0176 textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Synthèse | Recherches | Stat. | Actualiser le diagnostic | Recherches en cours : 934 | À corriger : 39 saisie(s) d'ancienne version | PETIT Françoise : lieu non conforme | Saint-Pétersbourg, Russie | → Saint-Pétersbourg, Brussieu, 69031, Rhône | Corriger | Fiche | PETIT François : lieu non conforme | GUERIN Louise : lieu non conforme | FRANCOIS Alfred : lieu non conforme | FRANCOIS Claire : lieu non conforme | LEGRAND Jacques : lieu non conforme | DUPONT Marie : lieu non conforme | NICOLAS René : lieu non conforme | ROBERT Auguste : lieu non conforme | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 9:22
12-05 09:22:53.290  6669  6684 I BANC    : ETAPE acte rapide : ouvrir le dialogue : figeage max 191 ms (duree 1561 ms)
12-05 09:22:55.398  6669  6684 I BANC    : ETAPE acte rapide : recherche de la personne : figeage max 4 ms (duree 2107 ms)
12-05 09:22:55.415  6669  6684 I BANC    : CANDIDAT : MARTINEZ Paul – N. 14/12/1858 – D. 30/10/1919
12-05 09:22:56.958  6669  6684 I BANC    : ETAPE acte rapide : choisir un candidat : figeage max 81 ms (duree 1561 ms)
12-05 09:22:57.477  6669  6684 I BANC    : ETAPE acte rapide : date : figeage max 5 ms (duree 518 ms)
12-05 09:23:11.575  6669  6684 I BANC    : ANNULATION-ENREGISTREMENT ok=false message=
12-05 09:23:16.623  6669  6684 I BANC    : BLOCAGE enregistrement initial : 5049 ms (fini=true)
12-05 09:23:40.729  6669  6684 I BANC    : BLOCAGE enregistrement initial : 5029 ms (fini=true)
12-05 09:23:41.106  6669  6684 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-05 09:23:53.724  6669  6684 I BANC    : DONNEES 5000 personnes ecrites
12-05 09:24:04.963  6669  6684 I BANC    : ETAPE demarrage et deverrouillage : figeage max 848 ms (duree 11095 ms)
12-05 09:24:10.032  6669  6684 I BANC    : BLOCAGE enregistrement initial : 5068 ms (fini=true)
12-05 09:24:11.032  6669  6684 I BANC    : ETAPE fin du chargement : figeage max 85 ms (duree 6068 ms)
12-05 09:24:11.036  6669  6684 W BANC    : onglet introuvable : Personnes
12-05 09:24:12.536  6669  6684 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1504 ms)
12-05 09:24:12.540  6669  6684 W BANC    : onglet introuvable : Journal
12-05 09:24:14.040  6669  6684 I BANC    : ETAPE onglet Journal : figeage max 1 ms (duree 1504 ms)
12-05 09:24:14.043  6669  6684 W BANC    : onglet introuvable : Arbre
12-05 09:24:15.544  6669  6684 I BANC    : ETAPE onglet Arbre : figeage max 1 ms (duree 1504 ms)
12-05 09:24:15.547  6669  6684 W BANC    : onglet introuvable : Outils
12-05 09:24:17.047  6669  6684 I BANC    : ETAPE onglet Outils : figeage max 1 ms (duree 1504 ms)
12-05 09:24:17.051  6669  6684 W BANC    : onglet introuvable : Sources
12-05 09:24:18.551  6669  6684 I BANC    : ETAPE onglet Sources : figeage max 1 ms (duree 1503 ms)
12-05 09:24:18.556  6669  6684 W BANC    : onglet introuvable : Saisie
12-05 09:24:20.056  6669  6684 I BANC    : ETAPE onglet Saisie : figeage max 1 ms (duree 1506 ms)
12-05 09:24:20.060  6669  6684 W BANC    : onglet introuvable : Personnes
12-05 09:24:21.560  6669  6684 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1504 ms)
12-05 09:24:22.367  6669  6684 W BANC    : liste introuvable
12-05 09:24:23.367  6669  6684 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1807 ms)
12-05 09:24:24.998  6669  6684 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1630 ms)
12-05 09:24:27.544  6669  6684 I BANC    : ETAPE retour : figeage max 1 ms (duree 2545 ms)
12-05 09:24:29.352  6669  6684 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1808 ms)
12-05 09:24:32.564  6669  6684 I BANC    : ETAPE rotation paysage : figeage max 465 ms (duree 3213 ms)
12-05 09:24:34.093  6669  6684 I BANC    : ETAPE onglet Personnes en paysage : figeage max 10 ms (duree 1528 ms)
12-05 09:24:38.992  6669  6684 I BANC    : ETAPE retour portrait : figeage max 620 ms (duree 4899 ms)
12-05 09:24:40.493  6669  6684 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1500 ms)
12-05 09:25:11.401  6669  6684 W BANC    : ecran PIN introuvable
12-05 09:25:13.401  6669  6684 I BANC    : ETAPE saisie du code PIN : figeage max 1 ms (duree 32909 ms)
12-05 09:25:18.490  6669  6684 I BANC    : BLOCAGE enregistrement initial : 5088 ms (fini=true)
12-05 09:25:19.490  6669  6684 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6088 ms)
12-05 09:25:24.588  6669  6684 I BANC    : BLOCAGE enregistrement initial : 5098 ms (fini=true)
12-05 09:25:25.360  6669  6684 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-05T09:25:25" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="367.766" timestamp="2026-12-05T09:25:25" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="186.261" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="77.255">
      <failure>java.lang.AssertionError: l'acte rapide ne figure pas dans la chronologie de la fiche
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$8(BancGrosFichierTest.kt:498)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda18.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:67)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:455)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="104.250" />
  </testsuite>
</testsuites>

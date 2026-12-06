# Rapport banc telephone-moyen
Sun Dec  6 12:09:26 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    470 Dec  6 11:59 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  18410 Dec  6 12:09 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  25203 Dec  6 12:09 /tmp/banc.log
-rw-r--r-- 1 runner runner  13483 Dec  6 11:59 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16550 Dec  6 11:59 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 153014 Dec  6 12:09 /tmp/kotlin-daemon.2026-12-06.12-00-18-494.00.log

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


BUILD FAILED in 9m 38s
68 actionable tasks: 68 executed

== 20 dernieres lignes de etape-emulateur.log
Loading package information...                                                  Loading local repository...                                                     [                                       ] 3% Loading local repository...        [                                       ] 3% Fetch remote repository...         [=                                      ] 3% Fetch remote repository...         [=                                      ] 4% Fetch remote repository...         [=                                      ] 5% Fetch remote repository...         [==                                     ] 5% Fetch remote repository...         [==                                     ] 6% Fetch remote repository...         [==                                     ] 7% Fetch remote repository...         [==                                     ] 7% Computing updates...               [===                                    ] 8% Computing updates...               [===                                    ] 10% Computing updates...              [===                                    ] 10% Installing Android Emulator       [===                                    ] 10% Downloading emulator-linux_x64-169[====                                   ] 10% Downloading emulator-linux_x64-169[====                                   ] 11% Downloading emulator-linux_x64-169[====                                   ] 12% Downloading emulator-linux_x64-169[=====                                  ] 13% Downloading emulator-linux_x64-169[=====                                  ] 14% Downloading emulator-linux_x64-169[=====                                  ] 15% Downloading emulator-linux_x64-169[======                                 ] 15% Downloading emulator-linux_x64-169[======                                 ] 16% Downloading emulator-linux_x64-169[======                                 ] 17% Downloading emulator-linux_x64-169[=======                                ] 18% Downloading emulator-linux_x64-169[=======                                ] 19% Downloading emulator-linux_x64-169[=======                                ] 20% Downloading emulator-linux_x64-169[========                               ] 20% Downloading emulator-linux_x64-169[========                               ] 21% Downloading emulator-linux_x64-169[========                               ] 21% Unzipping...                      [========                               ] 21% Unzipping... emulator/            [========                               ] 21% Unzipping... emulator/resources/  [========                               ] 21% Unzipping... emulator/qsn         [========                               ] 21% Unzipping... emulator/emulator    [========                               ] 21% Unzipping... emulator/netsimd     [========                               ] 22% Unzipping... emulator/netsimd     [========                               ] 22% Unzipping... emulator/bin64/      [========                               ] 22% Unzipping... emulator/qemu/       [========                               ] 22% Unzipping... emulator/NOTICE.txt  [========                               ] 22% Unzipping... emulator/crashpad_han[========                               ] 22% Unzipping... emulator/source.prope[========                               ] 22% Unzipping... emulator/nimble_bridg[========                               ] 22% Unzipping... emulator/LICENSE     [========                               ] 22% Unzipping... emulator/lib/        [========                               ] 22% Unzipping... emulator/qemu-img    [========                               ] 22% Unzipping... emulator/include/    [========                               ] 22% Unzipping... emulator/NOTICE.csv  [========                               ] 22% Unzipping... emulator/lib64/      [========                               ] 22% Unzipping... emulator/emulator-che[========                               ] 22% Unzipping... emulator/crashreport [========                               ] 22% Unzipping... emulator/mksdcard    [========                               ] 22% Unzipping... emulator/resources/To[========                               ] 22% Unzipping... emulator/resources/de[========                               ] 22% Unzipping... emulator/resources/To[========                               ] 22% Unzipping... emulator/resources/de[========                               ] 22% Unzipping... emulator/resources/To[========                               ] 22% Unzipping... emulator/resources/ma[========                               ] 22% Unzipping... emulator/resources/de[========                               ] 22% Unzipping... emulator/resources/sk[========                               ] 22% Unzipping... emulator/resources/de[========                               ] 22% Unzipping... emulator/resources/ma[========                               ] 22% Unzipping... emulator/resources/po[========                               ] 22% Unzipping... emulator/resources/ma[=========                              ] 23% Unzipping... emulator/resources/ma[=========                              ] 23% Unzipping... emulator/resources/sk[=========                              ] 23% Unzipping... emulator/resources/ma[=========                              ] 23% Unzipping... emulator/bin64/e2fsck[=========                              ] 23% Unzipping... emulator/bin64/fsck.e[=========                              ] 23% Unzipping... emulator/bin64/tune2f[=========                              ] 23% Unzipping... emulator/bin64/resize[=========                              ] 23% Unzipping... emulator/bin64/mkfs.e[=========                              ] 23% Unzipping... emulator/qemu/linux-x[=========                              ] 24% Unzipping... emulator/qemu/linux-x[=========                              ] 25% Unzipping... emulator/qemu/linux-x[==========                             ] 25% Unzipping... emulator/qemu/linux-x[==========                             ] 26% Unzipping... emulator/qemu/linux-x[==========                             ] 26% Unzipping... emulator/lib/emulator[==========                             ] 26% Unzipping... emulator/lib/rtc_serv[==========                             ] 26% Unzipping... emulator/lib/advanced[==========                             ] 26% Unzipping... emulator/lib/cmake/  [==========                             ] 26% Unzipping... emulator/lib/emulator[==========                             ] 26% Unzipping... emulator/lib/control_[==========                             ] 26% Unzipping... emulator/lib/emulated[==========                             ] 26% Unzipping... emulator/lib/rtc_serv[==========                             ] 26% Unzipping... emulator/lib/emu-orig[==========                             ] 26% Unzipping... emulator/lib/hardware[==========                             ] 26% Unzipping... emulator/lib/pkgconfi[==========                             ] 26% Unzipping... emulator/lib/pc-bios/[==========                             ] 26% Unzipping... emulator/lib/snapshot[==========                             ] 26% Unzipping... emulator/lib/adb_serv[==========                             ] 26% Unzipping... emulator/lib/hostapd.[==========                             ] 26% Unzipping... emulator/lib/grpc_end[==========                             ] 26% Unzipping... emulator/lib/ca-bundl[==========                             ] 26% Unzipping... emulator/lib/ui_contr[==========                             ] 26% Unzipping... emulator/lib/snapshot[==========                             ] 26% Unzipping... emulator/lib/ice_conf[==========                             ] 26% Unzipping... emulator/lib/libflatb[==========                             ] 26% Unzipping... emulator/lib/emulator[==========                             ] 26% Unzipping... emulator/lib/waterfal[==========                             ] 26% Unzipping... emulator/lib/emulated[==========                             ] 26% Unzipping... emulator/lib/cmake/fl[==========                             ] 26% Unzipping... emulator/lib/pkgconfi[==========                             ] 26% Unzipping... emulator/lib/pc-bios/[==========                             ] 26% Unzipping... emulator/include/flat[==========                             ] 26% Unzipping... emulator/lib64/libgli[==========                             ] 26% Unzipping... emulator/lib64/libpro[==========                             ] 26% Unzipping... emulator/lib64/qt/   [==========                             ] 26% Unzipping... emulator/lib64/liband[==========                             ] 26% Unzipping... emulator/lib64/libgfx[==========                             ] 26% Unzipping... emulator/lib64/gles_l[==========                             ] 26% Unzipping... emulator/lib64/liband[==========                             ] 26% Unzipping... emulator/lib64/vulkan[==========                             ] 26% Unzipping... emulator/lib64/gles_s[==========                             ] 26% Unzipping... emulator/lib64/libemu[==========                             ] 26% Unzipping... emulator/lib64/libpro[==========                             ] 26% Unzipping... emulator/lib64/liband[==========                             ] 26% Unzipping... emulator/lib64/libtcm[==========                             ] 26% Unzipping... emulator/lib64/libima[==========                             ] 26% Unzipping... emulator/lib64/libc++[==========                             ] 26% Unzipping... emulator/lib64/liband[==========                             ] 26% Unzipping... emulator/lib64/libabs[==========                             ] 26% Unzipping... emulator/lib64/gles_a[==========                             ] 26% Unzipping... emulator/lib64/libsha[==========                             ] 26% Unzipping... emulator/lib64/libc++[==========                             ] 26% Unzipping... emulator/lib64/qt/res[==========                             ] 26% Unzipping... emulator/lib64/qt/lib[==========                             ] 26% Unzipping... emulator/lib64/qt/tra[==========                             ] 26% Unzipping... emulator/lib64/qt/plu[==========                             ] 26% Unzipping... emulator/lib64/qt/res[==========                             ] 27% Unzipping... emulator/lib64/qt/res[==========                             ] 27% Unzipping... emulator/lib64/qt/lib[===========                            ] 28% Unzipping... emulator/lib64/qt/lib[===========                            ] 29% Unzipping... emulator/lib64/qt/lib[===========                            ] 30% Unzipping... emulator/lib64/qt/lib[============                           ] 30% Unzipping... emulator/lib64/qt/lib[============                           ] 30% Unzipping... emulator/lib64/qt/tra[============                           ] 30% Unzipping... emulator/lib64/qt/plu[============                           ] 30% Unzipping... emulator/lib64/gles_l[============                           ] 31% Unzipping... emulator/lib64/gles_l[============                           ] 31% Unzipping... emulator/lib64/vulkan[============                           ] 32% Unzipping... emulator/lib64/vulkan[============                           ] 32% Unzipping... emulator/lib64/gles_s[============                           ] 32% Unzipping... emulator/lib64/gles_a[=============                          ] 33% Unzipping... emulator/lib64/gles_a[=====================                  ] 55% Unzipping... emulator/lib64/gles_a[=====================                  ] 55% Installing Google APIs Intel x86_6[=====================                  ] 55% Downloading x86_64-33_r17.zip... e[======================                 ] 55% Downloading x86_64-33_r17.zip... e[======================                 ] 56% Downloading x86_64-33_r17.zip... e[======================                 ] 57% Downloading x86_64-33_r17.zip... e[=======================                ] 58% Downloading x86_64-33_r17.zip... e[=======================                ] 59% Downloading x86_64-33_r17.zip... e[=======================                ] 60% Downloading x86_64-33_r17.zip... e[========================               ] 60% Downloading x86_64-33_r17.zip... e[========================               ] 61% Downloading x86_64-33_r17.zip... e[========================               ] 62% Downloading x86_64-33_r17.zip... e[=========================              ] 63% Downloading x86_64-33_r17.zip... e[=========================              ] 64% Downloading x86_64-33_r17.zip... e[=========================              ] 65% Downloading x86_64-33_r17.zip... e[==========================             ] 65% Downloading x86_64-33_r17.zip... e[==========================             ] 66% Downloading x86_64-33_r17.zip... e[==========================             ] 66% Unzipping... emulator/lib64/gles_a[==========================             ] 66% Unzipping... x86_64/NOTICE.txt    [==========================             ] 66% Unzipping... x86_64/VerifiedBootPa[==========================             ] 66% Unzipping... x86_64/advancedFeatur[==========================             ] 66% Unzipping... x86_64/build.prop    [==========================             ] 66% Unzipping... x86_64/encryptionkey.[==========================             ] 66% Unzipping... x86_64/kernel-ranchu [==========================             ] 66% Unzipping... x86_64/ramdisk.img   [==========================             ] 66% Unzipping... x86_64/source.propert[==========================             ] 66% Unzipping... x86_64/system.img    [==========================             ] 67% Unzipping... x86_64/system.img    [===========================            ] 68% Unzipping... x86_64/system.img    [===========================            ] 69% Unzipping... x86_64/system.img    [===========================            ] 70% Unzipping... x86_64/system.img    [============================           ] 70% Unzipping... x86_64/system.img    [============================           ] 71% Unzipping... x86_64/system.img    [============================           ] 72% Unzipping... x86_64/system.img    [=============================          ] 73% Unzipping... x86_64/system.img    [=============================          ] 74% Unzipping... x86_64/system.img    [=============================          ] 75% Unzipping... x86_64/system.img    [==============================         ] 75% Unzipping... x86_64/system.img    [==============================         ] 76% Unzipping... x86_64/system.img    [==============================         ] 77% Unzipping... x86_64/system.img    [==============================         ] 77% Unzipping... x86_64/userdata.img  [==============================         ] 77% Unzipping... x86_64/vendor.img    [==============================         ] 77% Unzipping... x86_64/data/local.pro[==============================         ] 77% Unzipping... x86_64/data/misc/apns[==============================         ] 77% Unzipping... x86_64/data/misc/emul[==============================         ] 77% Unzipping... x86_64/data/misc/gcec[==============================         ] 77% Unzipping... x86_64/data/misc/mode[==============================         ] 78% Unzipping... x86_64/data/misc/mode[=======================================] 100% Unzipping... x86_64/data/misc/mod

== creation de l'appareil
Loading local repository...                                                     [=========                              ] 25% Loading local repository...       [=========                              ] 25% Fetch remote repository...        [=======================================] 100% Fetch remote repository...       
Auto-selecting single ABI x86_64
Available Android Virtual Devices:
    Name: banc
  Device: pixel_4a (Google)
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
INFO         | Activated packet streamer for bluetooth emulation
INFO         | Successfully initialized netsim WiFi
INFO         | Setting display: 0 configuration to: 1080x2340, dpi: 440x440 
INFO         | setDisplayActiveConfig: id:0, 1080x2340
INFO         | emulatorSetupEnvironment: Environment scene is not required
USER_INFO    | Emulator is performing a full startup. This may take upto two minutes, or more.
WARNING      | Failed to process .ini file /home/runner/.android/emu-update-last-check.ini for reading.
WARNING      | Failed to process .ini file /home/runner/.android/emu-update-last-check.ini for reading.
INFO         | Boot completed in 47265 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.

== logcat BANC
--------- beginning of main
12-06 12:02:57.438  7132  7149 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-06 12:03:09.528  7132  7149 I BANC    : DONNEES 5000 personnes ecrites
12-06 12:03:22.568  7132  7149 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1373 ms (duree 12752 ms)
12-06 12:03:26.385  7132  7149 I BANC    : BLOCAGE enregistrement initial : 3817 ms (fini=true)
12-06 12:03:27.386  7132  7149 I BANC    : ETAPE fin du chargement : figeage max 136 ms (duree 4818 ms)
12-06 12:03:28.937  7132  7149 I BANC    : ETAPE onglet Personnes : figeage max 179 ms (duree 1551 ms)
12-06 12:03:28.997  7132  7149 W BANC    : champ de recherche introuvable : 12:03 | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | · | 1 | LEGRAND Georges | 1975 | Fiche | ▸ | 2 | ROUSSEAU Pierre | 1943 · 1 enfant | 3 | ROUSSEL Élisabeth | 1947 · 1 enfant | 4 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 5 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 6 | ROBERT Auguste | 1919 – 1982 · 2 enfants | 7 | GARCIA Madeleine | 1913 – 1989 · 2 enfants | 8 | BERNARD Émile | 1886 – 1927 · 1 enfant | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 12:03:30.497  7132  7149 I BANC    : ETAPE recherche : clic dans le champ : figeage max 1 ms (duree 1560 ms)
12-06 12:03:32.004  7132  7149 I BANC    : ETAPE recherche : taper un nom : figeage max 106 ms (duree 1507 ms)
12-06 12:03:33.514  7132  7149 I BANC    : ETAPE recherche : effacer : figeage max 102 ms (duree 1509 ms)
12-06 12:03:35.147  7132  7149 I BANC    : ETAPE recherche : clavier : figeage max 1 ms (duree 1633 ms)
12-06 12:03:36.659  7132  7149 I BANC    : ETAPE recherche : taper un lieu : figeage max 3 ms (duree 1512 ms)
12-06 12:03:38.166  7132  7149 I BANC    : ETAPE recherche : effacer le lieu : figeage max 77 ms (duree 1507 ms)
12-06 12:03:39.780  7132  7149 I BANC    : ETAPE recherche : clavier 2 : figeage max 1 ms (duree 1613 ms)
12-06 12:03:41.367  7132  7149 I BANC    : ETAPE Journal : figeage max 157 ms (duree 1586 ms)
12-06 12:03:41.417  7132  7149 W BANC    : puce introuvable : Stat.
12-06 12:03:42.918  7132  7149 I BANC    : ETAPE Journal : Stat. : figeage max 0 ms (duree 1550 ms)
12-06 12:03:44.483  7132  7149 I BANC    : ETAPE Journal : Synthèse : figeage max 13 ms (duree 1565 ms)
12-06 12:03:46.056  7132  7149 I BANC    : ETAPE Journal : Recherches : figeage max 145 ms (duree 1573 ms)
12-06 12:03:46.119  7132  7149 W BANC    : puce introuvable : Priorités
12-06 12:03:47.619  7132  7149 I BANC    : ETAPE Journal : Priorités : figeage max 1 ms (duree 1562 ms)
12-06 12:03:49.180  7132  7149 I BANC    : ETAPE Journal : Manques : figeage max 285 ms (duree 1561 ms)
12-06 12:03:50.743  7132  7149 I BANC    : ETAPE Journal : Toutes : figeage max 91 ms (duree 1562 ms)
12-06 12:03:52.309  7132  7149 I BANC    : ETAPE Journal : puce Taches : figeage max 430 ms (duree 1566 ms)
12-06 12:03:52.409  7132  7149 W BANC    : duree introuvable : 5 min : 12:03 | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | Que faire en 10 minutes ce soir ? | 5 min | 10 min | 20 min | 30 min | 60 min | Toutes les tâches : 5484 | + Nouvelle tâche | Toutes (5484) | À faire (5484) | En cours (0) | 1 | Rechercher l'acte de mariage de LEGRAND Georges | LEGRAND Georges · À faire · priorité normale | Rechercher le conjoint de LEGRAND Georges | Rechercher les enfants de LEGRAND Georges | 6.2.1 | Rechercher l'acte de mariage de GARCIA Charles | GARCIA Charles · À faire · priorité normale | Rechercher le conjoint de GARCIA Charles | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 12:03:53.909  7132  7149 I BANC    : ETAPE taches minutees : 5 min : figeage max 0 ms (duree 1600 ms)
12-06 12:03:55.470  7132  7149 I BANC    : ETAPE taches minutees : 10 min : figeage max 10 ms (duree 1561 ms)
12-06 12:03:57.048  7132  7149 I BANC    : ETAPE taches minutees : 20 min : figeage max 2 ms (duree 1577 ms)
12-06 12:03:58.618  7132  7149 I BANC    : ETAPE taches minutees : 30 min : figeage max 57 ms (duree 1569 ms)
12-06 12:04:00.183  7132  7149 I BANC    : ETAPE taches minutees : 60 min : figeage max 51 ms (duree 1565 ms)
12-06 12:04:02.161  7132  7149 I BANC    : ETAPE taches minutees : 10 min : figeage max 5 ms (duree 1978 ms)
12-06 12:04:18.351  7132  7149 I BANC    : ETAPE taches : defilement : figeage max 56 ms (duree 16190 ms)
12-06 12:04:19.969  7132  7149 I BANC    : ETAPE retour a Personnes : figeage max 167 ms (duree 1618 ms)
12-06 12:04:21.613  7132  7149 I BANC    : ETAPE ouvrir une fiche : figeage max 201 ms (duree 1643 ms)
12-06 12:04:21.667  7132  7149 I BANC    : FICHE textes : 12:04 | Fiche | Biographie | Recherches (3) | 1975 –   (vivant présumé) | Né le 30/04/1975 à Strasbourg, Bas-Rhin |   Identité certifiée   |   2/2 renseignés   |   3 recherches   | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | couturière | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | marin | Conjoint(s) | 0 union | ▼ | Enfant(s) | 0 enfant | Sources (0) | Repères généalogiques | 2 repère(s) | Notes | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 12:04:23.233  7132  7149 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 179 ms (duree 1566 ms)
12-06 12:04:24.807  7132  7149 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 87 ms (duree 1574 ms)
12-06 12:04:26.984  7132  7149 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 242 ms (duree 2177 ms)
12-06 12:04:27.022  7132  7149 I BANC    : champs de saisie : 3
12-06 12:04:31.661  7132  7149 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 260 ms (duree 4677 ms)
12-06 12:04:33.226  7132  7149 I BANC    : ETAPE fiche : onglet Biographie : figeage max 164 ms (duree 1565 ms)
12-06 12:04:41.566  7132  7149 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 438 ms (duree 8340 ms)
12-06 12:04:41.656  7132  7149 I BANC    : EVENEMENT textes : 12:04 | Saisie d'un acte | Pour : Naissance de LEGRAND Georges | Rapide | Compléter | Type d'acte | Naissance | Baptême | Mariage | Décès | Sépulture | Commune | Enregistré | Source de l'acte (facultatif) | Choisir une source... | Date (jj/mm/aaaa) | Heure | Personne concernée | Saisie pour : Naissance de LEGRAND Georges | Nom | LEGRAND | Prénoms | Georges | Homonymes : 6 – choisir ou créer | M | F | Père | ROUSSEAU | Pierre | Profession | couturière | Signe | Enregistrer
12-06 12:04:43.744  7132  7149 I BANC    : ETAPE evenement : Mariage : figeage max 267 ms (duree 2088 ms)
12-06 12:04:47.843  7132  7149 I BANC    : ETAPE evenement : Enregistrer : figeage max 262 ms (duree 4098 ms)
12-06 12:04:50.391  7132  7149 I BANC    : ETAPE retour : figeage max 121 ms (duree 2548 ms)
12-06 12:04:51.965  7132  7149 I BANC    : ETAPE fiche : onglet Fiche : figeage max 117 ms (duree 1573 ms)
12-06 12:04:54.141  7132  7149 I BANC    : IDENTITE textes : 12:04 | Modifier la personne | Identité | Nom | LEGRAND | Prénoms | Georges | M | F | Profession | Naissance | Date (JJ/MM/AAAA) | 30/04/1975 | jj/mm/aaaa, aaaa, date républicaine ou jj/mm/aaaa julien | Heure (HH:mm) | hh:mm | Lieu (commune) | Strasbourg, Bas-Rhin | Baptême | Date | Heure | Supprimer | Annuler | Enregistrer
12-06 12:04:56.141  7132  7149 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 202 ms (duree 4176 ms)
12-06 12:04:59.226  7132  7149 I BANC    : ETAPE suppression : Supprimer : figeage max 268 ms (duree 3083 ms)
12-06 12:04:59.246  7132  7149 I BANC    : SUPPRESSION textes : 12:04 | Supprimer ? | Annuler | Supprimer
12-06 12:05:01.398  7132  7165 W BANC    : PILE figeage 1513 ms : haut = TrieIterator.elementAtCurrentIndex:56 < TrieIterator.next:66 < PersistentVectorIterator.next:25 < AbstractList$Companion.orderedEquals$kotlin_stdlib:172
12-06 12:05:01.399  7132  7165 W BANC    : PILE app : MainActivityKt.AppEcran$supprimer:648 < MainActivityKt.AppEcran$lambda$165$9:2420 < MainActivityKt.$r8$lambda$W2sZkqXl0cI1Sj6ESa5zHKtcXDg:0 < MainActivityKt$$ExternalSyntheticLambda12.invoke:0 < EcranApplicationKt.EcranApplication$lambda$0$0$90$0$0:1850 < EcranApplicationKt.$r8$lambda$99PP-bx4_MndOysY81mP6QQvgUc:0 < EcranApplicationKt$$ExternalSyntheticLambda81.invoke:0
12-06 12:05:07.909  7132  7149 I BANC    : ETAPE suppression : confirmer : figeage max 1634 ms (duree 8662 ms)
12-06 12:05:12.920  7132  7149 I BANC    : BLOCAGE enregistrement initial : 5011 ms (fini=true)
12-06 12:05:13.920  7132  7149 I BANC    : ETAPE apres suppression : enregistrement : figeage max 1 ms (duree 6011 ms)
12-06 12:05:15.524  7132  7149 I BANC    : ETAPE Saisie : menu : figeage max 55 ms (duree 1604 ms)
12-06 12:05:15.546  7132  7149 I BANC    : SAISIE textes : 12:05 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 12:05:17.115  7132  7149 I BANC    : ETAPE Saisie : acte de mariage : figeage max 369 ms (duree 1569 ms)
12-06 12:05:17.128  7132  7149 I BANC    : ACTE textes : 12:05 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 12:05:33.298  7132  7149 I BANC    : ETAPE acte : defilement : figeage max 5 ms (duree 16170 ms)
12-06 12:05:35.845  7132  7149 I BANC    : ETAPE retour du formulaire : figeage max 1 ms (duree 2547 ms)
12-06 12:05:37.476  7132  7149 I BANC    : ETAPE Saisie : retour au menu : figeage max 12 ms (duree 1630 ms)
12-06 12:05:37.494  7132  7149 W BANC    : Source introuvable
12-06 12:05:38.995  7132  7149 I BANC    : ETAPE Saisie : Source : figeage max 1 ms (duree 1518 ms)
12-06 12:05:39.007  7132  7149 I BANC    : SAISIE-SOURCE textes : 12:05 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 12:05:40.578  7132  7149 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 12 ms (duree 1571 ms)
12-06 12:05:40.601  7132  7149 W BANC    : Personne complete introuvable
12-06 12:05:42.101  7132  7149 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1523 ms)
12-06 12:05:42.108  7132  7149 I BANC    : PERSONNE-COMPLETE textes : 12:05 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 12:05:43.664  7132  7149 I BANC    : ETAPE Sources : menu : figeage max 22 ms (duree 1556 ms)
12-06 12:05:43.669  7132  7149 W BANC    : Nouvelle introuvable
12-06 12:05:45.169  7132  7149 I BANC    : ETAPE Sources : Nouvelle : figeage max 1 ms (duree 1505 ms)
12-06 12:05:45.183  7132  7149 I BANC    : SOURCE textes : 12:05 | Carnet de sources | Rechercher | Nouvelle | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 12:05:50.250  7132  7149 I BANC    : BLOCAGE enregistrement initial : 5067 ms (fini=true)
12-06 12:05:50.970  7132  7149 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-06 12:05:50.999  7132  7149 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-06 12:06:03.639  7132  7149 I BANC    : DONNEES 5000 personnes ecrites
12-06 12:06:03.639  7132  7149 I BANC    : INVENTAIRE[apres preparation test 2] personnes.bin 8647872o t--1796558330s
12-06 12:06:14.690  7132  7149 I BANC    : ETAPE demarrage et deverrouillage : figeage max 845 ms (duree 10918 ms)
12-06 12:06:16.964  7132  7149 I BANC    : BLOCAGE enregistrement initial : 2274 ms (fini=true)
12-06 12:06:17.964  7132  7149 I BANC    : ETAPE fin du chargement : figeage max 148 ms (duree 3274 ms)
12-06 12:06:18.968  7132  7149 I BANC    : ETAPE donnees illisibles : restaurer si present : figeage max 1 ms (duree 1004 ms)
12-06 12:06:18.969  7132  7149 I BANC    : BILAN etape de recuperation exclue : donnees illisibles : restaurer si present = 1 ms
12-06 12:06:20.530  7132  7149 I BANC    : ETAPE Saisie : onglet : figeage max 25 ms (duree 1561 ms)
12-06 12:06:20.553  7132  7149 I BANC    : SAISIE-V0176 textes : 12:06 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 12:06:22.132  7132  7149 I BANC    : ETAPE acte rapide : ouvrir le dialogue : figeage max 140 ms (duree 1579 ms)
12-06 12:06:24.237  7132  7149 I BANC    : ETAPE acte rapide : recherche de la personne : figeage max 61 ms (duree 2105 ms)
12-06 12:06:24.258  7132  7149 I BANC    : CANDIDAT : MARTINEZ Paul – N. 14/12/1858 – D. 30/10/1919
12-06 12:06:25.819  7132  7149 I BANC    : ETAPE acte rapide : choisir un candidat : figeage max 78 ms (duree 1582 ms)
12-06 12:06:26.339  7132  7149 I BANC    : ETAPE acte rapide : date : figeage max 5 ms (duree 520 ms)
12-06 12:06:39.751  7132  7149 I BANC    : ANNULATION-ENREGISTREMENT ok=false message=
12-06 12:06:44.815  7132  7149 I BANC    : BLOCAGE enregistrement initial : 5064 ms (fini=true)
12-06 12:07:05.269  7132  7149 I BANC    : ACTE-RAPIDE-VERIFIE-DANS-FICHE
12-06 12:07:05.769  7132  7149 I BANC    : ETAPE acte rapide : enregistrer : figeage max 236 ms (duree 39430 ms)
12-06 12:07:08.915  7132  7149 I BANC    : ETAPE retour a la Saisie : figeage max 115 ms (duree 3146 ms)
12-06 12:07:08.956  7132  7149 W BANC    : PUCE-N-KO textes : 12:07 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 12:07:10.894  7132  7149 I BANC    : ETAPE acte naissance : ouvrir le formulaire : figeage max 301 ms (duree 1979 ms)
12-06 12:07:10.900  7132  7149 I BANC    : ACTE champs de saisie : 0
12-06 12:07:11.400  7132  7149 I BANC    : ETAPE acte naissance : remplir le formulaire : figeage max 0 ms (duree 505 ms)
12-06 12:07:22.051  7132  7149 I BANC    : ETAPE acte naissance : enregistrer : figeage max 1 ms (duree 10651 ms)
12-06 12:07:27.132  7132  7149 I BANC    : BLOCAGE enregistrement initial : 5081 ms (fini=true)
12-06 12:07:28.632  7132  7149 I BANC    : ETAPE acte naissance : enregistrement en arriere-plan : figeage max 6 ms (duree 6581 ms)
12-06 12:07:34.040  7132  7149 W BANC    : RECHERCHE-KO textes : 12:07 | Image à transcrire | Saisie d'un acte | Aucune personne sélectionnée | Choisir | Rapide | Compléter | Type d'acte | Naissance | Baptême | Mariage | Décès | Sépulture | Commune | Enregistrer | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 12:07:39.097  7132  7149 I BANC    : BLOCAGE enregistrement initial : 5041 ms (fini=true)
12-06 12:07:39.778  7132  7149 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-06 12:07:52.576  7132  7149 I BANC    : DONNEES 5000 personnes ecrites
12-06 12:08:03.616  7132  7149 I BANC    : ETAPE demarrage et deverrouillage : figeage max 708 ms (duree 10874 ms)
12-06 12:08:08.680  7132  7149 I BANC    : BLOCAGE enregistrement initial : 5064 ms (fini=true)
12-06 12:08:09.680  7132  7149 I BANC    : ETAPE fin du chargement : figeage max 29 ms (duree 6064 ms)
12-06 12:08:09.683  7132  7149 W BANC    : onglet introuvable : Personnes
12-06 12:08:11.183  7132  7149 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-06 12:08:11.187  7132  7149 W BANC    : onglet introuvable : Journal
12-06 12:08:12.687  7132  7149 I BANC    : ETAPE onglet Journal : figeage max 1 ms (duree 1504 ms)
12-06 12:08:12.690  7132  7149 W BANC    : onglet introuvable : Arbre
12-06 12:08:14.190  7132  7149 I BANC    : ETAPE onglet Arbre : figeage max 1 ms (duree 1503 ms)
12-06 12:08:14.193  7132  7149 W BANC    : onglet introuvable : Outils
12-06 12:08:15.693  7132  7149 I BANC    : ETAPE onglet Outils : figeage max 0 ms (duree 1503 ms)
12-06 12:08:15.696  7132  7149 W BANC    : onglet introuvable : Sources
12-06 12:08:17.196  7132  7149 I BANC    : ETAPE onglet Sources : figeage max 1 ms (duree 1503 ms)
12-06 12:08:17.199  7132  7149 W BANC    : onglet introuvable : Saisie
12-06 12:08:18.699  7132  7149 I BANC    : ETAPE onglet Saisie : figeage max 1 ms (duree 1503 ms)
12-06 12:08:18.702  7132  7149 W BANC    : onglet introuvable : Personnes
12-06 12:08:20.203  7132  7149 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1504 ms)
12-06 12:08:21.008  7132  7149 W BANC    : liste introuvable
12-06 12:08:22.009  7132  7149 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1805 ms)
12-06 12:08:23.634  7132  7149 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1625 ms)
12-06 12:08:26.190  7132  7149 I BANC    : ETAPE retour : figeage max 1 ms (duree 2556 ms)
12-06 12:08:27.996  7132  7149 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1806 ms)
12-06 12:08:31.202  7132  7149 I BANC    : ETAPE rotation paysage : figeage max 533 ms (duree 3206 ms)
12-06 12:08:32.759  7132  7149 I BANC    : ETAPE onglet Personnes en paysage : figeage max 2 ms (duree 1556 ms)
12-06 12:08:35.867  7132  7149 I BANC    : ETAPE retour portrait : figeage max 340 ms (duree 3108 ms)
12-06 12:08:37.367  7132  7149 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1500 ms)
12-06 12:09:07.993  7132  7149 W BANC    : ecran PIN introuvable
12-06 12:09:09.993  7132  7149 I BANC    : ETAPE saisie du code PIN : figeage max 6 ms (duree 32626 ms)
12-06 12:09:15.026  7132  7149 I BANC    : BLOCAGE enregistrement initial : 5033 ms (fini=true)
12-06 12:09:16.026  7132  7149 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6033 ms)
12-06 12:09:21.055  7132  7149 I BANC    : BLOCAGE enregistrement initial : 5029 ms (fini=true)
12-06 12:09:21.744  7132  7149 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-06T12:09:22" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="384.421" timestamp="2026-12-06T12:09:22" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="173.691" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="108.765">
      <failure>java.lang.AssertionError: champ de recherche introuvable
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$14(BancGrosFichierTest.kt:601)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda5.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:67)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:589)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="101.965" />
  </testsuite>
</testsuites>

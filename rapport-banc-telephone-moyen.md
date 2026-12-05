# Rapport banc telephone-moyen
Sat Dec  5 12:11:19 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    470 Dec  5 12:01 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  18208 Dec  5 12:11 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  25203 Dec  5 12:11 /tmp/banc.log
-rw-r--r-- 1 runner runner  13483 Dec  5 12:01 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16550 Dec  5 12:01 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 153021 Dec  5 12:11 /tmp/kotlin-daemon.2026-12-05.12-02-13-205.00.log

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
INFO         | Boot completed in 47378 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.

== logcat BANC
--------- beginning of main
12-05 12:04:51.756  7239  7254 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-05 12:05:03.601  7239  7254 I BANC    : DONNEES 5000 personnes ecrites
12-05 12:05:16.887  7239  7254 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1315 ms (duree 13098 ms)
12-05 12:05:20.689  7239  7254 I BANC    : BLOCAGE enregistrement initial : 3802 ms (fini=true)
12-05 12:05:21.689  7239  7254 I BANC    : ETAPE fin du chargement : figeage max 189 ms (duree 4802 ms)
12-05 12:05:23.273  7239  7254 I BANC    : ETAPE onglet Personnes : figeage max 319 ms (duree 1583 ms)
12-05 12:05:23.334  7239  7254 W BANC    : champ de recherche introuvable : 12:05 | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | · | 1 | LEGRAND Georges | 1975 | Fiche | ▸ | 2 | ROUSSEAU Pierre | 1943 · 1 enfant | 3 | ROUSSEL Élisabeth | 1947 · 1 enfant | 4 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 5 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 6 | ROBERT Auguste | 1919 – 1982 · 2 enfants | 7 | GARCIA Madeleine | 1913 – 1989 · 2 enfants | 8 | BERNARD Émile | 1886 – 1927 · 1 enfant | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 12:05:24.834  7239  7254 I BANC    : ETAPE recherche : clic dans le champ : figeage max 1 ms (duree 1562 ms)
12-05 12:05:26.340  7239  7254 I BANC    : ETAPE recherche : taper un nom : figeage max 88 ms (duree 1505 ms)
12-05 12:05:27.848  7239  7254 I BANC    : ETAPE recherche : effacer : figeage max 86 ms (duree 1508 ms)
12-05 12:05:29.478  7239  7254 I BANC    : ETAPE recherche : clavier : figeage max 1 ms (duree 1630 ms)
12-05 12:05:30.985  7239  7254 I BANC    : ETAPE recherche : taper un lieu : figeage max 11 ms (duree 1508 ms)
12-05 12:05:32.493  7239  7254 I BANC    : ETAPE recherche : effacer le lieu : figeage max 69 ms (duree 1507 ms)
12-05 12:05:34.118  7239  7254 I BANC    : ETAPE recherche : clavier 2 : figeage max 1 ms (duree 1625 ms)
12-05 12:05:35.698  7239  7254 I BANC    : ETAPE Journal : figeage max 91 ms (duree 1581 ms)
12-05 12:05:35.706  7239  7254 W BANC    : puce introuvable : Stat.
12-05 12:05:37.206  7239  7254 I BANC    : ETAPE Journal : Stat. : figeage max 1 ms (duree 1508 ms)
12-05 12:05:38.770  7239  7254 I BANC    : ETAPE Journal : Synthèse : figeage max 37 ms (duree 1563 ms)
12-05 12:05:40.344  7239  7254 I BANC    : ETAPE Journal : Recherches : figeage max 148 ms (duree 1574 ms)
12-05 12:05:40.369  7239  7254 W BANC    : puce introuvable : Priorités
12-05 12:05:41.869  7239  7254 I BANC    : ETAPE Journal : Priorités : figeage max 1 ms (duree 1524 ms)
12-05 12:05:43.451  7239  7254 I BANC    : ETAPE Journal : Manques : figeage max 256 ms (duree 1581 ms)
12-05 12:05:45.019  7239  7254 I BANC    : ETAPE Journal : Toutes : figeage max 106 ms (duree 1567 ms)
12-05 12:05:46.602  7239  7254 I BANC    : ETAPE Journal : puce Taches : figeage max 491 ms (duree 1582 ms)
12-05 12:05:46.697  7239  7254 W BANC    : duree introuvable : 5 min : 12:05 | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | Que faire en 10 minutes ce soir ? | 5 min | 10 min | 20 min | 30 min | 60 min | Toutes les tâches : 5484 | + Nouvelle tâche | Toutes (5484) | À faire (5484) | En cours (0) | 1 | Rechercher l'acte de mariage de LEGRAND Georges | LEGRAND Georges · À faire · priorité normale | Rechercher le conjoint de LEGRAND Georges | Rechercher les enfants de LEGRAND Georges | 6.2.1 | Rechercher l'acte de mariage de GARCIA Charles | GARCIA Charles · À faire · priorité normale | Rechercher le conjoint de GARCIA Charles | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 12:05:48.197  7239  7254 I BANC    : ETAPE taches minutees : 5 min : figeage max 1 ms (duree 1595 ms)
12-05 12:05:49.757  7239  7254 I BANC    : ETAPE taches minutees : 10 min : figeage max 16 ms (duree 1560 ms)
12-05 12:05:51.328  7239  7254 I BANC    : ETAPE taches minutees : 20 min : figeage max 20 ms (duree 1571 ms)
12-05 12:05:52.894  7239  7254 I BANC    : ETAPE taches minutees : 30 min : figeage max 29 ms (duree 1565 ms)
12-05 12:05:54.442  7239  7254 I BANC    : ETAPE taches minutees : 60 min : figeage max 59 ms (duree 1548 ms)
12-05 12:05:56.009  7239  7254 I BANC    : ETAPE taches minutees : 10 min : figeage max 19 ms (duree 1567 ms)
12-05 12:06:12.200  7239  7254 I BANC    : ETAPE taches : defilement : figeage max 49 ms (duree 16191 ms)
12-05 12:06:13.741  7239  7254 I BANC    : ETAPE retour a Personnes : figeage max 153 ms (duree 1541 ms)
12-05 12:06:15.389  7239  7254 I BANC    : ETAPE ouvrir une fiche : figeage max 125 ms (duree 1649 ms)
12-05 12:06:15.430  7239  7254 I BANC    : FICHE textes : 12:06 | Fiche | Biographie | Recherches (3) | 1975 –   (vivant présumé) | Né le 30/04/1975 à Strasbourg, Bas-Rhin |   Identité certifiée   |   2/2 renseignés   |   3 recherches   | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | couturière | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | marin | Conjoint(s) | 0 union | ▼ | Enfant(s) | 0 enfant | Sources (0) | Repères généalogiques | 2 repère(s) | Notes | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 12:06:17.015  7239  7254 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 120 ms (duree 1585 ms)
12-05 12:06:22.938  7239  7254 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 108 ms (duree 5923 ms)
12-05 12:06:25.106  7239  7254 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 226 ms (duree 2168 ms)
12-05 12:06:25.146  7239  7254 I BANC    : champs de saisie : 3
12-05 12:06:29.778  7239  7254 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 310 ms (duree 4672 ms)
12-05 12:06:31.355  7239  7254 I BANC    : ETAPE fiche : onglet Biographie : figeage max 131 ms (duree 1577 ms)
12-05 12:06:37.544  7239  7254 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 430 ms (duree 6189 ms)
12-05 12:06:37.648  7239  7254 I BANC    : EVENEMENT textes : Saisie d'un acte | Pour : Naissance de LEGRAND Georges | Rapide | Compléter | Type d'acte | Naissance | Baptême | Mariage | Décès | Sépulture | Commune | Enregistré | Source de l'acte (facultatif) | Choisir une source... | Date (jj/mm/aaaa) | Heure | Personne concernée | Saisie pour : Naissance de LEGRAND Georges | Nom | LEGRAND | Prénoms | Georges | Homonymes : 6 – choisir ou créer | M | F | Père | ROUSSEAU | Pierre | Profession | couturière | Signe | Enregistrer | 12:06
12-05 12:06:39.714  7239  7254 I BANC    : ETAPE evenement : Mariage : figeage max 246 ms (duree 2065 ms)
12-05 12:06:43.799  7239  7254 I BANC    : ETAPE evenement : Enregistrer : figeage max 297 ms (duree 4085 ms)
12-05 12:06:46.354  7239  7254 I BANC    : ETAPE retour : figeage max 122 ms (duree 2556 ms)
12-05 12:06:47.929  7239  7254 I BANC    : ETAPE fiche : onglet Fiche : figeage max 138 ms (duree 1574 ms)
12-05 12:06:50.284  7239  7254 I BANC    : IDENTITE textes : 12:06 | Modifier la personne | Identité | Nom | LEGRAND | Prénoms | Georges | M | F | Profession | Naissance | Date (JJ/MM/AAAA) | 30/04/1975 | jj/mm/aaaa, aaaa, date républicaine ou jj/mm/aaaa julien | Heure (HH:mm) | hh:mm | Lieu (commune) | Strasbourg, Bas-Rhin | Baptême | Date | Heure | Supprimer | Annuler | Enregistrer
12-05 12:06:52.285  7239  7254 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 289 ms (duree 4356 ms)
12-05 12:06:55.363  7239  7254 I BANC    : ETAPE suppression : Supprimer : figeage max 231 ms (duree 3078 ms)
12-05 12:06:55.391  7239  7254 I BANC    : SUPPRESSION textes : 12:06 | Supprimer ? | Annuler | Supprimer
12-05 12:06:57.557  7239  7290 W BANC    : PILE figeage 1508 ms : haut = AbstractList$Companion.orderedEquals$kotlin_stdlib:171 < AbstractList.equals:73 < Intrinsics.areEqual:169 < SnapshotStateList.set:455
12-05 12:06:57.558  7239  7290 W BANC    : PILE app : MainActivityKt.AppEcran$supprimer:648 < MainActivityKt.AppEcran$lambda$165$9:2420 < MainActivityKt.$r8$lambda$W2sZkqXl0cI1Sj6ESa5zHKtcXDg:0 < MainActivityKt$$ExternalSyntheticLambda12.invoke:0 < EcranApplicationKt.EcranApplication$lambda$0$0$90$0$0:1850 < EcranApplicationKt.$r8$lambda$99PP-bx4_MndOysY81mP6QQvgUc:0 < EcranApplicationKt$$ExternalSyntheticLambda81.invoke:0
12-05 12:07:04.020  7239  7254 I BANC    : ETAPE suppression : confirmer : figeage max 1972 ms (duree 8629 ms)
12-05 12:07:09.119  7239  7254 I BANC    : BLOCAGE enregistrement initial : 5098 ms (fini=true)
12-05 12:07:10.119  7239  7254 I BANC    : ETAPE apres suppression : enregistrement : figeage max 1 ms (duree 6098 ms)
12-05 12:07:11.670  7239  7254 I BANC    : ETAPE Saisie : menu : figeage max 37 ms (duree 1551 ms)
12-05 12:07:11.683  7239  7254 I BANC    : SAISIE textes : 12:07 | Rechercher un nom ou un lieu | Aboville (511) | A–Z (5000) | Autres (3252) | ▸ | 1 | ROUSSEAU Pierre | 1943 | Fiche | 2 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 3 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 4 | BERNARD Émile | 1886 – 1927 · 1 enfant | 5 | GIRARD Louise | 1885 – 1957 · 1 enfant | 6 | VINCENT Jean | 1891 – 1922 · 1 enfant | 7 | DURAND Claire | 1887 – 1944 · 1 enfant | 8 | LEFEBVRE Auguste | 1855 – 1928 · 1 enfant | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 12:07:13.236  7239  7254 I BANC    : ETAPE Saisie : acte de mariage : figeage max 346 ms (duree 1553 ms)
12-05 12:07:13.278  7239  7254 I BANC    : ACTE textes : 12:07 | Image à transcrire | Saisie d'un acte | Aucune personne sélectionnée | Choisir | Rapide | Compléter | Type d'acte | Naissance | Baptême | Mariage | Décès | Sépulture | Commune | Enregistrer | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 12:07:29.421  7239  7254 I BANC    : ETAPE acte : defilement : figeage max 1 ms (duree 16144 ms)
12-05 12:07:31.971  7239  7254 I BANC    : ETAPE retour du formulaire : figeage max 1 ms (duree 2549 ms)
12-05 12:07:33.521  7239  7254 I BANC    : ETAPE Saisie : retour au menu : figeage max 18 ms (duree 1550 ms)
12-05 12:07:33.531  7239  7254 W BANC    : Source introuvable
12-05 12:07:35.031  7239  7254 I BANC    : ETAPE Saisie : Source : figeage max 1 ms (duree 1509 ms)
12-05 12:07:35.042  7239  7254 I BANC    : SAISIE-SOURCE textes : 12:07 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 12:07:36.619  7239  7254 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 1 ms (duree 1578 ms)
12-05 12:07:36.624  7239  7254 W BANC    : Personne complete introuvable
12-05 12:07:38.124  7239  7254 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1504 ms)
12-05 12:07:38.134  7239  7254 I BANC    : PERSONNE-COMPLETE textes : 12:07 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 12:07:39.694  7239  7254 I BANC    : ETAPE Sources : menu : figeage max 23 ms (duree 1559 ms)
12-05 12:07:39.698  7239  7254 W BANC    : Nouvelle introuvable
12-05 12:07:41.198  7239  7254 I BANC    : ETAPE Sources : Nouvelle : figeage max 1 ms (duree 1504 ms)
12-05 12:07:41.211  7239  7254 I BANC    : SOURCE textes : 12:07 | Carnet de sources | Rechercher | Nouvelle | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 12:07:46.302  7239  7254 I BANC    : BLOCAGE enregistrement initial : 5091 ms (fini=true)
12-05 12:07:47.011  7239  7254 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-05 12:07:47.024  7239  7254 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-05 12:07:59.464  7239  7254 I BANC    : DONNEES 5000 personnes ecrites
12-05 12:07:59.464  7239  7254 I BANC    : INVENTAIRE[apres preparation test 2] personnes.bin 8647872o t--1796472046s
12-05 12:08:10.561  7239  7254 I BANC    : ETAPE demarrage et deverrouillage : figeage max 820 ms (duree 10987 ms)
12-05 12:08:12.837  7239  7254 I BANC    : BLOCAGE enregistrement initial : 2276 ms (fini=true)
12-05 12:08:13.837  7239  7254 I BANC    : ETAPE fin du chargement : figeage max 58 ms (duree 3276 ms)
12-05 12:08:14.841  7239  7254 I BANC    : ETAPE donnees illisibles : restaurer si present : figeage max 1 ms (duree 1004 ms)
12-05 12:08:14.841  7239  7254 I BANC    : BILAN etape de recuperation exclue : donnees illisibles : restaurer si present = 1 ms
12-05 12:08:16.424  7239  7254 I BANC    : ETAPE Saisie : onglet : figeage max 32 ms (duree 1583 ms)
12-05 12:08:16.431  7239  7254 I BANC    : SAISIE-V0176 textes : 12:08 | Synthèse | Recherches | Stat. | Actualiser le diagnostic | Recherches en cours : 0 | Aucune personne pour le moment. | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 12:08:17.992  7239  7254 I BANC    : ETAPE acte rapide : ouvrir le dialogue : figeage max 189 ms (duree 1561 ms)
12-05 12:08:20.097  7239  7254 I BANC    : ETAPE acte rapide : recherche de la personne : figeage max 49 ms (duree 2105 ms)
12-05 12:08:20.110  7239  7254 I BANC    : CANDIDAT : MARTINEZ Paul – N. 14/12/1858 – D. 30/10/1919
12-05 12:08:21.675  7239  7254 I BANC    : ETAPE acte rapide : choisir un candidat : figeage max 73 ms (duree 1578 ms)
12-05 12:08:22.197  7239  7254 I BANC    : ETAPE acte rapide : date : figeage max 30 ms (duree 521 ms)
12-05 12:08:35.853  7239  7254 I BANC    : ANNULATION-ENREGISTREMENT ok=false message=
12-05 12:08:40.933  7239  7254 I BANC    : BLOCAGE enregistrement initial : 5079 ms (fini=true)
12-05 12:08:57.304  7239  7254 I BANC    : ACTE-RAPIDE-VERIFIE-DANS-FICHE
12-05 12:08:57.805  7239  7254 I BANC    : ETAPE acte rapide : enregistrer : figeage max 232 ms (duree 35607 ms)
12-05 12:09:00.951  7239  7254 I BANC    : ETAPE retour a la Saisie : figeage max 101 ms (duree 3146 ms)
12-05 12:09:02.514  7239  7254 I BANC    : ETAPE acte naissance : ouvrir le formulaire : figeage max 306 ms (duree 1564 ms)
12-05 12:09:02.520  7239  7254 I BANC    : ACTE champs de saisie : 0
12-05 12:09:03.020  7239  7254 I BANC    : ETAPE acte naissance : remplir le formulaire : figeage max 1 ms (duree 505 ms)
12-05 12:09:13.622  7239  7254 I BANC    : ETAPE acte naissance : enregistrer : figeage max 3 ms (duree 10602 ms)
12-05 12:09:18.666  7239  7254 I BANC    : BLOCAGE enregistrement initial : 5044 ms (fini=true)
12-05 12:09:20.167  7239  7254 I BANC    : ETAPE acte naissance : enregistrement en arriere-plan : figeage max 1 ms (duree 6545 ms)
12-05 12:09:30.539  7239  7254 I BANC    : BLOCAGE enregistrement initial : 5034 ms (fini=true)
12-05 12:09:31.607  7239  7254 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-05 12:09:43.900  7239  7254 I BANC    : DONNEES 5000 personnes ecrites
12-05 12:09:54.398  7239  7254 I BANC    : ETAPE demarrage et deverrouillage : figeage max 709 ms (duree 10391 ms)
12-05 12:09:59.414  7239  7254 I BANC    : BLOCAGE enregistrement initial : 5015 ms (fini=true)
12-05 12:10:00.414  7239  7254 I BANC    : ETAPE fin du chargement : figeage max 53 ms (duree 6015 ms)
12-05 12:10:00.605  7239  7254 W BANC    : onglet introuvable : Personnes
12-05 12:10:02.105  7239  7254 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1692 ms)
12-05 12:10:02.108  7239  7254 W BANC    : onglet introuvable : Journal
12-05 12:10:03.608  7239  7254 I BANC    : ETAPE onglet Journal : figeage max 1 ms (duree 1502 ms)
12-05 12:10:03.611  7239  7254 W BANC    : onglet introuvable : Arbre
12-05 12:10:05.111  7239  7254 I BANC    : ETAPE onglet Arbre : figeage max 1 ms (duree 1503 ms)
12-05 12:10:05.114  7239  7254 W BANC    : onglet introuvable : Outils
12-05 12:10:06.615  7239  7254 I BANC    : ETAPE onglet Outils : figeage max 1 ms (duree 1503 ms)
12-05 12:10:06.618  7239  7254 W BANC    : onglet introuvable : Sources
12-05 12:10:08.118  7239  7254 I BANC    : ETAPE onglet Sources : figeage max 0 ms (duree 1504 ms)
12-05 12:10:08.122  7239  7254 W BANC    : onglet introuvable : Saisie
12-05 12:10:09.622  7239  7254 I BANC    : ETAPE onglet Saisie : figeage max 1 ms (duree 1503 ms)
12-05 12:10:09.625  7239  7254 W BANC    : onglet introuvable : Personnes
12-05 12:10:11.126  7239  7254 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1504 ms)
12-05 12:10:11.932  7239  7254 W BANC    : liste introuvable
12-05 12:10:12.932  7239  7254 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1806 ms)
12-05 12:10:14.563  7239  7254 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1631 ms)
12-05 12:10:17.098  7239  7254 I BANC    : ETAPE retour : figeage max 1 ms (duree 2536 ms)
12-05 12:10:18.904  7239  7254 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1805 ms)
12-05 12:10:23.359  7239  7254 I BANC    : ETAPE rotation paysage : figeage max 407 ms (duree 4455 ms)
12-05 12:10:24.885  7239  7254 I BANC    : ETAPE onglet Personnes en paysage : figeage max 1 ms (duree 1525 ms)
12-05 12:10:27.987  7239  7254 I BANC    : ETAPE retour portrait : figeage max 686 ms (duree 3102 ms)
12-05 12:10:29.488  7239  7254 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1501 ms)
12-05 12:11:00.604  7239  7254 W BANC    : ecran PIN introuvable
12-05 12:11:02.604  7239  7254 I BANC    : ETAPE saisie du code PIN : figeage max 3 ms (duree 33116 ms)
12-05 12:11:07.639  7239  7254 I BANC    : BLOCAGE enregistrement initial : 5035 ms (fini=true)
12-05 12:11:08.639  7239  7254 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6036 ms)
12-05 12:11:13.675  7239  7254 I BANC    : BLOCAGE enregistrement initial : 5035 ms (fini=true)
12-05 12:11:14.467  7239  7254 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-05T12:11:14" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="382.997" timestamp="2026-12-05T12:11:14" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="175.537" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="104.568">
      <failure>java.lang.AssertionError: champ de recherche introuvable
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$14(BancGrosFichierTest.kt:585)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda5.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:67)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:574)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="102.892" />
  </testsuite>
</testsuites>

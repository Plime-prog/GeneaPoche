# Rapport banc telephone-moyen
Sat Dec  5 09:08:29 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    470 Dec  5 08:59 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  17275 Dec  5 09:08 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  25171 Dec  5 09:08 /tmp/banc.log
-rw-r--r-- 1 runner runner  13483 Dec  5 08:59 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16550 Dec  5 08:59 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 152811 Dec  5 09:08 /tmp/kotlin-daemon.2026-12-05.09-00-30-911.00.log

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


BUILD FAILED in 8m 31s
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
INFO         | Successfully initialized netsim WiFi
INFO         | Activated packet streamer for bluetooth emulation
INFO         | Setting display: 0 configuration to: 1080x2340, dpi: 440x440 
INFO         | setDisplayActiveConfig: id:0, 1080x2340
INFO         | emulatorSetupEnvironment: Environment scene is not required
USER_INFO    | Emulator is performing a full startup. This may take upto two minutes, or more.
WARNING      | Failed to process .ini file /home/runner/.android/emu-update-last-check.ini for reading.
WARNING      | Failed to process .ini file /home/runner/.android/emu-update-last-check.ini for reading.
INFO         | Boot completed in 42467 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.

== logcat BANC
--------- beginning of main
12-05 09:02:32.712  7293  7308 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-05 09:02:43.207  7293  7308 I BANC    : DONNEES 5000 personnes ecrites
12-05 09:02:55.503  7293  7308 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1099 ms (duree 12073 ms)
12-05 09:02:58.175  7293  7308 I BANC    : BLOCAGE enregistrement initial : 2672 ms (fini=true)
12-05 09:02:59.175  7293  7308 I BANC    : ETAPE fin du chargement : figeage max 267 ms (duree 3672 ms)
12-05 09:03:00.789  7293  7308 I BANC    : ETAPE onglet Personnes : figeage max 248 ms (duree 1613 ms)
12-05 09:03:02.374  7293  7308 I BANC    : ETAPE recherche : clic dans le champ : figeage max 116 ms (duree 1585 ms)
12-05 09:03:04.395  7293  7308 I BANC    : ETAPE recherche : taper un nom : figeage max 250 ms (duree 2020 ms)
12-05 09:03:06.511  7293  7308 I BANC    : ETAPE recherche : effacer : figeage max 107 ms (duree 2116 ms)
12-05 09:03:08.745  7293  7308 I BANC    : ETAPE recherche : clavier : figeage max 17 ms (duree 2234 ms)
12-05 09:03:10.272  7293  7308 I BANC    : ETAPE recherche : taper un lieu : figeage max 41 ms (duree 1527 ms)
12-05 09:03:11.779  7293  7308 I BANC    : ETAPE recherche : effacer le lieu : figeage max 52 ms (duree 1507 ms)
12-05 09:03:13.395  7293  7308 I BANC    : ETAPE recherche : clavier 2 : figeage max 2 ms (duree 1616 ms)
12-05 09:03:14.995  7293  7308 I BANC    : ETAPE Journal : figeage max 79 ms (duree 1599 ms)
12-05 09:03:15.010  7293  7308 W BANC    : puce introuvable : Stat.
12-05 09:03:16.510  7293  7308 I BANC    : ETAPE Journal : Stat. : figeage max 1 ms (duree 1515 ms)
12-05 09:03:18.108  7293  7308 I BANC    : ETAPE Journal : Synthèse : figeage max 60 ms (duree 1598 ms)
12-05 09:03:19.674  7293  7308 I BANC    : ETAPE Journal : Recherches : figeage max 134 ms (duree 1566 ms)
12-05 09:03:21.253  7293  7308 I BANC    : ETAPE Journal : Priorités : figeage max 85 ms (duree 1579 ms)
12-05 09:03:22.828  7293  7308 I BANC    : ETAPE Journal : Manques : figeage max 290 ms (duree 1575 ms)
12-05 09:03:24.419  7293  7308 I BANC    : ETAPE Journal : Toutes : figeage max 103 ms (duree 1591 ms)
12-05 09:03:25.981  7293  7308 I BANC    : ETAPE Journal : puce Taches : figeage max 454 ms (duree 1562 ms)
12-05 09:03:27.544  7293  7308 I BANC    : ETAPE taches minutees : 5 min : figeage max 43 ms (duree 1562 ms)
12-05 09:03:29.092  7293  7308 I BANC    : ETAPE taches minutees : 10 min : figeage max 37 ms (duree 1548 ms)
12-05 09:03:30.666  7293  7308 I BANC    : ETAPE taches minutees : 20 min : figeage max 47 ms (duree 1574 ms)
12-05 09:03:32.228  7293  7308 I BANC    : ETAPE taches minutees : 30 min : figeage max 34 ms (duree 1562 ms)
12-05 09:03:33.794  7293  7308 I BANC    : ETAPE taches minutees : 60 min : figeage max 35 ms (duree 1566 ms)
12-05 09:03:35.368  7293  7308 I BANC    : ETAPE taches minutees : 10 min : figeage max 33 ms (duree 1573 ms)
12-05 09:03:51.567  7293  7308 I BANC    : ETAPE taches : defilement : figeage max 60 ms (duree 16199 ms)
12-05 09:03:53.208  7293  7308 I BANC    : ETAPE retour a Personnes : figeage max 73 ms (duree 1640 ms)
12-05 09:03:54.851  7293  7308 I BANC    : ETAPE ouvrir une fiche : figeage max 79 ms (duree 1643 ms)
12-05 09:03:54.897  7293  7308 I BANC    : FICHE textes : 9:03 | Fiche | Biographie | Recherches (3) | 1975 –   (vivant présumé) | Né le 30/04/1975 à Strasbourg, Bas-Rhin |   Identité certifiée   |   2/2 renseignés   |   3 recherches   | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | couturière | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | marin | Conjoint(s) | 0 union | ▼ | Enfant(s) | 0 enfant | Sources (0) | Repères généalogiques | 2 repère(s) | Notes | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 09:03:56.481  7293  7308 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 127 ms (duree 1583 ms)
12-05 09:03:58.045  7293  7308 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 135 ms (duree 1564 ms)
12-05 09:04:00.193  7293  7308 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 137 ms (duree 2148 ms)
12-05 09:04:00.625  7293  7308 I BANC    : champs de saisie : 3
12-05 09:04:05.325  7293  7308 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 301 ms (duree 5132 ms)
12-05 09:04:06.909  7293  7308 I BANC    : ETAPE fiche : onglet Biographie : figeage max 136 ms (duree 1584 ms)
12-05 09:04:12.889  7293  7308 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 477 ms (duree 5980 ms)
12-05 09:04:12.956  7293  7308 I BANC    : EVENEMENT textes : Saisie d'un acte | Pour : Naissance de LEGRAND Georges | Rapide | Compléter | Type d'acte | Naissance | Baptême | Mariage | Décès | Sépulture | Commune | Enregistré | Source de l'acte (facultatif) | Choisir une source... | Date (jj/mm/aaaa) | Heure | Personne concernée | Saisie pour : Naissance de LEGRAND Georges | Nom | LEGRAND | Prénoms | Georges | Homonymes : 6 – choisir ou créer | M | F | Père | ROUSSEAU | Pierre | Profession | couturière | Signe | Enregistrer | 9:04
12-05 09:04:15.058  7293  7308 I BANC    : ETAPE evenement : Mariage : figeage max 207 ms (duree 2102 ms)
12-05 09:04:19.146  7293  7308 I BANC    : ETAPE evenement : Enregistrer : figeage max 242 ms (duree 4088 ms)
12-05 09:04:21.698  7293  7308 I BANC    : ETAPE retour : figeage max 56 ms (duree 2552 ms)
12-05 09:04:23.245  7293  7308 I BANC    : ETAPE fiche : onglet Fiche : figeage max 62 ms (duree 1547 ms)
12-05 09:04:25.412  7293  7308 I BANC    : IDENTITE textes : Modifier la personne | Identité | Nom | LEGRAND | Prénoms | Georges | M | F | Profession | Naissance | Date (JJ/MM/AAAA) | 30/04/1975 | jj/mm/aaaa, aaaa, date républicaine ou jj/mm/aaaa julien | Heure (HH:mm) | hh:mm | Lieu (commune) | Strasbourg, Bas-Rhin | Baptême | Date | Heure | Supprimer | Annuler | Enregistrer | 9:04
12-05 09:04:27.412  7293  7308 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 207 ms (duree 4167 ms)
12-05 09:04:30.457  7293  7308 I BANC    : ETAPE suppression : Supprimer : figeage max 179 ms (duree 3045 ms)
12-05 09:04:30.475  7293  7308 I BANC    : SUPPRESSION textes : Supprimer ? | Annuler | Supprimer | 9:04
12-05 09:04:32.645  7293  7357 W BANC    : PILE figeage 1524 ms : haut = HardwareRenderer.nSetSurface:-2 < HardwareRenderer.setSurface:314 < HardwareRenderer.setSurface:297 < ThreadedRenderer.setSurface:461
12-05 09:04:32.645  7293  7357 W BANC    : PILE app : 
12-05 09:04:39.132  7293  7308 I BANC    : ETAPE suppression : confirmer : figeage max 1563 ms (duree 8655 ms)
12-05 09:04:44.168  7293  7308 I BANC    : BLOCAGE enregistrement initial : 5036 ms (fini=true)
12-05 09:04:45.168  7293  7308 I BANC    : ETAPE apres suppression : enregistrement : figeage max 1 ms (duree 6036 ms)
12-05 09:04:46.728  7293  7308 I BANC    : ETAPE Saisie : menu : figeage max 71 ms (duree 1559 ms)
12-05 09:04:46.739  7293  7308 I BANC    : SAISIE textes : 9:04 | Rechercher un nom ou un lieu | Aboville (511) | A–Z (5000) | Autres (3252) | ▸ | 1 | ROUSSEAU Pierre | 1943 | Fiche | 2 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 3 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 4 | BERNARD Émile | 1886 – 1927 · 1 enfant | 5 | GIRARD Louise | 1885 – 1957 · 1 enfant | 6 | VINCENT Jean | 1891 – 1922 · 1 enfant | 7 | DURAND Claire | 1887 – 1944 · 1 enfant | 8 | LEFEBVRE Auguste | 1855 – 1928 · 1 enfant | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 09:04:48.309  7293  7308 I BANC    : ETAPE Saisie : acte de mariage : figeage max 300 ms (duree 1570 ms)
12-05 09:04:48.320  7293  7308 I BANC    : ACTE textes : 9:04 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 09:05:04.532  7293  7308 I BANC    : ETAPE acte : defilement : figeage max 9 ms (duree 16212 ms)
12-05 09:05:07.066  7293  7308 I BANC    : ETAPE retour du formulaire : figeage max 4 ms (duree 2534 ms)
12-05 09:05:08.703  7293  7308 I BANC    : ETAPE Saisie : retour au menu : figeage max 1 ms (duree 1637 ms)
12-05 09:05:08.717  7293  7308 W BANC    : Source introuvable
12-05 09:05:10.217  7293  7308 I BANC    : ETAPE Saisie : Source : figeage max 1 ms (duree 1514 ms)
12-05 09:05:10.224  7293  7308 I BANC    : SAISIE-SOURCE textes : 9:05 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 09:05:11.822  7293  7308 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 7 ms (duree 1598 ms)
12-05 09:05:11.842  7293  7308 W BANC    : Personne complete introuvable
12-05 09:05:13.342  7293  7308 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1520 ms)
12-05 09:05:13.349  7293  7308 I BANC    : PERSONNE-COMPLETE textes : 9:05 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 09:05:14.901  7293  7308 I BANC    : ETAPE Sources : menu : figeage max 17 ms (duree 1551 ms)
12-05 09:05:14.905  7293  7308 W BANC    : Nouvelle introuvable
12-05 09:05:16.405  7293  7308 I BANC    : ETAPE Sources : Nouvelle : figeage max 1 ms (duree 1504 ms)
12-05 09:05:16.416  7293  7308 I BANC    : SOURCE textes : 9:05 | Carnet de sources | Rechercher | Nouvelle | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 09:05:21.500  7293  7308 I BANC    : BLOCAGE enregistrement initial : 5084 ms (fini=true)
12-05 09:05:22.151  7293  7308 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-05 09:05:22.204  7293  7308 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-05 09:05:32.110  7293  7308 I BANC    : DONNEES 5000 personnes ecrites
12-05 09:05:32.110  7293  7308 I BANC    : INVENTAIRE[apres preparation test 2] personnes.bin 8647872o t--1796461153s
12-05 09:05:41.989  7293  7308 I BANC    : ETAPE demarrage et deverrouillage : figeage max 639 ms (duree 9768 ms)
12-05 09:05:43.167  7293  7308 I BANC    : BLOCAGE enregistrement initial : 1177 ms (fini=true)
12-05 09:05:44.168  7293  7308 I BANC    : ETAPE fin du chargement : figeage max 21 ms (duree 2178 ms)
12-05 09:05:45.173  7293  7308 I BANC    : ETAPE donnees illisibles : restaurer si present : figeage max 1 ms (duree 1005 ms)
12-05 09:05:45.173  7293  7308 I BANC    : BILAN etape de recuperation exclue : donnees illisibles : restaurer si present = 1 ms
12-05 09:05:46.792  7293  7308 I BANC    : ETAPE Saisie : onglet : figeage max 58 ms (duree 1619 ms)
12-05 09:05:46.814  7293  7308 I BANC    : SAISIE-V0176 textes : 9:05 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 09:05:48.379  7293  7308 I BANC    : ETAPE acte rapide : ouvrir le dialogue : figeage max 122 ms (duree 1564 ms)
12-05 09:05:50.484  7293  7308 I BANC    : ETAPE acte rapide : recherche de la personne : figeage max 31 ms (duree 2105 ms)
12-05 09:05:50.495  7293  7308 I BANC    : CANDIDAT : MARTINEZ Paul – N. 14/12/1858 – D. 30/10/1919
12-05 09:05:52.057  7293  7308 I BANC    : ETAPE acte rapide : choisir un candidat : figeage max 54 ms (duree 1572 ms)
12-05 09:05:52.568  7293  7308 I BANC    : ETAPE acte rapide : date : figeage max 0 ms (duree 510 ms)
12-05 09:06:06.067  7293  7308 I BANC    : ANNULATION-ENREGISTREMENT ok=false message=
12-05 09:06:11.126  7293  7308 I BANC    : BLOCAGE enregistrement initial : 5059 ms (fini=true)
12-05 09:06:22.779  7293  7308 W BANC    : FICHE-OUVERTURE-KO essai 0 textes : 9:06 | Fiche | Biographie | Recherches | 1858 – 1919 · 61 ans | Né le 14/12/1858 à Lille, Nord | Marié le 10/10/1888 à Lille, Nord | Décédé le 30/10/1919 à Limoges, Haute-Vienne | laboureur |   Identité certifiée   |   6/6 renseignés   | Père | 56 | ANDRE Joseph | N. 21/08/1826 – D. 24/12/1893 | Mère | 57 | LAURENT Marguerite | N. 16/03/1832 – D. 15/10/1872 | Conjoint(s) | 1 union | ▼ | Enfant(s) | 1 enfant | Sources (0) | Unions | Repères généalogiques | 4 repère(s) | 28 | MARTINEZ Paul |   6/6   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 09:06:30.937  7293  7308 W BANC    : FICHE-OUVERTURE-KO essai 1 textes : 9:06 | Fiche | Biographie | Recherches | 1858 – 1919 · 61 ans | Né le 14/12/1858 à Lille, Nord | Marié le 10/10/1888 à Lille, Nord | Décédé le 30/10/1919 à Limoges, Haute-Vienne | laboureur |   Identité certifiée   |   6/6 renseignés   | Père | 56 | ANDRE Joseph | N. 21/08/1826 – D. 24/12/1893 | Mère | 57 | LAURENT Marguerite | N. 16/03/1832 – D. 15/10/1872 | Conjoint(s) | 1 union | ▼ | Enfant(s) | 1 enfant | Sources (0) | Unions | Repères généalogiques | 4 repère(s) | 28 | MARTINEZ Paul |   6/6   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 09:06:39.038  7293  7308 W BANC    : FICHE-OUVERTURE-KO essai 2 textes : 9:06 | Fiche | Biographie | Recherches | 1858 – 1919 · 61 ans | Né le 14/12/1858 à Lille, Nord | Marié le 10/10/1888 à Lille, Nord | Décédé le 30/10/1919 à Limoges, Haute-Vienne | laboureur |   Identité certifiée   |   6/6 renseignés   | Père | 56 | ANDRE Joseph | N. 21/08/1826 – D. 24/12/1893 | Mère | 57 | LAURENT Marguerite | N. 16/03/1832 – D. 15/10/1872 | Conjoint(s) | 1 union | ▼ | Enfant(s) | 1 enfant | Sources (0) | Unions | Repères généalogiques | 4 repère(s) | 28 | MARTINEZ Paul |   6/6   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 09:06:44.117  7293  7308 I BANC    : BLOCAGE enregistrement initial : 5079 ms (fini=true)
12-05 09:06:45.137  7293  7308 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-05 09:06:54.637  7293  7308 I BANC    : DONNEES 5000 personnes ecrites
12-05 09:07:04.307  7293  7308 I BANC    : ETAPE demarrage et deverrouillage : figeage max 584 ms (duree 9582 ms)
12-05 09:07:09.354  7293  7308 I BANC    : BLOCAGE enregistrement initial : 5047 ms (fini=true)
12-05 09:07:10.354  7293  7308 I BANC    : ETAPE fin du chargement : figeage max 18 ms (duree 6047 ms)
12-05 09:07:10.356  7293  7308 W BANC    : onglet introuvable : Personnes
12-05 09:07:11.857  7293  7308 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1502 ms)
12-05 09:07:12.002  7293  7308 W BANC    : onglet introuvable : Journal
12-05 09:07:13.502  7293  7308 I BANC    : ETAPE onglet Journal : figeage max 1 ms (duree 1645 ms)
12-05 09:07:13.505  7293  7308 W BANC    : onglet introuvable : Arbre
12-05 09:07:15.005  7293  7308 I BANC    : ETAPE onglet Arbre : figeage max 1 ms (duree 1503 ms)
12-05 09:07:15.008  7293  7308 W BANC    : onglet introuvable : Outils
12-05 09:07:16.508  7293  7308 I BANC    : ETAPE onglet Outils : figeage max 0 ms (duree 1503 ms)
12-05 09:07:16.512  7293  7308 W BANC    : onglet introuvable : Sources
12-05 09:07:18.012  7293  7308 I BANC    : ETAPE onglet Sources : figeage max 1 ms (duree 1504 ms)
12-05 09:07:18.014  7293  7308 W BANC    : onglet introuvable : Saisie
12-05 09:07:19.515  7293  7308 I BANC    : ETAPE onglet Saisie : figeage max 1 ms (duree 1503 ms)
12-05 09:07:19.518  7293  7308 W BANC    : onglet introuvable : Personnes
12-05 09:07:21.018  7293  7308 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-05 09:07:21.824  7293  7308 W BANC    : liste introuvable
12-05 09:07:22.824  7293  7308 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1806 ms)
12-05 09:07:24.447  7293  7308 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1623 ms)
12-05 09:07:26.998  7293  7308 I BANC    : ETAPE retour : figeage max 1 ms (duree 2550 ms)
12-05 09:07:28.805  7293  7308 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1807 ms)
12-05 09:07:33.182  7293  7308 I BANC    : ETAPE rotation paysage : figeage max 407 ms (duree 4377 ms)
12-05 09:07:34.702  7293  7308 I BANC    : ETAPE onglet Personnes en paysage : figeage max 13 ms (duree 1520 ms)
12-05 09:07:38.921  7293  7308 I BANC    : ETAPE retour portrait : figeage max 211 ms (duree 4219 ms)
12-05 09:07:40.422  7293  7308 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1501 ms)
12-05 09:08:11.066  7293  7308 W BANC    : ecran PIN introuvable
12-05 09:08:13.067  7293  7308 I BANC    : ETAPE saisie du code PIN : figeage max 1 ms (duree 32644 ms)
12-05 09:08:18.086  7293  7308 I BANC    : BLOCAGE enregistrement initial : 5019 ms (fini=true)
12-05 09:08:19.087  7293  7308 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6019 ms)
12-05 09:08:24.104  7293  7308 I BANC    : BLOCAGE enregistrement initial : 5017 ms (fini=true)
12-05 09:08:24.628  7293  7308 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-05T09:08:25" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="352.001" timestamp="2026-12-05T09:08:25" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="169.545" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="82.977">
      <failure>java.lang.AssertionError: la fiche ne s'ouvre pas
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$8(BancGrosFichierTest.kt:495)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda18.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:67)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:455)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="99.479" />
  </testsuite>
</testsuites>

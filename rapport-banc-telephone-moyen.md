# Rapport banc telephone-moyen
Fri Dec  4 21:27:59 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    470 Dec  4 21:18 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  18121 Dec  4 21:27 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  25203 Dec  4 21:27 /tmp/banc.log
-rw-r--r-- 1 runner runner  13483 Dec  4 21:18 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16550 Dec  4 21:19 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 153016 Dec  4 21:27 /tmp/kotlin-daemon.2026-12-04.21-19-32-570.00.log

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


BUILD FAILED in 8m 55s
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
INFO         | Boot completed in 47100 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.

== logcat BANC
--------- beginning of main
12-04 21:22:05.490  7615  7632 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-04 21:22:17.647  7615  7632 I BANC    : DONNEES 5000 personnes ecrites
12-04 21:22:30.722  7615  7632 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1285 ms (duree 12845 ms)
12-04 21:22:34.715  7615  7632 I BANC    : BLOCAGE enregistrement initial : 3992 ms (fini=true)
12-04 21:22:35.715  7615  7632 I BANC    : ETAPE fin du chargement : figeage max 270 ms (duree 4993 ms)
12-04 21:22:37.277  7615  7632 I BANC    : ETAPE onglet Personnes : figeage max 215 ms (duree 1562 ms)
12-04 21:22:37.339  7615  7632 W BANC    : champ de recherche introuvable : 9:22 | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | · | 1 | LEGRAND Georges | 1975 | Fiche | ▸ | 2 | ROUSSEAU Pierre | 1943 · 1 enfant | 3 | ROUSSEL Élisabeth | 1947 · 1 enfant | 4 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 5 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 6 | ROBERT Auguste | 1919 – 1982 · 2 enfants | 7 | GARCIA Madeleine | 1913 – 1989 · 2 enfants | 8 | BERNARD Émile | 1886 – 1927 · 1 enfant | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 21:22:38.839  7615  7632 I BANC    : ETAPE recherche : clic dans le champ : figeage max 1 ms (duree 1561 ms)
12-04 21:22:40.345  7615  7632 I BANC    : ETAPE recherche : taper un nom : figeage max 112 ms (duree 1506 ms)
12-04 21:22:41.854  7615  7632 I BANC    : ETAPE recherche : effacer : figeage max 66 ms (duree 1509 ms)
12-04 21:22:43.466  7615  7632 I BANC    : ETAPE recherche : clavier : figeage max 1 ms (duree 1613 ms)
12-04 21:22:44.975  7615  7632 I BANC    : ETAPE recherche : taper un lieu : figeage max 37 ms (duree 1509 ms)
12-04 21:22:46.483  7615  7632 I BANC    : ETAPE recherche : effacer le lieu : figeage max 83 ms (duree 1507 ms)
12-04 21:22:48.094  7615  7632 I BANC    : ETAPE recherche : clavier 2 : figeage max 0 ms (duree 1612 ms)
12-04 21:22:49.660  7615  7632 I BANC    : ETAPE Journal : figeage max 108 ms (duree 1566 ms)
12-04 21:22:49.667  7615  7632 W BANC    : puce introuvable : Stat.
12-04 21:22:51.167  7615  7632 I BANC    : ETAPE Journal : Stat. : figeage max 1 ms (duree 1507 ms)
12-04 21:22:52.723  7615  7632 I BANC    : ETAPE Journal : Synthèse : figeage max 14 ms (duree 1555 ms)
12-04 21:22:54.281  7615  7632 I BANC    : ETAPE Journal : Recherches : figeage max 115 ms (duree 1558 ms)
12-04 21:22:54.294  7615  7632 W BANC    : puce introuvable : Priorités
12-04 21:22:55.794  7615  7632 I BANC    : ETAPE Journal : Priorités : figeage max 0 ms (duree 1514 ms)
12-04 21:22:57.355  7615  7632 I BANC    : ETAPE Journal : Manques : figeage max 371 ms (duree 1561 ms)
12-04 21:22:58.908  7615  7632 I BANC    : ETAPE Journal : Toutes : figeage max 72 ms (duree 1553 ms)
12-04 21:23:00.491  7615  7632 I BANC    : ETAPE Journal : puce Taches : figeage max 403 ms (duree 1582 ms)
12-04 21:23:00.666  7615  7632 W BANC    : duree introuvable : 5 min : 9:23 | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | Que faire en 10 minutes ce soir ? | 5 min | 10 min | 20 min | 30 min | 60 min | Toutes les tâches : 5484 | + Nouvelle tâche | Toutes (5484) | À faire (5484) | En cours (0) | 1 | Rechercher l'acte de mariage de LEGRAND Georges | LEGRAND Georges · À faire · priorité normale | Rechercher le conjoint de LEGRAND Georges | Rechercher les enfants de LEGRAND Georges | 6.2.1 | Rechercher l'acte de mariage de GARCIA Charles | GARCIA Charles · À faire · priorité normale | Rechercher le conjoint de GARCIA Charles | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 21:23:02.166  7615  7632 I BANC    : ETAPE taches minutees : 5 min : figeage max 1 ms (duree 1675 ms)
12-04 21:23:03.710  7615  7632 I BANC    : ETAPE taches minutees : 10 min : figeage max 31 ms (duree 1543 ms)
12-04 21:23:05.283  7615  7632 I BANC    : ETAPE taches minutees : 20 min : figeage max 38 ms (duree 1574 ms)
12-04 21:23:06.842  7615  7632 I BANC    : ETAPE taches minutees : 30 min : figeage max 45 ms (duree 1558 ms)
12-04 21:23:08.409  7615  7632 I BANC    : ETAPE taches minutees : 60 min : figeage max 34 ms (duree 1567 ms)
12-04 21:23:09.956  7615  7632 I BANC    : ETAPE taches minutees : 10 min : figeage max 58 ms (duree 1547 ms)
12-04 21:23:26.144  7615  7632 I BANC    : ETAPE taches : defilement : figeage max 31 ms (duree 16188 ms)
12-04 21:23:27.705  7615  7632 I BANC    : ETAPE retour a Personnes : figeage max 98 ms (duree 1561 ms)
12-04 21:23:29.357  7615  7632 I BANC    : ETAPE ouvrir une fiche : figeage max 197 ms (duree 1651 ms)
12-04 21:23:29.406  7615  7632 I BANC    : FICHE textes : 9:23 | Fiche | Biographie | Recherches (3) | 1975 –   (vivant présumé) | Né le 30/04/1975 à Strasbourg, Bas-Rhin |   Identité certifiée   |   2/2 renseignés   |   3 recherches   | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | couturière | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | marin | Conjoint(s) | 0 union | ▼ | Enfant(s) | 0 enfant | Sources (0) | Repères généalogiques | 2 repère(s) | Notes | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 21:23:30.943  7615  7632 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 36 ms (duree 1536 ms)
12-04 21:23:34.648  7615  7632 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 108 ms (duree 3706 ms)
12-04 21:23:36.796  7615  7632 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 235 ms (duree 2147 ms)
12-04 21:23:36.826  7615  7632 I BANC    : champs de saisie : 3
12-04 21:23:41.588  7615  7632 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 221 ms (duree 4792 ms)
12-04 21:23:43.162  7615  7632 I BANC    : ETAPE fiche : onglet Biographie : figeage max 92 ms (duree 1573 ms)
12-04 21:23:49.057  7615  7632 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 444 ms (duree 5895 ms)
12-04 21:23:49.132  7615  7632 I BANC    : EVENEMENT textes : 9:23 | Saisie d'un acte | Pour : Naissance de LEGRAND Georges | Rapide | Compléter | Type d'acte | Naissance | Baptême | Mariage | Décès | Sépulture | Commune | Enregistré | Source de l'acte (facultatif) | Choisir une source... | Date (jj/mm/aaaa) | Heure | Personne concernée | Saisie pour : Naissance de LEGRAND Georges | Nom | LEGRAND | Prénoms | Georges | Homonymes : 6 – choisir ou créer | M | F | Père | ROUSSEAU | Pierre | Profession | couturière | Signe | Enregistrer
12-04 21:23:51.243  7615  7632 I BANC    : ETAPE evenement : Mariage : figeage max 248 ms (duree 2111 ms)
12-04 21:23:55.343  7615  7632 I BANC    : ETAPE evenement : Enregistrer : figeage max 349 ms (duree 4101 ms)
12-04 21:23:57.890  7615  7632 I BANC    : ETAPE retour : figeage max 106 ms (duree 2547 ms)
12-04 21:23:59.484  7615  7632 I BANC    : ETAPE fiche : onglet Fiche : figeage max 116 ms (duree 1593 ms)
12-04 21:24:01.727  7615  7632 I BANC    : IDENTITE textes : 9:24 | Modifier la personne | Identité | Nom | LEGRAND | Prénoms | Georges | M | F | Profession | Naissance | Date (JJ/MM/AAAA) | 30/04/1975 | jj/mm/aaaa, aaaa, date républicaine ou jj/mm/aaaa julien | Heure (HH:mm) | hh:mm | Lieu (commune) | Strasbourg, Bas-Rhin | Baptême | Date | Heure | Supprimer | Annuler | Enregistrer
12-04 21:24:03.727  7615  7632 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 214 ms (duree 4244 ms)
12-04 21:24:06.808  7615  7632 I BANC    : ETAPE suppression : Supprimer : figeage max 191 ms (duree 3080 ms)
12-04 21:24:06.829  7615  7632 I BANC    : SUPPRESSION textes : 9:24 | Supprimer ? | Annuler | Supprimer
12-04 21:24:08.956  7615  7673 W BANC    : PILE figeage 1508 ms : haut = TrieIterator.fillPathIfNeeded:44 < TrieIterator.next:74 < PersistentVectorIterator.next:25 < AbstractList$Companion.orderedEquals$kotlin_stdlib:171
12-04 21:24:08.957  7615  7673 W BANC    : PILE app : MainActivityKt.AppEcran$supprimer:648 < MainActivityKt.AppEcran$lambda$165$9:2420 < MainActivityKt.$r8$lambda$W2sZkqXl0cI1Sj6ESa5zHKtcXDg:0 < MainActivityKt$$ExternalSyntheticLambda12.invoke:0 < EcranApplicationKt.EcranApplication$lambda$0$0$90$0$0:1850 < EcranApplicationKt.$r8$lambda$99PP-bx4_MndOysY81mP6QQvgUc:0 < EcranApplicationKt$$ExternalSyntheticLambda81.invoke:0
12-04 21:24:15.474  7615  7632 I BANC    : ETAPE suppression : confirmer : figeage max 1896 ms (duree 8645 ms)
12-04 21:24:20.521  7615  7632 I BANC    : BLOCAGE enregistrement initial : 5047 ms (fini=true)
12-04 21:24:21.521  7615  7632 I BANC    : ETAPE apres suppression : enregistrement : figeage max 1 ms (duree 6047 ms)
12-04 21:24:23.058  7615  7632 I BANC    : ETAPE Saisie : menu : figeage max 53 ms (duree 1537 ms)
12-04 21:24:23.071  7615  7632 I BANC    : SAISIE textes : 9:24 | Rechercher un nom ou un lieu | Aboville (511) | A–Z (5000) | Autres (3252) | ▸ | 1 | ROUSSEAU Pierre | 1943 | Fiche | 2 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 3 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 4 | BERNARD Émile | 1886 – 1927 · 1 enfant | 5 | GIRARD Louise | 1885 – 1957 · 1 enfant | 6 | VINCENT Jean | 1891 – 1922 · 1 enfant | 7 | DURAND Claire | 1887 – 1944 · 1 enfant | 8 | LEFEBVRE Auguste | 1855 – 1928 · 1 enfant | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 21:24:24.644  7615  7632 I BANC    : ETAPE Saisie : acte de mariage : figeage max 377 ms (duree 1574 ms)
12-04 21:24:24.657  7615  7632 I BANC    : ACTE textes : 9:24 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 21:24:40.799  7615  7632 I BANC    : ETAPE acte : defilement : figeage max 1 ms (duree 16142 ms)
12-04 21:24:43.330  7615  7632 I BANC    : ETAPE retour du formulaire : figeage max 3 ms (duree 2531 ms)
12-04 21:24:44.906  7615  7632 I BANC    : ETAPE Saisie : retour au menu : figeage max 5 ms (duree 1576 ms)
12-04 21:24:44.924  7615  7632 W BANC    : Source introuvable
12-04 21:24:46.424  7615  7632 I BANC    : ETAPE Saisie : Source : figeage max 0 ms (duree 1517 ms)
12-04 21:24:46.432  7615  7632 I BANC    : SAISIE-SOURCE textes : 9:24 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 21:24:47.976  7615  7632 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 0 ms (duree 1543 ms)
12-04 21:24:47.979  7615  7632 W BANC    : Personne complete introuvable
12-04 21:24:49.479  7615  7632 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1504 ms)
12-04 21:24:49.490  7615  7632 I BANC    : PERSONNE-COMPLETE textes : 9:24 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 21:24:51.038  7615  7632 I BANC    : ETAPE Sources : menu : figeage max 48 ms (duree 1548 ms)
12-04 21:24:51.042  7615  7632 W BANC    : Nouvelle introuvable
12-04 21:24:52.542  7615  7632 I BANC    : ETAPE Sources : Nouvelle : figeage max 1 ms (duree 1504 ms)
12-04 21:24:52.552  7615  7632 I BANC    : SOURCE textes : 9:24 | Carnet de sources | Rechercher | Nouvelle | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 21:24:57.622  7615  7632 I BANC    : BLOCAGE enregistrement initial : 5070 ms (fini=true)
12-04 21:24:58.158  7615  7632 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-04 21:24:58.204  7615  7632 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-04 21:25:10.558  7615  7632 I BANC    : DONNEES 5000 personnes ecrites
12-04 21:25:10.558  7615  7632 I BANC    : INVENTAIRE[apres preparation test 2] personnes.bin 8647872o t--1796419090s
12-04 21:25:21.302  7615  7632 I BANC    : ETAPE demarrage et deverrouillage : figeage max 782 ms (duree 10628 ms)
12-04 21:25:23.441  7615  7632 I BANC    : BLOCAGE enregistrement initial : 2139 ms (fini=true)
12-04 21:25:24.442  7615  7632 I BANC    : ETAPE fin du chargement : figeage max 54 ms (duree 3139 ms)
12-04 21:25:25.487  7615  7632 I BANC    : ETAPE donnees illisibles : restaurer si present : figeage max 1 ms (duree 1046 ms)
12-04 21:25:25.487  7615  7632 I BANC    : BILAN etape de recuperation exclue : donnees illisibles : restaurer si present = 1 ms
12-04 21:25:27.073  7615  7632 I BANC    : ETAPE Saisie : onglet : figeage max 48 ms (duree 1586 ms)
12-04 21:25:27.086  7615  7632 I BANC    : SAISIE-V0176 textes : 9:25 | Synthèse | Recherches | Stat. | Actualiser le diagnostic | Recherches en cours : 934 | À corriger : 39 saisie(s) d'ancienne version | PETIT Françoise : lieu non conforme | Saint-Pétersbourg, Russie | → Saint-Pétersbourg, Brussieu, 69031, Rhône | Corriger | Fiche | PETIT François : lieu non conforme | GUERIN Louise : lieu non conforme | FRANCOIS Alfred : lieu non conforme | FRANCOIS Claire : lieu non conforme | LEGRAND Jacques : lieu non conforme | DUPONT Marie : lieu non conforme | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 21:25:28.656  7615  7632 I BANC    : ETAPE acte rapide : ouvrir le dialogue : figeage max 172 ms (duree 1570 ms)
12-04 21:25:30.762  7615  7632 I BANC    : ETAPE acte rapide : recherche de la personne : figeage max 82 ms (duree 2106 ms)
12-04 21:25:30.775  7615  7632 I BANC    : CANDIDAT : MARTINEZ Paul – N. 14/12/1858 – D. 30/10/1919
12-04 21:25:32.324  7615  7632 I BANC    : ETAPE acte rapide : choisir un candidat : figeage max 30 ms (duree 1562 ms)
12-04 21:25:32.848  7615  7632 I BANC    : ETAPE acte rapide : date : figeage max 3 ms (duree 524 ms)
12-04 21:25:46.142  7615  7632 I BANC    : ANNULATION-ENREGISTREMENT ok=false message=
12-04 21:25:51.201  7615  7632 I BANC    : BLOCAGE enregistrement initial : 5059 ms (fini=true)
12-04 21:25:54.737  7615  7632 I BANC    : CHRONOLOGIE-KO textes : 9:25 | MARTIN | Aboville (1023) | A–Z (5000) | Autres (1288) | ▸ | 28 | MARTINEZ Paul | 1858 – 1919 · 1 enfant | Fiche | 52 | MARTIN Louis | 1830 – 1887 · 1 enfant | 84 | MARTIN Auguste | 1800 – 1886 · 1 enfant | 94 | 1804 – 1839 · 1 enfant | 164 | MARTIN Jacques | 1775 – 1802 · 1 enfant | 205 | MARTIN Françoise | 1770 – 1810 · 2 enfants | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 21:26:10.597  7615  7632 I BANC    : BLOCAGE enregistrement initial : 5054 ms (fini=true)
12-04 21:26:10.942  7615  7632 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-04 21:26:23.626  7615  7632 I BANC    : DONNEES 5000 personnes ecrites
12-04 21:26:33.968  7615  7632 I BANC    : ETAPE demarrage et deverrouillage : figeage max 689 ms (duree 10210 ms)
12-04 21:26:39.064  7615  7632 I BANC    : BLOCAGE enregistrement initial : 5096 ms (fini=true)
12-04 21:26:40.064  7615  7632 I BANC    : ETAPE fin du chargement : figeage max 56 ms (duree 6096 ms)
12-04 21:26:40.068  7615  7632 W BANC    : onglet introuvable : Personnes
12-04 21:26:41.568  7615  7632 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1504 ms)
12-04 21:26:41.570  7615  7632 W BANC    : onglet introuvable : Journal
12-04 21:26:43.070  7615  7632 I BANC    : ETAPE onglet Journal : figeage max 1 ms (duree 1502 ms)
12-04 21:26:43.073  7615  7632 W BANC    : onglet introuvable : Arbre
12-04 21:26:44.573  7615  7632 I BANC    : ETAPE onglet Arbre : figeage max 1 ms (duree 1503 ms)
12-04 21:26:44.576  7615  7632 W BANC    : onglet introuvable : Outils
12-04 21:26:46.076  7615  7632 I BANC    : ETAPE onglet Outils : figeage max 1 ms (duree 1503 ms)
12-04 21:26:46.079  7615  7632 W BANC    : onglet introuvable : Sources
12-04 21:26:47.579  7615  7632 I BANC    : ETAPE onglet Sources : figeage max 1 ms (duree 1503 ms)
12-04 21:26:47.582  7615  7632 W BANC    : onglet introuvable : Saisie
12-04 21:26:49.082  7615  7632 I BANC    : ETAPE onglet Saisie : figeage max 0 ms (duree 1503 ms)
12-04 21:26:49.085  7615  7632 W BANC    : onglet introuvable : Personnes
12-04 21:26:50.585  7615  7632 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-04 21:26:51.391  7615  7632 W BANC    : liste introuvable
12-04 21:26:52.391  7615  7632 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1806 ms)
12-04 21:26:54.020  7615  7632 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1628 ms)
12-04 21:26:56.553  7615  7632 I BANC    : ETAPE retour : figeage max 1 ms (duree 2533 ms)
12-04 21:26:58.358  7615  7632 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1805 ms)
12-04 21:27:02.933  7615  7632 I BANC    : ETAPE rotation paysage : figeage max 578 ms (duree 4575 ms)
12-04 21:27:04.450  7615  7632 I BANC    : ETAPE onglet Personnes en paysage : figeage max 1 ms (duree 1517 ms)
12-04 21:27:08.639  7615  7632 I BANC    : ETAPE retour portrait : figeage max 320 ms (duree 4189 ms)
12-04 21:27:10.139  7615  7632 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1501 ms)
12-04 21:27:40.774  7615  7632 W BANC    : ecran PIN introuvable
12-04 21:27:42.775  7615  7632 I BANC    : ETAPE saisie du code PIN : figeage max 1 ms (duree 32635 ms)
12-04 21:27:47.795  7615  7632 I BANC    : BLOCAGE enregistrement initial : 5021 ms (fini=true)
12-04 21:27:48.795  7615  7632 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6021 ms)
12-04 21:27:53.812  7615  7632 I BANC    : BLOCAGE enregistrement initial : 5016 ms (fini=true)
12-04 21:27:54.525  7615  7632 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-04T21:27:55" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="349.255" timestamp="2026-12-04T21:27:55" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="172.920" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="72.739">
      <failure>java.lang.AssertionError: l'acte rapide ne figure pas dans la chronologie de la fiche
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$8(BancGrosFichierTest.kt:491)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda18.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:67)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:455)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="103.596" />
  </testsuite>
</testsuites>

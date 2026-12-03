# Rapport banc telephone-moyen
Thu Dec  3 21:29:34 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    470 Dec  3 21:17 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  14565 Dec  3 21:29 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  25172 Dec  3 21:29 /tmp/banc.log
-rw-r--r-- 1 runner runner  13422 Dec  3 21:18 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16550 Dec  3 21:18 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 152809 Dec  3 21:29 /tmp/kotlin-daemon.2026-12-03.21-18-49-579.00.log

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


BUILD FAILED in 11m 19s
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
INFO         | Boot completed in 48181 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.

== logcat BANC
--------- beginning of main
12-03 21:21:50.376  7241  7277 I BANC    : ETAPE recherche : taper un lieu : figeage max 19 ms (duree 1509 ms)
12-03 21:21:51.883  7241  7277 I BANC    : ETAPE recherche : effacer le lieu : figeage max 96 ms (duree 1506 ms)
12-03 21:21:53.492  7241  7277 I BANC    : ETAPE recherche : clavier 2 : figeage max 1 ms (duree 1608 ms)
12-03 21:21:55.044  7241  7277 I BANC    : ETAPE Journal : figeage max 115 ms (duree 1552 ms)
12-03 21:21:55.051  7241  7277 W BANC    : puce introuvable : Stat.
12-03 21:21:56.551  7241  7277 I BANC    : ETAPE Journal : Stat. : figeage max 1 ms (duree 1507 ms)
12-03 21:21:58.117  7241  7277 I BANC    : ETAPE Journal : Synthèse : figeage max 3 ms (duree 1566 ms)
12-03 21:21:59.680  7241  7277 I BANC    : ETAPE Journal : Recherches : figeage max 130 ms (duree 1562 ms)
12-03 21:21:59.691  7241  7277 W BANC    : puce introuvable : Priorités
12-03 21:22:01.191  7241  7277 I BANC    : ETAPE Journal : Priorités : figeage max 1 ms (duree 1512 ms)
12-03 21:22:02.764  7241  7277 I BANC    : ETAPE Journal : Manques : figeage max 248 ms (duree 1572 ms)
12-03 21:22:04.334  7241  7277 I BANC    : ETAPE Journal : Toutes : figeage max 90 ms (duree 1570 ms)
12-03 21:22:05.900  7241  7277 I BANC    : ETAPE Journal : puce Taches : figeage max 446 ms (duree 1566 ms)
12-03 21:22:05.978  7241  7277 W BANC    : duree introuvable : 5 min : 9:22 | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | Que faire en 10 minutes ce soir ? | 5 min | 10 min | 20 min | 30 min | 60 min | Toutes les tâches : 5484 | + Nouvelle tâche | Toutes (5484) | À faire (5484) | En cours (0) | 1 | Rechercher l'acte de mariage de LEGRAND Georges | LEGRAND Georges · À faire · priorité normale | Rechercher le conjoint de LEGRAND Georges | Rechercher les enfants de LEGRAND Georges | 6.2.1 | Rechercher l'acte de mariage de GARCIA Charles | GARCIA Charles · À faire · priorité normale | Rechercher le conjoint de GARCIA Charles | Rechercher les enfants de GARCIA Charles | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 21:22:07.478  7241  7277 I BANC    : ETAPE taches minutees : 5 min : figeage max 1 ms (duree 1577 ms)
12-03 21:22:09.053  7241  7277 I BANC    : ETAPE taches minutees : 10 min : figeage max 18 ms (duree 1575 ms)
12-03 21:22:10.613  7241  7277 I BANC    : ETAPE taches minutees : 20 min : figeage max 52 ms (duree 1560 ms)
12-03 21:22:12.192  7241  7277 I BANC    : ETAPE taches minutees : 30 min : figeage max 47 ms (duree 1579 ms)
12-03 21:22:13.766  7241  7277 I BANC    : ETAPE taches minutees : 60 min : figeage max 10 ms (duree 1574 ms)
12-03 21:22:15.333  7241  7277 I BANC    : ETAPE taches minutees : 10 min : figeage max 4 ms (duree 1567 ms)
12-03 21:22:31.526  7241  7277 I BANC    : ETAPE taches : defilement : figeage max 54 ms (duree 16193 ms)
12-03 21:22:33.092  7241  7277 I BANC    : ETAPE retour a Personnes : figeage max 114 ms (duree 1565 ms)
12-03 21:22:34.750  7241  7277 I BANC    : ETAPE ouvrir une fiche : figeage max 173 ms (duree 1658 ms)
12-03 21:22:34.799  7241  7277 I BANC    : FICHE textes : 9:22 | Fiche | Biographie | Recherches (3) | 1975 –   (vivant présumé) | Né le 30/04/1975 à Strasbourg, Bas-Rhin |   Identité certifiée   |   2/2 renseignés   |   3 recherches   | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | couturière | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | marin | Conjoint(s) | 0 union | ▼ | Enfant(s) | 0 enfant | Sources (0) | Repères généalogiques | 2 repère(s) | Notes | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 21:22:36.378  7241  7277 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 218 ms (duree 1578 ms)
12-03 21:22:45.263  7241  7277 W BANC    : bouton Ajouter un enfant introuvable
12-03 21:22:46.763  7241  7277 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 89 ms (duree 10386 ms)
12-03 21:22:46.768  7241  7277 W BANC    : Saisir un enfant introuvable
12-03 21:22:48.268  7241  7277 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 1 ms (duree 1505 ms)
12-03 21:22:48.272  7241  7277 I BANC    : champs de saisie : 0
12-03 21:22:48.293  7241  7277 W BANC    : Enregistrer introuvable : 9:22 | Fiche | Biographie | Recherches (3) | 1975 –   (vivant présumé) | Né le 30/04/1975 à Strasbourg, Bas-Rhin |   Identité certifiée   |   2/2 renseignés   |   3 recherches   | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | couturière | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | marin | Conjoint(s) | 0 union | ▼ | Enfant(s) | 0 enfant | Aucun enfant renseigné. | Ajouter un enfant | Sources (0) | Repères généalogiques | 2 repère(s) | Notes | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 21:22:52.293  7241  7277 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 1 ms (duree 4025 ms)
12-03 21:22:53.880  7241  7277 I BANC    : ETAPE fiche : onglet Biographie : figeage max 77 ms (duree 1586 ms)
12-03 21:22:59.825  7241  7277 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 474 ms (duree 5946 ms)
12-03 21:22:59.918  7241  7277 I BANC    : EVENEMENT textes : Saisie d'un acte | Pour : Naissance de LEGRAND Georges | Rapide | Compléter | Type d'acte | Naissance | Baptême | Mariage | Décès | Sépulture | Commune | Enregistré | Source de l'acte (facultatif) | Choisir une source... | Date (jj/mm/aaaa) | Heure | Personne concernée | Saisie pour : Naissance de LEGRAND Georges | Nom | LEGRAND | Prénoms | Georges | Homonymes : 6 – choisir ou créer | M | F | Père | ROUSSEAU | Pierre | Profession | couturière | Signe | Âge | Situation | Domicile | Enregistrer | 9:22
12-03 21:23:02.169  7241  7277 I BANC    : ETAPE evenement : Mariage : figeage max 290 ms (duree 2250 ms)
12-03 21:23:06.245  7241  7277 I BANC    : ETAPE evenement : Enregistrer : figeage max 273 ms (duree 4076 ms)
12-03 21:23:08.785  7241  7277 I BANC    : ETAPE retour : figeage max 157 ms (duree 2540 ms)
12-03 21:23:10.350  7241  7277 I BANC    : ETAPE fiche : onglet Fiche : figeage max 95 ms (duree 1564 ms)
12-03 21:23:12.641  7241  7277 I BANC    : IDENTITE textes : Modifier la personne | Identité | Nom | LEGRAND | Prénoms | Georges | M | F | Profession | Naissance | Date (JJ/MM/AAAA) | 30/04/1975 | jj/mm/aaaa, aaaa, date républicaine ou jj/mm/aaaa julien | Heure (HH:mm) | hh:mm | Lieu (commune) | Strasbourg, Bas-Rhin | Baptême | Date | Heure | Lieu | Supprimer | Annuler | Enregistrer | 9:23
12-03 21:23:14.641  7241  7277 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 176 ms (duree 4291 ms)
12-03 21:23:17.717  7241  7277 I BANC    : ETAPE suppression : Supprimer : figeage max 351 ms (duree 3075 ms)
12-03 21:23:17.742  7241  7277 I BANC    : SUPPRESSION textes : 9:23 | Supprimer ? | Annuler | Supprimer
12-03 21:23:19.887  7241  7297 W BANC    : PILE figeage 1508 ms : haut = TrieIterator.fillPathIfNeeded:44 < TrieIterator.next:74 < PersistentVectorIterator.next:25 < AbstractList$Companion.orderedEquals$kotlin_stdlib:172
12-03 21:23:19.888  7241  7297 W BANC    : PILE app : MainActivityKt.AppEcran$supprimer:648 < MainActivityKt.AppEcran$lambda$165$9:2420 < MainActivityKt.$r8$lambda$W2sZkqXl0cI1Sj6ESa5zHKtcXDg:0 < MainActivityKt$$ExternalSyntheticLambda12.invoke:0 < EcranApplicationKt.EcranApplication$lambda$0$0$90$0$0:1850 < EcranApplicationKt.$r8$lambda$99PP-bx4_MndOysY81mP6QQvgUc:0 < EcranApplicationKt$$ExternalSyntheticLambda81.invoke:0
12-03 21:23:26.381  7241  7277 I BANC    : ETAPE suppression : confirmer : figeage max 2078 ms (duree 8638 ms)
12-03 21:23:31.446  7241  7277 I BANC    : BLOCAGE enregistrement initial : 5065 ms (fini=true)
12-03 21:23:32.446  7241  7277 I BANC    : ETAPE apres suppression : enregistrement : figeage max 1 ms (duree 6065 ms)
12-03 21:23:34.009  7241  7277 I BANC    : ETAPE Saisie : menu : figeage max 59 ms (duree 1562 ms)
12-03 21:23:34.019  7241  7277 I BANC    : SAISIE textes : 9:23 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 21:23:35.567  7241  7277 I BANC    : ETAPE Saisie : acte de mariage : figeage max 335 ms (duree 1547 ms)
12-03 21:23:35.577  7241  7277 I BANC    : ACTE textes : 9:23 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 21:23:51.749  7241  7277 I BANC    : ETAPE acte : defilement : figeage max 25 ms (duree 16171 ms)
12-03 21:23:54.291  7241  7277 I BANC    : ETAPE retour du formulaire : figeage max 14 ms (duree 2542 ms)
12-03 21:23:55.864  7241  7277 I BANC    : ETAPE Saisie : retour au menu : figeage max 1 ms (duree 1574 ms)
12-03 21:23:55.894  7241  7277 W BANC    : Source introuvable
12-03 21:23:57.394  7241  7277 I BANC    : ETAPE Saisie : Source : figeage max 1 ms (duree 1530 ms)
12-03 21:23:57.407  7241  7277 I BANC    : SAISIE-SOURCE textes : 9:23 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 21:23:58.966  7241  7277 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 7 ms (duree 1559 ms)
12-03 21:23:58.969  7241  7277 W BANC    : Personne complete introuvable
12-03 21:24:00.469  7241  7277 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1503 ms)
12-03 21:24:00.611  7241  7277 I BANC    : PERSONNE-COMPLETE textes : 9:24 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 21:24:02.188  7241  7277 I BANC    : ETAPE Sources : menu : figeage max 39 ms (duree 1577 ms)
12-03 21:24:02.193  7241  7277 W BANC    : Nouvelle introuvable
12-03 21:24:03.693  7241  7277 I BANC    : ETAPE Sources : Nouvelle : figeage max 1 ms (duree 1505 ms)
12-03 21:24:03.706  7241  7277 I BANC    : SOURCE textes : 9:24 | Carnet de sources | Rechercher | Nouvelle | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 21:24:08.809  7241  7277 I BANC    : BLOCAGE enregistrement initial : 5103 ms (fini=true)
12-03 21:24:09.581  7241  7277 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-03 21:24:09.592  7241  7277 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2274 dpi 440
12-03 21:24:22.803  7241  7277 I BANC    : DONNEES 5000 personnes ecrites
12-03 21:24:33.608  7241  7277 I BANC    : ETAPE demarrage et deverrouillage : figeage max 819 ms (duree 10644 ms)
12-03 21:24:38.623  7241  7277 I BANC    : BLOCAGE enregistrement initial : 5014 ms (fini=true)
12-03 21:24:39.623  7241  7277 I BANC    : ETAPE fin du chargement : figeage max 55 ms (duree 6014 ms)
12-03 21:24:39.626  7241  7277 I BANC    : DONNEES-ILLISIBLES : restauration de la copie .bak
12-03 21:27:46.720  7241  7277 I BANC    : BLOCAGE enregistrement initial : 5061 ms (fini=true)
12-03 21:27:47.550  7241  7277 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2274 dpi 440
12-03 21:27:59.953  7241  7277 I BANC    : DONNEES 5000 personnes ecrites
12-03 21:28:11.080  7241  7277 I BANC    : ETAPE demarrage et deverrouillage : figeage max 779 ms (duree 10977 ms)
12-03 21:28:16.121  7241  7277 I BANC    : BLOCAGE enregistrement initial : 5041 ms (fini=true)
12-03 21:28:17.121  7241  7277 I BANC    : ETAPE fin du chargement : figeage max 56 ms (duree 6041 ms)
12-03 21:28:17.124  7241  7277 W BANC    : onglet introuvable : Personnes
12-03 21:28:18.625  7241  7277 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-03 21:28:18.627  7241  7277 W BANC    : onglet introuvable : Journal
12-03 21:28:20.127  7241  7277 I BANC    : ETAPE onglet Journal : figeage max 0 ms (duree 1503 ms)
12-03 21:28:20.131  7241  7277 W BANC    : onglet introuvable : Arbre
12-03 21:28:21.631  7241  7277 I BANC    : ETAPE onglet Arbre : figeage max 1 ms (duree 1503 ms)
12-03 21:28:21.634  7241  7277 W BANC    : onglet introuvable : Outils
12-03 21:28:23.134  7241  7277 I BANC    : ETAPE onglet Outils : figeage max 1 ms (duree 1504 ms)
12-03 21:28:23.137  7241  7277 W BANC    : onglet introuvable : Sources
12-03 21:28:24.637  7241  7277 I BANC    : ETAPE onglet Sources : figeage max 1 ms (duree 1502 ms)
12-03 21:28:24.640  7241  7277 W BANC    : onglet introuvable : Saisie
12-03 21:28:26.140  7241  7277 I BANC    : ETAPE onglet Saisie : figeage max 1 ms (duree 1503 ms)
12-03 21:28:26.143  7241  7277 W BANC    : onglet introuvable : Personnes
12-03 21:28:27.644  7241  7277 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-03 21:28:28.449  7241  7277 W BANC    : liste introuvable
12-03 21:28:29.449  7241  7277 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1806 ms)
12-03 21:28:31.099  7241  7277 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1650 ms)
12-03 21:28:33.643  7241  7277 I BANC    : ETAPE retour : figeage max 1 ms (duree 2543 ms)
12-03 21:28:35.448  7241  7277 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1806 ms)
12-03 21:28:38.658  7241  7277 I BANC    : ETAPE rotation paysage : figeage max 344 ms (duree 3209 ms)
12-03 21:28:40.176  7241  7277 I BANC    : ETAPE onglet Personnes en paysage : figeage max 1 ms (duree 1519 ms)
12-03 21:28:43.316  7241  7277 I BANC    : ETAPE retour portrait : figeage max 399 ms (duree 3139 ms)
12-03 21:28:44.816  7241  7277 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1500 ms)
12-03 21:29:15.495  7241  7277 W BANC    : ecran PIN introuvable
12-03 21:29:17.495  7241  7277 I BANC    : ETAPE saisie du code PIN : figeage max 1 ms (duree 32678 ms)
12-03 21:29:22.549  7241  7277 I BANC    : BLOCAGE enregistrement initial : 5055 ms (fini=true)
12-03 21:29:23.550  7241  7277 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6055 ms)
12-03 21:29:28.594  7241  7277 I BANC    : BLOCAGE enregistrement initial : 5044 ms (fini=true)
12-03 21:29:29.431  7241  7277 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-03T21:29:29" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="497.497" timestamp="2026-12-03T21:29:29" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="177.632" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="217.942">
      <failure>java.lang.AssertionError: retour a l'ecran d'accueil apres restauration impossible
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$2(BancGrosFichierTest.kt:391)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda13.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:66)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:374)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="101.923" />
  </testsuite>
</testsuites>

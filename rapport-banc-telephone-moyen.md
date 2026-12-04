# Rapport banc telephone-moyen
Fri Dec  4 10:12:33 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    468 Dec  4 10:04 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  14744 Dec  4 10:12 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  25171 Dec  4 10:12 /tmp/banc.log
-rw-r--r-- 1 runner runner  13525 Dec  4 10:04 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16550 Dec  4 10:04 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 153023 Dec  4 10:12 /tmp/kotlin-daemon.2026-12-04.10-05-12-181.00.log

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


BUILD FAILED in 7m 44s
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
INFO         | Setting display: 0 configuration to: 1080x2340, dpi: 440x440 
INFO         | setDisplayActiveConfig: id:0, 1080x2340
INFO         | emulatorSetupEnvironment: Environment scene is not required
USER_INFO    | Emulator is performing a full startup. This may take upto two minutes, or more.
WARNING      | Failed to process .ini file /home/runner/.android/emu-update-last-check.ini for reading.
WARNING      | Failed to process .ini file /home/runner/.android/emu-update-last-check.ini for reading.
INFO         | Boot completed in 43113 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.
ERROR        | bad color buffer handle 61

== logcat BANC
--------- beginning of main
12-04 10:06:57.798  6907  6922 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-04 10:07:06.445  6907  6922 I BANC    : DONNEES 5000 personnes ecrites
12-04 10:07:17.735  6907  6922 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1077 ms (duree 11105 ms)
12-04 10:07:21.215  6907  6922 I BANC    : BLOCAGE enregistrement initial : 3479 ms (fini=true)
12-04 10:07:22.215  6907  6922 I BANC    : ETAPE fin du chargement : figeage max 102 ms (duree 4479 ms)
12-04 10:07:23.767  6907  6922 I BANC    : ETAPE onglet Personnes : figeage max 463 ms (duree 1552 ms)
12-04 10:07:25.357  6907  6922 I BANC    : ETAPE recherche : clic dans le champ : figeage max 64 ms (duree 1590 ms)
12-04 10:07:29.020  6907  6922 I BANC    : ETAPE recherche : taper un nom : figeage max 149 ms (duree 3662 ms)
12-04 10:07:31.137  6907  6922 I BANC    : ETAPE recherche : effacer : figeage max 89 ms (duree 2117 ms)
12-04 10:07:33.362  6907  6922 I BANC    : ETAPE recherche : clavier : figeage max 5 ms (duree 2225 ms)
12-04 10:07:34.876  6907  6922 I BANC    : ETAPE recherche : taper un lieu : figeage max 1 ms (duree 1514 ms)
12-04 10:07:36.384  6907  6922 I BANC    : ETAPE recherche : effacer le lieu : figeage max 57 ms (duree 1508 ms)
12-04 10:07:38.000  6907  6922 I BANC    : ETAPE recherche : clavier 2 : figeage max 1 ms (duree 1616 ms)
12-04 10:07:39.564  6907  6922 I BANC    : ETAPE Journal : figeage max 39 ms (duree 1563 ms)
12-04 10:07:39.579  6907  6922 W BANC    : puce introuvable : Stat.
12-04 10:07:41.079  6907  6922 I BANC    : ETAPE Journal : Stat. : figeage max 0 ms (duree 1515 ms)
12-04 10:07:42.636  6907  6922 I BANC    : ETAPE Journal : Synthèse : figeage max 9 ms (duree 1557 ms)
12-04 10:07:44.199  6907  6922 I BANC    : ETAPE Journal : Recherches : figeage max 108 ms (duree 1563 ms)
12-04 10:07:44.214  6907  6922 W BANC    : puce introuvable : Priorités
12-04 10:07:45.714  6907  6922 I BANC    : ETAPE Journal : Priorités : figeage max 1 ms (duree 1515 ms)
12-04 10:07:47.295  6907  6922 I BANC    : ETAPE Journal : Manques : figeage max 210 ms (duree 1580 ms)
12-04 10:07:48.852  6907  6922 I BANC    : ETAPE Journal : Toutes : figeage max 62 ms (duree 1557 ms)
12-04 10:07:50.432  6907  6922 I BANC    : ETAPE Journal : puce Taches : figeage max 296 ms (duree 1580 ms)
12-04 10:07:52.004  6907  6922 I BANC    : ETAPE taches minutees : 5 min : figeage max 51 ms (duree 1571 ms)
12-04 10:07:53.572  6907  6922 I BANC    : ETAPE taches minutees : 10 min : figeage max 35 ms (duree 1568 ms)
12-04 10:07:55.114  6907  6922 I BANC    : ETAPE taches minutees : 20 min : figeage max 6 ms (duree 1543 ms)
12-04 10:07:56.669  6907  6922 I BANC    : ETAPE taches minutees : 30 min : figeage max 1 ms (duree 1554 ms)
12-04 10:07:58.243  6907  6922 I BANC    : ETAPE taches minutees : 60 min : figeage max 39 ms (duree 1575 ms)
12-04 10:07:59.806  6907  6922 I BANC    : ETAPE taches minutees : 10 min : figeage max 8 ms (duree 1562 ms)
12-04 10:08:15.991  6907  6922 I BANC    : ETAPE taches : defilement : figeage max 22 ms (duree 16185 ms)
12-04 10:08:17.554  6907  6922 I BANC    : ETAPE retour a Personnes : figeage max 79 ms (duree 1563 ms)
12-04 10:08:19.208  6907  6922 I BANC    : ETAPE ouvrir une fiche : figeage max 89 ms (duree 1654 ms)
12-04 10:08:19.254  6907  6922 I BANC    : FICHE textes : 10:08 | Fiche | Biographie | Recherches (3) | 1975 –   (vivant présumé) | Né le 30/04/1975 à Strasbourg, Bas-Rhin |   Identité certifiée   |   2/2 renseignés   |   3 recherches   | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | couturière | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | marin | Conjoint(s) | 0 union | ▼ | Enfant(s) | 0 enfant | Sources (0) | Repères généalogiques | 2 repère(s) | Notes | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:08:20.819  6907  6922 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 129 ms (duree 1565 ms)
12-04 10:08:24.570  6907  6922 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 72 ms (duree 3750 ms)
12-04 10:08:26.737  6907  6922 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 162 ms (duree 2167 ms)
12-04 10:08:26.791  6907  6922 I BANC    : champs de saisie : 3
12-04 10:08:31.434  6907  6922 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 188 ms (duree 4697 ms)
12-04 10:08:33.024  6907  6922 I BANC    : ETAPE fiche : onglet Biographie : figeage max 85 ms (duree 1590 ms)
12-04 10:08:38.757  6907  6922 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 312 ms (duree 5733 ms)
12-04 10:08:38.838  6907  6922 I BANC    : EVENEMENT textes : Saisie d'un acte | Pour : Naissance de LEGRAND Georges | Rapide | Compléter | Type d'acte | Naissance | Baptême | Mariage | Décès | Sépulture | Commune | Enregistré | Source de l'acte (facultatif) | Choisir une source... | Date (jj/mm/aaaa) | Heure | Personne concernée | Saisie pour : Naissance de LEGRAND Georges | Nom | LEGRAND | Prénoms | Georges | Homonymes : 6 – choisir ou créer | M | F | Père | ROUSSEAU | Pierre | Profession | couturière | Signe | Enregistrer | 10:08
12-04 10:08:40.922  6907  6922 I BANC    : ETAPE evenement : Mariage : figeage max 210 ms (duree 2084 ms)
12-04 10:08:44.983  6907  6922 I BANC    : ETAPE evenement : Enregistrer : figeage max 183 ms (duree 4061 ms)
12-04 10:08:47.508  6907  6922 I BANC    : ETAPE retour : figeage max 104 ms (duree 2525 ms)
12-04 10:08:49.086  6907  6922 I BANC    : ETAPE fiche : onglet Fiche : figeage max 92 ms (duree 1578 ms)
12-04 10:08:51.082  6907  6922 I BANC    : IDENTITE textes : Modifier la personne | Identité | Nom | LEGRAND | Prénoms | Georges | M | F | Profession | Naissance | Date (JJ/MM/AAAA) | 30/04/1975 | jj/mm/aaaa, aaaa, date républicaine ou jj/mm/aaaa julien | Heure (HH:mm) | hh:mm | Lieu (commune) | Strasbourg, Bas-Rhin | Baptême | Date | Heure | Supprimer | Annuler | Enregistrer | 10:08
12-04 10:08:53.082  6907  6922 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 183 ms (duree 3996 ms)
12-04 10:08:56.138  6907  6922 I BANC    : ETAPE suppression : Supprimer : figeage max 134 ms (duree 3056 ms)
12-04 10:08:56.167  6907  6922 I BANC    : SUPPRESSION textes : Supprimer ? | Annuler | Supprimer | 10:08
12-04 10:09:04.800  6907  6922 I BANC    : ETAPE suppression : confirmer : figeage max 1126 ms (duree 8633 ms)
12-04 10:09:09.859  6907  6922 I BANC    : BLOCAGE enregistrement initial : 5059 ms (fini=true)
12-04 10:09:10.859  6907  6922 I BANC    : ETAPE apres suppression : enregistrement : figeage max 1 ms (duree 6059 ms)
12-04 10:09:12.446  6907  6922 I BANC    : ETAPE Saisie : menu : figeage max 39 ms (duree 1587 ms)
12-04 10:09:12.472  6907  6922 I BANC    : SAISIE textes : 10:09 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:09:14.023  6907  6922 I BANC    : ETAPE Saisie : acte de mariage : figeage max 263 ms (duree 1552 ms)
12-04 10:09:14.032  6907  6922 I BANC    : ACTE textes : 10:09 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:09:30.201  6907  6922 I BANC    : ETAPE acte : defilement : figeage max 1 ms (duree 16168 ms)
12-04 10:09:32.742  6907  6922 I BANC    : ETAPE retour du formulaire : figeage max 15 ms (duree 2540 ms)
12-04 10:09:34.306  6907  6922 I BANC    : ETAPE Saisie : retour au menu : figeage max 11 ms (duree 1565 ms)
12-04 10:09:34.329  6907  6922 W BANC    : Source introuvable
12-04 10:09:35.829  6907  6922 I BANC    : ETAPE Saisie : Source : figeage max 1 ms (duree 1522 ms)
12-04 10:09:35.837  6907  6922 I BANC    : SAISIE-SOURCE textes : 10:09 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:09:37.416  6907  6922 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 11 ms (duree 1580 ms)
12-04 10:09:37.430  6907  6922 W BANC    : Personne complete introuvable
12-04 10:09:38.930  6907  6922 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1513 ms)
12-04 10:09:38.938  6907  6922 I BANC    : PERSONNE-COMPLETE textes : 10:09 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:09:40.531  6907  6922 I BANC    : ETAPE Sources : menu : figeage max 45 ms (duree 1593 ms)
12-04 10:09:40.534  6907  6922 W BANC    : Nouvelle introuvable
12-04 10:09:42.034  6907  6922 I BANC    : ETAPE Sources : Nouvelle : figeage max 1 ms (duree 1504 ms)
12-04 10:09:42.061  6907  6922 I BANC    : SOURCE textes : 10:09 | Carnet de sources | Rechercher | Nouvelle | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:09:47.147  6907  6922 I BANC    : BLOCAGE enregistrement initial : 5086 ms (fini=true)
12-04 10:09:47.858  6907  6922 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-04 10:09:47.914  6907  6922 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-04 10:09:57.410  6907  6922 I BANC    : DONNEES 5000 personnes ecrites
12-04 10:09:57.411  6907  6922 I BANC    : INVENTAIRE[apres preparation test 2] personnes.bin 8647872o t--1796378644s
12-04 10:10:07.608  6907  6922 I BANC    : ETAPE demarrage et deverrouillage : figeage max 626 ms (duree 10013 ms)
12-04 10:10:08.558  6907  6922 I BANC    : BLOCAGE enregistrement initial : 949 ms (fini=true)
12-04 10:10:09.558  6907  6922 I BANC    : ETAPE fin du chargement : figeage max 30 ms (duree 1949 ms)
12-04 10:10:10.849  6907  6922 I BANC    : ETAPE donnees illisibles : restaurer si present : figeage max 1 ms (duree 1290 ms)
12-04 10:10:10.849  6907  6922 I BANC    : BILAN etape de recuperation exclue : donnees illisibles : restaurer si present = 1 ms
12-04 10:10:12.419  6907  6922 I BANC    : ETAPE Saisie : onglet : figeage max 13 ms (duree 1569 ms)
12-04 10:10:12.436  6907  6922 I BANC    : SAISIE-V0176 textes : 10:10 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:10:14.027  6907  6922 I BANC    : ETAPE acte rapide : ouvrir le dialogue : figeage max 108 ms (duree 1591 ms)
12-04 10:10:16.134  6907  6922 I BANC    : ETAPE acte rapide : recherche de la personne : figeage max 25 ms (duree 2107 ms)
12-04 10:10:17.719  6907  6922 I BANC    : ETAPE acte rapide : choisir un candidat : figeage max 70 ms (duree 1584 ms)
12-04 10:10:18.228  6907  6922 I BANC    : ETAPE acte rapide : date : figeage max 1 ms (duree 508 ms)
12-04 10:10:31.680  6907  6922 W BANC    : ENREGISTREMENT-KO textes : 10:10 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:10:48.833  6907  6922 I BANC    : BLOCAGE enregistrement initial : 5010 ms (fini=true)
12-04 10:10:49.194  6907  6922 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-04 10:10:59.149  6907  6922 I BANC    : DONNEES 5000 personnes ecrites
12-04 10:11:08.857  6907  6922 I BANC    : ETAPE demarrage et deverrouillage : figeage max 634 ms (duree 9588 ms)
12-04 10:11:13.921  6907  6922 I BANC    : BLOCAGE enregistrement initial : 5064 ms (fini=true)
12-04 10:11:14.921  6907  6922 I BANC    : ETAPE fin du chargement : figeage max 13 ms (duree 6064 ms)
12-04 10:11:14.924  6907  6922 W BANC    : onglet introuvable : Personnes
12-04 10:11:16.424  6907  6922 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-04 10:11:16.427  6907  6922 W BANC    : onglet introuvable : Journal
12-04 10:11:17.927  6907  6922 I BANC    : ETAPE onglet Journal : figeage max 1 ms (duree 1503 ms)
12-04 10:11:17.930  6907  6922 W BANC    : onglet introuvable : Arbre
12-04 10:11:19.430  6907  6922 I BANC    : ETAPE onglet Arbre : figeage max 1 ms (duree 1503 ms)
12-04 10:11:19.433  6907  6922 W BANC    : onglet introuvable : Outils
12-04 10:11:20.933  6907  6922 I BANC    : ETAPE onglet Outils : figeage max 1 ms (duree 1502 ms)
12-04 10:11:20.937  6907  6922 W BANC    : onglet introuvable : Sources
12-04 10:11:22.437  6907  6922 I BANC    : ETAPE onglet Sources : figeage max 1 ms (duree 1504 ms)
12-04 10:11:22.440  6907  6922 W BANC    : onglet introuvable : Saisie
12-04 10:11:23.940  6907  6922 I BANC    : ETAPE onglet Saisie : figeage max 1 ms (duree 1503 ms)
12-04 10:11:23.943  6907  6922 W BANC    : onglet introuvable : Personnes
12-04 10:11:25.443  6907  6922 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-04 10:11:26.250  6907  6922 W BANC    : liste introuvable
12-04 10:11:27.250  6907  6922 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1806 ms)
12-04 10:11:28.873  6907  6922 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1623 ms)
12-04 10:11:31.423  6907  6922 I BANC    : ETAPE retour : figeage max 1 ms (duree 2550 ms)
12-04 10:11:33.228  6907  6922 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1805 ms)
12-04 10:11:36.435  6907  6922 I BANC    : ETAPE rotation paysage : figeage max 369 ms (duree 3206 ms)
12-04 10:11:37.969  6907  6922 I BANC    : ETAPE onglet Personnes en paysage : figeage max 3 ms (duree 1534 ms)
12-04 10:11:42.318  6907  6922 I BANC    : ETAPE retour portrait : figeage max 381 ms (duree 4349 ms)
12-04 10:11:43.819  6907  6922 I BANC    : ETAPE verrouillage : figeage max 0 ms (duree 1501 ms)
12-04 10:12:14.482  6907  6922 W BANC    : ecran PIN introuvable
12-04 10:12:16.483  6907  6922 I BANC    : ETAPE saisie du code PIN : figeage max 1 ms (duree 32664 ms)
12-04 10:12:21.521  6907  6922 I BANC    : BLOCAGE enregistrement initial : 5038 ms (fini=true)
12-04 10:12:22.521  6907  6922 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6038 ms)
12-04 10:12:27.551  6907  6922 I BANC    : BLOCAGE enregistrement initial : 5030 ms (fini=true)
12-04 10:12:28.251  6907  6922 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-04T10:12:28" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="330.357" timestamp="2026-12-04T10:12:28" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="170.137" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="61.253">
      <failure>java.lang.AssertionError: message d'enregistrement de l'evenement absent
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$8(BancGrosFichierTest.kt:467)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda19.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:66)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:452)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="98.967" />
  </testsuite>
</testsuites>

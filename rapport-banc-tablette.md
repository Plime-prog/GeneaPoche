# Rapport banc tablette
Sat Dec  5 10:11:16 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    470 Dec  5 10:02 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  18135 Dec  5 10:11 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  25171 Dec  5 10:11 /tmp/banc.log
-rw-r--r-- 1 runner runner  13790 Dec  5 10:09 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16549 Dec  5 10:02 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 152803 Dec  5 10:11 /tmp/kotlin-daemon.2026-12-05.10-03-05-068.00.log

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


BUILD FAILED in 8m 41s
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
INFO         | Boot completed in 37462 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.
ERROR        | Failed to find ColorBuffer: 290
ERROR        | Failed to bind to texture: invalid color buffer.
ERROR        | Failed to find ColorBuffer: 293
ERROR        | Failed to bind to texture: invalid color buffer.

== logcat BANC
--------- beginning of main
12-05 10:05:00.304  7048  7063 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-05 10:05:09.411  7048  7063 I BANC    : DONNEES 5000 personnes ecrites
12-05 10:05:21.615  7048  7063 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1042 ms (duree 12064 ms)
12-05 10:05:24.141  7048  7063 I BANC    : BLOCAGE enregistrement initial : 2525 ms (fini=true)
12-05 10:05:25.141  7048  7063 I BANC    : ETAPE fin du chargement : figeage max 101 ms (duree 3526 ms)
12-05 10:05:26.727  7048  7063 I BANC    : ETAPE onglet Personnes : figeage max 322 ms (duree 1586 ms)
12-05 10:05:28.305  7048  7063 I BANC    : ETAPE recherche : clic dans le champ : figeage max 60 ms (duree 1577 ms)
12-05 10:05:31.102  7048  7063 I BANC    : ETAPE recherche : taper un nom : figeage max 211 ms (duree 2798 ms)
12-05 10:05:33.215  7048  7063 I BANC    : ETAPE recherche : effacer : figeage max 142 ms (duree 2112 ms)
12-05 10:05:35.384  7048  7063 I BANC    : ETAPE recherche : clavier : figeage max 2 ms (duree 2169 ms)
12-05 10:05:36.899  7048  7063 I BANC    : ETAPE recherche : taper un lieu : figeage max 1 ms (duree 1516 ms)
12-05 10:05:38.405  7048  7063 I BANC    : ETAPE recherche : effacer le lieu : figeage max 20 ms (duree 1506 ms)
12-05 10:05:39.999  7048  7063 I BANC    : ETAPE recherche : clavier 2 : figeage max 1 ms (duree 1594 ms)
12-05 10:05:41.623  7048  7063 I BANC    : ETAPE Journal : figeage max 76 ms (duree 1623 ms)
12-05 10:05:41.637  7048  7063 W BANC    : puce introuvable : Stat.
12-05 10:05:43.137  7048  7063 I BANC    : ETAPE Journal : Stat. : figeage max 1 ms (duree 1514 ms)
12-05 10:05:44.735  7048  7063 I BANC    : ETAPE Journal : Synthèse : figeage max 44 ms (duree 1599 ms)
12-05 10:05:46.311  7048  7063 I BANC    : ETAPE Journal : Recherches : figeage max 74 ms (duree 1575 ms)
12-05 10:05:47.883  7048  7063 I BANC    : ETAPE Journal : Priorités : figeage max 126 ms (duree 1572 ms)
12-05 10:05:49.451  7048  7063 I BANC    : ETAPE Journal : Manques : figeage max 139 ms (duree 1568 ms)
12-05 10:05:51.066  7048  7063 I BANC    : ETAPE Journal : Toutes : figeage max 210 ms (duree 1615 ms)
12-05 10:05:52.628  7048  7063 I BANC    : ETAPE Journal : puce Taches : figeage max 300 ms (duree 1563 ms)
12-05 10:05:54.199  7048  7063 I BANC    : ETAPE taches minutees : 5 min : figeage max 51 ms (duree 1570 ms)
12-05 10:05:55.757  7048  7063 I BANC    : ETAPE taches minutees : 10 min : figeage max 35 ms (duree 1558 ms)
12-05 10:05:57.297  7048  7063 I BANC    : ETAPE taches minutees : 20 min : figeage max 16 ms (duree 1540 ms)
12-05 10:05:58.870  7048  7063 I BANC    : ETAPE taches minutees : 30 min : figeage max 5 ms (duree 1572 ms)
12-05 10:06:00.423  7048  7063 I BANC    : ETAPE taches minutees : 60 min : figeage max 58 ms (duree 1554 ms)
12-05 10:06:02.145  7048  7063 I BANC    : ETAPE taches minutees : 10 min : figeage max 30 ms (duree 1721 ms)
12-05 10:06:18.668  7048  7063 I BANC    : ETAPE taches : defilement : figeage max 66 ms (duree 16522 ms)
12-05 10:06:20.240  7048  7063 I BANC    : ETAPE retour a Personnes : figeage max 80 ms (duree 1572 ms)
12-05 10:06:21.864  7048  7063 I BANC    : ETAPE ouvrir une fiche : figeage max 5 ms (duree 1625 ms)
12-05 10:06:21.902  7048  7063 I BANC    : FICHE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | · | 1 | LEGRAND Georges | 1975 | Fiche | ▾ | 2 | ROUSSEAU Pierre | 1943 · 1 enfant | ⚭ Épouse : ROUSSEL Élisabeth (3) | Enfants (1) | ▸ | 3 | ROUSSEL Élisabeth | 1947 · 1 enfant | 4 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 5 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 6 | ROBERT Auguste | 1919 – 1982 · 2 enfants | 7 | GARCIA Madeleine | 1913 – 1989 · 2 enfants | BERNARD Émile | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 10:06
12-05 10:06:31.990  7048  7063 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 111 ms (duree 10088 ms)
12-05 10:06:40.701  7048  7063 W BANC    : bouton Ajouter un enfant introuvable
12-05 10:06:42.201  7048  7063 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 106 ms (duree 10212 ms)
12-05 10:06:42.206  7048  7063 W BANC    : Saisir un enfant introuvable
12-05 10:06:43.706  7048  7063 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 1 ms (duree 1504 ms)
12-05 10:06:43.719  7048  7063 I BANC    : champs de saisie : 1
12-05 10:06:43.735  7048  7063 W BANC    : Enregistrer introuvable : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | ▸ | 45 | FRANCOIS Henriette | 1829 – 1909 · 1 enfant | Fiche | 46 | ANDRE Marcel | 1826 – 1888 · 1 enfant | 47 | ROUSSEL Pauline | 1828 – 1894 · 1 enfant | 48 | MERCIER Auguste | 1828 – 1921 · 2 enfants | 50 | BERNARD André | 1833 – 1909 · 1 enfant | 51 | GIRARD Suzanne | 1829 – 1895 · 1 enfant | 52 | MARTIN Louis | 1830 – 1887 · 1 enfant | 53 | VINCENT Odette | 1834 – 1915 · 1 enfant | 54 | FOURNIER François | 1828 – 1867 · 1 enfant | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 10:06
12-05 10:06:47.735  7048  7063 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 1 ms (duree 4030 ms)
12-05 10:06:49.239  7048  7063 I BANC    : ETAPE fiche : onglet Biographie : figeage max 1 ms (duree 1504 ms)
12-05 10:06:57.953  7048  7063 W BANC    : bouton Ajouter un evenement introuvable
12-05 10:06:59.453  7048  7063 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 107 ms (duree 10213 ms)
12-05 10:06:59.465  7048  7063 I BANC    : EVENEMENT textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | ▸ | 63 | NICOLAS Claire | 1830 – 1895 · 1 enfant | Fiche | 64 | DURAND Marcel | 1802 – 1851 · 1 enfant | 65 | MERCIER Henriette | 1803 – 1863 · 1 enfant | 66 | ANDRE Marcel | 1799 – 1860 · 1 enfant | 67 | VINCENT Marguerite | 1801 – 1854 · 1 enfant | 68 | BERTRAND Alfred | 1805 – 1853 · 1 enfant | 69 | NICOLAS Anne | 1801 – 1858 · 1 enfant | 70 | PERRIN François | 1805 – 1863 · 1 enfant | 71 | FAURE Marie | 1802 – 1879 · 1 enfant | 72 | PETIT Marcel | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 10:06
12-05 10:06:59.476  7048  7063 W BANC    : puce Mariage introuvable
12-05 10:07:00.976  7048  7063 I BANC    : ETAPE evenement : Mariage : figeage max 1 ms (duree 1512 ms)
12-05 10:07:09.829  7048  7063 W BANC    : Enregistrer introuvable
12-05 10:07:13.829  7048  7063 I BANC    : ETAPE evenement : Enregistrer : figeage max 97 ms (duree 12852 ms)
12-05 10:07:16.357  7048  7063 I BANC    : ETAPE retour : figeage max 277 ms (duree 2528 ms)
12-05 10:07:16.361  7048  7063 W BANC    : ETAPE fiche : onglet Fiche : exception androidx.test.uiautomator.StaleObjectException
12-05 10:07:17.861  7048  7063 I BANC    : ETAPE fiche : onglet Fiche : figeage max 1 ms (duree 1505 ms)
12-05 10:07:19.710  7048  7063 I BANC    : IDENTITE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 10:07
12-05 10:07:21.711  7048  7063 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 155 ms (duree 3849 ms)
12-05 10:07:21.744  7048  7063 W BANC    : bouton Supprimer introuvable
12-05 10:07:24.744  7048  7063 I BANC    : ETAPE suppression : Supprimer : figeage max 1 ms (duree 3034 ms)
12-05 10:07:24.761  7048  7063 I BANC    : SUPPRESSION textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 10:07 | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer
12-05 10:07:24.763  7048  7063 W BANC    : confirmation introuvable
12-05 10:07:32.763  7048  7063 I BANC    : ETAPE suppression : confirmer : figeage max 24 ms (duree 8003 ms)
12-05 10:07:37.840  7048  7063 I BANC    : BLOCAGE enregistrement initial : 5076 ms (fini=true)
12-05 10:07:38.840  7048  7063 I BANC    : ETAPE apres suppression : enregistrement : figeage max 1 ms (duree 6076 ms)
12-05 10:07:40.344  7048  7063 I BANC    : ETAPE Saisie : menu : figeage max 1 ms (duree 1505 ms)
12-05 10:07:40.552  7048  7063 I BANC    : SAISIE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 10:07 | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer
12-05 10:07:40.555  7048  7063 W BANC    : M · Mariage introuvable
12-05 10:07:42.055  7048  7063 I BANC    : ETAPE Saisie : acte de mariage : figeage max 1 ms (duree 1502 ms)
12-05 10:07:42.068  7048  7063 I BANC    : ACTE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 10:07 | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer
12-05 10:07:43.071  7048  7063 I BANC    : ETAPE acte : defilement : figeage max 1 ms (duree 1003 ms)
12-05 10:07:45.601  7048  7063 I BANC    : ETAPE retour du formulaire : figeage max 54 ms (duree 2529 ms)
12-05 10:07:47.177  7048  7063 I BANC    : ETAPE Saisie : retour au menu : figeage max 47 ms (duree 1576 ms)
12-05 10:07:47.189  7048  7063 W BANC    : Source introuvable
12-05 10:07:48.689  7048  7063 I BANC    : ETAPE Saisie : Source : figeage max 1 ms (duree 1512 ms)
12-05 10:07:48.701  7048  7063 I BANC    : SAISIE-SOURCE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie | 10:07
12-05 10:07:50.265  7048  7063 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 8 ms (duree 1563 ms)
12-05 10:07:50.270  7048  7063 W BANC    : Personne complete introuvable
12-05 10:07:51.770  7048  7063 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1504 ms)
12-05 10:07:51.780  7048  7063 I BANC    : PERSONNE-COMPLETE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie | 10:07
12-05 10:07:53.344  7048  7063 I BANC    : ETAPE Sources : menu : figeage max 49 ms (duree 1564 ms)
12-05 10:07:54.899  7048  7063 I BANC    : ETAPE Sources : Nouvelle : figeage max 18 ms (duree 1555 ms)
12-05 10:07:54.906  7048  7063 I BANC    : SOURCE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Carnet de sources | Rechercher | Nouvelle | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 10:07
12-05 10:07:59.938  7048  7063 I BANC    : BLOCAGE enregistrement initial : 5032 ms (fini=true)
12-05 10:08:00.393  7048  7063 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-05 10:08:00.407  7048  7063 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-05 10:08:10.146  7048  7063 I BANC    : DONNEES 5000 personnes ecrites
12-05 10:08:10.146  7048  7063 I BANC    : INVENTAIRE[apres preparation test 2] personnes.bin 8647872o t--1796464912s
12-05 10:08:20.452  7048  7063 I BANC    : ETAPE demarrage et deverrouillage : figeage max 643 ms (duree 10198 ms)
12-05 10:08:21.387  7048  7063 I BANC    : BLOCAGE enregistrement initial : 936 ms (fini=true)
12-05 10:08:22.387  7048  7063 I BANC    : ETAPE fin du chargement : figeage max 90 ms (duree 1936 ms)
12-05 10:08:23.392  7048  7063 I BANC    : ETAPE donnees illisibles : restaurer si present : figeage max 1 ms (duree 1004 ms)
12-05 10:08:23.392  7048  7063 I BANC    : BILAN etape de recuperation exclue : donnees illisibles : restaurer si present = 1 ms
12-05 10:08:24.926  7048  7063 I BANC    : ETAPE Saisie : onglet : figeage max 1 ms (duree 1534 ms)
12-05 10:08:24.933  7048  7063 I BANC    : SAISIE-V0176 textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Synthèse | Recherches | Stat. | Actualiser le diagnostic | Recherches en cours : 0 | Aucune personne pour le moment. | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 10:08
12-05 10:08:26.496  7048  7063 I BANC    : ETAPE acte rapide : ouvrir le dialogue : figeage max 156 ms (duree 1563 ms)
12-05 10:08:28.600  7048  7063 I BANC    : ETAPE acte rapide : recherche de la personne : figeage max 31 ms (duree 2104 ms)
12-05 10:08:28.616  7048  7063 I BANC    : CANDIDAT : MARTINEZ Paul – N. 14/12/1858 – D. 30/10/1919
12-05 10:08:30.185  7048  7063 I BANC    : ETAPE acte rapide : choisir un candidat : figeage max 59 ms (duree 1585 ms)
12-05 10:08:30.700  7048  7063 I BANC    : ETAPE acte rapide : date : figeage max 24 ms (duree 516 ms)
12-05 10:08:44.028  7048  7063 I BANC    : ANNULATION-ENREGISTREMENT ok=false message=
12-05 10:08:49.127  7048  7063 I BANC    : BLOCAGE enregistrement initial : 5098 ms (fini=true)
12-05 10:09:00.034  7048  7063 I BANC    : ACTE-RAPIDE-VERIFIE-DANS-FICHE
12-05 10:09:00.535  7048  7063 I BANC    : ETAPE acte rapide : enregistrer : figeage max 227 ms (duree 29834 ms)
12-05 10:09:03.774  7048  7063 I BANC    : ETAPE retour a la Saisie : figeage max 103 ms (duree 3240 ms)
12-05 10:09:05.352  7048  7063 I BANC    : ETAPE acte naissance : ouvrir le formulaire : figeage max 224 ms (duree 1577 ms)
12-05 10:09:05.363  7048  7063 I BANC    : ACTE champs de saisie : 0
12-05 10:09:05.863  7048  7063 I BANC    : ETAPE acte naissance : remplir le formulaire : figeage max 1 ms (duree 510 ms)
12-05 10:09:16.532  7048  7063 I BANC    : ETAPE acte naissance : enregistrer : figeage max 1 ms (duree 10670 ms)
12-05 10:09:21.537  7048  7063 I BANC    : BLOCAGE enregistrement initial : 5004 ms (fini=true)
12-05 10:09:23.037  7048  7063 I BANC    : ETAPE acte naissance : enregistrement en arriere-plan : figeage max 1 ms (duree 6504 ms)
12-05 10:09:29.145  7048  7063 I BANC    : BLOCAGE enregistrement initial : 5018 ms (fini=true)
12-05 10:09:30.349  7048  7063 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-05 10:09:40.339  7048  7063 I BANC    : DONNEES 5000 personnes ecrites
12-05 10:09:50.519  7048  7063 I BANC    : ETAPE demarrage et deverrouillage : figeage max 568 ms (duree 10085 ms)
12-05 10:09:55.570  7048  7063 I BANC    : BLOCAGE enregistrement initial : 5050 ms (fini=true)
12-05 10:09:56.570  7048  7063 I BANC    : ETAPE fin du chargement : figeage max 33 ms (duree 6051 ms)
12-05 10:09:56.573  7048  7063 W BANC    : onglet introuvable : Personnes
12-05 10:09:58.073  7048  7063 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-05 10:09:58.077  7048  7063 W BANC    : onglet introuvable : Journal
12-05 10:09:59.577  7048  7063 I BANC    : ETAPE onglet Journal : figeage max 0 ms (duree 1503 ms)
12-05 10:09:59.581  7048  7063 W BANC    : onglet introuvable : Arbre
12-05 10:10:01.081  7048  7063 I BANC    : ETAPE onglet Arbre : figeage max 1 ms (duree 1504 ms)
12-05 10:10:01.085  7048  7063 W BANC    : onglet introuvable : Outils
12-05 10:10:02.586  7048  7063 I BANC    : ETAPE onglet Outils : figeage max 1 ms (duree 1505 ms)
12-05 10:10:02.590  7048  7063 W BANC    : onglet introuvable : Sources
12-05 10:10:04.090  7048  7063 I BANC    : ETAPE onglet Sources : figeage max 1 ms (duree 1504 ms)
12-05 10:10:04.093  7048  7063 W BANC    : onglet introuvable : Saisie
12-05 10:10:05.593  7048  7063 I BANC    : ETAPE onglet Saisie : figeage max 1 ms (duree 1503 ms)
12-05 10:10:05.596  7048  7063 W BANC    : onglet introuvable : Personnes
12-05 10:10:07.096  7048  7063 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-05 10:10:07.903  7048  7063 W BANC    : liste introuvable
12-05 10:10:08.904  7048  7063 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1808 ms)
12-05 10:10:10.531  7048  7063 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1627 ms)
12-05 10:10:13.067  7048  7063 I BANC    : ETAPE retour : figeage max 1 ms (duree 2535 ms)
12-05 10:10:14.873  7048  7063 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1806 ms)
12-05 10:10:19.581  7048  7063 I BANC    : ETAPE rotation paysage : figeage max 406 ms (duree 4708 ms)
12-05 10:10:21.101  7048  7063 I BANC    : ETAPE onglet Personnes en paysage : figeage max 1 ms (duree 1520 ms)
12-05 10:10:25.623  7048  7063 I BANC    : ETAPE retour portrait : figeage max 438 ms (duree 4521 ms)
12-05 10:10:27.123  7048  7063 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1501 ms)
12-05 10:10:57.748  7048  7063 W BANC    : ecran PIN introuvable
12-05 10:10:59.748  7048  7063 I BANC    : ETAPE saisie du code PIN : figeage max 6 ms (duree 32624 ms)
12-05 10:11:04.829  7048  7063 I BANC    : BLOCAGE enregistrement initial : 5081 ms (fini=true)
12-05 10:11:05.829  7048  7063 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6081 ms)
12-05 10:11:10.894  7048  7063 I BANC    : BLOCAGE enregistrement initial : 5066 ms (fini=true)
12-05 10:11:11.809  7048  7063 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-05T10:11:12" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="371.640" timestamp="2026-12-05T10:11:12" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="180.231" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="89.928">
      <failure>java.lang.AssertionError: champ de recherche introuvable
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$14(BancGrosFichierTest.kt:544)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda5.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:67)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:541)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="101.481" />
  </testsuite>
</testsuites>

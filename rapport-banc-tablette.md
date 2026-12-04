# Rapport banc tablette
Fri Dec  4 09:20:41 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    468 Dec  4 09:12 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  19798 Dec  4 09:20 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  25170 Dec  4 09:20 /tmp/banc.log
-rw-r--r-- 1 runner runner  13679 Dec  4 09:18 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16549 Dec  4 09:12 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 153015 Dec  4 09:20 /tmp/kotlin-daemon.2026-12-04.09-12-54-402.00.log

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


BUILD FAILED in 8m 9s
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
INFO         | Setting display: 0 configuration to: 2560x1800, dpi: 320x320 
INFO         | setDisplayActiveConfig: id:0, 2560x1800
INFO         | emulatorSetupEnvironment: Environment scene is not required
USER_INFO    | Emulator is performing a full startup. This may take upto two minutes, or more.
WARNING      | Failed to process .ini file /home/runner/.android/emu-update-last-check.ini for reading.
WARNING      | Failed to process .ini file /home/runner/.android/emu-update-last-check.ini for reading.
INFO         | Boot completed in 42951 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.
ERROR        | Failed to find ColorBuffer: 269
ERROR        | Failed to bind to texture: invalid color buffer.

== logcat BANC
--------- beginning of main
12-04 09:14:51.480  6864  6879 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-04 09:15:00.815  6864  6879 I BANC    : DONNEES 5000 personnes ecrites
12-04 09:15:12.407  6864  6879 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1287 ms (duree 11436 ms)
12-04 09:15:16.226  6864  6879 I BANC    : BLOCAGE enregistrement initial : 3812 ms (fini=true)
12-04 09:15:17.227  6864  6879 I BANC    : ETAPE fin du chargement : figeage max 119 ms (duree 4812 ms)
12-04 09:15:18.814  6864  6879 I BANC    : ETAPE onglet Personnes : figeage max 176 ms (duree 1587 ms)
12-04 09:15:18.872  6864  6879 W BANC    : champ de recherche introuvable : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:15 | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | · | 1 | LEGRAND Georges | 1975 | Fiche | ▸ | 2 | ROUSSEAU Pierre | 1943 · 1 enfant | 3 | ROUSSEL Élisabeth | 1947 · 1 enfant | 4 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 5 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 6 | ROBERT Auguste | 1919 – 1982 · 2 enfants | 7 | GARCIA Madeleine | 1913 – 1989 · 2 enfants | 8 | BERNARD Émile | 1886 – 1927 · 1 enfant | 9 | GIRARD Louise | 1885 – 1957 · 1 enfant | 10 | VINCENT Jean | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 09:15:20.372  6864  6879 I BANC    : ETAPE recherche : clic dans le champ : figeage max 2 ms (duree 1559 ms)
12-04 09:15:21.883  6864  6879 I BANC    : ETAPE recherche : taper un nom : figeage max 72 ms (duree 1510 ms)
12-04 09:15:23.393  6864  6879 I BANC    : ETAPE recherche : effacer : figeage max 81 ms (duree 1510 ms)
12-04 09:15:25.039  6864  6879 I BANC    : ETAPE recherche : clavier : figeage max 1 ms (duree 1646 ms)
12-04 09:15:26.548  6864  6879 I BANC    : ETAPE recherche : taper un lieu : figeage max 23 ms (duree 1508 ms)
12-04 09:15:28.055  6864  6879 I BANC    : ETAPE recherche : effacer le lieu : figeage max 57 ms (duree 1507 ms)
12-04 09:15:29.668  6864  6879 I BANC    : ETAPE recherche : clavier 2 : figeage max 1 ms (duree 1612 ms)
12-04 09:15:31.270  6864  6879 I BANC    : ETAPE Journal : figeage max 93 ms (duree 1601 ms)
12-04 09:15:32.850  6864  6879 I BANC    : ETAPE Journal : Stat. : figeage max 356 ms (duree 1581 ms)
12-04 09:15:34.462  6864  6879 I BANC    : ETAPE Journal : Synthèse : figeage max 46 ms (duree 1611 ms)
12-04 09:15:36.006  6864  6879 I BANC    : ETAPE Journal : Recherches : figeage max 102 ms (duree 1544 ms)
12-04 09:15:37.590  6864  6879 I BANC    : ETAPE Journal : Priorités : figeage max 109 ms (duree 1583 ms)
12-04 09:15:39.194  6864  6879 I BANC    : ETAPE Journal : Manques : figeage max 197 ms (duree 1604 ms)
12-04 09:15:40.768  6864  6879 I BANC    : ETAPE Journal : Toutes : figeage max 75 ms (duree 1574 ms)
12-04 09:15:42.331  6864  6879 I BANC    : ETAPE Journal : puce Taches : figeage max 396 ms (duree 1563 ms)
12-04 09:15:42.406  6864  6879 W BANC    : duree introuvable : 5 min : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:15 | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | Que faire en 10 minutes ce soir ? | 5 min | 10 min | 20 min | 30 min | 60 min | Toutes les tâches : 5484 | + Nouvelle tâche | Toutes (5484) | À faire (5484) | En cours (0) | En attente (0) | En retard (0) | 1 | Rechercher l'acte de mariage de LEGRAND Georges | LEGRAND Georges · À faire · priorité normale | Rechercher le conjoint de LEGRAND Georges | Rechercher les enfants de LEGRAND Georges | 6.2.1 | Rechercher l'acte de mariage de GARCIA Charles | GARCIA Charles · À faire · priorité normale | Rechercher le conjoint de GARCIA Charles | Rechercher les enfants de GARCIA Charles | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 09:15:43.906  6864  6879 I BANC    : ETAPE taches minutees : 5 min : figeage max 1 ms (duree 1575 ms)
12-04 09:15:45.467  6864  6879 I BANC    : ETAPE taches minutees : 10 min : figeage max 49 ms (duree 1561 ms)
12-04 09:15:47.030  6864  6879 I BANC    : ETAPE taches minutees : 20 min : figeage max 62 ms (duree 1563 ms)
12-04 09:15:48.598  6864  6879 I BANC    : ETAPE taches minutees : 30 min : figeage max 65 ms (duree 1567 ms)
12-04 09:15:50.176  6864  6879 I BANC    : ETAPE taches minutees : 60 min : figeage max 69 ms (duree 1579 ms)
12-04 09:15:51.750  6864  6879 I BANC    : ETAPE taches minutees : 10 min : figeage max 58 ms (duree 1574 ms)
12-04 09:16:08.553  6864  6879 I BANC    : ETAPE taches : defilement : figeage max 144 ms (duree 16802 ms)
12-04 09:16:10.111  6864  6879 I BANC    : ETAPE retour a Personnes : figeage max 109 ms (duree 1559 ms)
12-04 09:16:11.756  6864  6879 I BANC    : ETAPE ouvrir une fiche : figeage max 47 ms (duree 1644 ms)
12-04 09:16:11.770  6864  6879 I BANC    : FICHE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:16 | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | Que faire en 20 minutes ce soir ? | 5 min | 10 min | 20 min | 30 min | 60 min | Toutes les tâches : 5484 | + Nouvelle tâche | Toutes (5484) | À faire (5484) | En cours (0) | En attente (0) | En retard (0) | 1 | Rechercher l'acte de mariage de LEGRAND Georges | LEGRAND Georges · À faire · priorité normale | Rechercher le conjoint de LEGRAND Georges | Rechercher les enfants de LEGRAND Georges | 6.2.1 | Rechercher l'acte de mariage de GARCIA Charles | GARCIA Charles · À faire · priorité normale | Rechercher le conjoint de GARCIA Charles | Rechercher les enfants de GARCIA Charles | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 09:16:21.929  6864  6879 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 117 ms (duree 10159 ms)
12-04 09:16:30.724  6864  6879 W BANC    : bouton Ajouter un enfant introuvable
12-04 09:16:32.224  6864  6879 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 123 ms (duree 10295 ms)
12-04 09:16:32.229  6864  6879 W BANC    : Saisir un enfant introuvable
12-04 09:16:33.730  6864  6879 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 1 ms (duree 1506 ms)
12-04 09:16:33.744  6864  6879 I BANC    : champs de saisie : 1
12-04 09:16:33.769  6864  6879 W BANC    : Enregistrer introuvable : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:16 | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | ▸ | 45 | FRANCOIS Henriette | 1829 – 1909 · 1 enfant | Fiche | 46 | ANDRE Marcel | 1826 – 1888 · 1 enfant | 47 | ROUSSEL Pauline | 1828 – 1894 · 1 enfant | 48 | MERCIER Auguste | 1828 – 1921 · 2 enfants | 49 | ROBERT Marie | 1826 – 1900 · 2 enfants | 50 | BERNARD André | 1833 – 1909 · 1 enfant | 51 | GIRARD Suzanne | 1829 – 1895 · 1 enfant | 52 | MARTIN Louis | 1830 – 1887 · 1 enfant | 53 | VINCENT Odette | 1834 – 1915 · 1 enfant | 54 | FOURNIER François | 1828 – 1867 · 1 enfant | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 09:16:37.770  6864  6879 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 1 ms (duree 4040 ms)
12-04 09:16:39.276  6864  6879 I BANC    : ETAPE fiche : onglet Biographie : figeage max 1 ms (duree 1507 ms)
12-04 09:16:47.991  6864  6879 W BANC    : bouton Ajouter un evenement introuvable
12-04 09:16:49.491  6864  6879 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 136 ms (duree 10215 ms)
12-04 09:16:49.507  6864  6879 I BANC    : EVENEMENT textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:16 | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | ▸ | 63 | NICOLAS Claire | 1830 – 1895 · 1 enfant | Fiche | 64 | DURAND Marcel | 1802 – 1851 · 1 enfant | 65 | MERCIER Henriette | 1803 – 1863 · 1 enfant | 66 | ANDRE Marcel | 67 | VINCENT Marguerite | 1801 – 1854 · 1 enfant | 68 | BERTRAND Alfred | 1805 – 1853 · 1 enfant | 69 | NICOLAS Anne | 1801 – 1858 · 1 enfant | 70 | PERRIN François | 1805 – 1863 · 1 enfant | 71 | FAURE Marie | 1802 – 1879 · 1 enfant | 72 | PETIT Marcel | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 09:16:49.522  6864  6879 W BANC    : puce Mariage introuvable
12-04 09:16:51.022  6864  6879 I BANC    : ETAPE evenement : Mariage : figeage max 1 ms (duree 1515 ms)
12-04 09:16:59.857  6864  6879 W BANC    : Enregistrer introuvable
12-04 09:17:03.857  6864  6879 I BANC    : ETAPE evenement : Enregistrer : figeage max 102 ms (duree 12835 ms)
12-04 09:17:06.405  6864  6879 I BANC    : ETAPE retour : figeage max 322 ms (duree 2547 ms)
12-04 09:17:06.411  6864  6879 W BANC    : ETAPE fiche : onglet Fiche : exception androidx.test.uiautomator.StaleObjectException
12-04 09:17:07.911  6864  6879 I BANC    : ETAPE fiche : onglet Fiche : figeage max 1 ms (duree 1505 ms)
12-04 09:17:10.249  6864  6879 I BANC    : IDENTITE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:17
12-04 09:17:12.249  6864  6879 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 240 ms (duree 4338 ms)
12-04 09:17:12.332  6864  6879 W BANC    : bouton Supprimer introuvable
12-04 09:17:15.332  6864  6879 I BANC    : ETAPE suppression : Supprimer : figeage max 1 ms (duree 3084 ms)
12-04 09:17:15.355  6864  6879 I BANC    : SUPPRESSION textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:17 | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer
12-04 09:17:15.360  6864  6879 W BANC    : confirmation introuvable
12-04 09:17:23.361  6864  6879 I BANC    : ETAPE suppression : confirmer : figeage max 1 ms (duree 8005 ms)
12-04 09:17:28.378  6864  6879 I BANC    : BLOCAGE enregistrement initial : 5018 ms (fini=true)
12-04 09:17:29.379  6864  6879 I BANC    : ETAPE apres suppression : enregistrement : figeage max 63 ms (duree 6018 ms)
12-04 09:17:30.883  6864  6879 I BANC    : ETAPE Saisie : menu : figeage max 0 ms (duree 1504 ms)
12-04 09:17:30.890  6864  6879 I BANC    : SAISIE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:17 | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer
12-04 09:17:30.893  6864  6879 W BANC    : M · Mariage introuvable
12-04 09:17:32.393  6864  6879 I BANC    : ETAPE Saisie : acte de mariage : figeage max 1 ms (duree 1503 ms)
12-04 09:17:32.403  6864  6879 I BANC    : ACTE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:17 | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer
12-04 09:17:33.408  6864  6879 I BANC    : ETAPE acte : defilement : figeage max 1 ms (duree 1004 ms)
12-04 09:17:35.955  6864  6879 I BANC    : ETAPE retour du formulaire : figeage max 52 ms (duree 2547 ms)
12-04 09:17:37.566  6864  6879 I BANC    : ETAPE Saisie : retour au menu : figeage max 91 ms (duree 1611 ms)
12-04 09:17:37.577  6864  6879 W BANC    : Source introuvable
12-04 09:17:39.077  6864  6879 I BANC    : ETAPE Saisie : Source : figeage max 1 ms (duree 1511 ms)
12-04 09:17:39.089  6864  6879 I BANC    : SAISIE-SOURCE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:17 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 09:17:40.644  6864  6879 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 7 ms (duree 1556 ms)
12-04 09:17:40.650  6864  6879 W BANC    : Personne complete introuvable
12-04 09:17:42.150  6864  6879 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1505 ms)
12-04 09:17:42.158  6864  6879 I BANC    : PERSONNE-COMPLETE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:17 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 09:17:43.727  6864  6879 I BANC    : ETAPE Sources : menu : figeage max 39 ms (duree 1568 ms)
12-04 09:17:45.279  6864  6879 I BANC    : ETAPE Sources : Nouvelle : figeage max 59 ms (duree 1552 ms)
12-04 09:17:45.307  6864  6879 I BANC    : SOURCE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:17 | Carnet de sources | Retour | Nouvelle source | Titre (référence complète) | Suggérer le titre à partir des champs | Type de document | Acte de naissance | Acte de baptême | Acte de mariage | Acte de décès | Acte de sépulture | Recensement | Acte notarié | Registre militaire | Autre document | Commune | Période (1872, 1860-1872) | Dépôt (Archives départementales du Cher...) | Cote (4 E 1234) | Lien Internet (facultatif, jamais nécessaire) | Transcription | Notes | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 09:17:50.335  6864  6879 I BANC    : BLOCAGE enregistrement initial : 5027 ms (fini=true)
12-04 09:17:50.870  6864  6879 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-04 09:17:50.931  6864  6879 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-04 09:18:02.125  6864  6879 I BANC    : DONNEES 5000 personnes ecrites
12-04 09:18:02.125  6864  6879 I BANC    : INVENTAIRE[apres preparation test 2] personnes.bin 8647872o t--1796375503s
12-04 09:18:12.345  6864  6879 I BANC    : ETAPE demarrage et deverrouillage : figeage max 630 ms (duree 10087 ms)
12-04 09:18:13.565  6864  6879 I BANC    : BLOCAGE enregistrement initial : 1220 ms (fini=true)
12-04 09:18:14.566  6864  6879 I BANC    : ETAPE fin du chargement : figeage max 77 ms (duree 2221 ms)
12-04 09:18:15.570  6864  6879 I BANC    : ETAPE donnees illisibles : restaurer si present : figeage max 1 ms (duree 1004 ms)
12-04 09:18:15.571  6864  6879 I BANC    : BILAN etape de recuperation exclue : donnees illisibles : restaurer si present = 1 ms
12-04 09:18:17.108  6864  6879 I BANC    : ETAPE Saisie : onglet : figeage max 36 ms (duree 1537 ms)
12-04 09:18:17.129  6864  6879 I BANC    : SAISIE-V0176 textes : Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie | Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:18
12-04 09:18:18.691  6864  6879 I BANC    : ETAPE acte rapide : ouvrir le dialogue : figeage max 188 ms (duree 1562 ms)
12-04 09:18:20.799  6864  6879 I BANC    : ETAPE acte rapide : recherche de la personne : figeage max 1 ms (duree 2108 ms)
12-04 09:18:22.366  6864  6879 I BANC    : ETAPE acte rapide : choisir un candidat : figeage max 49 ms (duree 1567 ms)
12-04 09:18:22.878  6864  6879 I BANC    : ETAPE acte rapide : date : figeage max 8 ms (duree 512 ms)
12-04 09:18:24.888  6864  6879 I BANC    : MESSAGE-EVENEMENT : E · Événement
12-04 09:18:36.256  6864  6879 W BANC    : ENREGISTREMENT-KO textes : Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie | Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:18
12-04 09:18:48.511  6864  6879 I BANC    : ANNULATION-ENREGISTREMENT ok=false
12-04 09:18:53.539  6864  6879 I BANC    : BLOCAGE enregistrement initial : 5027 ms (fini=true)
12-04 09:18:53.985  6864  6879 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-04 09:19:04.800  6864  6879 I BANC    : DONNEES 5000 personnes ecrites
12-04 09:19:15.372  6864  6879 I BANC    : ETAPE demarrage et deverrouillage : figeage max 700 ms (duree 10470 ms)
12-04 09:19:20.431  6864  6879 I BANC    : BLOCAGE enregistrement initial : 5059 ms (fini=true)
12-04 09:19:21.431  6864  6879 I BANC    : ETAPE fin du chargement : figeage max 65 ms (duree 6059 ms)
12-04 09:19:21.436  6864  6879 W BANC    : onglet introuvable : Personnes
12-04 09:19:22.937  6864  6879 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1505 ms)
12-04 09:19:22.941  6864  6879 W BANC    : onglet introuvable : Journal
12-04 09:19:24.442  6864  6879 I BANC    : ETAPE onglet Journal : figeage max 1 ms (duree 1505 ms)
12-04 09:19:24.446  6864  6879 W BANC    : onglet introuvable : Arbre
12-04 09:19:25.946  6864  6879 I BANC    : ETAPE onglet Arbre : figeage max 1 ms (duree 1504 ms)
12-04 09:19:25.950  6864  6879 W BANC    : onglet introuvable : Outils
12-04 09:19:27.450  6864  6879 I BANC    : ETAPE onglet Outils : figeage max 1 ms (duree 1504 ms)
12-04 09:19:27.453  6864  6879 W BANC    : onglet introuvable : Sources
12-04 09:19:28.954  6864  6879 I BANC    : ETAPE onglet Sources : figeage max 1 ms (duree 1504 ms)
12-04 09:19:28.957  6864  6879 W BANC    : onglet introuvable : Saisie
12-04 09:19:30.457  6864  6879 I BANC    : ETAPE onglet Saisie : figeage max 1 ms (duree 1504 ms)
12-04 09:19:30.461  6864  6879 W BANC    : onglet introuvable : Personnes
12-04 09:19:31.961  6864  6879 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-04 09:19:32.768  6864  6879 W BANC    : liste introuvable
12-04 09:19:33.768  6864  6879 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1807 ms)
12-04 09:19:35.423  6864  6879 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1655 ms)
12-04 09:19:37.965  6864  6879 I BANC    : ETAPE retour : figeage max 1 ms (duree 2542 ms)
12-04 09:19:39.773  6864  6879 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1807 ms)
12-04 09:19:44.879  6864  6879 I BANC    : ETAPE rotation paysage : figeage max 613 ms (duree 5106 ms)
12-04 09:19:46.401  6864  6879 I BANC    : ETAPE onglet Personnes en paysage : figeage max 1 ms (duree 1521 ms)
12-04 09:19:50.077  6864  6879 I BANC    : ETAPE retour portrait : figeage max 471 ms (duree 3675 ms)
12-04 09:19:51.578  6864  6879 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1501 ms)
12-04 09:20:22.263  6864  6879 W BANC    : ecran PIN introuvable
12-04 09:20:24.263  6864  6879 I BANC    : ETAPE saisie du code PIN : figeage max 4 ms (duree 32686 ms)
12-04 09:20:29.347  6864  6879 I BANC    : BLOCAGE enregistrement initial : 5083 ms (fini=true)
12-04 09:20:30.347  6864  6879 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6084 ms)
12-04 09:20:35.438  6864  6879 I BANC    : BLOCAGE enregistrement initial : 5090 ms (fini=true)
12-04 09:20:36.207  6864  6879 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-04T09:20:36" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="344.731" timestamp="2026-12-04T09:20:36" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="179.440" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="63.056">
      <failure>java.lang.AssertionError: bouton Annuler du Snackbar introuvable (message : E · Événement)
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$8(BancGrosFichierTest.kt:468)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda19.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:66)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:452)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="102.235" />
  </testsuite>
</testsuites>

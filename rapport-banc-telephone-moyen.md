# Rapport banc telephone-moyen
Thu Dec  3 17:29:49 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    468 Dec  3 17:22 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  15383 Dec  3 17:29 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  21931 Dec  3 17:29 /tmp/banc.log
-rw-r--r-- 1 runner runner  13483 Dec  3 17:22 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16550 Dec  3 17:22 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 153014 Dec  3 17:29 /tmp/kotlin-daemon.2026-12-03.17-23-12-118.00.log

== 120 dernieres lignes du log gradle
	at org.gradle.api.internal.tasks.execution.DefaultTaskNodeExecutor.execute(DefaultTaskNodeExecutor.java:133)
	at org.gradle.execution.plan.LocalTaskNode.execute(LocalTaskNode.java:229)
	at org.gradle.execution.DefaultBuildWorkExecutor.lambda$executePlan$0(DefaultBuildWorkExecutor.java:153)
	at org.gradle.execution.plan.DefaultPlanExecutor$ExecutorWorker.lambda$execute$0(DefaultPlanExecutor.java:476)
	at org.gradle.internal.operations.CurrentBuildOperationRef.with(CurrentBuildOperationRef.java:85)
	at org.gradle.execution.plan.DefaultPlanExecutor$ExecutorWorker.execute(DefaultPlanExecutor.java:475)
	at org.gradle.execution.plan.DefaultPlanExecutor$ExecutorWorker.run(DefaultPlanExecutor.java:392)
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
	... 25 more


BUILD FAILED in 7m 1s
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
INFO         | Boot completed in 38210 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.

== logcat BANC
--------- beginning of main
12-03 17:24:51.106  6685  6700 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-03 17:24:59.943  6685  6700 I BANC    : DONNEES 5000 personnes ecrites
12-03 17:25:11.357  6685  6700 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1055 ms (duree 11184 ms)
12-03 17:25:14.248  6685  6700 I BANC    : BLOCAGE enregistrement initial : 2891 ms (fini=true)
12-03 17:25:15.248  6685  6700 I BANC    : ETAPE fin du chargement : figeage max 122 ms (duree 3892 ms)
12-03 17:25:16.844  6685  6700 I BANC    : ETAPE onglet Personnes : figeage max 260 ms (duree 1595 ms)
12-03 17:25:18.389  6685  6700 I BANC    : ETAPE recherche : clic dans le champ : figeage max 98 ms (duree 1545 ms)
12-03 17:25:21.067  6685  6700 I BANC    : ETAPE recherche : taper un nom : figeage max 339 ms (duree 2679 ms)
12-03 17:25:23.196  6685  6700 I BANC    : ETAPE recherche : effacer : figeage max 79 ms (duree 2128 ms)
12-03 17:25:25.381  6685  6700 I BANC    : ETAPE recherche : clavier : figeage max 16 ms (duree 2186 ms)
12-03 17:25:26.899  6685  6700 I BANC    : ETAPE recherche : taper un lieu : figeage max 8 ms (duree 1517 ms)
12-03 17:25:28.407  6685  6700 I BANC    : ETAPE recherche : effacer le lieu : figeage max 64 ms (duree 1508 ms)
12-03 17:25:30.034  6685  6700 I BANC    : ETAPE recherche : clavier 2 : figeage max 1 ms (duree 1628 ms)
12-03 17:25:31.607  6685  6700 I BANC    : ETAPE Journal : figeage max 60 ms (duree 1572 ms)
12-03 17:25:31.620  6685  6700 W BANC    : puce introuvable : Stat.
12-03 17:25:33.121  6685  6700 I BANC    : ETAPE Journal : Stat. : figeage max 1 ms (duree 1513 ms)
12-03 17:25:34.677  6685  6700 I BANC    : ETAPE Journal : Synthèse : figeage max 2 ms (duree 1556 ms)
12-03 17:25:36.226  6685  6700 I BANC    : ETAPE Journal : Recherches : figeage max 93 ms (duree 1549 ms)
12-03 17:25:36.236  6685  6700 W BANC    : puce introuvable : Priorités
12-03 17:25:37.736  6685  6700 I BANC    : ETAPE Journal : Priorités : figeage max 1 ms (duree 1511 ms)
12-03 17:25:39.312  6685  6700 I BANC    : ETAPE Journal : Manques : figeage max 216 ms (duree 1576 ms)
12-03 17:25:40.872  6685  6700 I BANC    : ETAPE Journal : Toutes : figeage max 114 ms (duree 1560 ms)
12-03 17:25:42.411  6685  6700 I BANC    : ETAPE Journal : puce Taches : figeage max 315 ms (duree 1538 ms)
12-03 17:25:42.465  6685  6700 W BANC    : duree introuvable : 5 min : 5:25 | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | Que faire en 10 minutes ce soir ? | 5 min | 10 min | 20 min | 30 min | 60 min | Toutes les tâches : 5484 | + Nouvelle tâche | Toutes (5484) | À faire (5484) | En cours (0) | 1 | Rechercher l'acte de mariage de LEGRAND Georges | LEGRAND Georges · À faire · priorité normale | Rechercher le conjoint de LEGRAND Georges | Rechercher les enfants de LEGRAND Georges | 6.2.1 | Rechercher l'acte de mariage de GARCIA Charles | GARCIA Charles · À faire · priorité normale | Rechercher le conjoint de GARCIA Charles | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 17:25:43.965  6685  6700 I BANC    : ETAPE taches minutees : 5 min : figeage max 1 ms (duree 1554 ms)
12-03 17:25:45.573  6685  6700 I BANC    : ETAPE taches minutees : 10 min : figeage max 8 ms (duree 1608 ms)
12-03 17:25:47.141  6685  6700 I BANC    : ETAPE taches minutees : 20 min : figeage max 32 ms (duree 1567 ms)
12-03 17:25:48.705  6685  6700 I BANC    : ETAPE taches minutees : 30 min : figeage max 32 ms (duree 1564 ms)
12-03 17:25:50.245  6685  6700 I BANC    : ETAPE taches minutees : 60 min : figeage max 79 ms (duree 1541 ms)
12-03 17:25:51.793  6685  6700 I BANC    : ETAPE taches minutees : 10 min : figeage max 49 ms (duree 1548 ms)
12-03 17:26:07.984  6685  6700 I BANC    : ETAPE taches : defilement : figeage max 33 ms (duree 16190 ms)
12-03 17:26:09.534  6685  6700 I BANC    : ETAPE retour a Personnes : figeage max 47 ms (duree 1551 ms)
12-03 17:26:11.186  6685  6700 I BANC    : ETAPE ouvrir une fiche : figeage max 107 ms (duree 1651 ms)
12-03 17:26:11.226  6685  6700 I BANC    : FICHE textes : 5:26 | Fiche | Biographie | Recherches (3) | 1975 –   (vivant présumé) | Né le 30/04/1975 à Strasbourg, Bas-Rhin |   Identité certifiée   |   2/2 renseignés   |   3 recherches   | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | couturière | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | marin | Conjoint(s) | 0 union | ▼ | Enfant(s) | 0 enfant | Sources (0) | Repères généalogiques | 2 repère(s) | Notes | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 17:26:12.795  6685  6700 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 52 ms (duree 1570 ms)
12-03 17:26:16.479  6685  6700 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 103 ms (duree 3684 ms)
12-03 17:26:18.628  6685  6700 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 164 ms (duree 2148 ms)
12-03 17:26:18.652  6685  6700 I BANC    : champs de saisie : 3
12-03 17:26:23.290  6685  6700 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 155 ms (duree 4663 ms)
12-03 17:26:24.863  6685  6700 I BANC    : ETAPE fiche : onglet Biographie : figeage max 96 ms (duree 1573 ms)
12-03 17:26:30.645  6685  6700 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 414 ms (duree 5782 ms)
12-03 17:26:30.736  6685  6700 I BANC    : EVENEMENT textes : 5:26 | Saisie d'un acte | Pour : Naissance de LEGRAND Georges | Rapide | Compléter | Type d'acte | Naissance | Baptême | Mariage | Décès | Sépulture | Commune | Enregistré | Source de l'acte (facultatif) | Choisir une source... | Date (jj/mm/aaaa) | Heure | Personne concernée | Saisie pour : Naissance de LEGRAND Georges | Nom | LEGRAND | Prénoms | Georges | Homonymes : 6 – choisir ou créer | M | F | Père | ROUSSEAU | Pierre | Profession | couturière | Signe | Enregistrer
12-03 17:26:32.816  6685  6700 I BANC    : ETAPE evenement : Mariage : figeage max 203 ms (duree 2079 ms)
12-03 17:26:36.922  6685  6700 I BANC    : ETAPE evenement : Enregistrer : figeage max 226 ms (duree 4106 ms)
12-03 17:26:39.455  6685  6700 I BANC    : ETAPE retour : figeage max 98 ms (duree 2533 ms)
12-03 17:26:41.031  6685  6700 I BANC    : ETAPE fiche : onglet Fiche : figeage max 83 ms (duree 1576 ms)
12-03 17:26:43.120  6685  6700 I BANC    : IDENTITE textes : 5:26 | Modifier la personne | Identité | Nom | LEGRAND | Prénoms | Georges | M | F | Profession | Naissance | Date (JJ/MM/AAAA) | 30/04/1975 | jj/mm/aaaa, aaaa, date républicaine ou jj/mm/aaaa julien | Heure (HH:mm) | hh:mm | Lieu (commune) | Strasbourg, Bas-Rhin | Baptême | Date | Heure | Supprimer | Annuler | Enregistrer
12-03 17:26:45.121  6685  6700 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 185 ms (duree 4089 ms)
12-03 17:26:48.187  6685  6700 I BANC    : ETAPE suppression : Supprimer : figeage max 196 ms (duree 3067 ms)
12-03 17:26:48.205  6685  6700 I BANC    : SUPPRESSION textes : 5:26 | Supprimer ? | Annuler | Supprimer
12-03 17:26:56.860  6685  6700 I BANC    : ETAPE suppression : confirmer : figeage max 1183 ms (duree 8655 ms)
12-03 17:27:01.967  6685  6700 I BANC    : BLOCAGE enregistrement initial : 5107 ms (fini=true)
12-03 17:27:02.967  6685  6700 I BANC    : ETAPE apres suppression : enregistrement : figeage max 1 ms (duree 6107 ms)
12-03 17:27:04.512  6685  6700 I BANC    : ETAPE Saisie : menu : figeage max 31 ms (duree 1544 ms)
12-03 17:27:04.524  6685  6700 I BANC    : SAISIE textes : 5:27 | Rechercher un nom ou un lieu | Aboville (511) | A–Z (5000) | Autres (3252) | ▸ | 1 | ROUSSEAU Pierre | 1943 | Fiche | 2 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 3 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 4 | BERNARD Émile | 1886 – 1927 · 1 enfant | 5 | GIRARD Louise | 1885 – 1957 · 1 enfant | 6 | VINCENT Jean | 1891 – 1922 · 1 enfant | 7 | DURAND Claire | 1887 – 1944 · 1 enfant | 8 | LEFEBVRE Auguste | 1855 – 1928 · 1 enfant | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 17:27:06.096  6685  6700 I BANC    : ETAPE Saisie : acte de mariage : figeage max 296 ms (duree 1572 ms)
12-03 17:27:06.107  6685  6700 I BANC    : ACTE textes : 5:27 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 17:27:22.290  6685  6700 I BANC    : ETAPE acte : defilement : figeage max 1 ms (duree 16183 ms)
12-03 17:27:24.818  6685  6700 I BANC    : ETAPE retour du formulaire : figeage max 27 ms (duree 2529 ms)
12-03 17:27:26.394  6685  6700 I BANC    : ETAPE Saisie : retour au menu : figeage max 12 ms (duree 1576 ms)
12-03 17:27:26.418  6685  6700 W BANC    : Source introuvable
12-03 17:27:27.918  6685  6700 I BANC    : ETAPE Saisie : Source : figeage max 1 ms (duree 1524 ms)
12-03 17:27:27.930  6685  6700 I BANC    : SAISIE-SOURCE textes : 5:27 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 17:27:29.522  6685  6700 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 4 ms (duree 1591 ms)
12-03 17:27:29.528  6685  6700 W BANC    : Personne complete introuvable
12-03 17:27:31.028  6685  6700 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1505 ms)
12-03 17:27:31.036  6685  6700 I BANC    : PERSONNE-COMPLETE textes : 5:27 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 17:27:32.599  6685  6700 I BANC    : ETAPE Sources : menu : figeage max 23 ms (duree 1564 ms)
12-03 17:27:34.170  6685  6700 I BANC    : ETAPE Sources : Nouvelle : figeage max 57 ms (duree 1570 ms)
12-03 17:27:34.182  6685  6700 I BANC    : SOURCE textes : 5:27 | Carnet de sources | Retour | Nouvelle source | Titre (référence complète) | Suggérer le titre à partir des champs | Type de document | Acte de naissance | Acte de baptême | Acte de mariage | Commune | Période (1872, 1860-1872) | Dépôt (Archives départementales du Cher...) | Cote (4 E 1234) | Lien Internet (facultatif, jamais nécessaire) | Transcription | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 17:27:34.900  6685  6700 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-03 17:27:34.917  6685  6700 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-03 17:27:45.026  6685  6700 I BANC    : DONNEES 5000 personnes ecrites
12-03 17:27:54.677  6685  6700 I BANC    : ETAPE demarrage et deverrouillage : figeage max 756 ms (duree 9480 ms)
12-03 17:27:59.775  6685  6700 I BANC    : BLOCAGE enregistrement initial : 5099 ms (fini=true)
12-03 17:28:00.776  6685  6700 I BANC    : ETAPE fin du chargement : figeage max 14 ms (duree 6099 ms)
12-03 17:28:02.279  6685  6700 I BANC    : ETAPE Saisie : onglet : figeage max 1 ms (duree 1503 ms)
12-03 17:28:02.283  6685  6700 I BANC    : SAISIE-V0176 textes : 5:28 | Données illisibles | Fermer | Restaurer la copie .bak
12-03 17:28:04.312  6685  6700 I BANC    : ACTE-RAPIDE-KO textes : 5:28 | Données illisibles | Fermer | Restaurer la copie .bak
12-03 17:28:05.812  6685  6700 I BANC    : ETAPE acte rapide : ouvrir le dialogue : figeage max 1 ms (duree 3528 ms)
12-03 17:28:05.815  6685  6700 W BANC    : champ Personne concernee introuvable
12-03 17:28:07.315  6685  6700 I BANC    : ETAPE acte rapide : recherche de la personne : figeage max 1 ms (duree 1503 ms)
12-03 17:28:07.319  6685  6700 W BANC    : aucun candidat MARTIN
12-03 17:28:08.819  6685  6700 I BANC    : ETAPE acte rapide : choisir un candidat : figeage max 1 ms (duree 1503 ms)
12-03 17:28:08.823  6685  6700 W BANC    : champ date introuvable (0 champs)
12-03 17:28:09.323  6685  6700 I BANC    : ETAPE acte rapide : date : figeage max 1 ms (duree 504 ms)
12-03 17:28:10.178  6685  6700 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-03 17:28:19.753  6685  6700 I BANC    : DONNEES 5000 personnes ecrites
12-03 17:28:29.498  6685  6700 I BANC    : ETAPE demarrage et deverrouillage : figeage max 521 ms (duree 9618 ms)
12-03 17:28:34.573  6685  6700 I BANC    : BLOCAGE enregistrement initial : 5074 ms (fini=true)
12-03 17:28:35.573  6685  6700 I BANC    : ETAPE fin du chargement : figeage max 36 ms (duree 6075 ms)
12-03 17:28:35.576  6685  6700 W BANC    : onglet introuvable : Personnes
12-03 17:28:37.077  6685  6700 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-03 17:28:37.080  6685  6700 W BANC    : onglet introuvable : Journal
12-03 17:28:38.580  6685  6700 I BANC    : ETAPE onglet Journal : figeage max 1 ms (duree 1503 ms)
12-03 17:28:38.583  6685  6700 W BANC    : onglet introuvable : Arbre
12-03 17:28:40.083  6685  6700 I BANC    : ETAPE onglet Arbre : figeage max 1 ms (duree 1503 ms)
12-03 17:28:40.085  6685  6700 W BANC    : onglet introuvable : Outils
12-03 17:28:41.585  6685  6700 I BANC    : ETAPE onglet Outils : figeage max 1 ms (duree 1503 ms)
12-03 17:28:41.589  6685  6700 W BANC    : onglet introuvable : Sources
12-03 17:28:43.089  6685  6700 I BANC    : ETAPE onglet Sources : figeage max 1 ms (duree 1504 ms)
12-03 17:28:43.092  6685  6700 W BANC    : onglet introuvable : Saisie
12-03 17:28:44.592  6685  6700 I BANC    : ETAPE onglet Saisie : figeage max 1 ms (duree 1503 ms)
12-03 17:28:44.594  6685  6700 W BANC    : onglet introuvable : Personnes
12-03 17:28:46.095  6685  6700 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1502 ms)
12-03 17:28:46.901  6685  6700 W BANC    : liste introuvable
12-03 17:28:47.901  6685  6700 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1806 ms)
12-03 17:28:49.534  6685  6700 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1634 ms)
12-03 17:28:52.067  6685  6700 I BANC    : ETAPE retour : figeage max 1 ms (duree 2532 ms)
12-03 17:28:53.873  6685  6700 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1805 ms)
12-03 17:28:57.613  6685  6700 I BANC    : ETAPE rotation paysage : figeage max 422 ms (duree 3739 ms)
12-03 17:28:59.135  6685  6700 I BANC    : ETAPE onglet Personnes en paysage : figeage max 1 ms (duree 1522 ms)
12-03 17:29:03.621  6685  6700 I BANC    : ETAPE retour portrait : figeage max 342 ms (duree 4486 ms)
12-03 17:29:05.122  6685  6700 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1500 ms)
12-03 17:29:35.776  6685  6700 W BANC    : ecran PIN introuvable
12-03 17:29:37.776  6685  6700 I BANC    : ETAPE saisie du code PIN : figeage max 4 ms (duree 32654 ms)
12-03 17:29:42.833  6685  6700 I BANC    : BLOCAGE enregistrement initial : 5057 ms (fini=true)
12-03 17:29:43.833  6685  6700 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6057 ms)
12-03 17:29:44.448  6685  6700 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-03T17:29:44" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="293.422" timestamp="2026-12-03T17:29:44" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="163.903" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="35.240">
      <failure>java.lang.AssertionError: bouton Enregistrer du dialogue introuvable
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$7(BancGrosFichierTest.kt:385)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda17.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:66)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:384)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="94.279" />
  </testsuite>
</testsuites>

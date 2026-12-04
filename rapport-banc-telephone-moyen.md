# Rapport banc telephone-moyen
Fri Dec  4 05:46:47 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    468 Dec  4 05:39 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  16308 Dec  4 05:46 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  21932 Dec  4 05:46 /tmp/banc.log
-rw-r--r-- 1 runner runner  13483 Dec  4 05:39 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16550 Dec  4 05:39 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 153022 Dec  4 05:46 /tmp/kotlin-daemon.2026-12-04.05-39-55-898.00.log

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


BUILD FAILED in 7m 14s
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
INFO         | Boot completed in 42721 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.

== logcat BANC
--------- beginning of main
12-04 05:41:41.264  7008  7023 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-04 05:41:49.892  7008  7023 I BANC    : DONNEES 5000 personnes ecrites
12-04 05:42:01.355  7008  7023 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1102 ms (duree 11286 ms)
12-04 05:42:04.331  7008  7023 I BANC    : BLOCAGE enregistrement initial : 2976 ms (fini=true)
12-04 05:42:05.332  7008  7023 I BANC    : ETAPE fin du chargement : figeage max 175 ms (duree 3977 ms)
12-04 05:42:06.869  7008  7023 I BANC    : ETAPE onglet Personnes : figeage max 139 ms (duree 1537 ms)
12-04 05:42:06.917  7008  7023 W BANC    : champ de recherche introuvable : 5:42 | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | · | 1 | LEGRAND Georges | 1975 | Fiche | ▸ | 2 | ROUSSEAU Pierre | 1943 · 1 enfant | 3 | ROUSSEL Élisabeth | 1947 · 1 enfant | 4 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 5 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 6 | ROBERT Auguste | 1919 – 1982 · 2 enfants | 7 | GARCIA Madeleine | 1913 – 1989 · 2 enfants | 8 | BERNARD Émile | 1886 – 1927 · 1 enfant | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 05:42:08.417  7008  7023 I BANC    : ETAPE recherche : clic dans le champ : figeage max 1 ms (duree 1548 ms)
12-04 05:42:09.926  7008  7023 I BANC    : ETAPE recherche : taper un nom : figeage max 53 ms (duree 1509 ms)
12-04 05:42:11.435  7008  7023 I BANC    : ETAPE recherche : effacer : figeage max 28 ms (duree 1509 ms)
12-04 05:42:13.062  7008  7023 I BANC    : ETAPE recherche : clavier : figeage max 1 ms (duree 1627 ms)
12-04 05:42:14.571  7008  7023 I BANC    : ETAPE recherche : taper un lieu : figeage max 4 ms (duree 1509 ms)
12-04 05:42:16.078  7008  7023 I BANC    : ETAPE recherche : effacer le lieu : figeage max 54 ms (duree 1507 ms)
12-04 05:42:17.692  7008  7023 I BANC    : ETAPE recherche : clavier 2 : figeage max 3 ms (duree 1614 ms)
12-04 05:42:19.286  7008  7023 I BANC    : ETAPE Journal : figeage max 78 ms (duree 1593 ms)
12-04 05:42:19.293  7008  7023 W BANC    : puce introuvable : Stat.
12-04 05:42:20.793  7008  7023 I BANC    : ETAPE Journal : Stat. : figeage max 1 ms (duree 1507 ms)
12-04 05:42:22.360  7008  7023 I BANC    : ETAPE Journal : Synthèse : figeage max 3 ms (duree 1567 ms)
12-04 05:42:23.924  7008  7023 I BANC    : ETAPE Journal : Recherches : figeage max 124 ms (duree 1564 ms)
12-04 05:42:25.489  7008  7023 I BANC    : ETAPE Journal : Priorités : figeage max 57 ms (duree 1565 ms)
12-04 05:42:27.063  7008  7023 I BANC    : ETAPE Journal : Manques : figeage max 167 ms (duree 1574 ms)
12-04 05:42:28.641  7008  7023 I BANC    : ETAPE Journal : Toutes : figeage max 44 ms (duree 1578 ms)
12-04 05:42:30.190  7008  7023 I BANC    : ETAPE Journal : puce Taches : figeage max 332 ms (duree 1549 ms)
12-04 05:42:30.271  7008  7023 W BANC    : duree introuvable : 5 min : 5:42 | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | Que faire en 10 minutes ce soir ? | 5 min | 10 min | 20 min | 30 min | 60 min | Toutes les tâches : 5484 | + Nouvelle tâche | Toutes (5484) | À faire (5484) | En cours (0) | 1 | Rechercher l'acte de mariage de LEGRAND Georges | LEGRAND Georges · À faire · priorité normale | Rechercher le conjoint de LEGRAND Georges | Rechercher les enfants de LEGRAND Georges | 6.2.1 | Rechercher l'acte de mariage de GARCIA Charles | GARCIA Charles · À faire · priorité normale | Rechercher le conjoint de GARCIA Charles | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 05:42:31.771  7008  7023 I BANC    : ETAPE taches minutees : 5 min : figeage max 1 ms (duree 1580 ms)
12-04 05:42:33.396  7008  7023 I BANC    : ETAPE taches minutees : 10 min : figeage max 7 ms (duree 1625 ms)
12-04 05:42:34.955  7008  7023 I BANC    : ETAPE taches minutees : 20 min : figeage max 23 ms (duree 1559 ms)
12-04 05:42:36.525  7008  7023 I BANC    : ETAPE taches minutees : 30 min : figeage max 45 ms (duree 1570 ms)
12-04 05:42:38.095  7008  7023 I BANC    : ETAPE taches minutees : 60 min : figeage max 12 ms (duree 1570 ms)
12-04 05:42:39.661  7008  7023 I BANC    : ETAPE taches minutees : 10 min : figeage max 60 ms (duree 1566 ms)
12-04 05:42:55.837  7008  7023 I BANC    : ETAPE taches : defilement : figeage max 33 ms (duree 16176 ms)
12-04 05:42:57.416  7008  7023 I BANC    : ETAPE retour a Personnes : figeage max 83 ms (duree 1579 ms)
12-04 05:42:59.071  7008  7023 I BANC    : ETAPE ouvrir une fiche : figeage max 111 ms (duree 1655 ms)
12-04 05:42:59.104  7008  7023 I BANC    : FICHE textes : 5:42 | Fiche | Biographie | Recherches (3) | 1975 –   (vivant présumé) | Né le 30/04/1975 à Strasbourg, Bas-Rhin |   Identité certifiée   |   2/2 renseignés   |   3 recherches   | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | couturière | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | marin | Conjoint(s) | 0 union | ▼ | Enfant(s) | 0 enfant | Sources (0) | Repères généalogiques | 2 repère(s) | Notes | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 05:43:00.656  7008  7023 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 83 ms (duree 1552 ms)
12-04 05:43:04.345  7008  7023 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 105 ms (duree 3689 ms)
12-04 05:43:06.497  7008  7023 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 158 ms (duree 2152 ms)
12-04 05:43:06.520  7008  7023 I BANC    : champs de saisie : 3
12-04 05:43:11.263  7008  7023 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 250 ms (duree 4766 ms)
12-04 05:43:12.838  7008  7023 I BANC    : ETAPE fiche : onglet Biographie : figeage max 55 ms (duree 1575 ms)
12-04 05:43:18.804  7008  7023 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 475 ms (duree 5965 ms)
12-04 05:43:18.895  7008  7023 I BANC    : EVENEMENT textes : Saisie d'un acte | Pour : Naissance de LEGRAND Georges | Rapide | Compléter | Type d'acte | Naissance | Baptême | Mariage | Décès | Sépulture | Commune | Enregistré | Source de l'acte (facultatif) | Choisir une source... | Date (jj/mm/aaaa) | Heure | Personne concernée | Saisie pour : Naissance de LEGRAND Georges | Nom | LEGRAND | Prénoms | Georges | Homonymes : 6 – choisir ou créer | M | F | Père | ROUSSEAU | Pierre | Profession | couturière | Signe | Enregistrer | 5:43
12-04 05:43:20.970  7008  7023 I BANC    : ETAPE evenement : Mariage : figeage max 277 ms (duree 2075 ms)
12-04 05:43:25.063  7008  7023 I BANC    : ETAPE evenement : Enregistrer : figeage max 256 ms (duree 4093 ms)
12-04 05:43:27.620  7008  7023 I BANC    : ETAPE retour : figeage max 58 ms (duree 2557 ms)
12-04 05:43:29.185  7008  7023 I BANC    : ETAPE fiche : onglet Fiche : figeage max 51 ms (duree 1565 ms)
12-04 05:43:31.267  7008  7023 I BANC    : IDENTITE textes : 5:43 | Modifier la personne | Identité | Nom | LEGRAND | Prénoms | Georges | M | F | Profession | Naissance | Date (JJ/MM/AAAA) | 30/04/1975 | jj/mm/aaaa, aaaa, date républicaine ou jj/mm/aaaa julien | Heure (HH:mm) | hh:mm | Lieu (commune) | Strasbourg, Bas-Rhin | Baptême | Date | Heure | Supprimer | Annuler | Enregistrer
12-04 05:43:33.267  7008  7023 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 222 ms (duree 4082 ms)
12-04 05:43:36.343  7008  7023 I BANC    : ETAPE suppression : Supprimer : figeage max 219 ms (duree 3076 ms)
12-04 05:43:36.374  7008  7023 I BANC    : SUPPRESSION textes : 5:43 | Supprimer ? | Annuler | Supprimer
12-04 05:43:45.002  7008  7023 I BANC    : ETAPE suppression : confirmer : figeage max 1084 ms (duree 8627 ms)
12-04 05:43:50.052  7008  7023 I BANC    : BLOCAGE enregistrement initial : 5050 ms (fini=true)
12-04 05:43:51.053  7008  7023 I BANC    : ETAPE apres suppression : enregistrement : figeage max 2 ms (duree 6051 ms)
12-04 05:43:52.620  7008  7023 I BANC    : ETAPE Saisie : menu : figeage max 52 ms (duree 1567 ms)
12-04 05:43:52.634  7008  7023 I BANC    : SAISIE textes : 5:43 | Rechercher un nom ou un lieu | Aboville (511) | A–Z (5000) | Autres (3252) | ▸ | 1 | ROUSSEAU Pierre | 1943 | Fiche | 2 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 3 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 4 | BERNARD Émile | 1886 – 1927 · 1 enfant | 5 | GIRARD Louise | 1885 – 1957 · 1 enfant | 6 | VINCENT Jean | 1891 – 1922 · 1 enfant | 7 | DURAND Claire | 1887 – 1944 · 1 enfant | 8 | LEFEBVRE Auguste | 1855 – 1928 · 1 enfant | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 05:43:52.640  7008  7023 W BANC    : M · Mariage introuvable
12-04 05:43:54.140  7008  7023 I BANC    : ETAPE Saisie : acte de mariage : figeage max 1 ms (duree 1506 ms)
12-04 05:43:54.155  7008  7023 I BANC    : ACTE textes : 5:43 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 05:43:59.224  7008  7023 W BANC    : ETAPE acte : defilement : exception androidx.test.uiautomator.StaleObjectException
12-04 05:44:00.225  7008  7023 I BANC    : ETAPE acte : defilement : figeage max 157 ms (duree 6070 ms)
12-04 05:44:03.131  7008  7023 I BANC    : ETAPE retour du formulaire : figeage max 1 ms (duree 2906 ms)
12-04 05:44:04.687  7008  7023 I BANC    : ETAPE Saisie : retour au menu : figeage max 6 ms (duree 1556 ms)
12-04 05:44:04.695  7008  7023 W BANC    : Source introuvable
12-04 05:44:06.196  7008  7023 I BANC    : ETAPE Saisie : Source : figeage max 1 ms (duree 1509 ms)
12-04 05:44:06.205  7008  7023 I BANC    : SAISIE-SOURCE textes : 5:44 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 05:44:07.793  7008  7023 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 1 ms (duree 1588 ms)
12-04 05:44:07.800  7008  7023 W BANC    : Personne complete introuvable
12-04 05:44:09.300  7008  7023 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1507 ms)
12-04 05:44:09.307  7008  7023 I BANC    : PERSONNE-COMPLETE textes : 5:44 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 05:44:10.867  7008  7023 I BANC    : ETAPE Sources : menu : figeage max 35 ms (duree 1559 ms)
12-04 05:44:12.444  7008  7023 I BANC    : ETAPE Sources : Nouvelle : figeage max 39 ms (duree 1576 ms)
12-04 05:44:12.451  7008  7023 I BANC    : SOURCE textes : 5:44 | Carnet de sources | Rechercher | Nouvelle | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 05:44:17.489  7008  7023 I BANC    : BLOCAGE enregistrement initial : 5038 ms (fini=true)
12-04 05:44:18.078  7008  7023 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-04 05:44:18.100  7008  7023 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-04 05:44:27.339  7008  7023 I BANC    : DONNEES 5000 personnes ecrites
12-04 05:44:27.340  7008  7023 I BANC    : INVENTAIRE[apres preparation test 2] personnes.bin 8647872o t--1796362726s
12-04 05:44:36.994  7008  7023 I BANC    : ETAPE demarrage et deverrouillage : figeage max 600 ms (duree 9427 ms)
12-04 05:44:38.401  7008  7023 I BANC    : BLOCAGE enregistrement initial : 1407 ms (fini=true)
12-04 05:44:39.401  7008  7023 I BANC    : ETAPE fin du chargement : figeage max 96 ms (duree 2407 ms)
12-04 05:44:40.405  7008  7023 I BANC    : ETAPE donnees illisibles : restaurer si present : figeage max 1 ms (duree 1004 ms)
12-04 05:44:40.405  7008  7023 I BANC    : BILAN etape de recuperation exclue : donnees illisibles : restaurer si present = 1 ms
12-04 05:44:41.973  7008  7023 I BANC    : ETAPE Saisie : onglet : figeage max 26 ms (duree 1568 ms)
12-04 05:44:41.983  7008  7023 I BANC    : SAISIE-V0176 textes : 5:44 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 05:44:43.548  7008  7023 I BANC    : ETAPE acte rapide : ouvrir le dialogue : figeage max 109 ms (duree 1565 ms)
12-04 05:44:45.655  7008  7023 I BANC    : ETAPE acte rapide : recherche de la personne : figeage max 31 ms (duree 2107 ms)
12-04 05:44:47.221  7008  7023 I BANC    : ETAPE acte rapide : choisir un candidat : figeage max 37 ms (duree 1566 ms)
12-04 05:44:47.732  7008  7023 I BANC    : ETAPE acte rapide : date : figeage max 13 ms (duree 511 ms)
12-04 05:45:02.888  7008  7023 I BANC    : BLOCAGE enregistrement initial : 5085 ms (fini=true)
12-04 05:45:03.621  7008  7023 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-04 05:45:13.289  7008  7023 I BANC    : DONNEES 5000 personnes ecrites
12-04 05:45:22.891  7008  7023 I BANC    : ETAPE demarrage et deverrouillage : figeage max 473 ms (duree 9494 ms)
12-04 05:45:27.990  7008  7023 I BANC    : BLOCAGE enregistrement initial : 5099 ms (fini=true)
12-04 05:45:28.990  7008  7023 I BANC    : ETAPE fin du chargement : figeage max 14 ms (duree 6099 ms)
12-04 05:45:28.993  7008  7023 W BANC    : onglet introuvable : Personnes
12-04 05:45:30.493  7008  7023 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-04 05:45:30.496  7008  7023 W BANC    : onglet introuvable : Journal
12-04 05:45:31.996  7008  7023 I BANC    : ETAPE onglet Journal : figeage max 0 ms (duree 1503 ms)
12-04 05:45:31.999  7008  7023 W BANC    : onglet introuvable : Arbre
12-04 05:45:33.499  7008  7023 I BANC    : ETAPE onglet Arbre : figeage max 1 ms (duree 1503 ms)
12-04 05:45:33.502  7008  7023 W BANC    : onglet introuvable : Outils
12-04 05:45:35.002  7008  7023 I BANC    : ETAPE onglet Outils : figeage max 1 ms (duree 1503 ms)
12-04 05:45:35.005  7008  7023 W BANC    : onglet introuvable : Sources
12-04 05:45:36.505  7008  7023 I BANC    : ETAPE onglet Sources : figeage max 1 ms (duree 1503 ms)
12-04 05:45:36.509  7008  7023 W BANC    : onglet introuvable : Saisie
12-04 05:45:38.009  7008  7023 I BANC    : ETAPE onglet Saisie : figeage max 1 ms (duree 1504 ms)
12-04 05:45:38.012  7008  7023 W BANC    : onglet introuvable : Personnes
12-04 05:45:39.513  7008  7023 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1504 ms)
12-04 05:45:40.319  7008  7023 W BANC    : liste introuvable
12-04 05:45:41.319  7008  7023 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1806 ms)
12-04 05:45:42.942  7008  7023 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1623 ms)
12-04 05:45:45.482  7008  7023 I BANC    : ETAPE retour : figeage max 1 ms (duree 2539 ms)
12-04 05:45:47.288  7008  7023 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1806 ms)
12-04 05:45:50.493  7008  7023 I BANC    : ETAPE rotation paysage : figeage max 508 ms (duree 3205 ms)
12-04 05:45:52.022  7008  7023 I BANC    : ETAPE onglet Personnes en paysage : figeage max 6 ms (duree 1528 ms)
12-04 05:45:56.153  7008  7023 I BANC    : ETAPE retour portrait : figeage max 232 ms (duree 4131 ms)
12-04 05:45:57.654  7008  7023 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1501 ms)
12-04 05:46:28.328  7008  7023 W BANC    : ecran PIN introuvable
12-04 05:46:30.328  7008  7023 I BANC    : ETAPE saisie du code PIN : figeage max 2 ms (duree 32674 ms)
12-04 05:46:35.394  7008  7023 I BANC    : BLOCAGE enregistrement initial : 5066 ms (fini=true)
12-04 05:46:36.394  7008  7023 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6066 ms)
12-04 05:46:41.447  7008  7023 I BANC    : BLOCAGE enregistrement initial : 5053 ms (fini=true)
12-04 05:46:42.198  7008  7023 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-04T05:46:42" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="301.017" timestamp="2026-12-04T05:46:42" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="156.917" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="45.510">
      <failure>java.lang.AssertionError: message d'enregistrement de l'evenement absent
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$8(BancGrosFichierTest.kt:454)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda19.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:66)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:452)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="98.590" />
  </testsuite>
</testsuites>

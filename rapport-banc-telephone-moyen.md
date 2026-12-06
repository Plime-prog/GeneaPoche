# Rapport banc telephone-moyen
Sun Dec  6 12:36:10 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    468 Dec  6 12:27 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  19362 Dec  6 12:36 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  21932 Dec  6 12:36 /tmp/banc.log
-rw-r--r-- 1 runner runner  13483 Dec  6 12:27 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16550 Dec  6 12:27 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 152811 Dec  6 12:36 /tmp/kotlin-daemon.2026-12-06.12-28-01-101.00.log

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


BUILD FAILED in 8m 32s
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
INFO         | Boot completed in 42533 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.

== logcat BANC
--------- beginning of main
12-06 12:29:43.367  6762  6777 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-06 12:29:51.933  6762  6777 I BANC    : DONNEES 5000 personnes ecrites
12-06 12:30:03.614  6762  6777 I BANC    : ETAPE demarrage et deverrouillage : figeage max 980 ms (duree 11488 ms)
12-06 12:30:06.109  6762  6777 I BANC    : BLOCAGE enregistrement initial : 2495 ms (fini=true)
12-06 12:30:07.109  6762  6777 I BANC    : ETAPE fin du chargement : figeage max 195 ms (duree 3495 ms)
12-06 12:30:08.676  6762  6777 I BANC    : ETAPE onglet Personnes : figeage max 242 ms (duree 1567 ms)
12-06 12:30:08.729  6762  6777 W BANC    : champ de recherche introuvable : 12:30 | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | · | 1 | LEGRAND Georges | 1975 | Fiche | ▸ | 2 | ROUSSEAU Pierre | 1943 · 1 enfant | 3 | ROUSSEL Élisabeth | 1947 · 1 enfant | 4 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 5 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 6 | ROBERT Auguste | 1919 – 1982 · 2 enfants | 7 | GARCIA Madeleine | 1913 – 1989 · 2 enfants | 8 | BERNARD Émile | 1886 – 1927 · 1 enfant | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 12:30:10.229  6762  6777 I BANC    : ETAPE recherche : clic dans le champ : figeage max 1 ms (duree 1553 ms)
12-06 12:30:11.736  6762  6777 I BANC    : ETAPE recherche : taper un nom : figeage max 71 ms (duree 1506 ms)
12-06 12:30:13.257  6762  6777 I BANC    : ETAPE recherche : effacer : figeage max 51 ms (duree 1521 ms)
12-06 12:30:14.874  6762  6777 I BANC    : ETAPE recherche : clavier : figeage max 1 ms (duree 1617 ms)
12-06 12:30:16.382  6762  6777 I BANC    : ETAPE recherche : taper un lieu : figeage max 1 ms (duree 1508 ms)
12-06 12:30:17.896  6762  6777 I BANC    : ETAPE recherche : effacer le lieu : figeage max 10 ms (duree 1514 ms)
12-06 12:30:19.511  6762  6777 I BANC    : ETAPE recherche : clavier 2 : figeage max 1 ms (duree 1615 ms)
12-06 12:30:21.078  6762  6777 I BANC    : ETAPE Journal : figeage max 117 ms (duree 1567 ms)
12-06 12:30:22.626  6762  6777 I BANC    : ETAPE Journal : Stat. : figeage max 325 ms (duree 1548 ms)
12-06 12:30:24.199  6762  6777 I BANC    : ETAPE Journal : Synthèse : figeage max 55 ms (duree 1573 ms)
12-06 12:30:25.784  6762  6777 I BANC    : ETAPE Journal : Recherches : figeage max 95 ms (duree 1583 ms)
12-06 12:30:27.365  6762  6777 I BANC    : ETAPE Journal : Priorités : figeage max 53 ms (duree 1582 ms)
12-06 12:30:28.938  6762  6777 I BANC    : ETAPE Journal : Manques : figeage max 207 ms (duree 1573 ms)
12-06 12:30:30.520  6762  6777 I BANC    : ETAPE Journal : Toutes : figeage max 59 ms (duree 1582 ms)
12-06 12:30:32.155  6762  6777 I BANC    : ETAPE Journal : puce Taches : figeage max 309 ms (duree 1634 ms)
12-06 12:30:32.628  6762  6777 W BANC    : duree introuvable : 5 min : 12:30 | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | Que faire en 10 minutes ce soir ? | 5 min | 10 min | 20 min | 30 min | 60 min | Toutes les tâches : 5484 | + Nouvelle tâche | Toutes (5484) | À faire (5484) | En cours (0) | 1 | Rechercher l'acte de mariage de LEGRAND Georges | LEGRAND Georges · À faire · priorité normale | Rechercher le conjoint de LEGRAND Georges | Rechercher les enfants de LEGRAND Georges | 6.2.1 | Rechercher l'acte de mariage de GARCIA Charles | GARCIA Charles · À faire · priorité normale | Rechercher le conjoint de GARCIA Charles | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 12:30:34.128  6762  6777 I BANC    : ETAPE taches minutees : 5 min : figeage max 1 ms (duree 1973 ms)
12-06 12:30:35.701  6762  6777 I BANC    : ETAPE taches minutees : 10 min : figeage max 9 ms (duree 1573 ms)
12-06 12:30:37.259  6762  6777 I BANC    : ETAPE taches minutees : 20 min : figeage max 31 ms (duree 1558 ms)
12-06 12:30:38.825  6762  6777 I BANC    : ETAPE taches minutees : 30 min : figeage max 31 ms (duree 1565 ms)
12-06 12:30:40.396  6762  6777 I BANC    : ETAPE taches minutees : 60 min : figeage max 14 ms (duree 1572 ms)
12-06 12:30:41.964  6762  6777 I BANC    : ETAPE taches minutees : 10 min : figeage max 48 ms (duree 1567 ms)
12-06 12:30:58.134  6762  6777 I BANC    : ETAPE taches : defilement : figeage max 49 ms (duree 16170 ms)
12-06 12:30:59.701  6762  6777 I BANC    : ETAPE retour a Personnes : figeage max 122 ms (duree 1567 ms)
12-06 12:31:01.331  6762  6777 I BANC    : ETAPE ouvrir une fiche : figeage max 76 ms (duree 1630 ms)
12-06 12:31:01.354  6762  6777 I BANC    : FICHE textes : 12:31 | Fiche | Biographie | Recherches (3) | 1975 –   (vivant présumé) | Né le 30/04/1975 à Strasbourg, Bas-Rhin |   Identité certifiée   |   2/2 renseignés   |   3 recherches   | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | couturière | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | marin | Conjoint(s) | 0 union | ▼ | Enfant(s) | 0 enfant | Sources (0) | Repères généalogiques | 2 repère(s) | Notes | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 12:31:02.914  6762  6777 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 115 ms (duree 1560 ms)
12-06 12:31:11.383  6762  6777 W BANC    : bouton Ajouter un enfant introuvable
12-06 12:31:12.883  6762  6777 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 68 ms (duree 9969 ms)
12-06 12:31:12.891  6762  6777 W BANC    : Saisir un enfant introuvable
12-06 12:31:14.391  6762  6777 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 0 ms (duree 1508 ms)
12-06 12:31:14.397  6762  6777 I BANC    : champs de saisie : 0
12-06 12:31:14.411  6762  6777 W BANC    : Enregistrer introuvable : 12:31 | Fiche | Biographie | Recherches (3) | 1975 –   (vivant présumé) | Né le 30/04/1975 à Strasbourg, Bas-Rhin |   Identité certifiée   |   2/2 renseignés   |   3 recherches   | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | couturière | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | marin | Conjoint(s) | 0 union | ▼ | Enfant(s) | 0 enfant | Aucun enfant renseigné. | Ajouter un enfant | Sources (0) | Repères généalogiques | 2 repère(s) | Notes | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 12:31:18.411  6762  6777 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 1 ms (duree 4020 ms)
12-06 12:31:19.975  6762  6777 I BANC    : ETAPE fiche : onglet Biographie : figeage max 55 ms (duree 1564 ms)
12-06 12:31:28.423  6762  6777 W BANC    : bouton Ajouter un evenement introuvable
12-06 12:31:29.923  6762  6777 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 73 ms (duree 9948 ms)
12-06 12:31:29.931  6762  6777 I BANC    : EVENEMENT textes : 12:31 | Fiche | Biographie | Recherches (3) | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | ▶ | Sa vie | Georges est né sous : Cinquième République. | Chronologie | Histoire | 30/04/1975 N à Strasbourg, Bas-Rhin | à vérifier | partiel | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 12:31:29.934  6762  6777 W BANC    : puce Mariage introuvable
12-06 12:31:31.434  6762  6777 I BANC    : ETAPE evenement : Mariage : figeage max 1 ms (duree 1503 ms)
12-06 12:31:39.863  6762  6777 W BANC    : Enregistrer introuvable
12-06 12:31:43.863  6762  6777 I BANC    : ETAPE evenement : Enregistrer : figeage max 72 ms (duree 12429 ms)
12-06 12:31:46.422  6762  6777 I BANC    : ETAPE retour : figeage max 45 ms (duree 2559 ms)
12-06 12:31:47.979  6762  6777 I BANC    : ETAPE fiche : onglet Fiche : figeage max 51 ms (duree 1556 ms)
12-06 12:31:50.000  6762  6777 I BANC    : IDENTITE textes : 12:31 | Modifier la personne | Identité | Nom | LEGRAND | Prénoms | Georges | M | F | Profession | Naissance | Date (JJ/MM/AAAA) | 30/04/1975 | jj/mm/aaaa, aaaa, date républicaine ou jj/mm/aaaa julien | Heure (HH:mm) | hh:mm | Lieu (commune) | Strasbourg, Bas-Rhin | Baptême | Date | Heure | Supprimer | Annuler | Enregistrer
12-06 12:31:52.002  6762  6777 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 186 ms (duree 4024 ms)
12-06 12:31:55.057  6762  6777 I BANC    : ETAPE suppression : Supprimer : figeage max 181 ms (duree 3055 ms)
12-06 12:31:55.078  6762  6777 I BANC    : SUPPRESSION textes : 12:31 | Supprimer ? | Annuler | Supprimer
12-06 12:32:03.712  6762  6777 I BANC    : ETAPE suppression : confirmer : figeage max 1183 ms (duree 8634 ms)
12-06 12:32:08.739  6762  6777 I BANC    : BLOCAGE enregistrement initial : 5026 ms (fini=true)
12-06 12:32:09.739  6762  6777 I BANC    : ETAPE apres suppression : enregistrement : figeage max 1 ms (duree 6027 ms)
12-06 12:32:11.279  6762  6777 I BANC    : ETAPE Saisie : menu : figeage max 53 ms (duree 1539 ms)
12-06 12:32:11.293  6762  6777 I BANC    : SAISIE textes : 12:32 | Rechercher un nom ou un lieu | Aboville (511) | A–Z (4999) | Autres (3251) | ▸ | 1 | ROUSSEAU Pierre | 1943 | Fiche | 2 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 3 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 4 | BERNARD Émile | 1886 – 1927 · 1 enfant | 5 | GIRARD Louise | 1885 – 1957 · 1 enfant | 6 | VINCENT Jean | 1891 – 1922 · 1 enfant | 7 | DURAND Claire | 1887 – 1944 · 1 enfant | 8 | LEFEBVRE Auguste | 1855 – 1928 · 1 enfant | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 12:32:12.844  6762  6777 I BANC    : ETAPE Saisie : acte de mariage : figeage max 349 ms (duree 1551 ms)
12-06 12:32:12.868  6762  6777 I BANC    : ACTE textes : 12:32 | Image à transcrire | Saisie d'un acte | Aucune personne sélectionnée | Choisir | Rapide | Compléter | Type d'acte | Naissance | Baptême | Mariage | Décès | Sépulture | Commune | Enregistrer | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 12:32:28.991  6762  6777 I BANC    : ETAPE acte : defilement : figeage max 1 ms (duree 16122 ms)
12-06 12:32:31.518  6762  6777 I BANC    : ETAPE retour du formulaire : figeage max 20 ms (duree 2527 ms)
12-06 12:32:33.073  6762  6777 I BANC    : ETAPE Saisie : retour au menu : figeage max 1 ms (duree 1555 ms)
12-06 12:32:33.078  6762  6777 W BANC    : Source introuvable
12-06 12:32:34.579  6762  6777 I BANC    : ETAPE Saisie : Source : figeage max 1 ms (duree 1505 ms)
12-06 12:32:34.589  6762  6777 I BANC    : SAISIE-SOURCE textes : 12:32 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 12:32:36.174  6762  6777 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 26 ms (duree 1585 ms)
12-06 12:32:36.180  6762  6777 W BANC    : Personne complete introuvable
12-06 12:32:37.681  6762  6777 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1506 ms)
12-06 12:32:37.690  6762  6777 I BANC    : PERSONNE-COMPLETE textes : 12:32 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 12:32:39.254  6762  6777 I BANC    : ETAPE Sources : menu : figeage max 33 ms (duree 1564 ms)
12-06 12:32:40.824  6762  6777 I BANC    : ETAPE Sources : Nouvelle : figeage max 22 ms (duree 1570 ms)
12-06 12:32:40.831  6762  6777 I BANC    : SOURCE textes : 12:32 | Carnet de sources | Rechercher | Nouvelle | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 12:32:45.891  6762  6777 I BANC    : BLOCAGE enregistrement initial : 5060 ms (fini=true)
12-06 12:32:46.309  6762  6777 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-06 12:32:46.342  6762  6777 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-06 12:32:55.363  6762  6777 I BANC    : DONNEES 5000 personnes ecrites
12-06 12:32:55.363  6762  6777 I BANC    : INVENTAIRE[apres preparation test 2] personnes.bin 8647872o t--1796560013s
12-06 12:33:04.889  6762  6777 I BANC    : ETAPE demarrage et deverrouillage : figeage max 591 ms (duree 9402 ms)
12-06 12:33:05.985  6762  6777 I BANC    : BLOCAGE enregistrement initial : 1095 ms (fini=true)
12-06 12:33:06.986  6762  6777 I BANC    : ETAPE fin du chargement : figeage max 47 ms (duree 2096 ms)
12-06 12:33:08.028  6762  6777 I BANC    : ETAPE donnees illisibles : restaurer si present : figeage max 1 ms (duree 1041 ms)
12-06 12:33:08.028  6762  6777 I BANC    : BILAN etape de recuperation exclue : donnees illisibles : restaurer si present = 1 ms
12-06 12:33:09.583  6762  6777 I BANC    : ETAPE Saisie : onglet : figeage max 51 ms (duree 1554 ms)
12-06 12:33:09.594  6762  6777 I BANC    : SAISIE-V0176 textes : 12:33 | Synthèse | Recherches | Stat. | Actualiser le diagnostic | Recherches en cours : 934 | À corriger : 39 saisie(s) d'ancienne version | PETIT Françoise : lieu non conforme | Saint-Pétersbourg, Russie | → Saint-Pétersbourg, Brussieu, 69031, Rhône | Corriger | Fiche | PETIT François : lieu non conforme | GUERIN Louise : lieu non conforme | FRANCOIS Alfred : lieu non conforme | FRANCOIS Claire : lieu non conforme | LEGRAND Jacques : lieu non conforme | DUPONT Marie : lieu non conforme | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 12:33:11.170  6762  6777 I BANC    : ETAPE acte rapide : ouvrir le dialogue : figeage max 181 ms (duree 1576 ms)
12-06 12:33:13.278  6762  6777 I BANC    : ETAPE acte rapide : recherche de la personne : figeage max 9 ms (duree 2107 ms)
12-06 12:33:13.295  6762  6777 I BANC    : CANDIDAT : MARTINEZ Paul – N. 14/12/1858 – D. 30/10/1919
12-06 12:33:14.869  6762  6777 I BANC    : ETAPE acte rapide : choisir un candidat : figeage max 38 ms (duree 1591 ms)
12-06 12:33:15.378  6762  6777 I BANC    : ETAPE acte rapide : date : figeage max 5 ms (duree 509 ms)
12-06 12:33:28.682  6762  6777 I BANC    : ANNULATION-ENREGISTREMENT ok=false message=
12-06 12:33:33.746  6762  6777 I BANC    : BLOCAGE enregistrement initial : 5065 ms (fini=true)
12-06 12:33:52.745  6762  6777 I BANC    : ACTE-RAPIDE-VERIFIE-DANS-FICHE
12-06 12:33:53.245  6762  6777 I BANC    : ETAPE acte rapide : enregistrer : figeage max 192 ms (duree 37867 ms)
12-06 12:33:56.375  6762  6777 I BANC    : ETAPE retour a la Saisie : figeage max 90 ms (duree 3130 ms)
12-06 12:33:57.247  6762  6777 I BANC    : ETAPE acte naissance : ouvrir le formulaire : figeage max 261 ms (duree 872 ms)
12-06 12:33:57.259  6762  6777 I BANC    : ACTE champs de saisie : 0
12-06 12:33:57.760  6762  6777 I BANC    : ETAPE acte naissance : remplir le formulaire : figeage max 0 ms (duree 512 ms)
12-06 12:34:08.384  6762  6777 I BANC    : ETAPE acte naissance : enregistrer : figeage max 1 ms (duree 10623 ms)
12-06 12:34:13.466  6762  6777 I BANC    : BLOCAGE enregistrement initial : 5081 ms (fini=true)
12-06 12:34:14.966  6762  6777 I BANC    : ETAPE acte naissance : enregistrement en arriere-plan : figeage max 1 ms (duree 6582 ms)
12-06 12:34:20.733  6762  6777 I BANC    : ETAPE verification : la fiche creee est dans Personnes : figeage max 108 ms (duree 5767 ms)
12-06 12:34:22.319  6762  6777 I BANC    : ETAPE Sources : onglet : figeage max 40 ms (duree 1585 ms)
12-06 12:34:22.375  6762  6777 W BANC    : NOUVELLE-KO textes : 12:34 | Carnet de sources | Retour | Nouvelle source | Titre (référence complète) | Suggérer le titre à partir des champs | Type de document | Acte de naissance | Acte de baptême | Acte de mariage | Commune | Période (1872, 1860-1872) | Dépôt (Archives départementales du Cher...) | Cote (4 E 1234) | Lien Internet (facultatif, jamais nécessaire) | Transcription | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 12:34:28.460  6762  6777 I BANC    : BLOCAGE enregistrement initial : 5026 ms (fini=true)
12-06 12:34:29.222  6762  6777 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-06 12:34:38.500  6762  6777 I BANC    : DONNEES 5000 personnes ecrites
12-06 12:34:47.956  6762  6777 I BANC    : ETAPE demarrage et deverrouillage : figeage max 690 ms (duree 9329 ms)
12-06 12:34:52.978  6762  6777 I BANC    : BLOCAGE enregistrement initial : 5022 ms (fini=true)
12-06 12:34:53.978  6762  6777 I BANC    : ETAPE fin du chargement : figeage max 1 ms (duree 6022 ms)
12-06 12:34:53.982  6762  6777 W BANC    : onglet introuvable : Personnes
12-06 12:34:55.482  6762  6777 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1504 ms)
12-06 12:34:55.485  6762  6777 W BANC    : onglet introuvable : Journal
12-06 12:34:56.985  6762  6777 I BANC    : ETAPE onglet Journal : figeage max 1 ms (duree 1503 ms)
12-06 12:34:56.988  6762  6777 W BANC    : onglet introuvable : Arbre
12-06 12:34:58.488  6762  6777 I BANC    : ETAPE onglet Arbre : figeage max 1 ms (duree 1503 ms)
12-06 12:34:58.491  6762  6777 W BANC    : onglet introuvable : Outils
12-06 12:34:59.991  6762  6777 I BANC    : ETAPE onglet Outils : figeage max 1 ms (duree 1503 ms)
12-06 12:34:59.995  6762  6777 W BANC    : onglet introuvable : Sources
12-06 12:35:01.495  6762  6777 I BANC    : ETAPE onglet Sources : figeage max 1 ms (duree 1504 ms)
12-06 12:35:01.499  6762  6777 W BANC    : onglet introuvable : Saisie
12-06 12:35:02.999  6762  6777 I BANC    : ETAPE onglet Saisie : figeage max 1 ms (duree 1504 ms)
12-06 12:35:03.003  6762  6777 W BANC    : onglet introuvable : Personnes
12-06 12:35:04.504  6762  6777 I BANC    : ETAPE onglet Personnes : figeage max 0 ms (duree 1504 ms)
12-06 12:35:05.310  6762  6777 W BANC    : liste introuvable
12-06 12:35:06.311  6762  6777 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1806 ms)
12-06 12:35:07.931  6762  6777 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1621 ms)
12-06 12:35:10.466  6762  6777 I BANC    : ETAPE retour : figeage max 1 ms (duree 2535 ms)
12-06 12:35:12.273  6762  6777 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1807 ms)
12-06 12:35:15.477  6762  6777 I BANC    : ETAPE rotation paysage : figeage max 412 ms (duree 3203 ms)
12-06 12:35:16.993  6762  6777 I BANC    : ETAPE onglet Personnes en paysage : figeage max 1 ms (duree 1516 ms)
12-06 12:35:21.097  6762  6777 I BANC    : ETAPE retour portrait : figeage max 244 ms (duree 4103 ms)
12-06 12:35:22.597  6762  6777 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1501 ms)
12-06 12:35:53.221  6762  6777 W BANC    : ecran PIN introuvable
12-06 12:35:55.221  6762  6777 I BANC    : ETAPE saisie du code PIN : figeage max 1 ms (duree 32624 ms)
12-06 12:36:00.606  6762  6777 I BANC    : BLOCAGE enregistrement initial : 5385 ms (fini=true)
12-06 12:36:01.606  6762  6777 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6385 ms)
12-06 12:36:06.630  6762  6777 I BANC    : BLOCAGE enregistrement initial : 5024 ms (fini=true)
12-06 12:36:06.877  6762  6777 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-06T12:36:07" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="383.593" timestamp="2026-12-06T12:36:07" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="183.054" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="102.884">
      <failure>java.lang.AssertionError: bouton Nouvelle introuvable
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$16(BancGrosFichierTest.kt:623)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda7.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:67)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:615)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="97.655" />
  </testsuite>
</testsuites>

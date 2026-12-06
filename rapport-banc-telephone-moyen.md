# Rapport banc telephone-moyen
Sun Dec  6 13:46:07 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    470 Dec  6 13:35 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  19485 Dec  6 13:46 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  21964 Dec  6 13:46 /tmp/banc.log
-rw-r--r-- 1 runner runner  13483 Dec  6 13:36 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16550 Dec  6 13:36 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 153010 Dec  6 13:46 /tmp/kotlin-daemon.2026-12-06.13-36-55-598.00.log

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


BUILD FAILED in 9m 41s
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
INFO         | Boot completed in 47336 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.

== logcat BANC
--------- beginning of main
12-06 13:39:28.608  7335  7350 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-06 13:39:40.757  7335  7350 I BANC    : DONNEES 5000 personnes ecrites
12-06 13:39:53.828  7335  7350 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1374 ms (duree 12863 ms)
12-06 13:39:57.640  7335  7350 I BANC    : BLOCAGE enregistrement initial : 3812 ms (fini=true)
12-06 13:39:58.640  7335  7350 I BANC    : ETAPE fin du chargement : figeage max 183 ms (duree 4812 ms)
12-06 13:40:00.222  7335  7350 I BANC    : ETAPE onglet Personnes : figeage max 310 ms (duree 1582 ms)
12-06 13:40:00.655  7335  7350 W BANC    : champ de recherche introuvable : 1:40 | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | · | 1 | LEGRAND Georges | 1975 | Fiche | ▸ | 2 | ROUSSEAU Pierre | 1943 · 1 enfant | 3 | ROUSSEL Élisabeth | 1947 · 1 enfant | 4 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 5 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 6 | ROBERT Auguste | 1919 – 1982 · 2 enfants | 7 | GARCIA Madeleine | 1913 – 1989 · 2 enfants | 8 | BERNARD Émile | 1886 – 1927 · 1 enfant | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 13:40:02.156  7335  7350 I BANC    : ETAPE recherche : clic dans le champ : figeage max 1 ms (duree 1933 ms)
12-06 13:40:03.661  7335  7350 I BANC    : ETAPE recherche : taper un nom : figeage max 110 ms (duree 1506 ms)
12-06 13:40:05.171  7335  7350 I BANC    : ETAPE recherche : effacer : figeage max 86 ms (duree 1509 ms)
12-06 13:40:06.780  7335  7350 I BANC    : ETAPE recherche : clavier : figeage max 1 ms (duree 1609 ms)
12-06 13:40:08.289  7335  7350 I BANC    : ETAPE recherche : taper un lieu : figeage max 35 ms (duree 1509 ms)
12-06 13:40:09.796  7335  7350 I BANC    : ETAPE recherche : effacer le lieu : figeage max 71 ms (duree 1507 ms)
12-06 13:40:11.409  7335  7350 I BANC    : ETAPE recherche : clavier 2 : figeage max 4 ms (duree 1613 ms)
12-06 13:40:12.957  7335  7350 I BANC    : ETAPE Journal : figeage max 91 ms (duree 1548 ms)
12-06 13:40:12.965  7335  7350 W BANC    : puce introuvable : Stat.
12-06 13:40:14.465  7335  7350 I BANC    : ETAPE Journal : Stat. : figeage max 1 ms (duree 1508 ms)
12-06 13:40:16.024  7335  7350 I BANC    : ETAPE Journal : Synthèse : figeage max 56 ms (duree 1559 ms)
12-06 13:40:17.619  7335  7350 I BANC    : ETAPE Journal : Recherches : figeage max 158 ms (duree 1595 ms)
12-06 13:40:17.629  7335  7350 W BANC    : puce introuvable : Priorités
12-06 13:40:19.129  7335  7350 I BANC    : ETAPE Journal : Priorités : figeage max 0 ms (duree 1510 ms)
12-06 13:40:20.692  7335  7350 I BANC    : ETAPE Journal : Manques : figeage max 371 ms (duree 1562 ms)
12-06 13:40:22.255  7335  7350 I BANC    : ETAPE Journal : Toutes : figeage max 114 ms (duree 1563 ms)
12-06 13:40:23.797  7335  7350 I BANC    : ETAPE Journal : puce Taches : figeage max 403 ms (duree 1542 ms)
12-06 13:40:23.861  7335  7350 W BANC    : duree introuvable : 5 min : 1:40 | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | Que faire en 10 minutes ce soir ? | 5 min | 10 min | 20 min | 30 min | 60 min | Toutes les tâches : 5484 | + Nouvelle tâche | Toutes (5484) | À faire (5484) | En cours (0) | 1 | Rechercher l'acte de mariage de LEGRAND Georges | LEGRAND Georges · À faire · priorité normale | Rechercher le conjoint de LEGRAND Georges | Rechercher les enfants de LEGRAND Georges | 6.2.1 | Rechercher l'acte de mariage de GARCIA Charles | GARCIA Charles · À faire · priorité normale | Rechercher le conjoint de GARCIA Charles | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 13:40:25.361  7335  7350 I BANC    : ETAPE taches minutees : 5 min : figeage max 1 ms (duree 1564 ms)
12-06 13:40:26.923  7335  7350 I BANC    : ETAPE taches minutees : 10 min : figeage max 38 ms (duree 1562 ms)
12-06 13:40:28.499  7335  7350 I BANC    : ETAPE taches minutees : 20 min : figeage max 62 ms (duree 1575 ms)
12-06 13:40:30.063  7335  7350 I BANC    : ETAPE taches minutees : 30 min : figeage max 34 ms (duree 1564 ms)
12-06 13:40:31.622  7335  7350 I BANC    : ETAPE taches minutees : 60 min : figeage max 37 ms (duree 1559 ms)
12-06 13:40:33.176  7335  7350 I BANC    : ETAPE taches minutees : 10 min : figeage max 30 ms (duree 1553 ms)
12-06 13:40:49.394  7335  7350 I BANC    : ETAPE taches : defilement : figeage max 60 ms (duree 16218 ms)
12-06 13:40:50.967  7335  7350 I BANC    : ETAPE retour a Personnes : figeage max 129 ms (duree 1573 ms)
12-06 13:40:52.613  7335  7350 I BANC    : ETAPE ouvrir une fiche : figeage max 140 ms (duree 1646 ms)
12-06 13:40:52.668  7335  7350 I BANC    : FICHE textes : 1:40 | Fiche | Biographie | Recherches (3) | 1975 –   (vivant présumé) | Né le 30/04/1975 à Strasbourg, Bas-Rhin |   Identité certifiée   |   2/2 renseignés   |   3 recherches   | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | couturière | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | marin | Conjoint(s) | 0 union | ▼ | Enfant(s) | 0 enfant | Sources (0) | Repères généalogiques | 2 repère(s) | Notes | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 13:40:54.243  7335  7350 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 117 ms (duree 1575 ms)
12-06 13:40:58.011  7335  7350 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 117 ms (duree 3768 ms)
12-06 13:41:00.165  7335  7350 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 176 ms (duree 2154 ms)
12-06 13:41:00.621  7335  7350 I BANC    : champs de saisie : 3
12-06 13:41:05.352  7335  7350 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 308 ms (duree 5186 ms)
12-06 13:41:06.939  7335  7350 I BANC    : ETAPE fiche : onglet Biographie : figeage max 119 ms (duree 1587 ms)
12-06 13:41:12.840  7335  7350 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 647 ms (duree 5901 ms)
12-06 13:41:12.944  7335  7350 I BANC    : EVENEMENT textes : Saisie d'un acte | Pour : Naissance de LEGRAND Georges | Rapide | Compléter | Type d'acte | Naissance | Baptême | Mariage | Décès | Sépulture | Commune | Enregistré | Source de l'acte (facultatif) | Choisir une source... | Date (jj/mm/aaaa) | Heure | Personne concernée | Saisie pour : Naissance de LEGRAND Georges | Nom | LEGRAND | Prénoms | Georges | Homonymes : 6 – choisir ou créer | M | F | Père | ROUSSEAU | Pierre | Profession | couturière | Signe | Enregistrer | 1:41
12-06 13:41:15.012  7335  7350 I BANC    : ETAPE evenement : Mariage : figeage max 301 ms (duree 2068 ms)
12-06 13:41:19.083  7335  7350 I BANC    : ETAPE evenement : Enregistrer : figeage max 229 ms (duree 4071 ms)
12-06 13:41:21.646  7335  7350 I BANC    : ETAPE retour : figeage max 179 ms (duree 2562 ms)
12-06 13:41:23.218  7335  7350 I BANC    : ETAPE fiche : onglet Fiche : figeage max 91 ms (duree 1573 ms)
12-06 13:41:25.430  7335  7350 I BANC    : IDENTITE textes : Modifier la personne | Identité | Nom | LEGRAND | Prénoms | Georges | M | F | Profession | Naissance | Date (JJ/MM/AAAA) | 30/04/1975 | jj/mm/aaaa, aaaa, date républicaine ou jj/mm/aaaa julien | Heure (HH:mm) | hh:mm | Lieu (commune) | Strasbourg, Bas-Rhin | Baptême | Date | Heure | Supprimer | Annuler | Enregistrer | 1:41
12-06 13:41:27.430  7335  7350 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 212 ms (duree 4212 ms)
12-06 13:41:30.493  7335  7350 I BANC    : ETAPE suppression : Supprimer : figeage max 211 ms (duree 3062 ms)
12-06 13:41:30.528  7335  7350 I BANC    : SUPPRESSION textes : Supprimer ? | Annuler | Supprimer | 1:41
12-06 13:41:32.662  7335  7392 W BANC    : PILE figeage 1508 ms : haut = TrieIterator.fillPathIfNeeded:44 < TrieIterator.next:74 < PersistentVectorIterator.next:25 < AbstractList$Companion.orderedEquals$kotlin_stdlib:172
12-06 13:41:32.663  7335  7392 W BANC    : PILE app : MainActivityKt.AppEcran$supprimer:648 < MainActivityKt.AppEcran$lambda$165$9:2420 < MainActivityKt.$r8$lambda$W2sZkqXl0cI1Sj6ESa5zHKtcXDg:0 < MainActivityKt$$ExternalSyntheticLambda12.invoke:0 < EcranApplicationKt.EcranApplication$lambda$0$0$90$0$0:1850 < EcranApplicationKt.$r8$lambda$99PP-bx4_MndOysY81mP6QQvgUc:0 < EcranApplicationKt$$ExternalSyntheticLambda81.invoke:0
12-06 13:41:39.146  7335  7350 I BANC    : ETAPE suppression : confirmer : figeage max 1934 ms (duree 8617 ms)
12-06 13:41:44.199  7335  7350 I BANC    : BLOCAGE enregistrement initial : 5052 ms (fini=true)
12-06 13:41:45.199  7335  7350 I BANC    : ETAPE apres suppression : enregistrement : figeage max 1 ms (duree 6053 ms)
12-06 13:41:46.773  7335  7350 I BANC    : ETAPE Saisie : menu : figeage max 32 ms (duree 1573 ms)
12-06 13:41:46.786  7335  7350 I BANC    : SAISIE textes : 1:41 | Rechercher un nom ou un lieu | Aboville (511) | A–Z (5000) | Autres (3252) | ▸ | 1 | ROUSSEAU Pierre | 1943 | Fiche | 2 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 3 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 4 | BERNARD Émile | 1886 – 1927 · 1 enfant | 5 | GIRARD Louise | 1885 – 1957 · 1 enfant | 6 | VINCENT Jean | 1891 – 1922 · 1 enfant | 7 | DURAND Claire | 1887 – 1944 · 1 enfant | 8 | LEFEBVRE Auguste | 1855 – 1928 · 1 enfant | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 13:41:48.360  7335  7350 I BANC    : ETAPE Saisie : acte de mariage : figeage max 339 ms (duree 1574 ms)
12-06 13:41:48.370  7335  7350 I BANC    : ACTE textes : 1:41 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 13:42:04.540  7335  7350 I BANC    : ETAPE acte : defilement : figeage max 11 ms (duree 16170 ms)
12-06 13:42:07.066  7335  7350 I BANC    : ETAPE retour du formulaire : figeage max 31 ms (duree 2526 ms)
12-06 13:42:08.657  7335  7350 I BANC    : ETAPE Saisie : retour au menu : figeage max 6 ms (duree 1591 ms)
12-06 13:42:08.674  7335  7350 W BANC    : Source introuvable
12-06 13:42:10.174  7335  7350 I BANC    : ETAPE Saisie : Source : figeage max 0 ms (duree 1517 ms)
12-06 13:42:10.181  7335  7350 I BANC    : SAISIE-SOURCE textes : 1:42 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 13:42:11.786  7335  7350 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 20 ms (duree 1605 ms)
12-06 13:42:11.802  7335  7350 W BANC    : Personne complete introuvable
12-06 13:42:13.302  7335  7350 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1516 ms)
12-06 13:42:13.311  7335  7350 I BANC    : PERSONNE-COMPLETE textes : 1:42 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 13:42:14.872  7335  7350 I BANC    : ETAPE Sources : menu : figeage max 56 ms (duree 1561 ms)
12-06 13:42:16.427  7335  7350 I BANC    : ETAPE Sources : Nouvelle : figeage max 34 ms (duree 1554 ms)
12-06 13:42:16.439  7335  7350 I BANC    : SOURCE textes : 1:42 | Carnet de sources | Rechercher | Nouvelle | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 13:42:21.445  7335  7350 I BANC    : BLOCAGE enregistrement initial : 5005 ms (fini=true)
12-06 13:42:21.986  7335  7350 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 5000 ms
12-06 13:42:22.021  7335  7350 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-06 13:42:34.367  7335  7350 I BANC    : DONNEES 5000 personnes ecrites
12-06 13:42:34.367  7335  7350 I BANC    : INVENTAIRE[apres preparation test 2] personnes.bin 8647872o t--1796564134s
12-06 13:42:44.983  7335  7350 I BANC    : ETAPE demarrage et deverrouillage : figeage max 833 ms (duree 10507 ms)
12-06 13:42:46.992  7335  7350 I BANC    : BLOCAGE enregistrement initial : 2009 ms (fini=true)
12-06 13:42:47.992  7335  7350 I BANC    : ETAPE fin du chargement : figeage max 124 ms (duree 3009 ms)
12-06 13:42:48.997  7335  7350 I BANC    : ETAPE donnees illisibles : restaurer si present : figeage max 0 ms (duree 1004 ms)
12-06 13:42:48.997  7335  7350 I BANC    : BILAN etape de recuperation exclue : donnees illisibles : restaurer si present = 0 ms
12-06 13:42:50.563  7335  7350 I BANC    : ETAPE Saisie : onglet : figeage max 36 ms (duree 1566 ms)
12-06 13:42:50.591  7335  7350 I BANC    : SAISIE-V0176 textes : 1:42 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 13:42:52.191  7335  7350 I BANC    : ETAPE acte rapide : ouvrir le dialogue : figeage max 160 ms (duree 1600 ms)
12-06 13:42:54.298  7335  7350 I BANC    : ETAPE acte rapide : recherche de la personne : figeage max 69 ms (duree 2107 ms)
12-06 13:42:54.310  7335  7350 I BANC    : CANDIDAT : MARTINEZ Paul – N. 14/12/1858 – D. 30/10/1919
12-06 13:42:55.880  7335  7350 I BANC    : ETAPE acte rapide : choisir un candidat : figeage max 95 ms (duree 1582 ms)
12-06 13:42:56.394  7335  7350 I BANC    : ETAPE acte rapide : date : figeage max 0 ms (duree 514 ms)
12-06 13:43:10.310  7335  7350 I BANC    : ANNULATION-ENREGISTREMENT ok=false message=
12-06 13:43:15.357  7335  7350 I BANC    : BLOCAGE enregistrement initial : 5046 ms (fini=true)
12-06 13:43:35.379  7335  7350 I BANC    : ACTE-RAPIDE-VERIFIE-DANS-FICHE
12-06 13:43:35.879  7335  7350 I BANC    : ETAPE acte rapide : enregistrer : figeage max 253 ms (duree 39485 ms)
12-06 13:43:39.037  7335  7350 I BANC    : ETAPE retour a la Saisie : figeage max 144 ms (duree 3157 ms)
12-06 13:43:39.058  7335  7350 W BANC    : PUCE-N-KO textes : 1:43 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 13:43:40.992  7335  7350 I BANC    : ETAPE acte naissance : ouvrir le formulaire : figeage max 423 ms (duree 1955 ms)
12-06 13:43:41.001  7335  7350 I BANC    : ACTE champs de saisie : 1
12-06 13:43:41.504  7335  7350 I BANC    : ETAPE acte naissance : remplir le formulaire : figeage max 202 ms (duree 512 ms)
12-06 13:43:52.089  7335  7350 I BANC    : ETAPE acte naissance : enregistrer : figeage max 1 ms (duree 10585 ms)
12-06 13:43:57.159  7335  7350 I BANC    : BLOCAGE enregistrement initial : 5070 ms (fini=true)
12-06 13:43:58.660  7335  7350 I BANC    : ETAPE acte naissance : enregistrement en arriere-plan : figeage max 1 ms (duree 6570 ms)
12-06 13:44:05.772  7335  7350 I BANC    : ETAPE verification : la fiche creee est dans Personnes : figeage max 139 ms (duree 7113 ms)
12-06 13:44:07.399  7335  7350 I BANC    : ETAPE Sources : onglet : figeage max 70 ms (duree 1627 ms)
12-06 13:44:08.204  7335  7350 I BANC    : ETAPE Sources : Nouvelle : figeage max 1 ms (duree 805 ms)
12-06 13:44:08.213  7335  7350 I BANC    : SOURCE champs de saisie : 7
12-06 13:44:08.719  7335  7350 I BANC    : ETAPE source : remplir : figeage max 0 ms (duree 515 ms)
12-06 13:44:13.468  7335  7350 W BANC    : ENREG-SOURCE-KO textes : 1:44 | Carnet de sources | Retour | Acte de naissance | Acte de baptême | Acte de mariage | Commune | Période (1872, 1860-1872) | Archives du banc | Dépôt (Archives départementales du Cher...) | 4 E 9999 | Cote (4 E 1234) | Lien Internet (facultatif, jamais nécessaire) | Transcription | Notes | Niveau de fiabilité (par défaut pour les citations) | Non renseignée | 0 – source indirecte ou incertaine | Enregistrer la source | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 13:44:18.545  7335  7350 I BANC    : BLOCAGE enregistrement initial : 5077 ms (fini=true)
12-06 13:44:19.191  7335  7350 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-06 13:44:31.795  7335  7350 I BANC    : DONNEES 5000 personnes ecrites
12-06 13:44:42.162  7335  7350 I BANC    : ETAPE demarrage et deverrouillage : figeage max 634 ms (duree 10216 ms)
12-06 13:44:47.243  7335  7350 I BANC    : BLOCAGE enregistrement initial : 5081 ms (fini=true)
12-06 13:44:48.244  7335  7350 I BANC    : ETAPE fin du chargement : figeage max 95 ms (duree 6081 ms)
12-06 13:44:48.247  7335  7350 W BANC    : onglet introuvable : Personnes
12-06 13:44:49.747  7335  7350 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-06 13:44:49.750  7335  7350 W BANC    : onglet introuvable : Journal
12-06 13:44:51.250  7335  7350 I BANC    : ETAPE onglet Journal : figeage max 1 ms (duree 1502 ms)
12-06 13:44:51.253  7335  7350 W BANC    : onglet introuvable : Arbre
12-06 13:44:52.753  7335  7350 I BANC    : ETAPE onglet Arbre : figeage max 0 ms (duree 1503 ms)
12-06 13:44:52.756  7335  7350 W BANC    : onglet introuvable : Outils
12-06 13:44:54.256  7335  7350 I BANC    : ETAPE onglet Outils : figeage max 1 ms (duree 1503 ms)
12-06 13:44:54.259  7335  7350 W BANC    : onglet introuvable : Sources
12-06 13:44:55.759  7335  7350 I BANC    : ETAPE onglet Sources : figeage max 0 ms (duree 1503 ms)
12-06 13:44:55.762  7335  7350 W BANC    : onglet introuvable : Saisie
12-06 13:44:57.262  7335  7350 I BANC    : ETAPE onglet Saisie : figeage max 1 ms (duree 1503 ms)
12-06 13:44:57.265  7335  7350 W BANC    : onglet introuvable : Personnes
12-06 13:44:58.766  7335  7350 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-06 13:44:59.571  7335  7350 W BANC    : liste introuvable
12-06 13:45:00.571  7335  7350 I BANC    : ETAPE liste des personnes : defilement : figeage max 0 ms (duree 1806 ms)
12-06 13:45:02.200  7335  7350 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1629 ms)
12-06 13:45:04.747  7335  7350 I BANC    : ETAPE retour : figeage max 1 ms (duree 2547 ms)
12-06 13:45:06.552  7335  7350 I BANC    : ETAPE Journal : defilement : figeage max 0 ms (duree 1804 ms)
12-06 13:45:09.754  7335  7350 I BANC    : ETAPE rotation paysage : figeage max 528 ms (duree 3203 ms)
12-06 13:45:11.274  7335  7350 I BANC    : ETAPE onglet Personnes en paysage : figeage max 1 ms (duree 1520 ms)
12-06 13:45:15.633  7335  7350 I BANC    : ETAPE retour portrait : figeage max 421 ms (duree 4358 ms)
12-06 13:45:17.133  7335  7350 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1500 ms)
12-06 13:45:47.762  7335  7350 W BANC    : ecran PIN introuvable
12-06 13:45:49.762  7335  7350 I BANC    : ETAPE saisie du code PIN : figeage max 1 ms (duree 32629 ms)
12-06 13:45:54.793  7335  7350 I BANC    : BLOCAGE enregistrement initial : 5030 ms (fini=true)
12-06 13:45:55.793  7335  7350 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6030 ms)
12-06 13:46:00.812  7335  7350 I BANC    : BLOCAGE enregistrement initial : 5019 ms (fini=true)
12-06 13:46:01.738  7335  7350 I BANC    : BILAN 19 etapes, 0 au-dessus de 5000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-06T13:46:02" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="393.244" timestamp="2026-12-06T13:46:02" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="173.512" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="117.172">
      <failure>java.lang.AssertionError: bouton Enregistrer la source introuvable
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$18(BancGrosFichierTest.kt:658)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda9.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:69)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:645)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="102.560" />
  </testsuite>
</testsuites>

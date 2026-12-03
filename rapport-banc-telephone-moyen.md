# Rapport banc telephone-moyen
Thu Dec  3 22:58:47 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    470 Dec  3 22:46 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  16503 Dec  3 22:58 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  21965 Dec  3 22:58 /tmp/banc.log
-rw-r--r-- 1 runner runner  13483 Dec  3 22:47 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16550 Dec  3 22:47 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 153014 Dec  3 22:58 /tmp/kotlin-daemon.2026-12-03.22-47-40-815.00.log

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


BUILD FAILED in 11m 44s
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
INFO         | Boot completed in 47617 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.

== logcat BANC
--------- beginning of main
12-03 22:50:25.130  7351  7366 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-03 22:50:36.939  7351  7366 I BANC    : DONNEES 5000 personnes ecrites
12-03 22:50:39.545  7351  7388 W BANC    : PILE figeage 1502 ms : haut = HardwareRenderer.nSetStopped:-2 < HardwareRenderer.setStopped:498 < ViewRootImpl.performDraw:4533 < ViewRootImpl.performTraversals:3687
12-03 22:50:39.546  7351  7388 W BANC    : PILE app : 
12-03 22:50:50.511  7351  7366 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1576 ms (duree 13379 ms)
12-03 22:50:54.293  7351  7366 I BANC    : BLOCAGE enregistrement initial : 3782 ms (fini=true)
12-03 22:50:55.293  7351  7366 I BANC    : ETAPE fin du chargement : figeage max 179 ms (duree 4782 ms)
12-03 22:50:56.836  7351  7366 I BANC    : ETAPE onglet Personnes : figeage max 227 ms (duree 1542 ms)
12-03 22:50:58.386  7351  7366 I BANC    : ETAPE recherche : clic dans le champ : figeage max 67 ms (duree 1550 ms)
12-03 22:50:59.907  7351  7366 I BANC    : ETAPE recherche : taper un nom : figeage max 234 ms (duree 1520 ms)
12-03 22:51:02.165  7351  7366 I BANC    : ETAPE recherche : effacer : figeage max 184 ms (duree 2257 ms)
12-03 22:51:04.348  7351  7366 I BANC    : ETAPE recherche : clavier : figeage max 46 ms (duree 2183 ms)
12-03 22:51:05.864  7351  7366 I BANC    : ETAPE recherche : taper un lieu : figeage max 35 ms (duree 1516 ms)
12-03 22:51:07.372  7351  7366 I BANC    : ETAPE recherche : effacer le lieu : figeage max 52 ms (duree 1508 ms)
12-03 22:51:08.980  7351  7366 I BANC    : ETAPE recherche : clavier 2 : figeage max 1 ms (duree 1608 ms)
12-03 22:51:10.636  7351  7366 I BANC    : ETAPE Journal : figeage max 88 ms (duree 1654 ms)
12-03 22:51:10.660  7351  7366 W BANC    : puce introuvable : Stat.
12-03 22:51:12.160  7351  7366 I BANC    : ETAPE Journal : Stat. : figeage max 1 ms (duree 1524 ms)
12-03 22:51:13.702  7351  7366 I BANC    : ETAPE Journal : Synthèse : figeage max 12 ms (duree 1542 ms)
12-03 22:51:15.275  7351  7366 I BANC    : ETAPE Journal : Recherches : figeage max 144 ms (duree 1573 ms)
12-03 22:51:16.840  7351  7366 I BANC    : ETAPE Journal : Priorités : figeage max 79 ms (duree 1565 ms)
12-03 22:51:18.420  7351  7366 I BANC    : ETAPE Journal : Manques : figeage max 599 ms (duree 1580 ms)
12-03 22:51:19.999  7351  7366 I BANC    : ETAPE Journal : Toutes : figeage max 96 ms (duree 1578 ms)
12-03 22:51:21.578  7351  7366 I BANC    : ETAPE Journal : puce Taches : figeage max 421 ms (duree 1579 ms)
12-03 22:51:23.158  7351  7366 I BANC    : ETAPE taches minutees : 5 min : figeage max 77 ms (duree 1579 ms)
12-03 22:51:24.724  7351  7366 I BANC    : ETAPE taches minutees : 10 min : figeage max 27 ms (duree 1566 ms)
12-03 22:51:26.287  7351  7366 I BANC    : ETAPE taches minutees : 20 min : figeage max 28 ms (duree 1563 ms)
12-03 22:51:27.859  7351  7366 I BANC    : ETAPE taches minutees : 30 min : figeage max 3 ms (duree 1571 ms)
12-03 22:51:29.425  7351  7366 I BANC    : ETAPE taches minutees : 60 min : figeage max 30 ms (duree 1566 ms)
12-03 22:51:30.989  7351  7366 I BANC    : ETAPE taches minutees : 10 min : figeage max 48 ms (duree 1564 ms)
12-03 22:51:47.214  7351  7366 I BANC    : ETAPE taches : defilement : figeage max 42 ms (duree 16224 ms)
12-03 22:51:48.789  7351  7366 I BANC    : ETAPE retour a Personnes : figeage max 125 ms (duree 1575 ms)
12-03 22:51:50.411  7351  7366 I BANC    : ETAPE ouvrir une fiche : figeage max 114 ms (duree 1622 ms)
12-03 22:51:50.463  7351  7366 I BANC    : FICHE textes : 10:51 | Fiche | Biographie | Recherches (3) | 1975 –   (vivant présumé) | Né le 30/04/1975 à Strasbourg, Bas-Rhin |   Identité certifiée   |   2/2 renseignés   |   3 recherches   | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | couturière | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | marin | Conjoint(s) | 0 union | ▼ | Enfant(s) | 0 enfant | Sources (0) | Repères généalogiques | 2 repère(s) | Notes | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 22:51:52.048  7351  7366 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 207 ms (duree 1585 ms)
12-03 22:51:53.603  7351  7366 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 153 ms (duree 1555 ms)
12-03 22:51:55.775  7351  7366 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 258 ms (duree 2172 ms)
12-03 22:51:55.805  7351  7366 I BANC    : champs de saisie : 3
12-03 22:52:00.435  7351  7366 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 274 ms (duree 4660 ms)
12-03 22:52:02.186  7351  7366 I BANC    : ETAPE fiche : onglet Biographie : figeage max 128 ms (duree 1751 ms)
12-03 22:52:08.035  7351  7366 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 444 ms (duree 5849 ms)
12-03 22:52:08.111  7351  7366 I BANC    : EVENEMENT textes : 10:52 | Saisie d'un acte | Pour : Naissance de LEGRAND Georges | Rapide | Compléter | Type d'acte | Naissance | Baptême | Mariage | Décès | Sépulture | Commune | Enregistré | Source de l'acte (facultatif) | Choisir une source... | Date (jj/mm/aaaa) | Heure | Personne concernée | Saisie pour : Naissance de LEGRAND Georges | Nom | LEGRAND | Prénoms | Georges | Homonymes : 6 – choisir ou créer | M | F | Père | ROUSSEAU | Pierre | Profession | couturière | Signe | Enregistrer
12-03 22:52:10.196  7351  7366 I BANC    : ETAPE evenement : Mariage : figeage max 330 ms (duree 2085 ms)
12-03 22:52:14.268  7351  7366 I BANC    : ETAPE evenement : Enregistrer : figeage max 279 ms (duree 4072 ms)
12-03 22:52:16.797  7351  7366 I BANC    : ETAPE retour : figeage max 170 ms (duree 2528 ms)
12-03 22:52:18.354  7351  7366 I BANC    : ETAPE fiche : onglet Fiche : figeage max 99 ms (duree 1557 ms)
12-03 22:52:20.358  7351  7366 I BANC    : IDENTITE textes : 10:52 | Modifier la personne | Identité | Nom | LEGRAND | Prénoms | Georges | M | F | Profession | Naissance | Date (JJ/MM/AAAA) | 30/04/1975 | jj/mm/aaaa, aaaa, date républicaine ou jj/mm/aaaa julien | Heure (HH:mm) | hh:mm | Lieu (commune) | Strasbourg, Bas-Rhin | Baptême | Date | Heure | Supprimer | Annuler | Enregistrer
12-03 22:52:22.358  7351  7366 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 172 ms (duree 4004 ms)
12-03 22:52:25.440  7351  7366 I BANC    : ETAPE suppression : Supprimer : figeage max 139 ms (duree 3082 ms)
12-03 22:52:25.465  7351  7366 I BANC    : SUPPRESSION textes : 10:52 | Supprimer ? | Annuler | Supprimer
12-03 22:52:27.606  7351  7388 W BANC    : PILE figeage 1507 ms : haut = Intrinsics.areEqual:169 < AbstractList$Companion.orderedEquals$kotlin_stdlib:173 < AbstractList.equals:73 < Intrinsics.areEqual:169
12-03 22:52:27.606  7351  7388 W BANC    : PILE app : MainActivityKt.AppEcran$supprimer:648 < MainActivityKt.AppEcran$lambda$165$9:2420 < MainActivityKt.$r8$lambda$W2sZkqXl0cI1Sj6ESa5zHKtcXDg:0 < MainActivityKt$$ExternalSyntheticLambda12.invoke:0 < EcranApplicationKt.EcranApplication$lambda$0$0$90$0$0:1850 < EcranApplicationKt.$r8$lambda$99PP-bx4_MndOysY81mP6QQvgUc:0 < EcranApplicationKt$$ExternalSyntheticLambda81.invoke:0
12-03 22:52:34.102  7351  7366 I BANC    : ETAPE suppression : confirmer : figeage max 1819 ms (duree 8637 ms)
12-03 22:52:39.156  7351  7366 I BANC    : BLOCAGE enregistrement initial : 5054 ms (fini=true)
12-03 22:52:40.156  7351  7366 I BANC    : ETAPE apres suppression : enregistrement : figeage max 3 ms (duree 6054 ms)
12-03 22:52:41.750  7351  7366 I BANC    : ETAPE Saisie : menu : figeage max 60 ms (duree 1594 ms)
12-03 22:52:41.766  7351  7366 I BANC    : SAISIE textes : 10:52 | Rechercher un nom ou un lieu | Aboville (511) | A–Z (5000) | Autres (3252) | ▸ | 1 | ROUSSEAU Pierre | 1943 | Fiche | 2 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 3 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 4 | BERNARD Émile | 1886 – 1927 · 1 enfant | 5 | GIRARD Louise | 1885 – 1957 · 1 enfant | 6 | VINCENT Jean | 1891 – 1922 · 1 enfant | 7 | DURAND Claire | 1887 – 1944 · 1 enfant | 8 | LEFEBVRE Auguste | 1855 – 1928 · 1 enfant | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 22:52:43.336  7351  7366 I BANC    : ETAPE Saisie : acte de mariage : figeage max 358 ms (duree 1570 ms)
12-03 22:52:43.348  7351  7366 I BANC    : ACTE textes : 10:52 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 22:52:59.506  7351  7366 I BANC    : ETAPE acte : defilement : figeage max 1 ms (duree 16158 ms)
12-03 22:53:01.517  7351  7366 I BANC    : ETAPE retour du formulaire : figeage max 14 ms (duree 2011 ms)
12-03 22:53:03.101  7351  7366 I BANC    : ETAPE Saisie : retour au menu : figeage max 1 ms (duree 1583 ms)
12-03 22:53:03.136  7351  7366 W BANC    : Source introuvable
12-03 22:53:04.636  7351  7366 I BANC    : ETAPE Saisie : Source : figeage max 1 ms (duree 1535 ms)
12-03 22:53:04.644  7351  7366 I BANC    : SAISIE-SOURCE textes : 10:53 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 22:53:06.189  7351  7366 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 1 ms (duree 1545 ms)
12-03 22:53:06.193  7351  7366 W BANC    : Personne complete introuvable
12-03 22:53:07.694  7351  7366 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1504 ms)
12-03 22:53:07.703  7351  7366 I BANC    : PERSONNE-COMPLETE textes : 10:53 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 22:53:09.255  7351  7366 I BANC    : ETAPE Sources : menu : figeage max 42 ms (duree 1551 ms)
12-03 22:53:09.259  7351  7366 W BANC    : Nouvelle introuvable
12-03 22:53:10.759  7351  7366 I BANC    : ETAPE Sources : Nouvelle : figeage max 1 ms (duree 1504 ms)
12-03 22:53:10.772  7351  7366 I BANC    : SOURCE textes : 10:53 | Carnet de sources | Rechercher | Nouvelle | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 22:53:15.856  7351  7366 I BANC    : BLOCAGE enregistrement initial : 5084 ms (fini=true)
12-03 22:53:16.460  7351  7366 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-03 22:53:16.497  7351  7366 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-03 22:53:29.743  7351  7366 I BANC    : DONNEES 5000 personnes ecrites
12-03 22:53:29.744  7351  7366 I BANC    : INVENTAIRE[apres preparation test 2] (vide)
12-03 22:53:40.426  7351  7366 I BANC    : ETAPE demarrage et deverrouillage : figeage max 725 ms (duree 10560 ms)
12-03 22:53:45.465  7351  7366 I BANC    : BLOCAGE enregistrement initial : 5038 ms (fini=true)
12-03 22:53:46.466  7351  7366 I BANC    : ETAPE fin du chargement : figeage max 66 ms (duree 6039 ms)
12-03 22:53:46.469  7351  7366 I BANC    : DONNEES-ILLISIBLES : restauration de la copie .bak
12-03 22:53:46.469  7351  7366 I BANC    : INVENTAIRE[dialogue illisibles vu] (vide)
12-03 22:53:49.470  7351  7366 I BANC    : INVENTAIRE[dialogue illisibles vu + 3s] (vide)
12-03 22:53:51.151  7351  7366 W BANC    : RESTAUR-ATTENTE 0 textes : 10:53 | Données illisibles | Fermer | Restaurer la copie .bak
12-03 22:54:06.176  7351  7366 W BANC    : RESTAUR-ATTENTE 3 textes : 10:54 | Données illisibles | Fermer | Restaurer la copie .bak
12-03 22:54:21.201  7351  7366 W BANC    : RESTAUR-ATTENTE 6 textes : 10:54 | Données illisibles | Fermer | Restaurer la copie .bak
12-03 22:54:36.228  7351  7366 W BANC    : RESTAUR-ATTENTE 9 textes : 10:54 | Données illisibles | Fermer | Restaurer la copie .bak
12-03 22:54:51.252  7351  7366 W BANC    : RESTAUR-ATTENTE 12 textes : 10:54 | Données illisibles | Fermer | Restaurer la copie .bak
12-03 22:55:06.279  7351  7366 W BANC    : RESTAUR-ATTENTE 15 textes : 10:55 | Données illisibles | Fermer | Restaurer la copie .bak
12-03 22:55:21.303  7351  7366 W BANC    : RESTAUR-ATTENTE 18 textes : 10:55 | Données illisibles | Fermer | Restaurer la copie .bak
12-03 22:55:36.328  7351  7366 W BANC    : RESTAUR-ATTENTE 21 textes : 10:55 | Données illisibles | Fermer | Restaurer la copie .bak
12-03 22:55:51.354  7351  7366 W BANC    : RESTAUR-ATTENTE 24 textes : 10:55 | Données illisibles | Fermer | Restaurer la copie .bak
12-03 22:56:06.378  7351  7366 W BANC    : RESTAUR-ATTENTE 27 textes : 10:56 | Données illisibles | Fermer | Restaurer la copie .bak
12-03 22:56:21.403  7351  7366 W BANC    : RESTAUR-ATTENTE 30 textes : 10:56 | Données illisibles | Fermer | Restaurer la copie .bak
12-03 22:56:36.452  7351  7366 W BANC    : RESTAUR-ATTENTE 33 textes : 10:56 | Données illisibles | Fermer | Restaurer la copie .bak
12-03 22:56:51.478  7351  7366 W BANC    : RESTAURATION-KO textes : 10:56 | Données illisibles | Fermer | Restaurer la copie .bak
12-03 22:56:56.493  7351  7366 I BANC    : BLOCAGE enregistrement initial : 5015 ms (fini=true)
12-03 22:56:57.531  7351  7366 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-03 22:57:10.266  7351  7366 I BANC    : DONNEES 5000 personnes ecrites
12-03 22:57:21.111  7351  7366 I BANC    : ETAPE demarrage et deverrouillage : figeage max 664 ms (duree 10673 ms)
12-03 22:57:26.202  7351  7366 I BANC    : BLOCAGE enregistrement initial : 5090 ms (fini=true)
12-03 22:57:27.203  7351  7366 I BANC    : ETAPE fin du chargement : figeage max 27 ms (duree 6091 ms)
12-03 22:57:27.205  7351  7366 W BANC    : onglet introuvable : Personnes
12-03 22:57:28.706  7351  7366 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1502 ms)
12-03 22:57:28.708  7351  7366 W BANC    : onglet introuvable : Journal
12-03 22:57:30.208  7351  7366 I BANC    : ETAPE onglet Journal : figeage max 1 ms (duree 1503 ms)
12-03 22:57:30.211  7351  7366 W BANC    : onglet introuvable : Arbre
12-03 22:57:31.711  7351  7366 I BANC    : ETAPE onglet Arbre : figeage max 1 ms (duree 1503 ms)
12-03 22:57:31.714  7351  7366 W BANC    : onglet introuvable : Outils
12-03 22:57:33.214  7351  7366 I BANC    : ETAPE onglet Outils : figeage max 0 ms (duree 1503 ms)
12-03 22:57:33.217  7351  7366 W BANC    : onglet introuvable : Sources
12-03 22:57:34.717  7351  7366 I BANC    : ETAPE onglet Sources : figeage max 0 ms (duree 1503 ms)
12-03 22:57:34.720  7351  7366 W BANC    : onglet introuvable : Saisie
12-03 22:57:36.220  7351  7366 I BANC    : ETAPE onglet Saisie : figeage max 1 ms (duree 1503 ms)
12-03 22:57:36.224  7351  7366 W BANC    : onglet introuvable : Personnes
12-03 22:57:37.724  7351  7366 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1504 ms)
12-03 22:57:38.529  7351  7366 W BANC    : liste introuvable
12-03 22:57:39.530  7351  7366 I BANC    : ETAPE liste des personnes : defilement : figeage max 0 ms (duree 1805 ms)
12-03 22:57:41.169  7351  7366 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1639 ms)
12-03 22:57:43.717  7351  7366 I BANC    : ETAPE retour : figeage max 1 ms (duree 2548 ms)
12-03 22:57:45.523  7351  7366 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1806 ms)
12-03 22:57:50.118  7351  7366 I BANC    : ETAPE rotation paysage : figeage max 433 ms (duree 4595 ms)
12-03 22:57:51.634  7351  7366 I BANC    : ETAPE onglet Personnes en paysage : figeage max 1 ms (duree 1516 ms)
12-03 22:57:55.952  7351  7366 I BANC    : ETAPE retour portrait : figeage max 399 ms (duree 4317 ms)
12-03 22:57:57.453  7351  7366 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1501 ms)
12-03 22:58:28.154  7351  7366 W BANC    : ecran PIN introuvable
12-03 22:58:30.155  7351  7366 I BANC    : ETAPE saisie du code PIN : figeage max 1 ms (duree 32701 ms)
12-03 22:58:35.168  7351  7366 I BANC    : BLOCAGE enregistrement initial : 5013 ms (fini=true)
12-03 22:58:36.168  7351  7366 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6013 ms)
12-03 22:58:41.190  7351  7366 I BANC    : BLOCAGE enregistrement initial : 5022 ms (fini=true)
12-03 22:58:41.746  7351  7366 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-03T22:58:42" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="496.759" timestamp="2026-12-03T22:58:42" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="171.472" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="221.062">
      <failure>java.lang.AssertionError: retour a l'ecran d'accueil apres restauration impossible
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$2(BancGrosFichierTest.kt:420)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda13.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:66)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:398)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="104.225" />
  </testsuite>
</testsuites>

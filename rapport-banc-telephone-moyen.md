# Rapport banc telephone-moyen
Fri Dec  4 10:31:06 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    468 Dec  4 10:22 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  16604 Dec  4 10:31 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  21931 Dec  4 10:31 /tmp/banc.log
-rw-r--r-- 1 runner runner  13483 Dec  4 10:22 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16550 Dec  4 10:23 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 152811 Dec  4 10:31 /tmp/kotlin-daemon.2026-12-04.10-23-26-557.00.log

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


BUILD FAILED in 8m 1s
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
INFO         | Boot completed in 37812 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.

== logcat BANC
--------- beginning of main
12-04 10:25:10.880  6934  6950 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-04 10:25:19.402  6934  6950 I BANC    : DONNEES 5000 personnes ecrites
12-04 10:25:30.670  6934  6950 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1365 ms (duree 11099 ms)
12-04 10:25:33.383  6934  6950 I BANC    : BLOCAGE enregistrement initial : 2712 ms (fini=true)
12-04 10:25:34.383  6934  6950 I BANC    : ETAPE fin du chargement : figeage max 108 ms (duree 3713 ms)
12-04 10:25:35.940  6934  6950 I BANC    : ETAPE onglet Personnes : figeage max 153 ms (duree 1556 ms)
12-04 10:25:35.992  6934  6950 W BANC    : champ de recherche introuvable : 10:25 | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | · | 1 | LEGRAND Georges | 1975 | Fiche | ▸ | 2 | ROUSSEAU Pierre | 1943 · 1 enfant | 3 | ROUSSEL Élisabeth | 1947 · 1 enfant | 4 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 5 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 6 | ROBERT Auguste | 1919 – 1982 · 2 enfants | 7 | GARCIA Madeleine | 1913 – 1989 · 2 enfants | 8 | BERNARD Émile | 1886 – 1927 · 1 enfant | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:25:37.492  6934  6950 I BANC    : ETAPE recherche : clic dans le champ : figeage max 1 ms (duree 1552 ms)
12-04 10:25:39.000  6934  6950 I BANC    : ETAPE recherche : taper un nom : figeage max 94 ms (duree 1508 ms)
12-04 10:25:40.508  6934  6950 I BANC    : ETAPE recherche : effacer : figeage max 58 ms (duree 1508 ms)
12-04 10:25:42.132  6934  6950 I BANC    : ETAPE recherche : clavier : figeage max 1 ms (duree 1624 ms)
12-04 10:25:43.640  6934  6950 I BANC    : ETAPE recherche : taper un lieu : figeage max 1 ms (duree 1507 ms)
12-04 10:25:45.148  6934  6950 I BANC    : ETAPE recherche : effacer le lieu : figeage max 69 ms (duree 1507 ms)
12-04 10:25:46.754  6934  6950 I BANC    : ETAPE recherche : clavier 2 : figeage max 1 ms (duree 1606 ms)
12-04 10:25:48.337  6934  6950 I BANC    : ETAPE Journal : figeage max 213 ms (duree 1583 ms)
12-04 10:25:48.389  6934  6950 W BANC    : puce introuvable : Stat.
12-04 10:25:49.889  6934  6950 I BANC    : ETAPE Journal : Stat. : figeage max 51 ms (duree 1551 ms)
12-04 10:25:51.444  6934  6950 I BANC    : ETAPE Journal : Synthèse : figeage max 2 ms (duree 1555 ms)
12-04 10:25:53.006  6934  6950 I BANC    : ETAPE Journal : Recherches : figeage max 79 ms (duree 1561 ms)
12-04 10:25:53.045  6934  6950 W BANC    : puce introuvable : Priorités
12-04 10:25:54.545  6934  6950 I BANC    : ETAPE Journal : Priorités : figeage max 1 ms (duree 1538 ms)
12-04 10:25:56.114  6934  6950 I BANC    : ETAPE Journal : Manques : figeage max 202 ms (duree 1568 ms)
12-04 10:25:57.689  6934  6950 I BANC    : ETAPE Journal : Toutes : figeage max 71 ms (duree 1575 ms)
12-04 10:25:59.245  6934  6950 I BANC    : ETAPE Journal : puce Taches : figeage max 360 ms (duree 1555 ms)
12-04 10:26:00.819  6934  6950 I BANC    : ETAPE taches minutees : 5 min : figeage max 14 ms (duree 1574 ms)
12-04 10:26:02.399  6934  6950 I BANC    : ETAPE taches minutees : 10 min : figeage max 19 ms (duree 1580 ms)
12-04 10:26:03.966  6934  6950 I BANC    : ETAPE taches minutees : 20 min : figeage max 23 ms (duree 1567 ms)
12-04 10:26:05.514  6934  6950 I BANC    : ETAPE taches minutees : 30 min : figeage max 4 ms (duree 1548 ms)
12-04 10:26:07.060  6934  6950 I BANC    : ETAPE taches minutees : 60 min : figeage max 7 ms (duree 1547 ms)
12-04 10:26:08.628  6934  6950 I BANC    : ETAPE taches minutees : 10 min : figeage max 45 ms (duree 1567 ms)
12-04 10:26:24.891  6934  6950 I BANC    : ETAPE taches : defilement : figeage max 48 ms (duree 16263 ms)
12-04 10:26:26.462  6934  6950 I BANC    : ETAPE retour a Personnes : figeage max 74 ms (duree 1571 ms)
12-04 10:26:28.113  6934  6950 I BANC    : ETAPE ouvrir une fiche : figeage max 89 ms (duree 1651 ms)
12-04 10:26:28.153  6934  6950 I BANC    : FICHE textes : 10:26 | Fiche | Biographie | Recherches (3) | 1975 –   (vivant présumé) | Né le 30/04/1975 à Strasbourg, Bas-Rhin |   Identité certifiée   |   2/2 renseignés   |   3 recherches   | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | couturière | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | marin | Conjoint(s) | 0 union | ▼ | Enfant(s) | 0 enfant | Sources (0) | Repères généalogiques | 2 repère(s) | Notes | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:26:29.728  6934  6950 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 44 ms (duree 1575 ms)
12-04 10:26:38.243  6934  6950 W BANC    : bouton Ajouter un enfant introuvable
12-04 10:26:39.743  6934  6950 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 80 ms (duree 10014 ms)
12-04 10:26:39.752  6934  6950 W BANC    : Saisir un enfant introuvable
12-04 10:26:41.252  6934  6950 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 3 ms (duree 1509 ms)
12-04 10:26:41.256  6934  6950 I BANC    : champs de saisie : 0
12-04 10:26:41.269  6934  6950 W BANC    : Enregistrer introuvable : 10:26 | Fiche | Biographie | Recherches (3) | 1975 –   (vivant présumé) | Né le 30/04/1975 à Strasbourg, Bas-Rhin |   Identité certifiée   |   2/2 renseignés   |   3 recherches   | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | couturière | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | marin | Conjoint(s) | 0 union | ▼ | Enfant(s) | 0 enfant | Aucun enfant renseigné. | Ajouter un enfant | Sources (0) | Repères généalogiques | 2 repère(s) | Notes | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:26:45.270  6934  6950 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 1 ms (duree 4018 ms)
12-04 10:26:46.831  6934  6950 I BANC    : ETAPE fiche : onglet Biographie : figeage max 86 ms (duree 1561 ms)
12-04 10:26:55.330  6934  6950 W BANC    : bouton Ajouter un evenement introuvable
12-04 10:26:56.830  6934  6950 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 64 ms (duree 9999 ms)
12-04 10:26:56.840  6934  6950 I BANC    : EVENEMENT textes : 10:26 | Fiche | Biographie | Recherches (3) | Père et mère | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | ▶ | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | Sa vie | Georges est né sous : Cinquième République. | Chronologie | Histoire | 30/04/1975 N à Strasbourg, Bas-Rhin | à vérifier | partiel | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:26:56.845  6934  6950 W BANC    : puce Mariage introuvable
12-04 10:26:58.345  6934  6950 I BANC    : ETAPE evenement : Mariage : figeage max 1 ms (duree 1505 ms)
12-04 10:27:06.943  6934  6950 W BANC    : Enregistrer introuvable
12-04 10:27:10.943  6934  6950 I BANC    : ETAPE evenement : Enregistrer : figeage max 58 ms (duree 12598 ms)
12-04 10:27:13.496  6934  6950 I BANC    : ETAPE retour : figeage max 45 ms (duree 2553 ms)
12-04 10:27:15.062  6934  6950 I BANC    : ETAPE fiche : onglet Fiche : figeage max 79 ms (duree 1566 ms)
12-04 10:27:17.112  6934  6950 I BANC    : IDENTITE textes : 10:27 | Modifier la personne | Identité | Nom | LEGRAND | Prénoms | Georges | M | F | Profession | Naissance | Date (JJ/MM/AAAA) | 30/04/1975 | jj/mm/aaaa, aaaa, date républicaine ou jj/mm/aaaa julien | Heure (HH:mm) | hh:mm | Lieu (commune) | Strasbourg, Bas-Rhin | Baptême | Date | Heure | Supprimer | Annuler | Enregistrer
12-04 10:27:19.112  6934  6950 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 169 ms (duree 4051 ms)
12-04 10:27:22.180  6934  6950 I BANC    : ETAPE suppression : Supprimer : figeage max 195 ms (duree 3067 ms)
12-04 10:27:22.206  6934  6950 I BANC    : SUPPRESSION textes : 10:27 | Supprimer ? | Annuler | Supprimer
12-04 10:27:30.874  6934  6950 I BANC    : ETAPE suppression : confirmer : figeage max 1162 ms (duree 8668 ms)
12-04 10:27:35.914  6934  6950 I BANC    : BLOCAGE enregistrement initial : 5039 ms (fini=true)
12-04 10:27:36.914  6934  6950 I BANC    : ETAPE apres suppression : enregistrement : figeage max 1 ms (duree 6039 ms)
12-04 10:27:38.458  6934  6950 I BANC    : ETAPE Saisie : menu : figeage max 87 ms (duree 1544 ms)
12-04 10:27:38.472  6934  6950 I BANC    : SAISIE textes : 10:27 | Rechercher un nom ou un lieu | Aboville (511) | A–Z (4999) | Autres (3251) | ▸ | 1 | ROUSSEAU Pierre | 1943 | Fiche | 2 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 3 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 4 | BERNARD Émile | 1886 – 1927 · 1 enfant | 5 | GIRARD Louise | 1885 – 1957 · 1 enfant | 6 | VINCENT Jean | 1891 – 1922 · 1 enfant | 7 | DURAND Claire | 1887 – 1944 · 1 enfant | 8 | LEFEBVRE Auguste | 1855 – 1928 · 1 enfant | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:27:40.033  6934  6950 I BANC    : ETAPE Saisie : acte de mariage : figeage max 320 ms (duree 1561 ms)
12-04 10:27:40.042  6934  6950 I BANC    : ACTE textes : 10:27 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:27:56.225  6934  6950 I BANC    : ETAPE acte : defilement : figeage max 1 ms (duree 16183 ms)
12-04 10:27:58.752  6934  6950 I BANC    : ETAPE retour du formulaire : figeage max 17 ms (duree 2527 ms)
12-04 10:28:00.360  6934  6950 I BANC    : ETAPE Saisie : retour au menu : figeage max 9 ms (duree 1608 ms)
12-04 10:28:00.622  6934  6950 W BANC    : Source introuvable
12-04 10:28:02.123  6934  6950 I BANC    : ETAPE Saisie : Source : figeage max 1 ms (duree 1763 ms)
12-04 10:28:02.130  6934  6950 I BANC    : SAISIE-SOURCE textes : 10:28 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:28:03.683  6934  6950 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 36 ms (duree 1552 ms)
12-04 10:28:03.686  6934  6950 W BANC    : Personne complete introuvable
12-04 10:28:05.187  6934  6950 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1504 ms)
12-04 10:28:05.194  6934  6950 I BANC    : PERSONNE-COMPLETE textes : 10:28 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:28:06.743  6934  6950 I BANC    : ETAPE Sources : menu : figeage max 23 ms (duree 1549 ms)
12-04 10:28:08.321  6934  6950 I BANC    : ETAPE Sources : Nouvelle : figeage max 63 ms (duree 1578 ms)
12-04 10:28:08.332  6934  6950 I BANC    : SOURCE textes : 10:28 | Carnet de sources | Rechercher | Nouvelle | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:28:13.402  6934  6950 I BANC    : BLOCAGE enregistrement initial : 5070 ms (fini=true)
12-04 10:28:13.960  6934  6950 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-04 10:28:13.979  6934  6950 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-04 10:28:23.139  6934  6950 I BANC    : DONNEES 5000 personnes ecrites
12-04 10:28:23.139  6934  6950 I BANC    : INVENTAIRE[apres preparation test 2] personnes.bin 8647872o t--1796379742s
12-04 10:28:32.746  6934  6950 I BANC    : ETAPE demarrage et deverrouillage : figeage max 581 ms (duree 9493 ms)
12-04 10:28:34.292  6934  6950 I BANC    : BLOCAGE enregistrement initial : 1546 ms (fini=true)
12-04 10:28:35.292  6934  6950 I BANC    : ETAPE fin du chargement : figeage max 74 ms (duree 2547 ms)
12-04 10:28:36.295  6934  6950 I BANC    : ETAPE donnees illisibles : restaurer si present : figeage max 0 ms (duree 1002 ms)
12-04 10:28:36.295  6934  6950 I BANC    : BILAN etape de recuperation exclue : donnees illisibles : restaurer si present = 0 ms
12-04 10:28:37.878  6934  6950 I BANC    : ETAPE Saisie : onglet : figeage max 9 ms (duree 1582 ms)
12-04 10:28:37.885  6934  6950 I BANC    : SAISIE-V0176 textes : 10:28 | Synthèse | Recherches | Stat. | Actualiser le diagnostic | Recherches en cours : 0 | Aucune personne pour le moment. | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:28:39.479  6934  6950 I BANC    : ETAPE acte rapide : ouvrir le dialogue : figeage max 114 ms (duree 1594 ms)
12-04 10:28:41.584  6934  6950 I BANC    : ETAPE acte rapide : recherche de la personne : figeage max 14 ms (duree 2106 ms)
12-04 10:28:41.598  6934  6950 I BANC    : CANDIDAT : MARTINEZ Paul – N. 14/12/1858 – D. 30/10/1919
12-04 10:28:43.180  6934  6950 I BANC    : ETAPE acte rapide : choisir un candidat : figeage max 9 ms (duree 1595 ms)
12-04 10:28:43.692  6934  6950 I BANC    : ETAPE acte rapide : date : figeage max 3 ms (duree 512 ms)
12-04 10:28:56.876  6934  6950 I BANC    : ANNULATION-ENREGISTREMENT ok=false message=
12-04 10:29:01.942  6934  6950 I BANC    : BLOCAGE enregistrement initial : 5066 ms (fini=true)
12-04 10:29:23.649  6934  6950 I BANC    : BLOCAGE enregistrement initial : 5036 ms (fini=true)
12-04 10:29:24.112  6934  6950 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-04 10:29:34.810  6934  6950 I BANC    : DONNEES 5000 personnes ecrites
12-04 10:29:44.313  6934  6950 I BANC    : ETAPE demarrage et deverrouillage : figeage max 593 ms (duree 9385 ms)
12-04 10:29:49.390  6934  6950 I BANC    : BLOCAGE enregistrement initial : 5077 ms (fini=true)
12-04 10:29:50.391  6934  6950 I BANC    : ETAPE fin du chargement : figeage max 29 ms (duree 6077 ms)
12-04 10:29:50.394  6934  6950 W BANC    : onglet introuvable : Personnes
12-04 10:29:51.894  6934  6950 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-04 10:29:51.899  6934  6950 W BANC    : onglet introuvable : Journal
12-04 10:29:53.399  6934  6950 I BANC    : ETAPE onglet Journal : figeage max 1 ms (duree 1504 ms)
12-04 10:29:53.402  6934  6950 W BANC    : onglet introuvable : Arbre
12-04 10:29:54.902  6934  6950 I BANC    : ETAPE onglet Arbre : figeage max 1 ms (duree 1503 ms)
12-04 10:29:54.905  6934  6950 W BANC    : onglet introuvable : Outils
12-04 10:29:56.406  6934  6950 I BANC    : ETAPE onglet Outils : figeage max 1 ms (duree 1504 ms)
12-04 10:29:56.409  6934  6950 W BANC    : onglet introuvable : Sources
12-04 10:29:57.909  6934  6950 I BANC    : ETAPE onglet Sources : figeage max 0 ms (duree 1503 ms)
12-04 10:29:57.912  6934  6950 W BANC    : onglet introuvable : Saisie
12-04 10:29:59.412  6934  6950 I BANC    : ETAPE onglet Saisie : figeage max 1 ms (duree 1503 ms)
12-04 10:29:59.415  6934  6950 W BANC    : onglet introuvable : Personnes
12-04 10:30:00.915  6934  6950 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-04 10:30:01.722  6934  6950 W BANC    : liste introuvable
12-04 10:30:02.722  6934  6950 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1806 ms)
12-04 10:30:04.370  6934  6950 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1647 ms)
12-04 10:30:06.915  6934  6950 I BANC    : ETAPE retour : figeage max 1 ms (duree 2544 ms)
12-04 10:30:08.721  6934  6950 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1805 ms)
12-04 10:30:11.846  6934  6950 I BANC    : ETAPE rotation paysage : figeage max 360 ms (duree 3125 ms)
12-04 10:30:13.379  6934  6950 I BANC    : ETAPE onglet Personnes en paysage : figeage max 1 ms (duree 1533 ms)
12-04 10:30:16.494  6934  6950 I BANC    : ETAPE retour portrait : figeage max 317 ms (duree 3115 ms)
12-04 10:30:17.995  6934  6950 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1501 ms)
12-04 10:30:48.621  6934  6950 W BANC    : ecran PIN introuvable
12-04 10:30:50.621  6934  6950 I BANC    : ETAPE saisie du code PIN : figeage max 15 ms (duree 32626 ms)
12-04 10:30:55.646  6934  6950 I BANC    : BLOCAGE enregistrement initial : 5026 ms (fini=true)
12-04 10:30:56.647  6934  6950 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6026 ms)
12-04 10:31:01.734  6934  6950 I BANC    : BLOCAGE enregistrement initial : 5087 ms (fini=true)
12-04 10:31:02.417  6934  6950 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-04T10:31:02" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="351.591" timestamp="2026-12-04T10:31:02" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="183.191" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="70.106">
      <failure>java.lang.AssertionError: fiche de la personne choisie introuvable
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$8(BancGrosFichierTest.kt:478)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda18.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:67)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:453)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="98.294" />
  </testsuite>
</testsuites>

# Rapport banc tablette
Sun Dec  6 13:27:58 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    470 Dec  6 13:14 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  21114 Dec  6 13:27 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  21965 Dec  6 13:27 /tmp/banc.log
-rw-r--r-- 1 runner runner  13902 Dec  6 13:24 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16549 Dec  6 13:16 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 153015 Dec  6 13:27 /tmp/kotlin-daemon.2026-12-06.13-17-21-105.00.log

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


BUILD FAILED in 11m 13s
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
WARNING      | Failed to process .ini file /home/runner/.android/emu-update-last-check.ini for reading.
WARNING      | Failed to process .ini file /home/runner/.android/emu-update-last-check.ini for reading.
INFO         | Boot completed in 130378 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.
ERROR        | Failed to find ColorBuffer: 264
ERROR        | Failed to bind to texture: invalid color buffer.
ERROR        | Failed to find ColorBuffer: 334
ERROR        | Failed to bind to texture: invalid color buffer.
ERROR        | Failed to find ColorBuffer: 337
ERROR        | Failed to bind to texture: invalid color buffer.

== logcat BANC
--------- beginning of main
12-06 13:20:17.040  6959  6981 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-06 13:20:35.164  6959  6981 I BANC    : DONNEES 5000 personnes ecrites
12-06 13:20:53.037  6959  6981 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1490 ms (duree 17653 ms)
12-06 13:20:54.791  6959  7136 W BANC    : PILE figeage 1522 ms : haut = Reference.<init>:213 < PhantomReference.<init>:77 < Cleaner.<init>:114 < Cleaner.create:132
12-06 13:20:54.791  6959  7136 W BANC    : PILE app : CoherenceKt.intervalleDe:66 < CoherenceKt.anomaliesAVerifier:448 < CoherencePersonnesKt.anomaliesDeLArbre:45 < MainActivityKt$AppEcran$4.invokeSuspend:2320
12-06 13:20:56.306  6959  7136 W BANC    : PILE figeage 3040 ms : haut = Intrinsics.checkNotNullParameter:130 < StringsKt__StringsKt.indexOf:2 < StringsKt__StringsKt.indexOf$default:1130 < StringsKt__StringsKt.substringBefore:441
12-06 13:20:56.306  6959  7136 W BANC    : PILE app : JournalKt.doublonsPotentiels:271 < MainActivityKt$AppEcran$4.invokeSuspend:2321
12-06 13:21:04.427  6959  6981 I BANC    : BLOCAGE enregistrement initial : 11390 ms (fini=true)
12-06 13:21:05.431  6959  6981 I BANC    : ETAPE fin du chargement : figeage max 4116 ms (duree 12394 ms)
12-06 13:21:07.119  6959  6981 I BANC    : ETAPE onglet Personnes : figeage max 364 ms (duree 1688 ms)
12-06 13:21:08.700  6959  6981 I BANC    : ETAPE recherche : clic dans le champ : figeage max 100 ms (duree 1581 ms)
12-06 13:21:10.221  6959  6981 I BANC    : ETAPE recherche : taper un nom : figeage max 346 ms (duree 1520 ms)
12-06 13:21:12.298  6959  6981 I BANC    : ETAPE recherche : effacer : figeage max 372 ms (duree 2076 ms)
12-06 13:21:14.676  6959  6981 I BANC    : ETAPE recherche : clavier : figeage max 202 ms (duree 2378 ms)
12-06 13:21:16.206  6959  6981 I BANC    : ETAPE recherche : taper un lieu : figeage max 13 ms (duree 1529 ms)
12-06 13:21:17.719  6959  6981 I BANC    : ETAPE recherche : effacer le lieu : figeage max 126 ms (duree 1513 ms)
12-06 13:21:19.387  6959  6981 I BANC    : ETAPE recherche : clavier 2 : figeage max 2 ms (duree 1667 ms)
12-06 13:21:21.047  6959  6981 I BANC    : ETAPE Journal : figeage max 95 ms (duree 1660 ms)
12-06 13:21:21.110  6959  6981 W BANC    : puce introuvable : Stat.
12-06 13:21:22.611  6959  6981 I BANC    : ETAPE Journal : Stat. : figeage max 144 ms (duree 1563 ms)
12-06 13:21:22.637  6959  6981 W BANC    : puce introuvable : Synthèse
12-06 13:21:24.138  6959  6981 I BANC    : ETAPE Journal : Synthèse : figeage max 1 ms (duree 1527 ms)
12-06 13:21:25.803  6959  6981 I BANC    : ETAPE Journal : Recherches : figeage max 166 ms (duree 1665 ms)
12-06 13:21:27.435  6959  6981 I BANC    : ETAPE Journal : Priorités : figeage max 101 ms (duree 1631 ms)
12-06 13:21:28.992  6959  6981 I BANC    : ETAPE Journal : Manques : figeage max 316 ms (duree 1557 ms)
12-06 13:21:30.573  6959  6981 I BANC    : ETAPE Journal : Toutes : figeage max 179 ms (duree 1580 ms)
12-06 13:21:32.147  6959  6981 I BANC    : ETAPE Journal : puce Taches : figeage max 670 ms (duree 1574 ms)
12-06 13:21:33.728  6959  6981 I BANC    : ETAPE taches minutees : 5 min : figeage max 94 ms (duree 1579 ms)
12-06 13:21:35.298  6959  6981 I BANC    : ETAPE taches minutees : 10 min : figeage max 121 ms (duree 1571 ms)
12-06 13:21:36.882  6959  6981 I BANC    : ETAPE taches minutees : 20 min : figeage max 37 ms (duree 1583 ms)
12-06 13:21:38.450  6959  6981 I BANC    : ETAPE taches minutees : 30 min : figeage max 41 ms (duree 1568 ms)
12-06 13:21:40.020  6959  6981 I BANC    : ETAPE taches minutees : 60 min : figeage max 31 ms (duree 1570 ms)
12-06 13:21:41.616  6959  6981 I BANC    : ETAPE taches minutees : 10 min : figeage max 11 ms (duree 1596 ms)
12-06 13:21:58.340  6959  6981 I BANC    : ETAPE taches : defilement : figeage max 189 ms (duree 16724 ms)
12-06 13:21:59.922  6959  6981 I BANC    : ETAPE retour a Personnes : figeage max 137 ms (duree 1581 ms)
12-06 13:22:01.601  6959  6981 I BANC    : ETAPE ouvrir une fiche : figeage max 100 ms (duree 1678 ms)
12-06 13:22:01.683  6959  6981 I BANC    : FICHE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | · | 1 | LEGRAND Georges | 1975 | Fiche | ▾ | 2 | ROUSSEAU Pierre | 1943 · 1 enfant | ⚭ Épouse : ROUSSEL Élisabeth (3) | Enfants (1) | ▸ | 3 | ROUSSEL Élisabeth | 1947 · 1 enfant | 4 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 5 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 6 | ROBERT Auguste | 1919 – 1982 · 2 enfants | 7 | GARCIA Madeleine | 1913 – 1989 · 2 enfants | BERNARD Émile | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 1:22
12-06 13:22:12.704  6959  6981 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 177 ms (duree 11021 ms)
12-06 13:22:22.408  6959  6981 W BANC    : bouton Ajouter un enfant introuvable
12-06 13:22:23.908  6959  6981 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 181 ms (duree 11204 ms)
12-06 13:22:23.919  6959  6981 W BANC    : Saisir un enfant introuvable
12-06 13:22:25.419  6959  6981 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 1 ms (duree 1511 ms)
12-06 13:22:25.447  6959  6981 I BANC    : champs de saisie : 1
12-06 13:22:25.476  6959  6981 W BANC    : Enregistrer introuvable : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | ▸ | 45 | 1829 – 1909 · 1 enfant | Fiche | 46 | ANDRE Marcel | 1826 – 1888 · 1 enfant | 47 | ROUSSEL Pauline | 1828 – 1894 · 1 enfant | 48 | MERCIER Auguste | 1828 – 1921 · 2 enfants | 49 | ROBERT Marie | 1826 – 1900 · 2 enfants | 50 | BERNARD André | 1833 – 1909 · 1 enfant | 51 | GIRARD Suzanne | 1829 – 1895 · 1 enfant | 52 | MARTIN Louis | 1830 – 1887 · 1 enfant | 53 | VINCENT Odette | 1834 – 1915 · 1 enfant | 54 | FOURNIER François | 1828 – 1867 · 1 enfant | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 1:22
12-06 13:22:29.476  6959  6981 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 1 ms (duree 4056 ms)
12-06 13:22:30.987  6959  6981 I BANC    : ETAPE fiche : onglet Biographie : figeage max 1 ms (duree 1510 ms)
12-06 13:22:40.366  6959  6981 W BANC    : bouton Ajouter un evenement introuvable
12-06 13:22:41.866  6959  6981 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 189 ms (duree 10879 ms)
12-06 13:22:41.917  6959  6981 I BANC    : EVENEMENT textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | Fiche | ▸ | 69 | NICOLAS Anne | 1801 – 1858 · 1 enfant | 70 | PERRIN François | 1805 – 1863 · 1 enfant | 71 | FAURE Marie | 1802 – 1879 · 1 enfant | 72 | PETIT Marcel | 73 | DURAND Jeanne | 1800 – 1855 · 1 enfant | 74 | HENRY Auguste | 1804 – 1898 · 1 enfant | 75 | BERTRAND Eugénie | 1797 – 1832 · 1 enfant | 76 | THOMAS Charles | 1802 – 1901 · 1 enfant | 77 | DURAND Claire | 1805 – 1840 · 1 enfant | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 1:22
12-06 13:22:41.925  6959  6981 W BANC    : puce Mariage introuvable
12-06 13:22:43.426  6959  6981 I BANC    : ETAPE evenement : Mariage : figeage max 1 ms (duree 1508 ms)
12-06 13:22:53.011  6959  6981 W BANC    : Enregistrer introuvable
12-06 13:22:57.012  6959  6981 I BANC    : ETAPE evenement : Enregistrer : figeage max 173 ms (duree 13586 ms)
12-06 13:22:59.559  6959  6981 I BANC    : ETAPE retour : figeage max 629 ms (duree 2546 ms)
12-06 13:22:59.573  6959  6981 W BANC    : ETAPE fiche : onglet Fiche : exception androidx.test.uiautomator.StaleObjectException
12-06 13:23:01.074  6959  6981 I BANC    : ETAPE fiche : onglet Fiche : figeage max 3 ms (duree 1514 ms)
12-06 13:23:03.822  6959  6981 I BANC    : IDENTITE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 1:23
12-06 13:23:05.823  6959  6981 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 369 ms (duree 4748 ms)
12-06 13:23:05.929  6959  6981 W BANC    : bouton Supprimer introuvable
12-06 13:23:08.929  6959  6981 I BANC    : ETAPE suppression : Supprimer : figeage max 1 ms (duree 3106 ms)
12-06 13:23:08.978  6959  6981 I BANC    : SUPPRESSION textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer | 1:23
12-06 13:23:08.985  6959  6981 W BANC    : confirmation introuvable
12-06 13:23:16.986  6959  6981 I BANC    : ETAPE suppression : confirmer : figeage max 1 ms (duree 8008 ms)
12-06 13:23:22.001  6959  6981 I BANC    : BLOCAGE enregistrement initial : 5013 ms (fini=true)
12-06 13:23:23.001  6959  6981 I BANC    : ETAPE apres suppression : enregistrement : figeage max 3 ms (duree 6014 ms)
12-06 13:23:24.510  6959  6981 I BANC    : ETAPE Saisie : menu : figeage max 1 ms (duree 1507 ms)
12-06 13:23:24.525  6959  6981 I BANC    : SAISIE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer | 1:23
12-06 13:23:24.533  6959  6981 W BANC    : M · Mariage introuvable
12-06 13:23:26.033  6959  6981 I BANC    : ETAPE Saisie : acte de mariage : figeage max 2 ms (duree 1508 ms)
12-06 13:23:26.048  6959  6981 I BANC    : ACTE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer | 1:23
12-06 13:23:27.053  6959  6981 I BANC    : ETAPE acte : defilement : figeage max 1 ms (duree 1005 ms)
12-06 13:23:29.615  6959  6981 I BANC    : ETAPE retour du formulaire : figeage max 94 ms (duree 2561 ms)
12-06 13:23:31.257  6959  6981 I BANC    : ETAPE Saisie : retour au menu : figeage max 93 ms (duree 1642 ms)
12-06 13:23:31.294  6959  6981 W BANC    : Source introuvable
12-06 13:23:32.794  6959  6981 I BANC    : ETAPE Saisie : Source : figeage max 1 ms (duree 1537 ms)
12-06 13:23:32.814  6959  6981 I BANC    : SAISIE-SOURCE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie | 1:23
12-06 13:23:34.378  6959  6981 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 35 ms (duree 1563 ms)
12-06 13:23:34.393  6959  6981 W BANC    : Personne complete introuvable
12-06 13:23:35.893  6959  6981 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1515 ms)
12-06 13:23:35.911  6959  6981 I BANC    : PERSONNE-COMPLETE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie | 1:23
12-06 13:23:37.477  6959  6981 I BANC    : ETAPE Sources : menu : figeage max 104 ms (duree 1567 ms)
12-06 13:23:39.054  6959  6981 I BANC    : ETAPE Sources : Nouvelle : figeage max 71 ms (duree 1576 ms)
12-06 13:23:39.118  6959  6981 I BANC    : SOURCE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Carnet de sources | Retour | Nouvelle source | Titre (référence complète) | Suggérer le titre à partir des champs | Type de document | Acte de naissance | Acte de baptême | Acte de mariage | Acte de décès | Acte de sépulture | Recensement | Acte notarié | Registre militaire | Autre document | Commune | Période (1872, 1860-1872) | Dépôt (Archives départementales du Cher...) | Cote (4 E 1234) | Lien Internet (facultatif, jamais nécessaire) | Transcription | Notes | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 1:23
12-06 13:23:44.207  6959  6981 I BANC    : BLOCAGE enregistrement initial : 5088 ms (fini=true)
12-06 13:23:44.878  6959  6981 I BANC    : BILAN SAISIES 51 etapes, 1 au-dessus de 4000 ms
12-06 13:23:45.015  6959  6981 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-06 13:24:02.396  6959  6981 I BANC    : DONNEES 5000 personnes ecrites
12-06 13:24:02.396  6959  6981 I BANC    : INVENTAIRE[apres preparation test 2] personnes.bin 8647872o t--1796562873s
12-06 13:24:15.488  6959  6981 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1047 ms (duree 12894 ms)
12-06 13:24:19.601  6959  6981 I BANC    : BLOCAGE enregistrement initial : 4111 ms (fini=true)
12-06 13:24:20.601  6959  6981 I BANC    : ETAPE fin du chargement : figeage max 143 ms (duree 5112 ms)
12-06 13:24:21.614  6959  6981 I BANC    : ETAPE donnees illisibles : restaurer si present : figeage max 1 ms (duree 1012 ms)
12-06 13:24:21.615  6959  6981 I BANC    : BILAN etape de recuperation exclue : donnees illisibles : restaurer si present = 1 ms
12-06 13:24:23.195  6959  6981 I BANC    : ETAPE Saisie : onglet : figeage max 98 ms (duree 1579 ms)
12-06 13:24:23.222  6959  6981 I BANC    : SAISIE-V0176 textes : Synthèse | Recherches | Stat. | Actualiser le diagnostic | Recherches en cours : 0 | Aucune personne pour le moment. | À corriger : 28 saisie(s) d'ancienne version | PETIT Françoise : lieu non conforme | Saint-Pétersbourg, Russie | → Saint-Pétersbourg, Brussieu, 69031, Rhône | Corriger | Fiche | PETIT François : lieu non conforme | GUERIN Louise : lieu non conforme | FRANCOIS Alfred : lieu non conforme | FRANCOIS Claire : lieu non conforme | LEGRAND Jacques : lieu non conforme | DUPONT Marie : lieu non conforme | NICOLAS René : lieu non conforme | ROBERT Auguste : lieu non conforme | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | Gmail | Chrome | YouTube | Photos | Messages | 1:24
12-06 13:24:24.771  6959  6981 I BANC    : ETAPE acte rapide : ouvrir le dialogue : figeage max 280 ms (duree 1548 ms)
12-06 13:24:26.889  6959  6981 I BANC    : ETAPE acte rapide : recherche de la personne : figeage max 105 ms (duree 2117 ms)
12-06 13:24:26.933  6959  6981 I BANC    : CANDIDAT : MARTINEZ Paul – N. 14/12/1858 – D. 30/10/1919
12-06 13:24:28.510  6959  6981 I BANC    : ETAPE acte rapide : choisir un candidat : figeage max 70 ms (duree 1621 ms)
12-06 13:24:29.033  6959  6981 I BANC    : ETAPE acte rapide : date : figeage max 1 ms (duree 523 ms)
12-06 13:24:42.786  6959  6981 I BANC    : ANNULATION-ENREGISTREMENT ok=false message=
12-06 13:24:47.847  6959  6981 I BANC    : BLOCAGE enregistrement initial : 5060 ms (fini=true)
12-06 13:25:12.225  6959  6981 I BANC    : ACTE-RAPIDE-VERIFIE-DANS-FICHE
12-06 13:25:12.725  6959  6981 I BANC    : ETAPE acte rapide : enregistrer : figeage max 421 ms (duree 43692 ms)
12-06 13:25:15.948  6959  6981 I BANC    : ETAPE retour a la Saisie : figeage max 184 ms (duree 3223 ms)
12-06 13:25:15.984  6959  6981 W BANC    : PUCE-N-KO textes : Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie | Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 1:25
12-06 13:25:17.961  6959  6981 I BANC    : ETAPE acte naissance : ouvrir le formulaire : figeage max 505 ms (duree 2012 ms)
12-06 13:25:17.970  6959  6981 I BANC    : ACTE champs de saisie : 0
12-06 13:25:18.471  6959  6981 I BANC    : ETAPE acte naissance : remplir le formulaire : figeage max 0 ms (duree 510 ms)
12-06 13:25:29.168  6959  6981 I BANC    : ETAPE acte naissance : enregistrer : figeage max 5 ms (duree 10697 ms)
12-06 13:25:34.256  6959  6981 I BANC    : BLOCAGE enregistrement initial : 5087 ms (fini=true)
12-06 13:25:35.757  6959  6981 I BANC    : ETAPE acte naissance : enregistrement en arriere-plan : figeage max 4 ms (duree 6588 ms)
12-06 13:25:43.761  6959  6981 I BANC    : ETAPE verification : la fiche creee est dans Personnes : figeage max 228 ms (duree 8004 ms)
12-06 13:25:45.344  6959  6981 I BANC    : ETAPE Sources : onglet : figeage max 145 ms (duree 1581 ms)
12-06 13:25:46.158  6959  6981 I BANC    : ETAPE Sources : Nouvelle : figeage max 1 ms (duree 813 ms)
12-06 13:25:46.191  6959  6981 I BANC    : SOURCE champs de saisie : 8
12-06 13:25:46.716  6959  6981 I BANC    : ETAPE source : remplir : figeage max 65 ms (duree 558 ms)
12-06 13:25:51.209  6959  6981 I BANC    : ETAPE source : enregistrer : figeage max 294 ms (duree 4492 ms)
12-06 13:25:54.364  6959  6981 I BANC    : ETAPE verification : la source est dans le carnet : figeage max 245 ms (duree 3103 ms)
12-06 13:25:59.471  6959  6981 I BANC    : BLOCAGE enregistrement initial : 5107 ms (fini=true)
12-06 13:26:00.635  6959  6981 I BANC    : BILAN BOUT-EN-BOUT 19 etapes, 0 au-dessus de 4000 ms
12-06 13:26:00.640  6959  6981 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-06 13:26:18.003  6959  6981 I BANC    : DONNEES 5000 personnes ecrites
12-06 13:26:30.163  6959  6981 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1073 ms (duree 11934 ms)
12-06 13:26:35.251  6959  6981 I BANC    : BLOCAGE enregistrement initial : 5084 ms (fini=true)
12-06 13:26:36.251  6959  6981 I BANC    : ETAPE fin du chargement : figeage max 1134 ms (duree 6084 ms)
12-06 13:26:36.262  6959  6981 W BANC    : onglet introuvable : Personnes
12-06 13:26:37.763  6959  6981 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1511 ms)
12-06 13:26:37.772  6959  6981 W BANC    : onglet introuvable : Journal
12-06 13:26:39.272  6959  6981 I BANC    : ETAPE onglet Journal : figeage max 1 ms (duree 1509 ms)
12-06 13:26:39.281  6959  6981 W BANC    : onglet introuvable : Arbre
12-06 13:26:40.782  6959  6981 I BANC    : ETAPE onglet Arbre : figeage max 2 ms (duree 1509 ms)
12-06 13:26:40.797  6959  6981 W BANC    : onglet introuvable : Outils
12-06 13:26:42.297  6959  6981 I BANC    : ETAPE onglet Outils : figeage max 1 ms (duree 1515 ms)
12-06 13:26:42.309  6959  6981 W BANC    : onglet introuvable : Sources
12-06 13:26:43.809  6959  6981 I BANC    : ETAPE onglet Sources : figeage max 1 ms (duree 1511 ms)
12-06 13:26:43.819  6959  6981 W BANC    : onglet introuvable : Saisie
12-06 13:26:45.320  6959  6981 I BANC    : ETAPE onglet Saisie : figeage max 1 ms (duree 1511 ms)
12-06 13:26:45.331  6959  6981 W BANC    : onglet introuvable : Personnes
12-06 13:26:46.832  6959  6981 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1511 ms)
12-06 13:26:47.647  6959  6981 W BANC    : liste introuvable
12-06 13:26:48.648  6959  6981 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1816 ms)
12-06 13:26:50.311  6959  6981 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1661 ms)
12-06 13:26:52.862  6959  6981 I BANC    : ETAPE retour : figeage max 1 ms (duree 2551 ms)
12-06 13:26:54.683  6959  6981 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1819 ms)
12-06 13:26:58.728  6959  6981 I BANC    : ETAPE rotation paysage : figeage max 778 ms (duree 4044 ms)
12-06 13:27:00.322  6959  6981 I BANC    : ETAPE onglet Personnes en paysage : figeage max 1 ms (duree 1593 ms)
12-06 13:27:03.604  6959  6981 I BANC    : ETAPE retour portrait : figeage max 948 ms (duree 3282 ms)
12-06 13:27:05.106  6959  6981 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1501 ms)
12-06 13:27:35.787  6959  6981 W BANC    : ecran PIN introuvable
12-06 13:27:37.787  6959  6981 I BANC    : ETAPE saisie du code PIN : figeage max 5 ms (duree 32681 ms)
12-06 13:27:42.890  6959  6981 I BANC    : BLOCAGE enregistrement initial : 5102 ms (fini=true)
12-06 13:27:43.891  6959  6981 I BANC    : ETAPE apres le PIN : attente : figeage max 2 ms (duree 6103 ms)
12-06 13:27:48.979  6959  6981 I BANC    : BLOCAGE enregistrement initial : 5088 ms (fini=true)
12-06 13:27:50.608  6959  6981 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-06T13:27:51" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="453.694" timestamp="2026-12-06T13:27:51" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="207.974">
      <failure>java.lang.AssertionError: Figeages de plus de 4000 ms : fin du chargement = 4116 ms
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.saisiesRecherchesEtEnregistrements(BancGrosFichierTest.kt:382)
</failure>
    </testcase>
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="135.709" />
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="110.011" />
  </testsuite>
</testsuites>

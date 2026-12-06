# Rapport banc telephone-moyen
Sun Dec  6 09:02:28 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    470 Dec  6 08:52 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  19003 Dec  6 09:02 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  21931 Dec  6 09:02 /tmp/banc.log
-rw-r--r-- 1 runner runner  13483 Dec  6 08:53 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16550 Dec  6 08:53 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 153015 Dec  6 09:02 /tmp/kotlin-daemon.2026-12-06.08-53-49-843.00.log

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


BUILD FAILED in 9m 5s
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
INFO         | Boot completed in 42231 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.

== logcat BANC
--------- beginning of main
12-06 08:55:48.899  7410  7425 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-06 08:55:58.297  7410  7425 I BANC    : DONNEES 5000 personnes ecrites
12-06 08:56:10.989  7410  7425 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1031 ms (duree 12435 ms)
12-06 08:56:13.596  7410  7425 I BANC    : BLOCAGE enregistrement initial : 2606 ms (fini=true)
12-06 08:56:14.596  7410  7425 I BANC    : ETAPE fin du chargement : figeage max 113 ms (duree 3607 ms)
12-06 08:56:16.349  7410  7425 I BANC    : ETAPE onglet Personnes : figeage max 312 ms (duree 1752 ms)
12-06 08:56:17.940  7410  7425 I BANC    : ETAPE recherche : clic dans le champ : figeage max 63 ms (duree 1590 ms)
12-06 08:56:20.134  7410  7425 I BANC    : ETAPE recherche : taper un nom : figeage max 467 ms (duree 2192 ms)
12-06 08:56:21.663  7410  7425 I BANC    : ETAPE recherche : effacer : figeage max 97 ms (duree 1529 ms)
12-06 08:56:24.043  7410  7425 I BANC    : ETAPE recherche : clavier : figeage max 62 ms (duree 2380 ms)
12-06 08:56:25.556  7410  7425 I BANC    : ETAPE recherche : taper un lieu : figeage max 13 ms (duree 1513 ms)
12-06 08:56:27.062  7410  7425 I BANC    : ETAPE recherche : effacer le lieu : figeage max 47 ms (duree 1506 ms)
12-06 08:56:28.660  7410  7425 I BANC    : ETAPE recherche : clavier 2 : figeage max 1 ms (duree 1597 ms)
12-06 08:56:30.305  7410  7425 I BANC    : ETAPE Journal : figeage max 70 ms (duree 1645 ms)
12-06 08:56:30.320  7410  7425 W BANC    : puce introuvable : Stat.
12-06 08:56:31.820  7410  7425 I BANC    : ETAPE Journal : Stat. : figeage max 1 ms (duree 1514 ms)
12-06 08:56:33.417  7410  7425 I BANC    : ETAPE Journal : Synthèse : figeage max 2 ms (duree 1597 ms)
12-06 08:56:34.987  7410  7425 I BANC    : ETAPE Journal : Recherches : figeage max 115 ms (duree 1570 ms)
12-06 08:56:35.018  7410  7425 W BANC    : puce introuvable : Priorités
12-06 08:56:36.518  7410  7425 I BANC    : ETAPE Journal : Priorités : figeage max 1 ms (duree 1530 ms)
12-06 08:56:38.087  7410  7425 I BANC    : ETAPE Journal : Manques : figeage max 227 ms (duree 1569 ms)
12-06 08:56:39.654  7410  7425 I BANC    : ETAPE Journal : Toutes : figeage max 88 ms (duree 1567 ms)
12-06 08:56:41.200  7410  7425 I BANC    : ETAPE Journal : puce Taches : figeage max 378 ms (duree 1546 ms)
12-06 08:56:41.286  7410  7425 W BANC    : duree introuvable : 5 min : 8:56 | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | Que faire en 10 minutes ce soir ? | 5 min | 10 min | 20 min | 30 min | 60 min | Toutes les tâches : 5484 | + Nouvelle tâche | Toutes (5484) | À faire (5484) | En cours (0) | 1 | Rechercher l'acte de mariage de LEGRAND Georges | LEGRAND Georges · À faire · priorité normale | Rechercher le conjoint de LEGRAND Georges | Rechercher les enfants de LEGRAND Georges | 6.2.1 | Rechercher l'acte de mariage de GARCIA Charles | GARCIA Charles · À faire · priorité normale | Rechercher le conjoint de GARCIA Charles | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 08:56:42.786  7410  7425 I BANC    : ETAPE taches minutees : 5 min : figeage max 1 ms (duree 1587 ms)
12-06 08:56:44.348  7410  7425 I BANC    : ETAPE taches minutees : 10 min : figeage max 17 ms (duree 1561 ms)
12-06 08:56:45.916  7410  7425 I BANC    : ETAPE taches minutees : 20 min : figeage max 41 ms (duree 1568 ms)
12-06 08:56:47.474  7410  7425 I BANC    : ETAPE taches minutees : 30 min : figeage max 67 ms (duree 1558 ms)
12-06 08:56:49.029  7410  7425 I BANC    : ETAPE taches minutees : 60 min : figeage max 32 ms (duree 1555 ms)
12-06 08:56:50.859  7410  7425 I BANC    : ETAPE taches minutees : 10 min : figeage max 32 ms (duree 1830 ms)
12-06 08:57:07.063  7410  7425 I BANC    : ETAPE taches : defilement : figeage max 51 ms (duree 16204 ms)
12-06 08:57:08.652  7410  7425 I BANC    : ETAPE retour a Personnes : figeage max 107 ms (duree 1589 ms)
12-06 08:57:10.306  7410  7425 I BANC    : ETAPE ouvrir une fiche : figeage max 155 ms (duree 1653 ms)
12-06 08:57:10.351  7410  7425 I BANC    : FICHE textes : 8:57 | Fiche | Biographie | Recherches (3) | 1975 –   (vivant présumé) | Né le 30/04/1975 à Strasbourg, Bas-Rhin |   Identité certifiée   |   2/2 renseignés   |   3 recherches   | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | couturière | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | marin | Conjoint(s) | 0 union | ▼ | Enfant(s) | 0 enfant | Sources (0) | Repères généalogiques | 2 repère(s) | Notes | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 08:57:11.908  7410  7425 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 62 ms (duree 1557 ms)
12-06 08:57:20.778  7410  7425 W BANC    : bouton Ajouter un enfant introuvable
12-06 08:57:22.278  7410  7425 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 72 ms (duree 10371 ms)
12-06 08:57:22.282  7410  7425 W BANC    : Saisir un enfant introuvable
12-06 08:57:23.782  7410  7425 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 1 ms (duree 1503 ms)
12-06 08:57:23.786  7410  7425 I BANC    : champs de saisie : 0
12-06 08:57:23.799  7410  7425 W BANC    : Enregistrer introuvable : 8:57 | Fiche | Biographie | Recherches (3) | 1975 –   (vivant présumé) | Né le 30/04/1975 à Strasbourg, Bas-Rhin |   Identité certifiée   |   2/2 renseignés   |   3 recherches   | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | couturière | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | marin | Conjoint(s) | 0 union | ▼ | Enfant(s) | 0 enfant | Sources (0) | Repères généalogiques | 2 repère(s) | Notes | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 08:57:27.799  7410  7425 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 1 ms (duree 4017 ms)
12-06 08:57:29.342  7410  7425 I BANC    : ETAPE fiche : onglet Biographie : figeage max 108 ms (duree 1543 ms)
12-06 08:57:38.008  7410  7425 W BANC    : bouton Ajouter un evenement introuvable
12-06 08:57:39.509  7410  7425 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 79 ms (duree 10166 ms)
12-06 08:57:39.518  7410  7425 I BANC    : EVENEMENT textes : 8:57 | Fiche | Biographie | Recherches (3) | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | ▶ | Sa vie | Georges est né sous : Cinquième République. | Chronologie | Histoire | 30/04/1975 N à Strasbourg, Bas-Rhin | à vérifier | partiel | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 08:57:39.524  7410  7425 W BANC    : puce Mariage introuvable
12-06 08:57:41.024  7410  7425 I BANC    : ETAPE evenement : Mariage : figeage max 1 ms (duree 1506 ms)
12-06 08:57:49.500  7410  7425 W BANC    : Enregistrer introuvable
12-06 08:57:53.500  7410  7425 I BANC    : ETAPE evenement : Enregistrer : figeage max 97 ms (duree 12476 ms)
12-06 08:57:56.034  7410  7425 I BANC    : ETAPE retour : figeage max 117 ms (duree 2533 ms)
12-06 08:57:57.578  7410  7425 I BANC    : ETAPE fiche : onglet Fiche : figeage max 30 ms (duree 1544 ms)
12-06 08:57:59.606  7410  7425 I BANC    : IDENTITE textes : 8:57 | Modifier la personne | Identité | Nom | LEGRAND | Prénoms | Georges | M | F | Profession | Naissance | Date (JJ/MM/AAAA) | 30/04/1975 | jj/mm/aaaa, aaaa, date républicaine ou jj/mm/aaaa julien | Heure (HH:mm) | hh:mm | Lieu (commune) | Strasbourg, Bas-Rhin | Baptême | Date | Heure | Supprimer | Annuler | Enregistrer
12-06 08:58:01.606  7410  7425 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 238 ms (duree 4028 ms)
12-06 08:58:04.657  7410  7425 I BANC    : ETAPE suppression : Supprimer : figeage max 143 ms (duree 3051 ms)
12-06 08:58:04.676  7410  7425 I BANC    : SUPPRESSION textes : 8:58 | Supprimer ? | Annuler | Supprimer
12-06 08:58:06.870  7410  7466 W BANC    : PILE figeage 1516 ms : haut = MeasurePassDelegate.getLookaheadPassDelegate:95 < MeasurePassDelegate.placeSelf-MLgxB_4:638 < MeasurePassDelegate.placeAt-f8xVGno:583 < Placeable.access$placeAt-f8xVGno:36
12-06 08:58:06.870  7410  7466 W BANC    : PILE app : 
12-06 08:58:13.326  7410  7425 I BANC    : ETAPE suppression : confirmer : figeage max 1538 ms (duree 8650 ms)
12-06 08:58:18.428  7410  7425 I BANC    : BLOCAGE enregistrement initial : 5101 ms (fini=true)
12-06 08:58:19.428  7410  7425 I BANC    : ETAPE apres suppression : enregistrement : figeage max 1 ms (duree 6102 ms)
12-06 08:58:21.012  7410  7425 I BANC    : ETAPE Saisie : menu : figeage max 51 ms (duree 1584 ms)
12-06 08:58:21.038  7410  7425 I BANC    : SAISIE textes : 8:58 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 08:58:22.579  7410  7425 I BANC    : ETAPE Saisie : acte de mariage : figeage max 265 ms (duree 1541 ms)
12-06 08:58:22.586  7410  7425 I BANC    : ACTE textes : 8:58 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 08:58:38.707  7410  7425 I BANC    : ETAPE acte : defilement : figeage max 2 ms (duree 16121 ms)
12-06 08:58:41.234  7410  7425 I BANC    : ETAPE retour du formulaire : figeage max 22 ms (duree 2526 ms)
12-06 08:58:42.782  7410  7425 I BANC    : ETAPE Saisie : retour au menu : figeage max 1 ms (duree 1548 ms)
12-06 08:58:42.802  7410  7425 W BANC    : Source introuvable
12-06 08:58:44.302  7410  7425 I BANC    : ETAPE Saisie : Source : figeage max 1 ms (duree 1520 ms)
12-06 08:58:44.310  7410  7425 I BANC    : SAISIE-SOURCE textes : 8:58 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 08:58:45.922  7410  7425 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 11 ms (duree 1613 ms)
12-06 08:58:45.933  7410  7425 W BANC    : Personne complete introuvable
12-06 08:58:47.433  7410  7425 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1510 ms)
12-06 08:58:47.441  7410  7425 I BANC    : PERSONNE-COMPLETE textes : 8:58 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 08:58:48.995  7410  7425 I BANC    : ETAPE Sources : menu : figeage max 27 ms (duree 1554 ms)
12-06 08:58:48.998  7410  7425 W BANC    : Nouvelle introuvable
12-06 08:58:50.498  7410  7425 I BANC    : ETAPE Sources : Nouvelle : figeage max 1 ms (duree 1503 ms)
12-06 08:58:50.511  7410  7425 I BANC    : SOURCE textes : 8:58 | Carnet de sources | Rechercher | Nouvelle | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 08:58:55.555  7410  7425 I BANC    : BLOCAGE enregistrement initial : 5044 ms (fini=true)
12-06 08:58:55.966  7410  7425 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-06 08:58:55.971  7410  7425 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-06 08:59:05.848  7410  7425 I BANC    : DONNEES 5000 personnes ecrites
12-06 08:59:05.848  7410  7425 I BANC    : INVENTAIRE[apres preparation test 2] personnes.bin 8647872o t--1796547159s
12-06 08:59:15.667  7410  7425 I BANC    : ETAPE demarrage et deverrouillage : figeage max 691 ms (duree 9705 ms)
12-06 08:59:16.500  7410  7425 I BANC    : BLOCAGE enregistrement initial : 833 ms (fini=true)
12-06 08:59:17.501  7410  7425 I BANC    : ETAPE fin du chargement : figeage max 79 ms (duree 1834 ms)
12-06 08:59:18.533  7410  7425 I BANC    : ETAPE donnees illisibles : restaurer si present : figeage max 0 ms (duree 1032 ms)
12-06 08:59:18.533  7410  7425 I BANC    : BILAN etape de recuperation exclue : donnees illisibles : restaurer si present = 0 ms
12-06 08:59:20.076  7410  7425 I BANC    : ETAPE Saisie : onglet : figeage max 28 ms (duree 1542 ms)
12-06 08:59:20.084  7410  7425 I BANC    : SAISIE-V0176 textes : 8:59 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 08:59:21.628  7410  7425 I BANC    : ETAPE acte rapide : ouvrir le dialogue : figeage max 140 ms (duree 1544 ms)
12-06 08:59:23.734  7410  7425 I BANC    : ETAPE acte rapide : recherche de la personne : figeage max 17 ms (duree 2106 ms)
12-06 08:59:23.749  7410  7425 I BANC    : CANDIDAT : MARTINEZ Paul – N. 14/12/1858 – D. 30/10/1919
12-06 08:59:25.326  7410  7425 I BANC    : ETAPE acte rapide : choisir un candidat : figeage max 61 ms (duree 1592 ms)
12-06 08:59:25.839  7410  7425 I BANC    : ETAPE acte rapide : date : figeage max 2 ms (duree 512 ms)
12-06 08:59:39.175  7410  7425 I BANC    : ANNULATION-ENREGISTREMENT ok=false message=
12-06 08:59:44.239  7410  7425 I BANC    : BLOCAGE enregistrement initial : 5064 ms (fini=true)
12-06 09:00:03.972  7410  7425 I BANC    : ACTE-RAPIDE-VERIFIE-DANS-FICHE
12-06 09:00:04.472  7410  7425 I BANC    : ETAPE acte rapide : enregistrer : figeage max 151 ms (duree 38633 ms)
12-06 09:00:07.620  7410  7425 I BANC    : ETAPE retour a la Saisie : figeage max 74 ms (duree 3148 ms)
12-06 09:00:07.634  7410  7425 W BANC    : PUCE-N-KO textes : 9:00 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 09:00:09.544  7410  7425 I BANC    : ETAPE acte naissance : ouvrir le formulaire : figeage max 306 ms (duree 1924 ms)
12-06 09:00:09.550  7410  7425 I BANC    : ACTE champs de saisie : 1
12-06 09:00:10.052  7410  7425 I BANC    : ETAPE acte naissance : remplir le formulaire : figeage max 173 ms (duree 508 ms)
12-06 09:00:20.620  7410  7425 I BANC    : ETAPE acte naissance : enregistrer : figeage max 1 ms (duree 10568 ms)
12-06 09:00:25.678  7410  7425 I BANC    : BLOCAGE enregistrement initial : 5059 ms (fini=true)
12-06 09:00:27.179  7410  7425 I BANC    : ETAPE acte naissance : enregistrement en arriere-plan : figeage max 1 ms (duree 6559 ms)
12-06 09:00:32.549  7410  7425 W BANC    : RECHERCHE-KO textes : 9:00 | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | · | 1 | LEGRAND Georges | 1975 | Fiche | ▸ | 2 | ROUSSEAU Pierre | 1943 · 1 enfant | 3 | ROUSSEL Élisabeth | 1947 · 1 enfant | 4 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 5 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 6 | ROBERT Auguste | 1919 – 1982 · 2 enfants | 7 | GARCIA Madeleine | 1913 – 1989 · 2 enfants | 8 | BERNARD Émile | 1886 – 1927 · 1 enfant | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-06 09:00:37.103  7410  7425 I BANC    : ETAPE verification : la fiche creee est dans Personnes : figeage max 76 ms (duree 9924 ms)
12-06 09:00:38.659  7410  7425 I BANC    : ETAPE Sources : onglet : figeage max 6 ms (duree 1557 ms)
12-06 09:00:39.526  7410  7425 I BANC    : ETAPE Sources : Nouvelle : figeage max 45 ms (duree 866 ms)
12-06 09:00:39.541  7410  7425 I BANC    : SOURCE champs de saisie : 7
12-06 09:00:40.045  7410  7425 I BANC    : ETAPE source : remplir : figeage max 13 ms (duree 519 ms)
12-06 09:00:45.104  7410  7425 I BANC    : BLOCAGE enregistrement initial : 5054 ms (fini=true)
12-06 09:00:45.690  7410  7425 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-06 09:00:55.616  7410  7425 I BANC    : DONNEES 5000 personnes ecrites
12-06 09:01:05.832  7410  7425 I BANC    : ETAPE demarrage et deverrouillage : figeage max 687 ms (duree 10119 ms)
12-06 09:01:10.853  7410  7425 I BANC    : BLOCAGE enregistrement initial : 5021 ms (fini=true)
12-06 09:01:11.854  7410  7425 I BANC    : ETAPE fin du chargement : figeage max 18 ms (duree 6022 ms)
12-06 09:01:11.857  7410  7425 W BANC    : onglet introuvable : Personnes
12-06 09:01:13.357  7410  7425 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-06 09:01:13.360  7410  7425 W BANC    : onglet introuvable : Journal
12-06 09:01:14.860  7410  7425 I BANC    : ETAPE onglet Journal : figeage max 1 ms (duree 1503 ms)
12-06 09:01:14.863  7410  7425 W BANC    : onglet introuvable : Arbre
12-06 09:01:16.363  7410  7425 I BANC    : ETAPE onglet Arbre : figeage max 1 ms (duree 1504 ms)
12-06 09:01:16.366  7410  7425 W BANC    : onglet introuvable : Outils
12-06 09:01:17.866  7410  7425 I BANC    : ETAPE onglet Outils : figeage max 1 ms (duree 1502 ms)
12-06 09:01:17.869  7410  7425 W BANC    : onglet introuvable : Sources
12-06 09:01:19.369  7410  7425 I BANC    : ETAPE onglet Sources : figeage max 1 ms (duree 1503 ms)
12-06 09:01:19.371  7410  7425 W BANC    : onglet introuvable : Saisie
12-06 09:01:20.872  7410  7425 I BANC    : ETAPE onglet Saisie : figeage max 1 ms (duree 1503 ms)
12-06 09:01:20.874  7410  7425 W BANC    : onglet introuvable : Personnes
12-06 09:01:22.374  7410  7425 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1502 ms)
12-06 09:01:23.179  7410  7425 W BANC    : liste introuvable
12-06 09:01:24.179  7410  7425 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1805 ms)
12-06 09:01:25.799  7410  7425 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1620 ms)
12-06 09:01:28.335  7410  7425 I BANC    : ETAPE retour : figeage max 1 ms (duree 2536 ms)
12-06 09:01:30.141  7410  7425 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1806 ms)
12-06 09:01:33.346  7410  7425 I BANC    : ETAPE rotation paysage : figeage max 535 ms (duree 3204 ms)
12-06 09:01:34.862  7410  7425 I BANC    : ETAPE onglet Personnes en paysage : figeage max 1 ms (duree 1516 ms)
12-06 09:01:37.967  7410  7425 I BANC    : ETAPE retour portrait : figeage max 363 ms (duree 3105 ms)
12-06 09:01:39.467  7410  7425 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1501 ms)
12-06 09:02:10.139  7410  7425 W BANC    : ecran PIN introuvable
12-06 09:02:12.139  7410  7425 I BANC    : ETAPE saisie du code PIN : figeage max 1 ms (duree 32671 ms)
12-06 09:02:17.166  7410  7425 I BANC    : BLOCAGE enregistrement initial : 5028 ms (fini=true)
12-06 09:02:18.167  7410  7425 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6028 ms)
12-06 09:02:23.196  7410  7425 I BANC    : BLOCAGE enregistrement initial : 5029 ms (fini=true)
12-06 09:02:23.424  7410  7425 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-06T09:02:23" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="394.543" timestamp="2026-12-06T09:02:23" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="187.170" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="109.608">
      <failure>java.lang.AssertionError: bouton Enregistrer la source introuvable
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$18(BancGrosFichierTest.kt:633)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda9.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:67)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:632)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="97.765" />
  </testsuite>
</testsuites>

# Rapport banc telephone-moyen
Fri Dec  4 22:23:27 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    468 Dec  4 22:14 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  18916 Dec  4 22:23 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  21932 Dec  4 22:23 /tmp/banc.log
-rw-r--r-- 1 runner runner  13483 Dec  4 22:15 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16550 Dec  4 22:15 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 152811 Dec  4 22:23 /tmp/kotlin-daemon.2026-12-04.22-15-27-738.00.log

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


BUILD FAILED in 8m 20s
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
INFO         | Boot completed in 42948 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.

== logcat BANC
--------- beginning of main
12-04 22:17:17.145  6905  6920 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-04 22:17:25.869  6905  6920 I BANC    : DONNEES 5000 personnes ecrites
12-04 22:17:37.202  6905  6941 W BANC    : PILE figeage 1522 ms : haut = RecomposeScopeImpl.end:617 < GapComposer.exitRecomposeScope:2200 < GapComposer.endRestartGroup:2165 < ComposableLambdaImpl.invoke:123
12-04 22:17:37.203  6905  6941 W BANC    : PILE app : EcranApplicationKt.BarreOnglets$lambda$0:141 < EcranApplicationKt$$ExternalSyntheticLambda61.invoke:0 < EcranApplicationKt.BarreOnglets:115 < EcranApplicationKt.EcranApplication$lambda$0$0$81:547 < EcranApplicationKt.$r8$lambda$o6_HCvChCxTSFWONsfy9U48aQcA:0 < EcranApplicationKt$$ExternalSyntheticLambda38.invoke:0
12-04 22:17:37.532  6905  6920 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1647 ms (duree 11466 ms)
12-04 22:17:40.537  6905  6920 I BANC    : BLOCAGE enregistrement initial : 3004 ms (fini=true)
12-04 22:17:41.537  6905  6920 I BANC    : ETAPE fin du chargement : figeage max 168 ms (duree 4004 ms)
12-04 22:17:43.152  6905  6920 I BANC    : ETAPE onglet Personnes : figeage max 202 ms (duree 1614 ms)
12-04 22:17:44.721  6905  6920 I BANC    : ETAPE recherche : clic dans le champ : figeage max 74 ms (duree 1569 ms)
12-04 22:17:47.257  6905  6920 I BANC    : ETAPE recherche : taper un nom : figeage max 191 ms (duree 2536 ms)
12-04 22:17:49.376  6905  6920 I BANC    : ETAPE recherche : effacer : figeage max 226 ms (duree 2120 ms)
12-04 22:17:51.585  6905  6920 I BANC    : ETAPE recherche : clavier : figeage max 27 ms (duree 2208 ms)
12-04 22:17:53.100  6905  6920 I BANC    : ETAPE recherche : taper un lieu : figeage max 16 ms (duree 1514 ms)
12-04 22:17:54.612  6905  6920 I BANC    : ETAPE recherche : effacer le lieu : figeage max 66 ms (duree 1512 ms)
12-04 22:17:56.288  6905  6920 I BANC    : ETAPE recherche : clavier 2 : figeage max 5 ms (duree 1677 ms)
12-04 22:17:57.861  6905  6920 I BANC    : ETAPE Journal : figeage max 109 ms (duree 1573 ms)
12-04 22:17:59.454  6905  6920 I BANC    : ETAPE Journal : Stat. : figeage max 305 ms (duree 1592 ms)
12-04 22:18:01.033  6905  6920 I BANC    : ETAPE Journal : Synthèse : figeage max 29 ms (duree 1579 ms)
12-04 22:18:02.605  6905  6920 I BANC    : ETAPE Journal : Recherches : figeage max 51 ms (duree 1572 ms)
12-04 22:18:02.638  6905  6920 W BANC    : puce introuvable : Priorités
12-04 22:18:04.138  6905  6920 I BANC    : ETAPE Journal : Priorités : figeage max 1 ms (duree 1533 ms)
12-04 22:18:05.711  6905  6920 I BANC    : ETAPE Journal : Manques : figeage max 264 ms (duree 1573 ms)
12-04 22:18:07.293  6905  6920 I BANC    : ETAPE Journal : Toutes : figeage max 85 ms (duree 1581 ms)
12-04 22:18:08.859  6905  6920 I BANC    : ETAPE Journal : puce Taches : figeage max 331 ms (duree 1565 ms)
12-04 22:18:08.940  6905  6920 W BANC    : duree introuvable : 5 min : 10:18 | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | Que faire en 10 minutes ce soir ? | 5 min | 10 min | 20 min | 30 min | 60 min | Toutes les tâches : 5484 | + Nouvelle tâche | Toutes (5484) | À faire (5484) | En cours (0) | 1 | Rechercher l'acte de mariage de LEGRAND Georges | LEGRAND Georges · À faire · priorité normale | Rechercher le conjoint de LEGRAND Georges | Rechercher les enfants de LEGRAND Georges | 6.2.1 | Rechercher l'acte de mariage de GARCIA Charles | GARCIA Charles · À faire · priorité normale | Rechercher le conjoint de GARCIA Charles | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 22:18:10.440  6905  6920 I BANC    : ETAPE taches minutees : 5 min : figeage max 1 ms (duree 1581 ms)
12-04 22:18:12.025  6905  6920 I BANC    : ETAPE taches minutees : 10 min : figeage max 2 ms (duree 1584 ms)
12-04 22:18:13.574  6905  6920 I BANC    : ETAPE taches minutees : 20 min : figeage max 63 ms (duree 1550 ms)
12-04 22:18:15.117  6905  6920 I BANC    : ETAPE taches minutees : 30 min : figeage max 8 ms (duree 1543 ms)
12-04 22:18:16.690  6905  6920 I BANC    : ETAPE taches minutees : 60 min : figeage max 25 ms (duree 1572 ms)
12-04 22:18:18.235  6905  6920 I BANC    : ETAPE taches minutees : 10 min : figeage max 9 ms (duree 1544 ms)
12-04 22:18:34.402  6905  6920 I BANC    : ETAPE taches : defilement : figeage max 43 ms (duree 16167 ms)
12-04 22:18:36.019  6905  6920 I BANC    : ETAPE retour a Personnes : figeage max 118 ms (duree 1616 ms)
12-04 22:18:37.683  6905  6920 I BANC    : ETAPE ouvrir une fiche : figeage max 105 ms (duree 1664 ms)
12-04 22:18:37.728  6905  6920 I BANC    : FICHE textes : 10:18 | Fiche | Biographie | Recherches (3) | 1975 –   (vivant présumé) | Né le 30/04/1975 à Strasbourg, Bas-Rhin |   Identité certifiée   |   2/2 renseignés   |   3 recherches   | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | couturière | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | marin | Conjoint(s) | 0 union | ▼ | Enfant(s) | 0 enfant | Sources (0) | Repères généalogiques | 2 repère(s) | Notes | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 22:18:39.278  6905  6920 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 118 ms (duree 1549 ms)
12-04 22:18:48.017  6905  6920 W BANC    : bouton Ajouter un enfant introuvable
12-04 22:18:49.517  6905  6920 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 85 ms (duree 10240 ms)
12-04 22:18:49.521  6905  6920 W BANC    : Saisir un enfant introuvable
12-04 22:18:51.022  6905  6920 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 1 ms (duree 1504 ms)
12-04 22:18:51.026  6905  6920 I BANC    : champs de saisie : 0
12-04 22:18:51.038  6905  6920 W BANC    : Enregistrer introuvable : 10:18 | Fiche | Biographie | Recherches (3) | 1975 –   (vivant présumé) | Né le 30/04/1975 à Strasbourg, Bas-Rhin |   Identité certifiée   |   2/2 renseignés   |   3 recherches   | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | couturière | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | marin | Conjoint(s) | 0 union | ▼ | Enfant(s) | 0 enfant | Sources (0) | Repères généalogiques | 2 repère(s) | Notes | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 22:18:55.038  6905  6920 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 1 ms (duree 4017 ms)
12-04 22:18:56.581  6905  6920 I BANC    : ETAPE fiche : onglet Biographie : figeage max 72 ms (duree 1542 ms)
12-04 22:19:04.933  6905  6920 W BANC    : bouton Ajouter un evenement introuvable
12-04 22:19:06.433  6905  6920 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 90 ms (duree 9853 ms)
12-04 22:19:06.444  6905  6920 I BANC    : EVENEMENT textes : 10:19 | Fiche | Biographie | Recherches (3) | Père et mère | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | ▶ | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | Sa vie | Georges est né sous : Cinquième République. | Chronologie | Histoire | 30/04/1975 N à Strasbourg, Bas-Rhin | à vérifier | partiel | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 22:19:06.451  6905  6920 W BANC    : puce Mariage introuvable
12-04 22:19:07.952  6905  6920 I BANC    : ETAPE evenement : Mariage : figeage max 1 ms (duree 1508 ms)
12-04 22:19:16.301  6905  6920 W BANC    : Enregistrer introuvable
12-04 22:19:20.301  6905  6920 I BANC    : ETAPE evenement : Enregistrer : figeage max 60 ms (duree 12349 ms)
12-04 22:19:22.845  6905  6920 I BANC    : ETAPE retour : figeage max 57 ms (duree 2543 ms)
12-04 22:19:24.397  6905  6920 I BANC    : ETAPE fiche : onglet Fiche : figeage max 53 ms (duree 1552 ms)
12-04 22:19:26.537  6905  6920 I BANC    : IDENTITE textes : 10:19 | Modifier la personne | Identité | Nom | LEGRAND | Prénoms | Georges | M | F | Profession | Naissance | Date (JJ/MM/AAAA) | 30/04/1975 | jj/mm/aaaa, aaaa, date républicaine ou jj/mm/aaaa julien | Heure (HH:mm) | hh:mm | Lieu (commune) | Strasbourg, Bas-Rhin | Baptême | Date | Heure | Supprimer | Annuler | Enregistrer
12-04 22:19:28.537  6905  6920 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 237 ms (duree 4141 ms)
12-04 22:19:31.582  6905  6920 I BANC    : ETAPE suppression : Supprimer : figeage max 144 ms (duree 3044 ms)
12-04 22:19:31.599  6905  6920 I BANC    : SUPPRESSION textes : 10:19 | Supprimer ? | Annuler | Supprimer
12-04 22:19:40.245  6905  6920 I BANC    : ETAPE suppression : confirmer : figeage max 1079 ms (duree 8646 ms)
12-04 22:19:45.333  6905  6920 I BANC    : BLOCAGE enregistrement initial : 5088 ms (fini=true)
12-04 22:19:46.333  6905  6920 I BANC    : ETAPE apres suppression : enregistrement : figeage max 1 ms (duree 6089 ms)
12-04 22:19:47.919  6905  6920 I BANC    : ETAPE Saisie : menu : figeage max 72 ms (duree 1585 ms)
12-04 22:19:47.932  6905  6920 I BANC    : SAISIE textes : 10:19 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 22:19:49.496  6905  6920 I BANC    : ETAPE Saisie : acte de mariage : figeage max 301 ms (duree 1564 ms)
12-04 22:19:49.506  6905  6920 I BANC    : ACTE textes : 10:19 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 22:20:05.701  6905  6920 I BANC    : ETAPE acte : defilement : figeage max 6 ms (duree 16195 ms)
12-04 22:20:08.242  6905  6920 I BANC    : ETAPE retour du formulaire : figeage max 19 ms (duree 2541 ms)
12-04 22:20:09.860  6905  6920 I BANC    : ETAPE Saisie : retour au menu : figeage max 1 ms (duree 1617 ms)
12-04 22:20:09.886  6905  6920 W BANC    : Source introuvable
12-04 22:20:11.386  6905  6920 I BANC    : ETAPE Saisie : Source : figeage max 1 ms (duree 1526 ms)
12-04 22:20:11.392  6905  6920 I BANC    : SAISIE-SOURCE textes : 10:20 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 22:20:13.019  6905  6920 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 15 ms (duree 1628 ms)
12-04 22:20:13.041  6905  6920 W BANC    : Personne complete introuvable
12-04 22:20:14.541  6905  6920 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1521 ms)
12-04 22:20:14.548  6905  6920 I BANC    : PERSONNE-COMPLETE textes : 10:20 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 22:20:16.088  6905  6920 I BANC    : ETAPE Sources : menu : figeage max 45 ms (duree 1540 ms)
12-04 22:20:16.092  6905  6920 W BANC    : Nouvelle introuvable
12-04 22:20:17.592  6905  6920 I BANC    : ETAPE Sources : Nouvelle : figeage max 1 ms (duree 1504 ms)
12-04 22:20:17.603  6905  6920 I BANC    : SOURCE textes : 10:20 | Carnet de sources | Rechercher | Nouvelle | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 22:20:22.683  6905  6920 I BANC    : BLOCAGE enregistrement initial : 5081 ms (fini=true)
12-04 22:20:23.220  6905  6920 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-04 22:20:23.247  6905  6920 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-04 22:20:32.673  6905  6920 I BANC    : DONNEES 5000 personnes ecrites
12-04 22:20:32.674  6905  6920 I BANC    : INVENTAIRE[apres preparation test 2] personnes.bin 8647872o t--1796422461s
12-04 22:20:42.019  6905  6920 I BANC    : ETAPE demarrage et deverrouillage : figeage max 670 ms (duree 9207 ms)
12-04 22:20:42.983  6905  6920 I BANC    : BLOCAGE enregistrement initial : 963 ms (fini=true)
12-04 22:20:43.984  6905  6920 I BANC    : ETAPE fin du chargement : figeage max 64 ms (duree 1964 ms)
12-04 22:20:44.988  6905  6920 I BANC    : ETAPE donnees illisibles : restaurer si present : figeage max 1 ms (duree 1004 ms)
12-04 22:20:44.988  6905  6920 I BANC    : BILAN etape de recuperation exclue : donnees illisibles : restaurer si present = 1 ms
12-04 22:20:46.552  6905  6920 I BANC    : ETAPE Saisie : onglet : figeage max 18 ms (duree 1564 ms)
12-04 22:20:46.559  6905  6920 I BANC    : SAISIE-V0176 textes : Synthèse | Recherches | Stat. | Actualiser le diagnostic | Recherches en cours : 0 | Aucune personne pour le moment. | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 10:20
12-04 22:20:48.122  6905  6920 I BANC    : ETAPE acte rapide : ouvrir le dialogue : figeage max 101 ms (duree 1562 ms)
12-04 22:20:50.229  6905  6920 I BANC    : ETAPE acte rapide : recherche de la personne : figeage max 21 ms (duree 2106 ms)
12-04 22:20:50.245  6905  6920 I BANC    : CANDIDAT : MARTINEZ Paul – N. 14/12/1858 – D. 30/10/1919
12-04 22:20:51.839  6905  6920 I BANC    : ETAPE acte rapide : choisir un candidat : figeage max 78 ms (duree 1609 ms)
12-04 22:20:52.350  6905  6920 I BANC    : ETAPE acte rapide : date : figeage max 1 ms (duree 511 ms)
12-04 22:21:06.073  6905  6920 I BANC    : ANNULATION-ENREGISTREMENT ok=false message=
12-04 22:21:11.151  6905  6920 I BANC    : BLOCAGE enregistrement initial : 5079 ms (fini=true)
12-04 22:21:22.841  6905  6920 W BANC    : FICHE-OUVERTURE-KO essai 0 textes : Fiche | Biographie | Recherches | 1858 – 1919 · 61 ans | Né le 14/12/1858 à Lille, Nord | Marié le 10/10/1888 à Lille, Nord | Décédé le 30/10/1919 à Limoges, Haute-Vienne | laboureur |   Identité certifiée   |   6/6 renseignés   | Père | 56 | ANDRE Joseph | N. 21/08/1826 – D. 24/12/1893 | Mère | 57 | LAURENT Marguerite | N. 16/03/1832 – D. 15/10/1872 | Conjoint(s) | 1 union | ▼ | Enfant(s) | 1 enfant | Sources (0) | Unions | Repères généalogiques | 4 repère(s) | 28 | MARTINEZ Paul |   6/6   | Personnes | Journal | Arbre | Outils | Sources | Saisie | 10:21
12-04 22:21:30.961  6905  6920 W BANC    : FICHE-OUVERTURE-KO essai 1 textes : Fiche | Biographie | Recherches | 1858 – 1919 · 61 ans | Né le 14/12/1858 à Lille, Nord | Marié le 10/10/1888 à Lille, Nord | Décédé le 30/10/1919 à Limoges, Haute-Vienne | laboureur |   Identité certifiée   |   6/6 renseignés   | Père | 56 | ANDRE Joseph | N. 21/08/1826 – D. 24/12/1893 | Mère | 57 | LAURENT Marguerite | N. 16/03/1832 – D. 15/10/1872 | Conjoint(s) | 1 union | ▼ | Enfant(s) | 1 enfant | Sources (0) | Unions | Repères généalogiques | 4 repère(s) | 28 | MARTINEZ Paul |   6/6   | Personnes | Journal | Arbre | Outils | Sources | Saisie | 10:21
12-04 22:21:39.073  6905  6920 W BANC    : FICHE-OUVERTURE-KO essai 2 textes : Fiche | Biographie | Recherches | 1858 – 1919 · 61 ans | Né le 14/12/1858 à Lille, Nord | Marié le 10/10/1888 à Lille, Nord | Décédé le 30/10/1919 à Limoges, Haute-Vienne | laboureur |   Identité certifiée   |   6/6 renseignés   | Père | 56 | ANDRE Joseph | N. 21/08/1826 – D. 24/12/1893 | Mère | 57 | LAURENT Marguerite | N. 16/03/1832 – D. 15/10/1872 | Conjoint(s) | 1 union | ▼ | Enfant(s) | 1 enfant | Sources (0) | Unions | Repères généalogiques | 4 repère(s) | 28 | MARTINEZ Paul |   6/6   | Personnes | Journal | Arbre | Outils | Sources | Saisie | 10:21
12-04 22:21:44.151  6905  6920 I BANC    : BLOCAGE enregistrement initial : 5078 ms (fini=true)
12-04 22:21:44.677  6905  6920 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-04 22:21:54.318  6905  6920 I BANC    : DONNEES 5000 personnes ecrites
12-04 22:22:03.945  6905  6920 I BANC    : ETAPE demarrage et deverrouillage : figeage max 808 ms (duree 9512 ms)
12-04 22:22:09.014  6905  6920 I BANC    : BLOCAGE enregistrement initial : 5069 ms (fini=true)
12-04 22:22:10.014  6905  6920 I BANC    : ETAPE fin du chargement : figeage max 14 ms (duree 6070 ms)
12-04 22:22:10.017  6905  6920 W BANC    : onglet introuvable : Personnes
12-04 22:22:11.517  6905  6920 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-04 22:22:11.520  6905  6920 W BANC    : onglet introuvable : Journal
12-04 22:22:13.020  6905  6920 I BANC    : ETAPE onglet Journal : figeage max 1 ms (duree 1503 ms)
12-04 22:22:13.023  6905  6920 W BANC    : onglet introuvable : Arbre
12-04 22:22:14.523  6905  6920 I BANC    : ETAPE onglet Arbre : figeage max 1 ms (duree 1502 ms)
12-04 22:22:14.526  6905  6920 W BANC    : onglet introuvable : Outils
12-04 22:22:16.026  6905  6920 I BANC    : ETAPE onglet Outils : figeage max 1 ms (duree 1503 ms)
12-04 22:22:16.029  6905  6920 W BANC    : onglet introuvable : Sources
12-04 22:22:17.529  6905  6920 I BANC    : ETAPE onglet Sources : figeage max 1 ms (duree 1503 ms)
12-04 22:22:17.533  6905  6920 W BANC    : onglet introuvable : Saisie
12-04 22:22:19.033  6905  6920 I BANC    : ETAPE onglet Saisie : figeage max 1 ms (duree 1504 ms)
12-04 22:22:19.036  6905  6920 W BANC    : onglet introuvable : Personnes
12-04 22:22:20.536  6905  6920 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-04 22:22:21.341  6905  6920 W BANC    : liste introuvable
12-04 22:22:22.342  6905  6920 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1806 ms)
12-04 22:22:23.976  6905  6920 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1635 ms)
12-04 22:22:26.504  6905  6920 I BANC    : ETAPE retour : figeage max 1 ms (duree 2527 ms)
12-04 22:22:28.310  6905  6920 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1806 ms)
12-04 22:22:32.675  6905  6920 I BANC    : ETAPE rotation paysage : figeage max 497 ms (duree 4366 ms)
12-04 22:22:34.196  6905  6920 I BANC    : ETAPE onglet Personnes en paysage : figeage max 1 ms (duree 1520 ms)
12-04 22:22:37.329  6905  6920 I BANC    : ETAPE retour portrait : figeage max 240 ms (duree 3133 ms)
12-04 22:22:38.830  6905  6920 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1500 ms)
12-04 22:23:09.533  6905  6920 W BANC    : ecran PIN introuvable
12-04 22:23:11.533  6905  6920 I BANC    : ETAPE saisie du code PIN : figeage max 1 ms (duree 32703 ms)
12-04 22:23:16.551  6905  6920 I BANC    : BLOCAGE enregistrement initial : 5018 ms (fini=true)
12-04 22:23:17.551  6905  6920 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6019 ms)
12-04 22:23:22.553  6905  6920 I BANC    : BLOCAGE enregistrement initial : 5002 ms (fini=true)
12-04 22:23:22.830  6905  6920 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-04T22:23:23" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="365.761" timestamp="2026-12-04T22:23:23" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="186.201" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="81.398">
      <failure>java.lang.AssertionError: la fiche ne s'ouvre pas
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$8(BancGrosFichierTest.kt:495)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda18.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:67)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:455)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="98.162" />
  </testsuite>
</testsuites>

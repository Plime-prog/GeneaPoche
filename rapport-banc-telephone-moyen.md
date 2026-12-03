# Rapport banc telephone-moyen
Thu Dec  3 17:59:10 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    468 Dec  3 17:48 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  15305 Dec  3 17:59 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  21933 Dec  3 17:59 /tmp/banc.log
-rw-r--r-- 1 runner runner  13483 Dec  3 17:48 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16550 Dec  3 17:48 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 153023 Dec  3 17:59 /tmp/kotlin-daemon.2026-12-03.17-49-05-810.00.log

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


BUILD FAILED in 10m 29s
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
INFO         | Boot completed in 43010 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.

== logcat BANC
--------- beginning of main
12-03 17:50:52.170  6993  7008 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-03 17:51:00.803  6993  7008 I BANC    : DONNEES 5000 personnes ecrites
12-03 17:51:12.342  6993  7008 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1010 ms (duree 11366 ms)
12-03 17:51:15.046  6993  7008 I BANC    : BLOCAGE enregistrement initial : 2703 ms (fini=true)
12-03 17:51:16.046  6993  7008 I BANC    : ETAPE fin du chargement : figeage max 139 ms (duree 3703 ms)
12-03 17:51:17.646  6993  7008 I BANC    : ETAPE onglet Personnes : figeage max 171 ms (duree 1600 ms)
12-03 17:51:19.211  6993  7008 I BANC    : ETAPE recherche : clic dans le champ : figeage max 51 ms (duree 1565 ms)
12-03 17:51:21.113  6993  7008 I BANC    : ETAPE recherche : taper un nom : figeage max 213 ms (duree 1902 ms)
12-03 17:51:22.627  6993  7008 I BANC    : ETAPE recherche : effacer : figeage max 74 ms (duree 1514 ms)
12-03 17:51:24.827  6993  7008 I BANC    : ETAPE recherche : clavier : figeage max 16 ms (duree 2199 ms)
12-03 17:51:26.356  6993  7008 I BANC    : ETAPE recherche : taper un lieu : figeage max 46 ms (duree 1529 ms)
12-03 17:51:27.863  6993  7008 I BANC    : ETAPE recherche : effacer le lieu : figeage max 37 ms (duree 1507 ms)
12-03 17:51:29.511  6993  7008 I BANC    : ETAPE recherche : clavier 2 : figeage max 5 ms (duree 1648 ms)
12-03 17:51:31.107  6993  7008 I BANC    : ETAPE Journal : figeage max 57 ms (duree 1595 ms)
12-03 17:51:31.124  6993  7008 W BANC    : puce introuvable : Stat.
12-03 17:51:32.624  6993  7008 I BANC    : ETAPE Journal : Stat. : figeage max 1 ms (duree 1517 ms)
12-03 17:51:34.682  6993  7008 I BANC    : ETAPE Journal : Synthèse : figeage max 8 ms (duree 2058 ms)
12-03 17:51:36.240  6993  7008 I BANC    : ETAPE Journal : Recherches : figeage max 46 ms (duree 1558 ms)
12-03 17:51:36.273  6993  7008 W BANC    : puce introuvable : Priorités
12-03 17:51:37.773  6993  7008 I BANC    : ETAPE Journal : Priorités : figeage max 1 ms (duree 1533 ms)
12-03 17:51:39.369  6993  7008 I BANC    : ETAPE Journal : Manques : figeage max 211 ms (duree 1596 ms)
12-03 17:51:40.934  6993  7008 I BANC    : ETAPE Journal : Toutes : figeage max 80 ms (duree 1565 ms)
12-03 17:51:42.491  6993  7008 I BANC    : ETAPE Journal : puce Taches : figeage max 274 ms (duree 1557 ms)
12-03 17:51:42.579  6993  7008 W BANC    : duree introuvable : 5 min : 5:51 | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | Que faire en 10 minutes ce soir ? | 5 min | 10 min | 20 min | 30 min | 60 min | Toutes les tâches : 5484 | + Nouvelle tâche | Toutes (5484) | À faire (5484) | En cours (0) | 1 | Rechercher l'acte de mariage de LEGRAND Georges | LEGRAND Georges · À faire · priorité normale | Rechercher le conjoint de LEGRAND Georges | Rechercher les enfants de LEGRAND Georges | 6.2.1 | Rechercher l'acte de mariage de GARCIA Charles | GARCIA Charles · À faire · priorité normale | Rechercher le conjoint de GARCIA Charles | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 17:51:44.080  6993  7008 I BANC    : ETAPE taches minutees : 5 min : figeage max 1 ms (duree 1589 ms)
12-03 17:51:45.655  6993  7008 I BANC    : ETAPE taches minutees : 10 min : figeage max 12 ms (duree 1575 ms)
12-03 17:51:47.213  6993  7008 I BANC    : ETAPE taches minutees : 20 min : figeage max 25 ms (duree 1558 ms)
12-03 17:51:48.775  6993  7008 I BANC    : ETAPE taches minutees : 30 min : figeage max 17 ms (duree 1562 ms)
12-03 17:51:50.352  6993  7008 I BANC    : ETAPE taches minutees : 60 min : figeage max 27 ms (duree 1576 ms)
12-03 17:51:51.908  6993  7008 I BANC    : ETAPE taches minutees : 10 min : figeage max 31 ms (duree 1556 ms)
12-03 17:52:08.059  6993  7008 I BANC    : ETAPE taches : defilement : figeage max 17 ms (duree 16151 ms)
12-03 17:52:09.614  6993  7008 I BANC    : ETAPE retour a Personnes : figeage max 117 ms (duree 1554 ms)
12-03 17:52:11.296  6993  7008 I BANC    : ETAPE ouvrir une fiche : figeage max 157 ms (duree 1682 ms)
12-03 17:52:11.332  6993  7008 I BANC    : FICHE textes : 5:52 | Fiche | Biographie | Recherches (3) | 1975 –   (vivant présumé) | Né le 30/04/1975 à Strasbourg, Bas-Rhin |   Identité certifiée   |   2/2 renseignés   |   3 recherches   | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | couturière | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | marin | Conjoint(s) | 0 union | ▼ | Enfant(s) | 0 enfant | Sources (0) | Repères généalogiques | 2 repère(s) | Notes | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 17:52:12.878  6993  7008 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 98 ms (duree 1546 ms)
12-03 17:52:19.627  6993  7008 W BANC    : bouton Ajouter un enfant introuvable
12-03 17:52:21.128  6993  7008 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 87 ms (duree 8250 ms)
12-03 17:52:21.132  6993  7008 W BANC    : Saisir un enfant introuvable
12-03 17:52:22.632  6993  7008 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 1 ms (duree 1504 ms)
12-03 17:52:22.636  6993  7008 I BANC    : champs de saisie : 0
12-03 17:52:22.650  6993  7008 W BANC    : Enregistrer introuvable : 5:52 | Fiche | Biographie | Recherches (3) | 1975 –   (vivant présumé) | Né le 30/04/1975 à Strasbourg, Bas-Rhin |   Identité certifiée   |   2/2 renseignés   |   3 recherches   | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | couturière | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | marin | Conjoint(s) | 0 union | ▼ | Enfant(s) | 0 enfant | Sources (0) | Repères généalogiques | 2 repère(s) | Notes | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 17:52:26.650  6993  7008 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 1 ms (duree 4017 ms)
12-03 17:52:28.191  6993  7008 I BANC    : ETAPE fiche : onglet Biographie : figeage max 69 ms (duree 1541 ms)
12-03 17:52:36.698  6993  7008 W BANC    : bouton Ajouter un evenement introuvable
12-03 17:52:38.198  6993  7008 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 77 ms (duree 10007 ms)
12-03 17:52:38.207  6993  7008 I BANC    : EVENEMENT textes : 5:52 | Fiche | Biographie | Recherches (3) | Père et mère | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | ▶ | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | Sa vie | Georges est né sous : Cinquième République. | Chronologie | Histoire | 30/04/1975 N à Strasbourg, Bas-Rhin | à vérifier | partiel | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 17:52:38.211  6993  7008 W BANC    : puce Mariage introuvable
12-03 17:52:39.711  6993  7008 I BANC    : ETAPE evenement : Mariage : figeage max 1 ms (duree 1504 ms)
12-03 17:52:48.224  6993  7008 W BANC    : Enregistrer introuvable
12-03 17:52:52.224  6993  7008 I BANC    : ETAPE evenement : Enregistrer : figeage max 95 ms (duree 12512 ms)
12-03 17:52:54.752  6993  7008 I BANC    : ETAPE retour : figeage max 99 ms (duree 2528 ms)
12-03 17:52:56.324  6993  7008 I BANC    : ETAPE fiche : onglet Fiche : figeage max 76 ms (duree 1571 ms)
12-03 17:52:58.409  6993  7008 I BANC    : IDENTITE textes : 5:52 | Modifier la personne | Identité | Nom | LEGRAND | Prénoms | Georges | M | F | Profession | Naissance | Date (JJ/MM/AAAA) | 30/04/1975 | jj/mm/aaaa, aaaa, date républicaine ou jj/mm/aaaa julien | Heure (HH:mm) | hh:mm | Lieu (commune) | Strasbourg, Bas-Rhin | Baptême | Date | Heure | Supprimer | Annuler | Enregistrer
12-03 17:53:00.411  6993  7008 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 191 ms (duree 4086 ms)
12-03 17:53:03.659  6993  7008 I BANC    : ETAPE suppression : Supprimer : figeage max 230 ms (duree 3248 ms)
12-03 17:53:03.680  6993  7008 I BANC    : SUPPRESSION textes : 5:53 | Supprimer ? | Annuler | Supprimer
12-03 17:53:12.324  6993  7008 I BANC    : ETAPE suppression : confirmer : figeage max 1115 ms (duree 8644 ms)
12-03 17:53:17.385  6993  7008 I BANC    : BLOCAGE enregistrement initial : 5061 ms (fini=true)
12-03 17:53:18.385  6993  7008 I BANC    : ETAPE apres suppression : enregistrement : figeage max 2 ms (duree 6061 ms)
12-03 17:53:19.948  6993  7008 I BANC    : ETAPE Saisie : menu : figeage max 53 ms (duree 1563 ms)
12-03 17:53:19.964  6993  7008 I BANC    : SAISIE textes : 5:53 | Rechercher un nom ou un lieu | Aboville (511) | A–Z (4999) | Autres (3251) | ▸ | 1 | ROUSSEAU Pierre | 1943 | Fiche | 2 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 3 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 4 | BERNARD Émile | 1886 – 1927 · 1 enfant | 5 | GIRARD Louise | 1885 – 1957 · 1 enfant | 6 | VINCENT Jean | 1891 – 1922 · 1 enfant | 7 | DURAND Claire | 1887 – 1944 · 1 enfant | 8 | LEFEBVRE Auguste | 1855 – 1928 · 1 enfant | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 17:53:21.534  6993  7008 I BANC    : ETAPE Saisie : acte de mariage : figeage max 330 ms (duree 1570 ms)
12-03 17:53:21.544  6993  7008 I BANC    : ACTE textes : 5:53 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 17:53:37.695  6993  7008 I BANC    : ETAPE acte : defilement : figeage max 1 ms (duree 16151 ms)
12-03 17:53:40.242  6993  7008 I BANC    : ETAPE retour du formulaire : figeage max 12 ms (duree 2546 ms)
12-03 17:53:41.831  6993  7008 I BANC    : ETAPE Saisie : retour au menu : figeage max 9 ms (duree 1589 ms)
12-03 17:53:41.844  6993  7008 W BANC    : Source introuvable
12-03 17:53:43.344  6993  7008 I BANC    : ETAPE Saisie : Source : figeage max 1 ms (duree 1513 ms)
12-03 17:53:43.354  6993  7008 I BANC    : SAISIE-SOURCE textes : 5:53 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 17:53:44.908  6993  7008 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 17 ms (duree 1554 ms)
12-03 17:53:44.912  6993  7008 W BANC    : Personne complete introuvable
12-03 17:53:46.412  6993  7008 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1503 ms)
12-03 17:53:46.425  6993  7008 I BANC    : PERSONNE-COMPLETE textes : 5:53 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 17:53:47.993  6993  7008 I BANC    : ETAPE Sources : menu : figeage max 31 ms (duree 1566 ms)
12-03 17:53:47.997  6993  7008 W BANC    : Nouvelle introuvable
12-03 17:53:49.497  6993  7008 I BANC    : ETAPE Sources : Nouvelle : figeage max 1 ms (duree 1504 ms)
12-03 17:53:49.508  6993  7008 I BANC    : SOURCE textes : 5:53 | Carnet de sources | Rechercher | Nouvelle | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 17:53:54.591  6993  7008 I BANC    : BLOCAGE enregistrement initial : 5083 ms (fini=true)
12-03 17:53:55.088  6993  7008 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-03 17:53:55.109  6993  7008 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-03 17:54:05.578  6993  7008 I BANC    : DONNEES 5000 personnes ecrites
12-03 17:54:15.235  6993  7008 I BANC    : ETAPE demarrage et deverrouillage : figeage max 767 ms (duree 9455 ms)
12-03 17:54:20.313  6993  7008 I BANC    : BLOCAGE enregistrement initial : 5077 ms (fini=true)
12-03 17:54:21.313  6993  7008 I BANC    : ETAPE fin du chargement : figeage max 29 ms (duree 6077 ms)
12-03 17:54:21.316  6993  7008 I BANC    : DONNEES-ILLISIBLES : restauration de la copie .bak
12-03 17:57:26.532  6993  7008 I BANC    : BLOCAGE enregistrement initial : 5054 ms (fini=true)
12-03 17:57:27.558  6993  7008 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-03 17:57:37.013  6993  7008 I BANC    : DONNEES 5000 personnes ecrites
12-03 17:57:46.610  6993  7008 I BANC    : ETAPE demarrage et deverrouillage : figeage max 527 ms (duree 9433 ms)
12-03 17:57:51.636  6993  7008 I BANC    : BLOCAGE enregistrement initial : 5025 ms (fini=true)
12-03 17:57:52.636  6993  7008 I BANC    : ETAPE fin du chargement : figeage max 29 ms (duree 6025 ms)
12-03 17:57:52.639  6993  7008 W BANC    : onglet introuvable : Personnes
12-03 17:57:54.139  6993  7008 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-03 17:57:54.143  6993  7008 W BANC    : onglet introuvable : Journal
12-03 17:57:55.643  6993  7008 I BANC    : ETAPE onglet Journal : figeage max 1 ms (duree 1504 ms)
12-03 17:57:55.647  6993  7008 W BANC    : onglet introuvable : Arbre
12-03 17:57:57.147  6993  7008 I BANC    : ETAPE onglet Arbre : figeage max 1 ms (duree 1504 ms)
12-03 17:57:57.150  6993  7008 W BANC    : onglet introuvable : Outils
12-03 17:57:58.650  6993  7008 I BANC    : ETAPE onglet Outils : figeage max 1 ms (duree 1503 ms)
12-03 17:57:58.654  6993  7008 W BANC    : onglet introuvable : Sources
12-03 17:58:00.154  6993  7008 I BANC    : ETAPE onglet Sources : figeage max 1 ms (duree 1504 ms)
12-03 17:58:00.605  6993  7008 W BANC    : onglet introuvable : Saisie
12-03 17:58:02.105  6993  7008 I BANC    : ETAPE onglet Saisie : figeage max 1 ms (duree 1951 ms)
12-03 17:58:02.107  6993  7008 W BANC    : onglet introuvable : Personnes
12-03 17:58:03.607  6993  7008 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1502 ms)
12-03 17:58:04.413  6993  7008 W BANC    : liste introuvable
12-03 17:58:05.413  6993  7008 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1806 ms)
12-03 17:58:07.068  6993  7008 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1654 ms)
12-03 17:58:09.599  6993  7008 I BANC    : ETAPE retour : figeage max 1 ms (duree 2531 ms)
12-03 17:58:11.404  6993  7008 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1805 ms)
12-03 17:58:15.736  6993  7008 I BANC    : ETAPE rotation paysage : figeage max 303 ms (duree 4332 ms)
12-03 17:58:17.253  6993  7008 I BANC    : ETAPE onglet Personnes en paysage : figeage max 1 ms (duree 1517 ms)
12-03 17:58:20.357  6993  7008 I BANC    : ETAPE retour portrait : figeage max 318 ms (duree 3103 ms)
12-03 17:58:21.858  6993  7008 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1501 ms)
12-03 17:58:52.561  6993  7008 W BANC    : ecran PIN introuvable
12-03 17:58:54.562  6993  7008 I BANC    : ETAPE saisie du code PIN : figeage max 1 ms (duree 32704 ms)
12-03 17:58:59.614  6993  7008 I BANC    : BLOCAGE enregistrement initial : 5052 ms (fini=true)
12-03 17:59:00.614  6993  7008 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6052 ms)
12-03 17:59:05.655  6993  7008 I BANC    : BLOCAGE enregistrement initial : 5040 ms (fini=true)
12-03 17:59:06.262  6993  7008 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-03T17:59:06" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="493.999" timestamp="2026-12-03T17:59:06" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="183.037" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="212.450">
      <failure>java.lang.AssertionError: retour a l'ecran d'accueil apres restauration impossible
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$2(BancGrosFichierTest.kt:380)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda13.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:66)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:374)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="98.512" />
  </testsuite>
</testsuites>

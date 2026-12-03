# Rapport banc tablette
Thu Dec  3 17:43:36 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    470 Dec  3 17:34 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  17301 Dec  3 17:43 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  21931 Dec  3 17:43 /tmp/banc.log
-rw-r--r-- 1 runner runner  13679 Dec  3 17:39 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16549 Dec  3 17:34 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 153014 Dec  3 17:43 /tmp/kotlin-daemon.2026-12-03.17-35-02-250.00.log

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


BUILD FAILED in 9m 4s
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
INFO         | Setting display: 0 configuration to: 2560x1800, dpi: 320x320 
INFO         | setDisplayActiveConfig: id:0, 2560x1800
INFO         | emulatorSetupEnvironment: Environment scene is not required
USER_INFO    | Emulator is performing a full startup. This may take upto two minutes, or more.
WARNING      | Failed to process .ini file /home/runner/.android/emu-update-last-check.ini for reading.
WARNING      | Failed to process .ini file /home/runner/.android/emu-update-last-check.ini for reading.
INFO         | Boot completed in 42658 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.
ERROR        | Failed to find ColorBuffer: 206
ERROR        | Failed to bind to texture: invalid color buffer.

== logcat BANC
--------- beginning of main
12-03 17:37:02.448  7361  7378 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-03 17:37:12.216  7361  7378 I BANC    : DONNEES 5000 personnes ecrites
12-03 17:37:23.856  7361  7378 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1155 ms (duree 11511 ms)
12-03 17:37:26.763  7361  7378 I BANC    : BLOCAGE enregistrement initial : 2908 ms (fini=true)
12-03 17:37:27.764  7361  7378 I BANC    : ETAPE fin du chargement : figeage max 222 ms (duree 3908 ms)
12-03 17:37:29.311  7361  7378 I BANC    : ETAPE onglet Personnes : figeage max 262 ms (duree 1547 ms)
12-03 17:37:29.369  7361  7378 W BANC    : champ de recherche introuvable : 5:37 | Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | · | 1 | LEGRAND Georges | 1975 | Fiche | ▸ | 2 | ROUSSEAU Pierre | 1943 · 1 enfant | 3 | ROUSSEL Élisabeth | 1947 · 1 enfant | 4 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 5 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 6 | ROBERT Auguste | 1919 – 1982 · 2 enfants | 7 | GARCIA Madeleine | 1913 – 1989 · 2 enfants | 8 | BERNARD Émile | 1886 – 1927 · 1 enfant | 9 | GIRARD Louise | 1885 – 1957 · 1 enfant | 10 | VINCENT Jean | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 17:37:30.869  7361  7378 I BANC    : ETAPE recherche : clic dans le champ : figeage max 1 ms (duree 1558 ms)
12-03 17:37:32.390  7361  7378 I BANC    : ETAPE recherche : taper un nom : figeage max 130 ms (duree 1521 ms)
12-03 17:37:33.899  7361  7378 I BANC    : ETAPE recherche : effacer : figeage max 68 ms (duree 1509 ms)
12-03 17:37:35.495  7361  7378 I BANC    : ETAPE recherche : clavier : figeage max 1 ms (duree 1596 ms)
12-03 17:37:37.004  7361  7378 I BANC    : ETAPE recherche : taper un lieu : figeage max 8 ms (duree 1509 ms)
12-03 17:37:38.510  7361  7378 I BANC    : ETAPE recherche : effacer le lieu : figeage max 48 ms (duree 1506 ms)
12-03 17:37:40.110  7361  7378 I BANC    : ETAPE recherche : clavier 2 : figeage max 1 ms (duree 1600 ms)
12-03 17:37:41.687  7361  7378 I BANC    : ETAPE Journal : figeage max 85 ms (duree 1576 ms)
12-03 17:37:41.694  7361  7378 W BANC    : puce introuvable : Stat.
12-03 17:37:43.194  7361  7378 I BANC    : ETAPE Journal : Stat. : figeage max 1 ms (duree 1507 ms)
12-03 17:37:44.761  7361  7378 I BANC    : ETAPE Journal : Synthèse : figeage max 13 ms (duree 1567 ms)
12-03 17:37:46.325  7361  7378 I BANC    : ETAPE Journal : Recherches : figeage max 123 ms (duree 1564 ms)
12-03 17:37:46.366  7361  7378 W BANC    : puce introuvable : Priorités
12-03 17:37:47.866  7361  7378 I BANC    : ETAPE Journal : Priorités : figeage max 1 ms (duree 1540 ms)
12-03 17:37:49.420  7361  7378 I BANC    : ETAPE Journal : Manques : figeage max 175 ms (duree 1554 ms)
12-03 17:37:50.976  7361  7378 I BANC    : ETAPE Journal : Toutes : figeage max 57 ms (duree 1556 ms)
12-03 17:37:52.563  7361  7378 I BANC    : ETAPE Journal : puce Taches : figeage max 446 ms (duree 1587 ms)
12-03 17:37:52.643  7361  7378 W BANC    : duree introuvable : 5 min : 5:37 | Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | Que faire en 10 minutes ce soir ? | 5 min | 10 min | 20 min | 30 min | 60 min | Toutes les tâches : 5484 | + Nouvelle tâche | Toutes (5484) | À faire (5484) | En cours (0) | En attente (0) | En retard (0) | 1 | Rechercher l'acte de mariage de LEGRAND Georges | LEGRAND Georges · À faire · priorité normale | Rechercher le conjoint de LEGRAND Georges | Rechercher les enfants de LEGRAND Georges | 6.2.1 | Rechercher l'acte de mariage de GARCIA Charles | GARCIA Charles · À faire · priorité normale | Rechercher le conjoint de GARCIA Charles | Rechercher les enfants de GARCIA Charles | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 17:37:54.143  7361  7378 I BANC    : ETAPE taches minutees : 5 min : figeage max 1 ms (duree 1580 ms)
12-03 17:37:55.708  7361  7378 I BANC    : ETAPE taches minutees : 10 min : figeage max 85 ms (duree 1565 ms)
12-03 17:37:57.284  7361  7378 I BANC    : ETAPE taches minutees : 20 min : figeage max 21 ms (duree 1577 ms)
12-03 17:37:58.842  7361  7378 I BANC    : ETAPE taches minutees : 30 min : figeage max 12 ms (duree 1557 ms)
12-03 17:38:00.391  7361  7378 I BANC    : ETAPE taches minutees : 60 min : figeage max 56 ms (duree 1549 ms)
12-03 17:38:02.165  7361  7378 I BANC    : ETAPE taches minutees : 10 min : figeage max 23 ms (duree 1775 ms)
12-03 17:38:18.641  7361  7378 I BANC    : ETAPE taches : defilement : figeage max 87 ms (duree 16475 ms)
12-03 17:38:20.223  7361  7378 I BANC    : ETAPE retour a Personnes : figeage max 129 ms (duree 1582 ms)
12-03 17:38:21.849  7361  7378 I BANC    : ETAPE ouvrir une fiche : figeage max 126 ms (duree 1626 ms)
12-03 17:38:21.861  7361  7378 I BANC    : FICHE textes : 5:38 | Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | 14.2.1 | MERCIER Jacques · À faire · priorité normale | 14.2.2 | GUERIN René · À faire · priorité normale | 14.2.3 | Rechercher l'acte de mariage de BONNET Henri | BONNET Henri · À faire · priorité normale | Rechercher le conjoint de BONNET Henri | Rechercher les enfants de BONNET Henri | 31 | BERNARD Berthe · À faire · priorité normale | 39 | FAURE Catherine · À faire · priorité normale | 40.2.1.1 | Rechercher l'acte de mariage de MARTIN Suzanne | MARTIN Suzanne · À faire · priorité normale | Rechercher le conjoint de MARTIN Suzanne | Afficher 30 de plus (reste 5454) | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 17:38:32.064  7361  7378 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 120 ms (duree 10203 ms)
12-03 17:38:40.877  7361  7378 W BANC    : bouton Ajouter un enfant introuvable
12-03 17:38:42.377  7361  7378 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 120 ms (duree 10313 ms)
12-03 17:38:42.396  7361  7378 W BANC    : Saisir un enfant introuvable
12-03 17:38:43.896  7361  7378 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 0 ms (duree 1519 ms)
12-03 17:38:43.900  7361  7378 I BANC    : champs de saisie : 1
12-03 17:38:43.916  7361  7378 W BANC    : Enregistrer introuvable : 5:38 | Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | ▸ | 45 | 1829 – 1909 · 1 enfant | Fiche | 46 | ANDRE Marcel | 1826 – 1888 · 1 enfant | 47 | ROUSSEL Pauline | 1828 – 1894 · 1 enfant | 48 | MERCIER Auguste | 1828 – 1921 · 2 enfants | 50 | BERNARD André | 1833 – 1909 · 1 enfant | 51 | GIRARD Suzanne | 1829 – 1895 · 1 enfant | 52 | MARTIN Louis | 1830 – 1887 · 1 enfant | 53 | VINCENT Odette | 1834 – 1915 · 1 enfant | 54 | FOURNIER François | 1828 – 1867 · 1 enfant | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 17:38:47.916  7361  7378 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 1 ms (duree 4020 ms)
12-03 17:38:49.421  7361  7378 I BANC    : ETAPE fiche : onglet Biographie : figeage max 1 ms (duree 1505 ms)
12-03 17:38:58.031  7361  7378 W BANC    : bouton Ajouter un evenement introuvable
12-03 17:38:59.531  7361  7378 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 112 ms (duree 10110 ms)
12-03 17:38:59.544  7361  7378 I BANC    : EVENEMENT textes : 5:38 | Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | ▸ | 63 | NICOLAS Claire | 1830 – 1895 · 1 enfant | Fiche | 64 | DURAND Marcel | 1802 – 1851 · 1 enfant | 65 | MERCIER Henriette | 1803 – 1863 · 1 enfant | 66 | ANDRE Marcel | 67 | VINCENT Marguerite | 1801 – 1854 · 1 enfant | 68 | BERTRAND Alfred | 1805 – 1853 · 1 enfant | 69 | NICOLAS Anne | 1801 – 1858 · 1 enfant | 70 | PERRIN François | 1805 – 1863 · 1 enfant | 71 | FAURE Marie | 1802 – 1879 · 1 enfant | 72 | PETIT Marcel | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 17:38:59.564  7361  7378 W BANC    : puce Mariage introuvable
12-03 17:39:01.064  7361  7378 I BANC    : ETAPE evenement : Mariage : figeage max 1 ms (duree 1520 ms)
12-03 17:39:10.064  7361  7378 W BANC    : Enregistrer introuvable
12-03 17:39:14.064  7361  7378 I BANC    : ETAPE evenement : Enregistrer : figeage max 158 ms (duree 12999 ms)
12-03 17:39:16.630  7361  7378 I BANC    : ETAPE retour : figeage max 333 ms (duree 2565 ms)
12-03 17:39:16.635  7361  7378 W BANC    : ETAPE fiche : onglet Fiche : exception androidx.test.uiautomator.StaleObjectException
12-03 17:39:18.136  7361  7378 I BANC    : ETAPE fiche : onglet Fiche : figeage max 1 ms (duree 1506 ms)
12-03 17:39:20.250  7361  7378 I BANC    : IDENTITE textes : 5:39 | Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages
12-03 17:39:22.250  7361  7378 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 131 ms (duree 4114 ms)
12-03 17:39:22.293  7361  7378 W BANC    : bouton Supprimer introuvable
12-03 17:39:25.293  7361  7378 I BANC    : ETAPE suppression : Supprimer : figeage max 2 ms (duree 3043 ms)
12-03 17:39:25.316  7361  7378 I BANC    : SUPPRESSION textes : 5:39 | Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer
12-03 17:39:25.319  7361  7378 W BANC    : confirmation introuvable
12-03 17:39:33.319  7361  7378 I BANC    : ETAPE suppression : confirmer : figeage max 1 ms (duree 8003 ms)
12-03 17:39:38.386  7361  7378 I BANC    : BLOCAGE enregistrement initial : 5066 ms (fini=true)
12-03 17:39:39.386  7361  7378 I BANC    : ETAPE apres suppression : enregistrement : figeage max 2 ms (duree 6067 ms)
12-03 17:39:40.890  7361  7378 I BANC    : ETAPE Saisie : menu : figeage max 1 ms (duree 1503 ms)
12-03 17:39:40.896  7361  7378 I BANC    : SAISIE textes : 5:39 | Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer
12-03 17:39:40.898  7361  7378 W BANC    : M · Mariage introuvable
12-03 17:39:42.399  7361  7378 I BANC    : ETAPE Saisie : acte de mariage : figeage max 1 ms (duree 1503 ms)
12-03 17:39:42.405  7361  7378 I BANC    : ACTE textes : 5:39 | Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer
12-03 17:39:43.407  7361  7378 I BANC    : ETAPE acte : defilement : figeage max 1 ms (duree 1002 ms)
12-03 17:39:45.941  7361  7378 I BANC    : ETAPE retour du formulaire : figeage max 15 ms (duree 2534 ms)
12-03 17:39:47.539  7361  7378 I BANC    : ETAPE Saisie : retour au menu : figeage max 137 ms (duree 1598 ms)
12-03 17:39:47.548  7361  7378 W BANC    : Source introuvable
12-03 17:39:49.048  7361  7378 I BANC    : ETAPE Saisie : Source : figeage max 1 ms (duree 1510 ms)
12-03 17:39:49.057  7361  7378 I BANC    : SAISIE-SOURCE textes : 5:39 | Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 17:39:50.598  7361  7378 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 13 ms (duree 1541 ms)
12-03 17:39:50.603  7361  7378 W BANC    : Personne complete introuvable
12-03 17:39:52.103  7361  7378 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1505 ms)
12-03 17:39:52.110  7361  7378 I BANC    : PERSONNE-COMPLETE textes : 5:39 | Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 17:39:53.660  7361  7378 I BANC    : ETAPE Sources : menu : figeage max 37 ms (duree 1550 ms)
12-03 17:39:55.224  7361  7378 I BANC    : ETAPE Sources : Nouvelle : figeage max 12 ms (duree 1563 ms)
12-03 17:39:55.232  7361  7378 I BANC    : SOURCE textes : 5:39 | Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Carnet de sources | Rechercher | Nouvelle | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-03 17:39:55.687  7361  7378 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-03 17:39:55.700  7361  7378 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-03 17:40:07.557  7361  7378 I BANC    : DONNEES 5000 personnes ecrites
12-03 17:40:17.944  7361  7378 I BANC    : ETAPE demarrage et deverrouillage : figeage max 665 ms (duree 10282 ms)
12-03 17:40:22.947  7361  7378 I BANC    : BLOCAGE enregistrement initial : 5002 ms (fini=true)
12-03 17:40:23.947  7361  7378 I BANC    : ETAPE fin du chargement : figeage max 47 ms (duree 6002 ms)
12-03 17:40:23.949  7361  7378 I BANC    : DONNEES-ILLISIBLES : restauration de la copie .bak
12-03 17:41:55.409  7361  7378 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-03 17:42:05.857  7361  7378 I BANC    : DONNEES 5000 personnes ecrites
12-03 17:42:16.481  7361  7378 I BANC    : ETAPE demarrage et deverrouillage : figeage max 709 ms (duree 10544 ms)
12-03 17:42:21.569  7361  7378 I BANC    : BLOCAGE enregistrement initial : 5087 ms (fini=true)
12-03 17:42:22.569  7361  7378 I BANC    : ETAPE fin du chargement : figeage max 40 ms (duree 6088 ms)
12-03 17:42:22.572  7361  7378 W BANC    : onglet introuvable : Personnes
12-03 17:42:24.072  7361  7378 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1502 ms)
12-03 17:42:24.075  7361  7378 W BANC    : onglet introuvable : Journal
12-03 17:42:25.575  7361  7378 I BANC    : ETAPE onglet Journal : figeage max 1 ms (duree 1503 ms)
12-03 17:42:25.579  7361  7378 W BANC    : onglet introuvable : Arbre
12-03 17:42:27.079  7361  7378 I BANC    : ETAPE onglet Arbre : figeage max 1 ms (duree 1504 ms)
12-03 17:42:27.082  7361  7378 W BANC    : onglet introuvable : Outils
12-03 17:42:28.582  7361  7378 I BANC    : ETAPE onglet Outils : figeage max 1 ms (duree 1503 ms)
12-03 17:42:28.585  7361  7378 W BANC    : onglet introuvable : Sources
12-03 17:42:30.085  7361  7378 I BANC    : ETAPE onglet Sources : figeage max 1 ms (duree 1504 ms)
12-03 17:42:30.089  7361  7378 W BANC    : onglet introuvable : Saisie
12-03 17:42:31.589  7361  7378 I BANC    : ETAPE onglet Saisie : figeage max 1 ms (duree 1503 ms)
12-03 17:42:31.592  7361  7378 W BANC    : onglet introuvable : Personnes
12-03 17:42:33.092  7361  7378 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-03 17:42:33.898  7361  7378 W BANC    : liste introuvable
12-03 17:42:34.898  7361  7378 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1806 ms)
12-03 17:42:36.539  7361  7378 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1641 ms)
12-03 17:42:39.067  7361  7378 I BANC    : ETAPE retour : figeage max 1 ms (duree 2527 ms)
12-03 17:42:40.872  7361  7378 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1806 ms)
12-03 17:42:44.088  7361  7378 I BANC    : ETAPE rotation paysage : figeage max 739 ms (duree 3215 ms)
12-03 17:42:45.609  7361  7378 I BANC    : ETAPE onglet Personnes en paysage : figeage max 1 ms (duree 1521 ms)
12-03 17:42:50.186  7361  7378 I BANC    : ETAPE retour portrait : figeage max 576 ms (duree 4577 ms)
12-03 17:42:51.686  7361  7378 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1500 ms)
12-03 17:43:22.324  7361  7378 W BANC    : ecran PIN introuvable
12-03 17:43:24.324  7361  7378 I BANC    : ETAPE saisie du code PIN : figeage max 1 ms (duree 32637 ms)
12-03 17:43:29.372  7361  7378 I BANC    : BLOCAGE enregistrement initial : 5048 ms (fini=true)
12-03 17:43:30.372  7361  7378 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6048 ms)
12-03 17:43:31.405  7361  7378 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-03T17:43:31" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="388.979" timestamp="2026-12-03T17:43:31" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="173.298" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="119.695">
      <failure>java.lang.AssertionError: retour a l'ecran d'accueil apres restauration impossible
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$2(BancGrosFichierTest.kt:374)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda13.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:66)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:368)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="95.986" />
  </testsuite>
</testsuites>

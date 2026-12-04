# Rapport banc telephone-moyen
Fri Dec  4 10:59:59 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    470 Dec  4 10:52 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  16018 Dec  4 10:59 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  21932 Dec  4 10:59 /tmp/banc.log
-rw-r--r-- 1 runner runner  13483 Dec  4 10:52 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16550 Dec  4 10:52 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 152809 Dec  4 10:59 /tmp/kotlin-daemon.2026-12-04.10-52-43-953.00.log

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


BUILD FAILED in 7m 37s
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
INFO         | Boot completed in 31465 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.

== logcat BANC
--------- beginning of main
12-04 10:54:16.425  7350  7366 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-04 10:54:24.058  7350  7366 I BANC    : DONNEES 5000 personnes ecrites
12-04 10:54:35.466  7350  7366 I BANC    : ETAPE demarrage et deverrouillage : figeage max 906 ms (duree 11266 ms)
12-04 10:54:38.397  7350  7366 I BANC    : BLOCAGE enregistrement initial : 2931 ms (fini=true)
12-04 10:54:39.397  7350  7366 I BANC    : ETAPE fin du chargement : figeage max 236 ms (duree 3931 ms)
12-04 10:54:40.981  7350  7366 I BANC    : ETAPE onglet Personnes : figeage max 152 ms (duree 1583 ms)
12-04 10:54:42.557  7350  7366 I BANC    : ETAPE recherche : clic dans le champ : figeage max 44 ms (duree 1577 ms)
12-04 10:54:44.822  7350  7366 I BANC    : ETAPE recherche : taper un nom : figeage max 94 ms (duree 2264 ms)
12-04 10:54:46.935  7350  7366 I BANC    : ETAPE recherche : effacer : figeage max 108 ms (duree 2113 ms)
12-04 10:54:49.086  7350  7366 I BANC    : ETAPE recherche : clavier : figeage max 2 ms (duree 2150 ms)
12-04 10:54:50.608  7350  7366 I BANC    : ETAPE recherche : taper un lieu : figeage max 1 ms (duree 1522 ms)
12-04 10:54:52.113  7350  7366 I BANC    : ETAPE recherche : effacer le lieu : figeage max 3 ms (duree 1506 ms)
12-04 10:54:53.681  7350  7366 I BANC    : ETAPE recherche : clavier 2 : figeage max 0 ms (duree 1567 ms)
12-04 10:54:55.270  7350  7366 I BANC    : ETAPE Journal : figeage max 42 ms (duree 1589 ms)
12-04 10:54:55.280  7350  7366 W BANC    : puce introuvable : Stat.
12-04 10:54:56.780  7350  7366 I BANC    : ETAPE Journal : Stat. : figeage max 1 ms (duree 1510 ms)
12-04 10:54:58.341  7350  7366 I BANC    : ETAPE Journal : Synthèse : figeage max 27 ms (duree 1561 ms)
12-04 10:54:59.887  7350  7366 I BANC    : ETAPE Journal : Recherches : figeage max 32 ms (duree 1545 ms)
12-04 10:54:59.910  7350  7366 W BANC    : puce introuvable : Priorités
12-04 10:55:01.410  7350  7366 I BANC    : ETAPE Journal : Priorités : figeage max 1 ms (duree 1522 ms)
12-04 10:55:02.965  7350  7366 I BANC    : ETAPE Journal : Manques : figeage max 167 ms (duree 1555 ms)
12-04 10:55:04.550  7350  7366 I BANC    : ETAPE Journal : Toutes : figeage max 54 ms (duree 1585 ms)
12-04 10:55:06.108  7350  7366 I BANC    : ETAPE Journal : puce Taches : figeage max 284 ms (duree 1557 ms)
12-04 10:55:06.185  7350  7366 W BANC    : duree introuvable : 5 min : 10:55 | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | Que faire en 10 minutes ce soir ? | 5 min | 10 min | 20 min | 30 min | 60 min | Toutes les tâches : 5484 | + Nouvelle tâche | Toutes (5484) | À faire (5484) | En cours (0) | 1 | Rechercher l'acte de mariage de LEGRAND Georges | LEGRAND Georges · À faire · priorité normale | Rechercher le conjoint de LEGRAND Georges | Rechercher les enfants de LEGRAND Georges | 6.2.1 | Rechercher l'acte de mariage de GARCIA Charles | GARCIA Charles · À faire · priorité normale | Rechercher le conjoint de GARCIA Charles | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:55:07.685  7350  7366 I BANC    : ETAPE taches minutees : 5 min : figeage max 1 ms (duree 1577 ms)
12-04 10:55:09.255  7350  7366 I BANC    : ETAPE taches minutees : 10 min : figeage max 2 ms (duree 1570 ms)
12-04 10:55:10.825  7350  7366 I BANC    : ETAPE taches minutees : 20 min : figeage max 17 ms (duree 1571 ms)
12-04 10:55:12.392  7350  7366 I BANC    : ETAPE taches minutees : 30 min : figeage max 2 ms (duree 1567 ms)
12-04 10:55:13.954  7350  7366 I BANC    : ETAPE taches minutees : 60 min : figeage max 13 ms (duree 1561 ms)
12-04 10:55:15.522  7350  7366 I BANC    : ETAPE taches minutees : 10 min : figeage max 38 ms (duree 1568 ms)
12-04 10:55:31.700  7350  7366 I BANC    : ETAPE taches : defilement : figeage max 18 ms (duree 16179 ms)
12-04 10:55:33.261  7350  7366 I BANC    : ETAPE retour a Personnes : figeage max 73 ms (duree 1560 ms)
12-04 10:55:34.896  7350  7366 I BANC    : ETAPE ouvrir une fiche : figeage max 152 ms (duree 1635 ms)
12-04 10:55:34.932  7350  7366 I BANC    : FICHE textes : 10:55 | Fiche | Biographie | Recherches (3) | 1975 –   (vivant présumé) | Né le 30/04/1975 à Strasbourg, Bas-Rhin |   Identité certifiée   |   2/2 renseignés   |   3 recherches   | Père | 2 | ROUSSEAU Pierre | N. 14/09/1943 | couturière | Mère | 3 | ROUSSEL Élisabeth | N. 22/07/1947 | marin | Conjoint(s) | 0 union | ▼ | Enfant(s) | 0 enfant | Sources (0) | Repères généalogiques | 2 repère(s) | Notes | 1 | LEGRAND Georges |   2/2   | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:55:36.499  7350  7366 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 137 ms (duree 1566 ms)
12-04 10:55:44.524  7350  7366 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 91 ms (duree 8025 ms)
12-04 10:55:46.689  7350  7366 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 102 ms (duree 2165 ms)
12-04 10:55:46.720  7350  7366 I BANC    : champs de saisie : 3
12-04 10:55:51.357  7350  7366 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 129 ms (duree 4668 ms)
12-04 10:55:52.917  7350  7366 I BANC    : ETAPE fiche : onglet Biographie : figeage max 46 ms (duree 1560 ms)
12-04 10:55:58.721  7350  7366 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 312 ms (duree 5803 ms)
12-04 10:55:58.793  7350  7366 I BANC    : EVENEMENT textes : Saisie d'un acte | Pour : Naissance de LEGRAND Georges | Rapide | Compléter | Type d'acte | Naissance | Baptême | Mariage | Décès | Sépulture | Commune | Enregistré | Source de l'acte (facultatif) | Choisir une source... | Date (jj/mm/aaaa) | Heure | Personne concernée | Saisie pour : Naissance de LEGRAND Georges | Nom | LEGRAND | Prénoms | Georges | Homonymes : 6 – choisir ou créer | M | F | Père | ROUSSEAU | Pierre | Profession | couturière | Signe | Enregistrer | 10:55
12-04 10:56:00.890  7350  7366 I BANC    : ETAPE evenement : Mariage : figeage max 190 ms (duree 2097 ms)
12-04 10:56:04.966  7350  7366 I BANC    : ETAPE evenement : Enregistrer : figeage max 202 ms (duree 4075 ms)
12-04 10:56:07.499  7350  7366 I BANC    : ETAPE retour : figeage max 56 ms (duree 2533 ms)
12-04 10:56:09.053  7350  7366 I BANC    : ETAPE fiche : onglet Fiche : figeage max 56 ms (duree 1553 ms)
12-04 10:56:10.995  7350  7366 I BANC    : IDENTITE textes : Modifier la personne | Identité | Nom | LEGRAND | Prénoms | Georges | M | F | Profession | Naissance | Date (JJ/MM/AAAA) | 30/04/1975 | jj/mm/aaaa, aaaa, date républicaine ou jj/mm/aaaa julien | Heure (HH:mm) | hh:mm | Lieu (commune) | Strasbourg, Bas-Rhin | Baptême | Date | Heure | Supprimer | Annuler | Enregistrer | 10:56
12-04 10:56:12.995  7350  7366 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 154 ms (duree 3941 ms)
12-04 10:56:16.042  7350  7366 I BANC    : ETAPE suppression : Supprimer : figeage max 127 ms (duree 3046 ms)
12-04 10:56:16.066  7350  7366 I BANC    : SUPPRESSION textes : 10:56 | Supprimer ? | Annuler | Supprimer
12-04 10:56:24.700  7350  7366 I BANC    : ETAPE suppression : confirmer : figeage max 797 ms (duree 8634 ms)
12-04 10:56:29.759  7350  7366 I BANC    : BLOCAGE enregistrement initial : 5059 ms (fini=true)
12-04 10:56:30.759  7350  7366 I BANC    : ETAPE apres suppression : enregistrement : figeage max 1 ms (duree 6059 ms)
12-04 10:56:32.300  7350  7366 I BANC    : ETAPE Saisie : menu : figeage max 12 ms (duree 1540 ms)
12-04 10:56:32.308  7350  7366 I BANC    : SAISIE textes : 10:56 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:56:33.872  7350  7366 I BANC    : ETAPE Saisie : acte de mariage : figeage max 160 ms (duree 1564 ms)
12-04 10:56:33.882  7350  7366 I BANC    : ACTE textes : 10:56 | Image à transcrire | Saisie d'un acte | Aucune personne sélectionnée | Choisir | Rapide | Compléter | Type d'acte | Naissance | Baptême | Mariage | Décès | Sépulture | Commune | Enregistrer | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:56:50.036  7350  7366 I BANC    : ETAPE acte : defilement : figeage max 1 ms (duree 16153 ms)
12-04 10:56:52.568  7350  7366 I BANC    : ETAPE retour du formulaire : figeage max 1 ms (duree 2532 ms)
12-04 10:56:54.126  7350  7366 I BANC    : ETAPE Saisie : retour au menu : figeage max 10 ms (duree 1558 ms)
12-04 10:56:54.131  7350  7366 W BANC    : Source introuvable
12-04 10:56:55.631  7350  7366 I BANC    : ETAPE Saisie : Source : figeage max 1 ms (duree 1504 ms)
12-04 10:56:55.637  7350  7366 I BANC    : SAISIE-SOURCE textes : 10:56 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:56:57.202  7350  7366 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 1 ms (duree 1565 ms)
12-04 10:56:57.206  7350  7366 W BANC    : Personne complete introuvable
12-04 10:56:58.706  7350  7366 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1505 ms)
12-04 10:56:58.711  7350  7366 I BANC    : PERSONNE-COMPLETE textes : 10:56 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:57:00.252  7350  7366 I BANC    : ETAPE Sources : menu : figeage max 3 ms (duree 1540 ms)
12-04 10:57:02.169  7350  7366 I BANC    : ETAPE Sources : Nouvelle : figeage max 33 ms (duree 1917 ms)
12-04 10:57:02.178  7350  7366 I BANC    : SOURCE textes : 10:57 | Carnet de sources | Retour | Nouvelle source | Titre (référence complète) | Suggérer le titre à partir des champs | Type de document | Acte de naissance | Acte de baptême | Acte de mariage | Commune | Période (1872, 1860-1872) | Dépôt (Archives départementales du Cher...) | Cote (4 E 1234) | Lien Internet (facultatif, jamais nécessaire) | Transcription | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:57:07.232  7350  7366 I BANC    : BLOCAGE enregistrement initial : 5053 ms (fini=true)
12-04 10:57:07.705  7350  7366 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-04 10:57:07.732  7350  7366 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-04 10:57:15.427  7350  7366 I BANC    : DONNEES 5000 personnes ecrites
12-04 10:57:15.427  7350  7366 I BANC    : INVENTAIRE[apres preparation test 2] personnes.bin 8647872o t--1796381510s
12-04 10:57:24.886  7350  7366 I BANC    : ETAPE demarrage et deverrouillage : figeage max 538 ms (duree 9359 ms)
12-04 10:57:29.945  7350  7366 I BANC    : BLOCAGE enregistrement initial : 5057 ms (fini=true)
12-04 10:57:30.946  7350  7366 I BANC    : ETAPE fin du chargement : figeage max 155 ms (duree 6057 ms)
12-04 10:57:31.949  7350  7366 I BANC    : ETAPE donnees illisibles : restaurer si present : figeage max 1 ms (duree 1003 ms)
12-04 10:57:31.949  7350  7366 I BANC    : BILAN etape de recuperation exclue : donnees illisibles : restaurer si present = 1 ms
12-04 10:57:33.483  7350  7366 I BANC    : ETAPE Saisie : onglet : figeage max 21 ms (duree 1534 ms)
12-04 10:57:33.493  7350  7366 I BANC    : SAISIE-V0176 textes : 10:57 | Synthèse | Recherches | Stat. | Actualiser le diagnostic | Recherches en cours : 0 | Aucune personne pour le moment. | Diagnostic de l'arbre : 258 point(s) à examiner | Anomalies à vérifier : 258 | Ce ne sont pas des erreurs : c'est à vous d'en juger. | Ignorer | Corriger | Examiner | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 10:57:35.055  7350  7366 I BANC    : ETAPE acte rapide : ouvrir le dialogue : figeage max 145 ms (duree 1562 ms)
12-04 10:57:37.162  7350  7366 I BANC    : ETAPE acte rapide : recherche de la personne : figeage max 67 ms (duree 2106 ms)
12-04 10:57:37.167  7350  7366 I BANC    : CANDIDAT : MARTINEZ Paul – N. 14/12/1858 – D. 30/10/1919
12-04 10:57:38.716  7350  7366 I BANC    : ETAPE acte rapide : choisir un candidat : figeage max 22 ms (duree 1554 ms)
12-04 10:57:39.227  7350  7366 I BANC    : ETAPE acte rapide : date : figeage max 0 ms (duree 511 ms)
12-04 10:57:52.246  7350  7366 I BANC    : ANNULATION-ENREGISTREMENT ok=false message=
12-04 10:57:57.264  7350  7366 I BANC    : BLOCAGE enregistrement initial : 5017 ms (fini=true)
12-04 10:58:18.842  7350  7366 I BANC    : BLOCAGE enregistrement initial : 5012 ms (fini=true)
12-04 10:58:19.478  7350  7366 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 1080x2138 dpi 440
12-04 10:58:26.893  7350  7366 I BANC    : DONNEES 5000 personnes ecrites
12-04 10:58:36.081  7350  7366 I BANC    : ETAPE demarrage et deverrouillage : figeage max 556 ms (duree 9107 ms)
12-04 10:58:41.167  7350  7366 I BANC    : BLOCAGE enregistrement initial : 5087 ms (fini=true)
12-04 10:58:42.167  7350  7366 I BANC    : ETAPE fin du chargement : figeage max 1 ms (duree 6087 ms)
12-04 10:58:42.169  7350  7366 W BANC    : onglet introuvable : Personnes
12-04 10:58:43.669  7350  7366 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1502 ms)
12-04 10:58:43.671  7350  7366 W BANC    : onglet introuvable : Journal
12-04 10:58:45.171  7350  7366 I BANC    : ETAPE onglet Journal : figeage max 1 ms (duree 1501 ms)
12-04 10:58:45.174  7350  7366 W BANC    : onglet introuvable : Arbre
12-04 10:58:46.674  7350  7366 I BANC    : ETAPE onglet Arbre : figeage max 0 ms (duree 1503 ms)
12-04 10:58:46.676  7350  7366 W BANC    : onglet introuvable : Outils
12-04 10:58:48.176  7350  7366 I BANC    : ETAPE onglet Outils : figeage max 1 ms (duree 1503 ms)
12-04 10:58:48.179  7350  7366 W BANC    : onglet introuvable : Sources
12-04 10:58:49.679  7350  7366 I BANC    : ETAPE onglet Sources : figeage max 1 ms (duree 1503 ms)
12-04 10:58:49.682  7350  7366 W BANC    : onglet introuvable : Saisie
12-04 10:58:51.182  7350  7366 I BANC    : ETAPE onglet Saisie : figeage max 1 ms (duree 1502 ms)
12-04 10:58:51.184  7350  7366 W BANC    : onglet introuvable : Personnes
12-04 10:58:52.685  7350  7366 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-04 10:58:53.488  7350  7366 W BANC    : liste introuvable
12-04 10:58:54.488  7350  7366 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1804 ms)
12-04 10:58:56.128  7350  7366 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1640 ms)
12-04 10:58:58.678  7350  7366 I BANC    : ETAPE retour : figeage max 1 ms (duree 2550 ms)
12-04 10:59:00.484  7350  7366 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1805 ms)
12-04 10:59:04.682  7350  7366 I BANC    : ETAPE rotation paysage : figeage max 332 ms (duree 4199 ms)
12-04 10:59:06.192  7350  7366 I BANC    : ETAPE onglet Personnes en paysage : figeage max 1 ms (duree 1509 ms)
12-04 10:59:10.199  7350  7366 I BANC    : ETAPE retour portrait : figeage max 239 ms (duree 4007 ms)
12-04 10:59:11.700  7350  7366 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1500 ms)
12-04 10:59:42.381  7350  7366 W BANC    : ecran PIN introuvable
12-04 10:59:44.381  7350  7366 I BANC    : ETAPE saisie du code PIN : figeage max 2 ms (duree 32681 ms)
12-04 10:59:49.462  7350  7366 I BANC    : BLOCAGE enregistrement initial : 5081 ms (fini=true)
12-04 10:59:50.462  7350  7366 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6081 ms)
12-04 10:59:55.535  7350  7366 I BANC    : BLOCAGE enregistrement initial : 5073 ms (fini=true)
12-04 10:59:56.016  7350  7366 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-04T10:59:56" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="339.644" timestamp="2026-12-04T10:59:56" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="171.436" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="71.669">
      <failure>java.lang.AssertionError: fiche de la personne choisie introuvable
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$8(BancGrosFichierTest.kt:480)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda18.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:67)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:455)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="96.539" />
  </testsuite>
</testsuites>

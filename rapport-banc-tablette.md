# Rapport banc tablette
Sat Dec  5 21:58:38 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    468 Dec  5 21:49 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  19012 Dec  5 21:58 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  21932 Dec  5 21:58 /tmp/banc.log
-rw-r--r-- 1 runner runner  13901 Dec  5 21:58 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16549 Dec  5 21:50 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 153020 Dec  5 21:58 /tmp/kotlin-daemon.2026-12-05.21-50-26-927.00.log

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


BUILD FAILED in 8m 35s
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
INFO         | Boot completed in 47861 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.
ERROR        | Failed to find ColorBuffer: 294
ERROR        | Failed to bind to texture: invalid color buffer.
ERROR        | Failed to find ColorBuffer: 298
ERROR        | Failed to bind to texture: invalid color buffer.
ERROR        | Failed to find ColorBuffer: 389
ERROR        | Failed to bind to texture: invalid color buffer.

== logcat BANC
--------- beginning of main
12-05 21:52:23.655  6793  6819 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-05 21:52:35.167  6793  6819 I BANC    : DONNEES 5000 personnes ecrites
12-05 21:52:49.336  6793  6819 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1196 ms (duree 13967 ms)
12-05 21:52:53.043  6793  6819 I BANC    : BLOCAGE enregistrement initial : 3707 ms (fini=true)
12-05 21:52:54.043  6793  6819 I BANC    : ETAPE fin du chargement : figeage max 126 ms (duree 4708 ms)
12-05 21:52:55.585  6793  6819 I BANC    : ETAPE onglet Personnes : figeage max 197 ms (duree 1541 ms)
12-05 21:52:57.163  6793  6819 I BANC    : ETAPE recherche : clic dans le champ : figeage max 64 ms (duree 1578 ms)
12-05 21:52:58.692  6793  6819 I BANC    : ETAPE recherche : taper un nom : figeage max 198 ms (duree 1530 ms)
12-05 21:53:01.288  6793  6819 I BANC    : ETAPE recherche : effacer : figeage max 163 ms (duree 2596 ms)
12-05 21:53:03.516  6793  6819 I BANC    : ETAPE recherche : clavier : figeage max 140 ms (duree 2228 ms)
12-05 21:53:05.040  6793  6819 I BANC    : ETAPE recherche : taper un lieu : figeage max 35 ms (duree 1523 ms)
12-05 21:53:06.549  6793  6819 I BANC    : ETAPE recherche : effacer le lieu : figeage max 62 ms (duree 1509 ms)
12-05 21:53:08.163  6793  6819 I BANC    : ETAPE recherche : clavier 2 : figeage max 1 ms (duree 1614 ms)
12-05 21:53:09.816  6793  6819 I BANC    : ETAPE Journal : figeage max 140 ms (duree 1653 ms)
12-05 21:53:11.394  6793  6819 I BANC    : ETAPE Journal : Stat. : figeage max 381 ms (duree 1577 ms)
12-05 21:53:13.002  6793  6819 I BANC    : ETAPE Journal : Synthèse : figeage max 99 ms (duree 1609 ms)
12-05 21:53:14.592  6793  6819 I BANC    : ETAPE Journal : Recherches : figeage max 154 ms (duree 1590 ms)
12-05 21:53:16.165  6793  6819 I BANC    : ETAPE Journal : Priorités : figeage max 90 ms (duree 1572 ms)
12-05 21:53:17.749  6793  6819 I BANC    : ETAPE Journal : Manques : figeage max 277 ms (duree 1584 ms)
12-05 21:53:19.341  6793  6819 I BANC    : ETAPE Journal : Toutes : figeage max 79 ms (duree 1592 ms)
12-05 21:53:20.914  6793  6819 I BANC    : ETAPE Journal : puce Taches : figeage max 389 ms (duree 1573 ms)
12-05 21:53:20.999  6793  6819 W BANC    : duree introuvable : 5 min : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 9:53 | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | Que faire en 10 minutes ce soir ? | 5 min | 10 min | 20 min | 30 min | 60 min | Toutes les tâches : 5484 | + Nouvelle tâche | Toutes (5484) | À faire (5484) | En cours (0) | En attente (0) | En retard (0) | 1 | Rechercher l'acte de mariage de LEGRAND Georges | LEGRAND Georges · À faire · priorité normale | Rechercher le conjoint de LEGRAND Georges | Rechercher les enfants de LEGRAND Georges | 6.2.1 | Rechercher l'acte de mariage de GARCIA Charles | GARCIA Charles · À faire · priorité normale | Rechercher le conjoint de GARCIA Charles | Rechercher les enfants de GARCIA Charles | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 21:53:22.499  6793  6819 I BANC    : ETAPE taches minutees : 5 min : figeage max 1 ms (duree 1586 ms)
12-05 21:53:24.081  6793  6819 I BANC    : ETAPE taches minutees : 10 min : figeage max 97 ms (duree 1581 ms)
12-05 21:53:25.663  6793  6819 I BANC    : ETAPE taches minutees : 20 min : figeage max 69 ms (duree 1582 ms)
12-05 21:53:27.240  6793  6819 I BANC    : ETAPE taches minutees : 30 min : figeage max 53 ms (duree 1577 ms)
12-05 21:53:28.802  6793  6819 I BANC    : ETAPE taches minutees : 60 min : figeage max 2 ms (duree 1561 ms)
12-05 21:53:30.722  6793  6819 I BANC    : ETAPE taches minutees : 10 min : figeage max 30 ms (duree 1919 ms)
12-05 21:53:47.360  6793  6819 I BANC    : ETAPE taches : defilement : figeage max 114 ms (duree 16638 ms)
12-05 21:53:48.938  6793  6819 I BANC    : ETAPE retour a Personnes : figeage max 119 ms (duree 1578 ms)
12-05 21:53:50.581  6793  6819 I BANC    : ETAPE ouvrir une fiche : figeage max 40 ms (duree 1643 ms)
12-05 21:53:50.596  6793  6819 I BANC    : FICHE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 9:53 | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | Que faire en 10 minutes ce soir ? | 5 min | 10 min | 20 min | 30 min | 60 min | Toutes les tâches : 5484 | + Nouvelle tâche | Toutes (5484) | À faire (5484) | En cours (0) | En attente (0) | En retard (0) | 1 | Rechercher l'acte de mariage de LEGRAND Georges | LEGRAND Georges · À faire · priorité normale | Rechercher le conjoint de LEGRAND Georges | Rechercher les enfants de LEGRAND Georges | 6.2.1 | Rechercher l'acte de mariage de GARCIA Charles | GARCIA Charles · À faire · priorité normale | Rechercher le conjoint de GARCIA Charles | Rechercher les enfants de GARCIA Charles | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 21:54:01.055  6793  6819 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 107 ms (duree 10458 ms)
12-05 21:54:09.801  6793  6819 W BANC    : bouton Ajouter un enfant introuvable
12-05 21:54:11.301  6793  6819 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 117 ms (duree 10245 ms)
12-05 21:54:11.308  6793  6819 W BANC    : Saisir un enfant introuvable
12-05 21:54:12.809  6793  6819 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 1 ms (duree 1508 ms)
12-05 21:54:12.833  6793  6819 I BANC    : champs de saisie : 1
12-05 21:54:12.853  6793  6819 W BANC    : Enregistrer introuvable : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 9:54 | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | ▸ | 45 | 1829 – 1909 · 1 enfant | Fiche | 46 | ANDRE Marcel | 1826 – 1888 · 1 enfant | 47 | ROUSSEL Pauline | 1828 – 1894 · 1 enfant | 48 | MERCIER Auguste | 1828 – 1921 · 2 enfants | 49 | ROBERT Marie | 1826 – 1900 · 2 enfants | 50 | BERNARD André | 1833 – 1909 · 1 enfant | 51 | GIRARD Suzanne | 1829 – 1895 · 1 enfant | 52 | MARTIN Louis | 1830 – 1887 · 1 enfant | 53 | VINCENT Odette | 1834 – 1915 · 1 enfant | 54 | FOURNIER François | 1828 – 1867 · 1 enfant | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 21:54:16.854  6793  6819 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 1 ms (duree 4045 ms)
12-05 21:54:18.360  6793  6819 I BANC    : ETAPE fiche : onglet Biographie : figeage max 1 ms (duree 1506 ms)
12-05 21:54:27.335  6793  6819 W BANC    : bouton Ajouter un evenement introuvable
12-05 21:54:28.835  6793  6819 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 165 ms (duree 10475 ms)
12-05 21:54:28.850  6793  6819 I BANC    : EVENEMENT textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 9:54 | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | ▸ | 63 | NICOLAS Claire | 1830 – 1895 · 1 enfant | Fiche | 64 | DURAND Marcel | 1802 – 1851 · 1 enfant | 65 | MERCIER Henriette | 1803 – 1863 · 1 enfant | 66 | ANDRE Marcel | 1799 – 1860 · 1 enfant | 67 | VINCENT Marguerite | 1801 – 1854 · 1 enfant | 68 | BERTRAND Alfred | 1805 – 1853 · 1 enfant | 69 | NICOLAS Anne | 1801 – 1858 · 1 enfant | 70 | PERRIN François | 1805 – 1863 · 1 enfant | 71 | FAURE Marie | 1802 – 1879 · 1 enfant | 72 | PETIT Marcel | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 21:54:28.859  6793  6819 W BANC    : puce Mariage introuvable
12-05 21:54:30.359  6793  6819 I BANC    : ETAPE evenement : Mariage : figeage max 1 ms (duree 1510 ms)
12-05 21:54:39.202  6793  6819 W BANC    : Enregistrer introuvable
12-05 21:54:43.202  6793  6819 I BANC    : ETAPE evenement : Enregistrer : figeage max 114 ms (duree 12843 ms)
12-05 21:54:45.735  6793  6819 I BANC    : ETAPE retour : figeage max 413 ms (duree 2532 ms)
12-05 21:54:45.741  6793  6819 W BANC    : ETAPE fiche : onglet Fiche : exception androidx.test.uiautomator.StaleObjectException
12-05 21:54:47.242  6793  6819 I BANC    : ETAPE fiche : onglet Fiche : figeage max 1 ms (duree 1506 ms)
12-05 21:54:49.513  6793  6819 I BANC    : IDENTITE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 9:54
12-05 21:54:51.514  6793  6819 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 236 ms (duree 4272 ms)
12-05 21:54:51.589  6793  6819 W BANC    : bouton Supprimer introuvable
12-05 21:54:54.589  6793  6819 I BANC    : ETAPE suppression : Supprimer : figeage max 5 ms (duree 3076 ms)
12-05 21:54:54.614  6793  6819 I BANC    : SUPPRESSION textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 9:54 | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer
12-05 21:54:54.619  6793  6819 W BANC    : confirmation introuvable
12-05 21:55:02.619  6793  6819 I BANC    : ETAPE suppression : confirmer : figeage max 3 ms (duree 8005 ms)
12-05 21:55:07.630  6793  6819 I BANC    : BLOCAGE enregistrement initial : 5010 ms (fini=true)
12-05 21:55:08.630  6793  6819 I BANC    : ETAPE apres suppression : enregistrement : figeage max 1 ms (duree 6010 ms)
12-05 21:55:10.134  6793  6819 I BANC    : ETAPE Saisie : menu : figeage max 1 ms (duree 1504 ms)
12-05 21:55:10.142  6793  6819 I BANC    : SAISIE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 9:55 | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer
12-05 21:55:10.145  6793  6819 W BANC    : M · Mariage introuvable
12-05 21:55:11.645  6793  6819 I BANC    : ETAPE Saisie : acte de mariage : figeage max 1 ms (duree 1503 ms)
12-05 21:55:11.656  6793  6819 I BANC    : ACTE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 9:55 | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer
12-05 21:55:12.660  6793  6819 I BANC    : ETAPE acte : defilement : figeage max 1 ms (duree 1003 ms)
12-05 21:55:15.210  6793  6819 I BANC    : ETAPE retour du formulaire : figeage max 51 ms (duree 2550 ms)
12-05 21:55:16.799  6793  6819 I BANC    : ETAPE Saisie : retour au menu : figeage max 114 ms (duree 1588 ms)
12-05 21:55:16.813  6793  6819 W BANC    : Source introuvable
12-05 21:55:18.313  6793  6819 I BANC    : ETAPE Saisie : Source : figeage max 1 ms (duree 1513 ms)
12-05 21:55:18.325  6793  6819 I BANC    : SAISIE-SOURCE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 9:55 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 21:55:19.990  6793  6819 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 1 ms (duree 1665 ms)
12-05 21:55:19.996  6793  6819 W BANC    : Personne complete introuvable
12-05 21:55:21.496  6793  6819 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1506 ms)
12-05 21:55:21.507  6793  6819 I BANC    : PERSONNE-COMPLETE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 9:55 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 21:55:23.059  6793  6819 I BANC    : ETAPE Sources : menu : figeage max 36 ms (duree 1552 ms)
12-05 21:55:24.609  6793  6819 I BANC    : ETAPE Sources : Nouvelle : figeage max 77 ms (duree 1551 ms)
12-05 21:55:24.621  6793  6819 I BANC    : SOURCE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 9:55 | Carnet de sources | Rechercher | Nouvelle | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 21:55:29.690  6793  6819 I BANC    : BLOCAGE enregistrement initial : 5070 ms (fini=true)
12-05 21:55:30.413  6793  6819 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-05 21:55:30.450  6793  6819 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-05 21:55:42.144  6793  6819 I BANC    : DONNEES 5000 personnes ecrites
12-05 21:55:42.144  6793  6819 I BANC    : INVENTAIRE[apres preparation test 2] personnes.bin 8647872o t--1796507360s
12-05 21:55:52.578  6793  6819 I BANC    : ETAPE demarrage et deverrouillage : figeage max 617 ms (duree 10284 ms)
12-05 21:55:53.892  6793  6819 I BANC    : BLOCAGE enregistrement initial : 1313 ms (fini=true)
12-05 21:55:54.893  6793  6819 I BANC    : ETAPE fin du chargement : figeage max 104 ms (duree 2314 ms)
12-05 21:55:55.898  6793  6819 I BANC    : ETAPE donnees illisibles : restaurer si present : figeage max 1 ms (duree 1005 ms)
12-05 21:55:55.898  6793  6819 I BANC    : BILAN etape de recuperation exclue : donnees illisibles : restaurer si present = 1 ms
12-05 21:55:57.546  6793  6819 I BANC    : ETAPE Saisie : onglet : figeage max 40 ms (duree 1647 ms)
12-05 21:55:57.561  6793  6819 I BANC    : SAISIE-V0176 textes : Synthèse | Recherches | Stat. | Actualiser le diagnostic | Recherches en cours : 934 | Aucune personne pour le moment. | À corriger : 39 saisie(s) d'ancienne version | PETIT Françoise : lieu non conforme | Saint-Pétersbourg, Russie | → Saint-Pétersbourg, Brussieu, 69031, Rhône | Corriger | Fiche | PETIT François : lieu non conforme | GUERIN Louise : lieu non conforme | FRANCOIS Alfred : lieu non conforme | FRANCOIS Claire : lieu non conforme | LEGRAND Jacques : lieu non conforme | DUPONT Marie : lieu non conforme | NICOLAS René : lieu non conforme | ROBERT Auguste : lieu non conforme | GénéaPoche | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | Gmail | Chrome | YouTube | Photos | Messages | 9:55
12-05 21:55:59.103  6793  6819 I BANC    : ETAPE acte rapide : ouvrir le dialogue : figeage max 189 ms (duree 1542 ms)
12-05 21:56:01.211  6793  6819 I BANC    : ETAPE acte rapide : recherche de la personne : figeage max 12 ms (duree 2108 ms)
12-05 21:56:01.225  6793  6819 I BANC    : CANDIDAT : MARTINEZ Paul – N. 14/12/1858 – D. 30/10/1919
12-05 21:56:02.783  6793  6819 I BANC    : ETAPE acte rapide : choisir un candidat : figeage max 44 ms (duree 1571 ms)
12-05 21:56:03.304  6793  6819 I BANC    : ETAPE acte rapide : date : figeage max 9 ms (duree 521 ms)
12-05 21:56:16.560  6793  6819 I BANC    : ANNULATION-ENREGISTREMENT ok=false message=
12-05 21:56:21.609  6793  6819 I BANC    : BLOCAGE enregistrement initial : 5048 ms (fini=true)
12-05 21:56:40.678  6793  6819 I BANC    : ACTE-RAPIDE-VERIFIE-DANS-FICHE
12-05 21:56:41.178  6793  6819 I BANC    : ETAPE acte rapide : enregistrer : figeage max 280 ms (duree 37873 ms)
12-05 21:56:44.313  6793  6819 I BANC    : ETAPE retour a la Saisie : figeage max 80 ms (duree 3134 ms)
12-05 21:56:49.371  6793  6819 I BANC    : BLOCAGE enregistrement initial : 5046 ms (fini=true)
12-05 21:56:50.598  6793  6819 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-05 21:57:02.376  6793  6819 I BANC    : DONNEES 5000 personnes ecrites
12-05 21:57:13.406  6793  6819 I BANC    : ETAPE demarrage et deverrouillage : figeage max 733 ms (duree 10910 ms)
12-05 21:57:18.514  6793  6819 I BANC    : BLOCAGE enregistrement initial : 5107 ms (fini=true)
12-05 21:57:19.514  6793  6819 I BANC    : ETAPE fin du chargement : figeage max 50 ms (duree 6107 ms)
12-05 21:57:19.518  6793  6819 W BANC    : onglet introuvable : Personnes
12-05 21:57:21.018  6793  6819 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-05 21:57:21.022  6793  6819 W BANC    : onglet introuvable : Journal
12-05 21:57:22.522  6793  6819 I BANC    : ETAPE onglet Journal : figeage max 1 ms (duree 1504 ms)
12-05 21:57:22.526  6793  6819 W BANC    : onglet introuvable : Arbre
12-05 21:57:24.026  6793  6819 I BANC    : ETAPE onglet Arbre : figeage max 1 ms (duree 1505 ms)
12-05 21:57:24.030  6793  6819 W BANC    : onglet introuvable : Outils
12-05 21:57:25.530  6793  6819 I BANC    : ETAPE onglet Outils : figeage max 1 ms (duree 1504 ms)
12-05 21:57:25.535  6793  6819 W BANC    : onglet introuvable : Sources
12-05 21:57:27.035  6793  6819 I BANC    : ETAPE onglet Sources : figeage max 1 ms (duree 1505 ms)
12-05 21:57:27.039  6793  6819 W BANC    : onglet introuvable : Saisie
12-05 21:57:28.539  6793  6819 I BANC    : ETAPE onglet Saisie : figeage max 1 ms (duree 1504 ms)
12-05 21:57:28.543  6793  6819 W BANC    : onglet introuvable : Personnes
12-05 21:57:30.043  6793  6819 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-05 21:57:30.851  6793  6819 W BANC    : liste introuvable
12-05 21:57:31.851  6793  6819 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1809 ms)
12-05 21:57:33.495  6793  6819 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 3 ms (duree 1644 ms)
12-05 21:57:36.033  6793  6819 I BANC    : ETAPE retour : figeage max 1 ms (duree 2537 ms)
12-05 21:57:37.841  6793  6819 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1808 ms)
12-05 21:57:41.052  6793  6819 I BANC    : ETAPE rotation paysage : figeage max 792 ms (duree 3210 ms)
12-05 21:57:42.579  6793  6819 I BANC    : ETAPE onglet Personnes en paysage : figeage max 1 ms (duree 1528 ms)
12-05 21:57:45.774  6793  6819 I BANC    : ETAPE retour portrait : figeage max 679 ms (duree 3195 ms)
12-05 21:57:47.275  6793  6819 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1500 ms)
12-05 21:58:17.968  6793  6819 W BANC    : ecran PIN introuvable
12-05 21:58:19.968  6793  6819 I BANC    : ETAPE saisie du code PIN : figeage max 10 ms (duree 32693 ms)
12-05 21:58:25.052  6793  6819 I BANC    : BLOCAGE enregistrement initial : 5084 ms (fini=true)
12-05 21:58:26.052  6793  6819 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6085 ms)
12-05 21:58:31.142  6793  6819 I BANC    : BLOCAGE enregistrement initial : 5089 ms (fini=true)
12-05 21:58:32.577  6793  6819 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-05T21:58:33" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="368.981" timestamp="2026-12-05T21:58:33" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="186.840" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="80.155">
      <failure>java.lang.AssertionError: puce N · Naissance introuvable
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$10(BancGrosFichierTest.kt:564)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda1.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:67)
	at com.plime.geneapoche.BancGrosFichierTest.etape$default(BancGrosFichierTest.kt:64)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:563)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="101.986" />
  </testsuite>
</testsuites>

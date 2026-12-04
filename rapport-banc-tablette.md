# Rapport banc tablette
Fri Dec  4 06:28:35 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    468 Dec  4 06:19 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  19083 Dec  4 06:28 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  21931 Dec  4 06:28 /tmp/banc.log
-rw-r--r-- 1 runner runner  13901 Dec  4 06:26 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16549 Dec  4 06:20 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 152811 Dec  4 06:28 /tmp/kotlin-daemon.2026-12-04.06-20-57-673.00.log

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
INFO         | Boot completed in 97829 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.
ERROR        | Failed to find ColorBuffer: 251
ERROR        | Failed to bind to texture: invalid color buffer.
ERROR        | Failed to find ColorBuffer: 322
ERROR        | Failed to bind to texture: invalid color buffer.
ERROR        | Failed to find ColorBuffer: 325
ERROR        | Failed to bind to texture: invalid color buffer.

== logcat BANC
--------- beginning of main
12-04 06:22:57.169  6821  6870 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-04 06:23:08.099  6821  6870 I BANC    : DONNEES 5000 personnes ecrites
12-04 06:23:20.123  6821  6870 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1073 ms (duree 11882 ms)
12-04 06:23:24.357  6821  6870 I BANC    : BLOCAGE enregistrement initial : 4234 ms (fini=true)
12-04 06:23:25.357  6821  6870 I BANC    : ETAPE fin du chargement : figeage max 158 ms (duree 5234 ms)
12-04 06:23:26.900  6821  6870 I BANC    : ETAPE onglet Personnes : figeage max 206 ms (duree 1542 ms)
12-04 06:23:28.482  6821  6870 I BANC    : ETAPE recherche : clic dans le champ : figeage max 91 ms (duree 1582 ms)
12-04 06:23:30.487  6821  6870 I BANC    : ETAPE recherche : taper un nom : figeage max 253 ms (duree 2004 ms)
12-04 06:23:32.001  6821  6870 I BANC    : ETAPE recherche : effacer : figeage max 167 ms (duree 1515 ms)
12-04 06:23:34.234  6821  6870 I BANC    : ETAPE recherche : clavier : figeage max 53 ms (duree 2232 ms)
12-04 06:23:35.811  6821  6870 I BANC    : ETAPE recherche : taper un lieu : figeage max 12 ms (duree 1578 ms)
12-04 06:23:37.322  6821  6870 I BANC    : ETAPE recherche : effacer le lieu : figeage max 52 ms (duree 1510 ms)
12-04 06:23:38.981  6821  6870 I BANC    : ETAPE recherche : clavier 2 : figeage max 7 ms (duree 1658 ms)
12-04 06:23:40.585  6821  6870 I BANC    : ETAPE Journal : figeage max 76 ms (duree 1604 ms)
12-04 06:23:40.675  6821  6870 W BANC    : puce introuvable : Stat.
12-04 06:23:42.175  6821  6870 I BANC    : ETAPE Journal : Stat. : figeage max 1 ms (duree 1590 ms)
12-04 06:23:42.213  6821  6870 W BANC    : puce introuvable : Synthèse
12-04 06:23:43.713  6821  6870 I BANC    : ETAPE Journal : Synthèse : figeage max 1 ms (duree 1537 ms)
12-04 06:23:45.296  6821  6870 I BANC    : ETAPE Journal : Recherches : figeage max 112 ms (duree 1583 ms)
12-04 06:23:46.870  6821  6870 I BANC    : ETAPE Journal : Priorités : figeage max 103 ms (duree 1573 ms)
12-04 06:23:48.450  6821  6870 I BANC    : ETAPE Journal : Manques : figeage max 176 ms (duree 1580 ms)
12-04 06:23:50.017  6821  6870 I BANC    : ETAPE Journal : Toutes : figeage max 131 ms (duree 1567 ms)
12-04 06:23:51.591  6821  6870 I BANC    : ETAPE Journal : puce Taches : figeage max 371 ms (duree 1574 ms)
12-04 06:23:53.173  6821  6870 I BANC    : ETAPE taches minutees : 5 min : figeage max 43 ms (duree 1582 ms)
12-04 06:23:54.741  6821  6870 I BANC    : ETAPE taches minutees : 10 min : figeage max 55 ms (duree 1567 ms)
12-04 06:23:56.306  6821  6870 I BANC    : ETAPE taches minutees : 20 min : figeage max 48 ms (duree 1565 ms)
12-04 06:23:57.857  6821  6870 I BANC    : ETAPE taches minutees : 30 min : figeage max 56 ms (duree 1551 ms)
12-04 06:23:59.426  6821  6870 I BANC    : ETAPE taches minutees : 60 min : figeage max 38 ms (duree 1568 ms)
12-04 06:24:00.992  6821  6870 I BANC    : ETAPE taches minutees : 10 min : figeage max 73 ms (duree 1566 ms)
12-04 06:24:17.522  6821  6870 I BANC    : ETAPE taches : defilement : figeage max 138 ms (duree 16531 ms)
12-04 06:24:19.111  6821  6870 I BANC    : ETAPE retour a Personnes : figeage max 101 ms (duree 1588 ms)
12-04 06:24:20.788  6821  6870 I BANC    : ETAPE ouvrir une fiche : figeage max 41 ms (duree 1677 ms)
12-04 06:24:20.818  6821  6870 I BANC    : FICHE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 6:24 | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | 14.2.1 | MERCIER Jacques · À faire · priorité normale | 14.2.2 | GUERIN René · À faire · priorité normale | 14.2.3 | Rechercher l'acte de mariage de BONNET Henri | BONNET Henri · À faire · priorité normale | Rechercher le conjoint de BONNET Henri | Rechercher les enfants de BONNET Henri | 31 | BERNARD Berthe · À faire · priorité normale | 39 | FAURE Catherine · À faire · priorité normale | 40.2.1.1 | Rechercher l'acte de mariage de MARTIN Suzanne | MARTIN Suzanne · À faire · priorité normale | Rechercher le conjoint de MARTIN Suzanne | Afficher 30 de plus (reste 5454) | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 06:24:31.341  6821  6870 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 93 ms (duree 10523 ms)
12-04 06:24:40.042  6821  6870 W BANC    : bouton Ajouter un enfant introuvable
12-04 06:24:41.542  6821  6870 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 103 ms (duree 10201 ms)
12-04 06:24:41.548  6821  6870 W BANC    : Saisir un enfant introuvable
12-04 06:24:43.048  6821  6870 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 1 ms (duree 1505 ms)
12-04 06:24:43.063  6821  6870 I BANC    : champs de saisie : 1
12-04 06:24:43.084  6821  6870 W BANC    : Enregistrer introuvable : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 6:24 | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | ▸ | 45 | FRANCOIS Henriette | 1829 – 1909 · 1 enfant | Fiche | 46 | ANDRE Marcel | 1826 – 1888 · 1 enfant | 47 | ROUSSEL Pauline | 1828 – 1894 · 1 enfant | 48 | MERCIER Auguste | 1828 – 1921 · 2 enfants | 49 | ROBERT Marie | 1826 – 1900 · 2 enfants | 50 | BERNARD André | 1833 – 1909 · 1 enfant | 51 | GIRARD Suzanne | 1829 – 1895 · 1 enfant | 52 | MARTIN Louis | 1830 – 1887 · 1 enfant | 53 | VINCENT Odette | 1834 – 1915 · 1 enfant | 54 | FOURNIER François | 1828 – 1867 · 1 enfant | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 06:24:47.084  6821  6870 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 1 ms (duree 4036 ms)
12-04 06:24:48.589  6821  6870 I BANC    : ETAPE fiche : onglet Biographie : figeage max 1 ms (duree 1505 ms)
12-04 06:24:57.456  6821  6870 W BANC    : bouton Ajouter un evenement introuvable
12-04 06:24:58.957  6821  6870 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 111 ms (duree 10368 ms)
12-04 06:24:58.987  6821  6870 I BANC    : EVENEMENT textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 6:24 | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | ▸ | 68 | BERTRAND Alfred | 1805 – 1853 · 1 enfant | Fiche | 69 | NICOLAS Anne | 1801 – 1858 · 1 enfant | 70 | PERRIN François | 1805 – 1863 · 1 enfant | 71 | FAURE Marie | 1802 – 1879 · 1 enfant | 72 | PETIT Marcel | 73 | DURAND Jeanne | 1800 – 1855 · 1 enfant | 74 | HENRY Auguste | 1804 – 1898 · 1 enfant | 75 | BERTRAND Eugénie | 1797 – 1832 · 1 enfant | 76 | THOMAS Charles | 1802 – 1901 · 1 enfant | 77 | DURAND Claire | 1805 – 1840 · 1 enfant | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 06:24:58.992  6821  6870 W BANC    : puce Mariage introuvable
12-04 06:25:00.492  6821  6870 I BANC    : ETAPE evenement : Mariage : figeage max 0 ms (duree 1505 ms)
12-04 06:25:09.326  6821  6870 W BANC    : Enregistrer introuvable
12-04 06:25:13.326  6821  6870 I BANC    : ETAPE evenement : Enregistrer : figeage max 118 ms (duree 12833 ms)
12-04 06:25:15.882  6821  6870 I BANC    : ETAPE retour : figeage max 287 ms (duree 2556 ms)
12-04 06:25:15.887  6821  6870 W BANC    : ETAPE fiche : onglet Fiche : exception androidx.test.uiautomator.StaleObjectException
12-04 06:25:17.388  6821  6870 I BANC    : ETAPE fiche : onglet Fiche : figeage max 1 ms (duree 1505 ms)
12-04 06:25:19.618  6821  6870 I BANC    : IDENTITE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 6:25
12-04 06:25:21.619  6821  6870 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 160 ms (duree 4231 ms)
12-04 06:25:21.696  6821  6870 W BANC    : bouton Supprimer introuvable
12-04 06:25:24.696  6821  6870 I BANC    : ETAPE suppression : Supprimer : figeage max 1 ms (duree 3077 ms)
12-04 06:25:24.715  6821  6870 I BANC    : SUPPRESSION textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 6:25 | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer
12-04 06:25:24.721  6821  6870 W BANC    : confirmation introuvable
12-04 06:25:32.721  6821  6870 I BANC    : ETAPE suppression : confirmer : figeage max 1 ms (duree 8005 ms)
12-04 06:25:37.738  6821  6870 I BANC    : BLOCAGE enregistrement initial : 5017 ms (fini=true)
12-04 06:25:38.738  6821  6870 I BANC    : ETAPE apres suppression : enregistrement : figeage max 1 ms (duree 6017 ms)
12-04 06:25:40.242  6821  6870 I BANC    : ETAPE Saisie : menu : figeage max 1 ms (duree 1505 ms)
12-04 06:25:40.254  6821  6870 I BANC    : SAISIE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 6:25 | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer
12-04 06:25:40.258  6821  6870 W BANC    : M · Mariage introuvable
12-04 06:25:41.758  6821  6870 I BANC    : ETAPE Saisie : acte de mariage : figeage max 1 ms (duree 1503 ms)
12-04 06:25:41.766  6821  6870 I BANC    : ACTE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 6:25 | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer
12-04 06:25:42.769  6821  6870 I BANC    : ETAPE acte : defilement : figeage max 0 ms (duree 1002 ms)
12-04 06:25:45.321  6821  6870 I BANC    : ETAPE retour du formulaire : figeage max 28 ms (duree 2552 ms)
12-04 06:25:46.952  6821  6870 I BANC    : ETAPE Saisie : retour au menu : figeage max 80 ms (duree 1630 ms)
12-04 06:25:46.961  6821  6870 W BANC    : Source introuvable
12-04 06:25:48.461  6821  6870 I BANC    : ETAPE Saisie : Source : figeage max 1 ms (duree 1509 ms)
12-04 06:25:48.473  6821  6870 I BANC    : SAISIE-SOURCE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 6:25 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 06:25:50.033  6821  6870 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 66 ms (duree 1561 ms)
12-04 06:25:50.039  6821  6870 W BANC    : Personne complete introuvable
12-04 06:25:51.539  6821  6870 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1506 ms)
12-04 06:25:51.551  6821  6870 I BANC    : PERSONNE-COMPLETE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 6:25 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 06:25:53.089  6821  6870 I BANC    : ETAPE Sources : menu : figeage max 38 ms (duree 1537 ms)
12-04 06:25:54.649  6821  6870 I BANC    : ETAPE Sources : Nouvelle : figeage max 61 ms (duree 1560 ms)
12-04 06:25:54.676  6821  6870 I BANC    : SOURCE textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | 6:25 | Carnet de sources | Retour | Nouvelle source | Titre (référence complète) | Suggérer le titre à partir des champs | Type de document | Acte de naissance | Acte de baptême | Acte de mariage | Acte de décès | Acte de sépulture | Recensement | Acte notarié | Registre militaire | Autre document | Commune | Période (1872, 1860-1872) | Dépôt (Archives départementales du Cher...) | Cote (4 E 1234) | Lien Internet (facultatif, jamais nécessaire) | Transcription | Notes | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-04 06:25:59.773  6821  6870 I BANC    : BLOCAGE enregistrement initial : 5098 ms (fini=true)
12-04 06:26:00.406  6821  6870 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-04 06:26:00.441  6821  6870 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-04 06:26:11.504  6821  6870 I BANC    : DONNEES 5000 personnes ecrites
12-04 06:26:11.505  6821  6870 I BANC    : INVENTAIRE[apres preparation test 2] personnes.bin 8647872o t--1796365125s
12-04 06:26:21.990  6821  6870 I BANC    : ETAPE demarrage et deverrouillage : figeage max 596 ms (duree 10332 ms)
12-04 06:26:23.797  6821  6870 I BANC    : BLOCAGE enregistrement initial : 1807 ms (fini=true)
12-04 06:26:24.797  6821  6870 I BANC    : ETAPE fin du chargement : figeage max 87 ms (duree 2807 ms)
12-04 06:26:25.803  6821  6870 I BANC    : ETAPE donnees illisibles : restaurer si present : figeage max 1 ms (duree 1005 ms)
12-04 06:26:25.803  6821  6870 I BANC    : BILAN etape de recuperation exclue : donnees illisibles : restaurer si present = 1 ms
12-04 06:26:27.358  6821  6870 I BANC    : ETAPE Saisie : onglet : figeage max 33 ms (duree 1555 ms)
12-04 06:26:27.374  6821  6870 I BANC    : SAISIE-V0176 textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie | 6:26
12-04 06:26:28.939  6821  6870 I BANC    : ETAPE acte rapide : ouvrir le dialogue : figeage max 124 ms (duree 1564 ms)
12-04 06:26:31.046  6821  6870 I BANC    : ETAPE acte rapide : recherche de la personne : figeage max 2 ms (duree 2107 ms)
12-04 06:26:32.649  6821  6870 I BANC    : ETAPE acte rapide : choisir un candidat : figeage max 31 ms (duree 1604 ms)
12-04 06:26:33.168  6821  6870 I BANC    : ETAPE acte rapide : date : figeage max 8 ms (duree 519 ms)
12-04 06:26:35.612  6821  6870 I BANC    : ETAPE acte rapide : enregistrer : figeage max 220 ms (duree 2444 ms)
12-04 06:26:37.659  6821  6870 W BANC    : ANNULER-ATTENTE 4 textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie | 6:26
12-04 06:26:41.703  6821  6870 W BANC    : ANNULER-ATTENTE 12 textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie | 6:26
12-04 06:26:45.744  6821  6870 W BANC    : ANNULER-KO textes : Gmail | Chrome | YouTube | Photos | Messages | GénéaPoche | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie | 6:26
12-04 06:26:50.824  6821  6870 I BANC    : BLOCAGE enregistrement initial : 5080 ms (fini=true)
12-04 06:26:51.396  6821  6870 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-04 06:27:01.920  6821  6870 I BANC    : DONNEES 5000 personnes ecrites
12-04 06:27:12.220  6821  6870 I BANC    : ETAPE demarrage et deverrouillage : figeage max 897 ms (duree 10160 ms)
12-04 06:27:17.282  6821  6870 I BANC    : BLOCAGE enregistrement initial : 5063 ms (fini=true)
12-04 06:27:18.283  6821  6870 I BANC    : ETAPE fin du chargement : figeage max 94 ms (duree 6063 ms)
12-04 06:27:18.286  6821  6870 W BANC    : onglet introuvable : Personnes
12-04 06:27:19.787  6821  6870 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1504 ms)
12-04 06:27:19.791  6821  6870 W BANC    : onglet introuvable : Journal
12-04 06:27:21.291  6821  6870 I BANC    : ETAPE onglet Journal : figeage max 1 ms (duree 1504 ms)
12-04 06:27:21.299  6821  6870 W BANC    : onglet introuvable : Arbre
12-04 06:27:22.799  6821  6870 I BANC    : ETAPE onglet Arbre : figeage max 1 ms (duree 1508 ms)
12-04 06:27:22.803  6821  6870 W BANC    : onglet introuvable : Outils
12-04 06:27:24.303  6821  6870 I BANC    : ETAPE onglet Outils : figeage max 1 ms (duree 1504 ms)
12-04 06:27:24.308  6821  6870 W BANC    : onglet introuvable : Sources
12-04 06:27:25.808  6821  6870 I BANC    : ETAPE onglet Sources : figeage max 1 ms (duree 1505 ms)
12-04 06:27:25.811  6821  6870 W BANC    : onglet introuvable : Saisie
12-04 06:27:27.311  6821  6870 I BANC    : ETAPE onglet Saisie : figeage max 1 ms (duree 1504 ms)
12-04 06:27:27.315  6821  6870 W BANC    : onglet introuvable : Personnes
12-04 06:27:28.815  6821  6870 I BANC    : ETAPE onglet Personnes : figeage max 0 ms (duree 1503 ms)
12-04 06:27:29.624  6821  6870 W BANC    : liste introuvable
12-04 06:27:30.624  6821  6870 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1809 ms)
12-04 06:27:32.266  6821  6870 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1642 ms)
12-04 06:27:34.797  6821  6870 I BANC    : ETAPE retour : figeage max 3 ms (duree 2530 ms)
12-04 06:27:36.606  6821  6870 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1809 ms)
12-04 06:27:39.824  6821  6870 I BANC    : ETAPE rotation paysage : figeage max 731 ms (duree 3218 ms)
12-04 06:27:41.352  6821  6870 I BANC    : ETAPE onglet Personnes en paysage : figeage max 11 ms (duree 1528 ms)
12-04 06:27:44.467  6821  6870 I BANC    : ETAPE retour portrait : figeage max 422 ms (duree 3115 ms)
12-04 06:27:45.968  6821  6870 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1501 ms)
12-04 06:28:16.673  6821  6870 W BANC    : ecran PIN introuvable
12-04 06:28:18.674  6821  6870 I BANC    : ETAPE saisie du code PIN : figeage max 1 ms (duree 32706 ms)
12-04 06:28:23.733  6821  6870 I BANC    : BLOCAGE enregistrement initial : 5059 ms (fini=true)
12-04 06:28:24.733  6821  6870 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6059 ms)
12-04 06:28:29.766  6821  6870 I BANC    : BLOCAGE enregistrement initial : 5033 ms (fini=true)
12-04 06:28:30.469  6821  6870 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-04T06:28:30" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="333.498" timestamp="2026-12-04T06:28:30" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="183.444" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="50.965">
      <failure>java.lang.AssertionError: bouton Annuler du Snackbar introuvable
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$9(BancGrosFichierTest.kt:474)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda20.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:66)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:463)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="99.089" />
  </testsuite>
</testsuites>

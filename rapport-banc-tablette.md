# Rapport banc tablette
Sat Dec  5 09:42:33 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    470 Dec  5 09:33 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  18687 Dec  5 09:42 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  21932 Dec  5 09:42 /tmp/banc.log
-rw-r--r-- 1 runner runner  13901 Dec  5 09:40 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16549 Dec  5 09:33 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 153023 Dec  5 09:42 /tmp/kotlin-daemon.2026-12-05.09-34-09-515.00.log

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


BUILD FAILED in 8m 56s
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
INFO         | Boot completed in 42397 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.
ERROR        | Failed to find ColorBuffer: 207
ERROR        | Failed to bind to texture: invalid color buffer.
ERROR        | Failed to find ColorBuffer: 275
ERROR        | Failed to bind to texture: invalid color buffer.
ERROR        | Failed to find ColorBuffer: 278
ERROR        | Failed to bind to texture: invalid color buffer.

== logcat BANC
--------- beginning of main
12-05 09:36:20.219  6961  6977 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-05 09:36:30.472  6961  6977 I BANC    : DONNEES 5000 personnes ecrites
12-05 09:36:42.599  6961  6977 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1150 ms (duree 11990 ms)
12-05 09:36:45.556  6961  6977 I BANC    : BLOCAGE enregistrement initial : 2956 ms (fini=true)
12-05 09:36:46.557  6961  6977 I BANC    : ETAPE fin du chargement : figeage max 265 ms (duree 3957 ms)
12-05 09:36:48.185  6961  6977 I BANC    : ETAPE onglet Personnes : figeage max 359 ms (duree 1628 ms)
12-05 09:36:48.240  6961  6977 W BANC    : champ de recherche introuvable : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | · | 1 | LEGRAND Georges | 1975 | Fiche | ▸ | 2 | ROUSSEAU Pierre | 1943 · 1 enfant | 3 | ROUSSEL Élisabeth | 1947 · 1 enfant | 4 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 5 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 6 | ROBERT Auguste | 1919 – 1982 · 2 enfants | 7 | GARCIA Madeleine | 1913 – 1989 · 2 enfants | 8 | BERNARD Émile | 1886 – 1927 · 1 enfant | 9 | GIRARD Louise | 1885 – 1957 · 1 enfant | 10 | VINCENT Jean | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 9:36
12-05 09:36:49.740  6961  6977 I BANC    : ETAPE recherche : clic dans le champ : figeage max 1 ms (duree 1555 ms)
12-05 09:36:51.248  6961  6977 I BANC    : ETAPE recherche : taper un nom : figeage max 113 ms (duree 1508 ms)
12-05 09:36:52.756  6961  6977 I BANC    : ETAPE recherche : effacer : figeage max 50 ms (duree 1507 ms)
12-05 09:36:54.377  6961  6977 I BANC    : ETAPE recherche : clavier : figeage max 1 ms (duree 1622 ms)
12-05 09:36:55.884  6961  6977 I BANC    : ETAPE recherche : taper un lieu : figeage max 19 ms (duree 1507 ms)
12-05 09:36:57.390  6961  6977 I BANC    : ETAPE recherche : effacer le lieu : figeage max 118 ms (duree 1506 ms)
12-05 09:36:58.990  6961  6977 I BANC    : ETAPE recherche : clavier 2 : figeage max 0 ms (duree 1599 ms)
12-05 09:37:00.613  6961  6977 I BANC    : ETAPE Journal : figeage max 146 ms (duree 1622 ms)
12-05 09:37:00.620  6961  6977 W BANC    : puce introuvable : Stat.
12-05 09:37:02.120  6961  6977 I BANC    : ETAPE Journal : Stat. : figeage max 1 ms (duree 1508 ms)
12-05 09:37:03.740  6961  6977 I BANC    : ETAPE Journal : Synthèse : figeage max 42 ms (duree 1620 ms)
12-05 09:37:05.296  6961  6977 I BANC    : ETAPE Journal : Recherches : figeage max 118 ms (duree 1556 ms)
12-05 09:37:06.875  6961  6977 I BANC    : ETAPE Journal : Priorités : figeage max 134 ms (duree 1578 ms)
12-05 09:37:08.511  6961  6977 I BANC    : ETAPE Journal : Manques : figeage max 260 ms (duree 1636 ms)
12-05 09:37:10.092  6961  6977 I BANC    : ETAPE Journal : Toutes : figeage max 98 ms (duree 1580 ms)
12-05 09:37:11.677  6961  6977 I BANC    : ETAPE Journal : puce Taches : figeage max 387 ms (duree 1586 ms)
12-05 09:37:13.239  6961  6977 I BANC    : ETAPE taches minutees : 5 min : figeage max 43 ms (duree 1562 ms)
12-05 09:37:14.802  6961  6977 I BANC    : ETAPE taches minutees : 10 min : figeage max 59 ms (duree 1563 ms)
12-05 09:37:16.347  6961  6977 I BANC    : ETAPE taches minutees : 20 min : figeage max 18 ms (duree 1545 ms)
12-05 09:37:17.916  6961  6977 I BANC    : ETAPE taches minutees : 30 min : figeage max 6 ms (duree 1568 ms)
12-05 09:37:19.487  6961  6977 I BANC    : ETAPE taches minutees : 60 min : figeage max 72 ms (duree 1571 ms)
12-05 09:37:21.058  6961  6977 I BANC    : ETAPE taches minutees : 10 min : figeage max 81 ms (duree 1570 ms)
12-05 09:37:37.623  6961  6977 I BANC    : ETAPE taches : defilement : figeage max 75 ms (duree 16566 ms)
12-05 09:37:39.193  6961  6977 I BANC    : ETAPE retour a Personnes : figeage max 187 ms (duree 1569 ms)
12-05 09:37:40.818  6961  6977 I BANC    : ETAPE ouvrir une fiche : figeage max 76 ms (duree 1625 ms)
12-05 09:37:40.867  6961  6977 I BANC    : FICHE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | · | 1 | LEGRAND Georges | 1975 | Fiche | ▾ | 2 | ROUSSEAU Pierre | 1943 · 1 enfant | ⚭ Épouse : ROUSSEL Élisabeth (3) | Enfants (1) | ▸ | 3 | ROUSSEL Élisabeth | 1947 · 1 enfant | 4 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 5 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 6 | ROBERT Auguste | 1919 – 1982 · 2 enfants | 7 | GARCIA Madeleine | 1913 – 1989 · 2 enfants | BERNARD Émile | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 9:37
12-05 09:37:51.410  6961  6977 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 164 ms (duree 10543 ms)
12-05 09:38:00.231  6961  6977 W BANC    : bouton Ajouter un enfant introuvable
12-05 09:38:01.731  6961  6977 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 143 ms (duree 10320 ms)
12-05 09:38:01.737  6961  6977 W BANC    : Saisir un enfant introuvable
12-05 09:38:03.238  6961  6977 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 1 ms (duree 1506 ms)
12-05 09:38:03.248  6961  6977 I BANC    : champs de saisie : 1
12-05 09:38:03.265  6961  6977 W BANC    : Enregistrer introuvable : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | ▸ | 45 | FRANCOIS Henriette | 1829 – 1909 · 1 enfant | Fiche | 46 | ANDRE Marcel | 1826 – 1888 · 1 enfant | 47 | ROUSSEL Pauline | 1828 – 1894 · 1 enfant | 48 | MERCIER Auguste | 1828 – 1921 · 2 enfants | 50 | BERNARD André | 1833 – 1909 · 1 enfant | 51 | GIRARD Suzanne | 1829 – 1895 · 1 enfant | 52 | MARTIN Louis | 1830 – 1887 · 1 enfant | 53 | VINCENT Odette | 1834 – 1915 · 1 enfant | 54 | FOURNIER François | 1828 – 1867 · 1 enfant | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 9:38
12-05 09:38:07.265  6961  6977 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 1 ms (duree 4028 ms)
12-05 09:38:08.770  6961  6977 I BANC    : ETAPE fiche : onglet Biographie : figeage max 0 ms (duree 1504 ms)
12-05 09:38:17.614  6961  6977 W BANC    : bouton Ajouter un evenement introuvable
12-05 09:38:19.114  6961  6977 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 136 ms (duree 10344 ms)
12-05 09:38:19.130  6961  6977 I BANC    : EVENEMENT textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | ▸ | 63 | NICOLAS Claire | 1830 – 1895 · 1 enfant | Fiche | 64 | DURAND Marcel | 1802 – 1851 · 1 enfant | 65 | MERCIER Henriette | 1803 – 1863 · 1 enfant | 66 | ANDRE Marcel | 1799 – 1860 · 1 enfant | 67 | VINCENT Marguerite | 1801 – 1854 · 1 enfant | 68 | BERTRAND Alfred | 1805 – 1853 · 1 enfant | 69 | NICOLAS Anne | 1801 – 1858 · 1 enfant | 70 | PERRIN François | 1805 – 1863 · 1 enfant | 71 | FAURE Marie | 1802 – 1879 · 1 enfant | 72 | PETIT Marcel | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 9:38
12-05 09:38:19.149  6961  6977 W BANC    : puce Mariage introuvable
12-05 09:38:20.649  6961  6977 I BANC    : ETAPE evenement : Mariage : figeage max 3 ms (duree 1519 ms)
12-05 09:38:29.615  6961  6977 W BANC    : Enregistrer introuvable
12-05 09:38:33.616  6961  6977 I BANC    : ETAPE evenement : Enregistrer : figeage max 141 ms (duree 12966 ms)
12-05 09:38:36.160  6961  6977 I BANC    : ETAPE retour : figeage max 375 ms (duree 2544 ms)
12-05 09:38:36.166  6961  6977 W BANC    : ETAPE fiche : onglet Fiche : exception androidx.test.uiautomator.StaleObjectException
12-05 09:38:37.666  6961  6977 I BANC    : ETAPE fiche : onglet Fiche : figeage max 1 ms (duree 1505 ms)
12-05 09:38:39.948  6961  6977 I BANC    : IDENTITE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:38
12-05 09:38:41.949  6961  6977 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 196 ms (duree 4282 ms)
12-05 09:38:42.017  6961  6977 W BANC    : bouton Supprimer introuvable
12-05 09:38:45.017  6961  6977 I BANC    : ETAPE suppression : Supprimer : figeage max 1 ms (duree 3067 ms)
12-05 09:38:45.041  6961  6977 I BANC    : SUPPRESSION textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer | 9:38
12-05 09:38:45.046  6961  6977 W BANC    : confirmation introuvable
12-05 09:38:53.046  6961  6977 I BANC    : ETAPE suppression : confirmer : figeage max 1 ms (duree 8005 ms)
12-05 09:38:58.140  6961  6977 I BANC    : BLOCAGE enregistrement initial : 5094 ms (fini=true)
12-05 09:38:59.140  6961  6977 I BANC    : ETAPE apres suppression : enregistrement : figeage max 1 ms (duree 6094 ms)
12-05 09:39:00.645  6961  6977 I BANC    : ETAPE Saisie : menu : figeage max 1 ms (duree 1504 ms)
12-05 09:39:00.652  6961  6977 I BANC    : SAISIE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer | 9:39
12-05 09:39:00.656  6961  6977 W BANC    : M · Mariage introuvable
12-05 09:39:02.157  6961  6977 I BANC    : ETAPE Saisie : acte de mariage : figeage max 1 ms (duree 1504 ms)
12-05 09:39:02.164  6961  6977 I BANC    : ACTE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer | 9:39
12-05 09:39:03.168  6961  6977 I BANC    : ETAPE acte : defilement : figeage max 2 ms (duree 1003 ms)
12-05 09:39:05.713  6961  6977 I BANC    : ETAPE retour du formulaire : figeage max 31 ms (duree 2545 ms)
12-05 09:39:07.314  6961  6977 I BANC    : ETAPE Saisie : retour au menu : figeage max 94 ms (duree 1601 ms)
12-05 09:39:07.322  6961  6977 W BANC    : Source introuvable
12-05 09:39:08.822  6961  6977 I BANC    : ETAPE Saisie : Source : figeage max 1 ms (duree 1508 ms)
12-05 09:39:08.841  6961  6977 I BANC    : SAISIE-SOURCE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie | 9:39
12-05 09:39:10.405  6961  6977 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 15 ms (duree 1564 ms)
12-05 09:39:10.410  6961  6977 W BANC    : Personne complete introuvable
12-05 09:39:11.911  6961  6977 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1505 ms)
12-05 09:39:11.919  6961  6977 I BANC    : PERSONNE-COMPLETE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie | 9:39
12-05 09:39:13.464  6961  6977 I BANC    : ETAPE Sources : menu : figeage max 35 ms (duree 1545 ms)
12-05 09:39:13.469  6961  6977 W BANC    : Nouvelle introuvable
12-05 09:39:14.969  6961  6977 I BANC    : ETAPE Sources : Nouvelle : figeage max 1 ms (duree 1505 ms)
12-05 09:39:14.978  6961  6977 I BANC    : SOURCE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Carnet de sources | Rechercher | Nouvelle | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 9:39
12-05 09:39:20.083  6961  6977 I BANC    : BLOCAGE enregistrement initial : 5105 ms (fini=true)
12-05 09:39:20.728  6961  6977 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-05 09:39:20.753  6961  6977 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-05 09:39:32.001  6961  6977 I BANC    : DONNEES 5000 personnes ecrites
12-05 09:39:32.001  6961  6977 I BANC    : INVENTAIRE[apres preparation test 2] personnes.bin 8647872o t--1796463170s
12-05 09:39:42.643  6961  6977 I BANC    : ETAPE demarrage et deverrouillage : figeage max 692 ms (duree 10480 ms)
12-05 09:39:44.081  6961  6977 I BANC    : BLOCAGE enregistrement initial : 1438 ms (fini=true)
12-05 09:39:45.082  6961  6977 I BANC    : ETAPE fin du chargement : figeage max 68 ms (duree 2438 ms)
12-05 09:39:46.135  6961  6977 I BANC    : ETAPE donnees illisibles : restaurer si present : figeage max 63 ms (duree 1053 ms)
12-05 09:39:46.135  6961  6977 I BANC    : BILAN etape de recuperation exclue : donnees illisibles : restaurer si present = 63 ms
12-05 09:39:47.693  6961  6977 I BANC    : ETAPE Saisie : onglet : figeage max 101 ms (duree 1557 ms)
12-05 09:39:47.710  6961  6977 I BANC    : SAISIE-V0176 textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Synthèse | Recherches | Stat. | Actualiser le diagnostic | Recherches en cours : 0 | Aucune personne pour le moment. | À corriger : 9 saisie(s) d'ancienne version | PETIT Françoise : lieu non conforme | Saint-Pétersbourg, Russie | → Saint-Pétersbourg, Brussieu, 69031, Rhône | Corriger | Fiche | PETIT François : lieu non conforme | GUERIN Louise : lieu non conforme | FRANCOIS Alfred : lieu non conforme | FRANCOIS Claire : lieu non conforme | LEGRAND Jacques : lieu non conforme | DUPONT Marie : lieu non conforme | NICOLAS René : lieu non conforme | ROBERT Auguste : lieu non conforme | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 9:39
12-05 09:39:49.263  6961  6977 I BANC    : ETAPE acte rapide : ouvrir le dialogue : figeage max 173 ms (duree 1553 ms)
12-05 09:39:51.371  6961  6977 I BANC    : ETAPE acte rapide : recherche de la personne : figeage max 2 ms (duree 2108 ms)
12-05 09:39:51.388  6961  6977 I BANC    : CANDIDAT : MARTINEZ Paul – N. 14/12/1858 – D. 30/10/1919
12-05 09:39:52.949  6961  6977 I BANC    : ETAPE acte rapide : choisir un candidat : figeage max 48 ms (duree 1577 ms)
12-05 09:39:53.463  6961  6977 I BANC    : ETAPE acte rapide : date : figeage max 17 ms (duree 514 ms)
12-05 09:40:07.300  6961  6977 I BANC    : ANNULATION-ENREGISTREMENT ok=false message=
12-05 09:40:12.307  6961  6977 I BANC    : BLOCAGE enregistrement initial : 5007 ms (fini=true)
12-05 09:40:38.064  6961  6977 I BANC    : ACTE-RAPIDE-VERIFIE-DANS-FICHE
12-05 09:40:38.564  6961  6977 I BANC    : ETAPE acte rapide : enregistrer : figeage max 361 ms (duree 45101 ms)
12-05 09:40:43.607  6961  6977 I BANC    : BLOCAGE enregistrement initial : 5035 ms (fini=true)
12-05 09:40:44.222  6961  6977 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-05 09:40:55.604  6961  6977 I BANC    : DONNEES 5000 personnes ecrites
12-05 09:41:06.156  6961  6977 I BANC    : ETAPE demarrage et deverrouillage : figeage max 706 ms (duree 10447 ms)
12-05 09:41:11.216  6961  6977 I BANC    : BLOCAGE enregistrement initial : 5059 ms (fini=true)
12-05 09:41:12.216  6961  6977 I BANC    : ETAPE fin du chargement : figeage max 23 ms (duree 6059 ms)
12-05 09:41:12.220  6961  6977 W BANC    : onglet introuvable : Personnes
12-05 09:41:13.720  6961  6977 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-05 09:41:13.723  6961  6977 W BANC    : onglet introuvable : Journal
12-05 09:41:15.223  6961  6977 I BANC    : ETAPE onglet Journal : figeage max 1 ms (duree 1503 ms)
12-05 09:41:15.227  6961  6977 W BANC    : onglet introuvable : Arbre
12-05 09:41:16.727  6961  6977 I BANC    : ETAPE onglet Arbre : figeage max 1 ms (duree 1504 ms)
12-05 09:41:16.731  6961  6977 W BANC    : onglet introuvable : Outils
12-05 09:41:18.231  6961  6977 I BANC    : ETAPE onglet Outils : figeage max 1 ms (duree 1503 ms)
12-05 09:41:18.234  6961  6977 W BANC    : onglet introuvable : Sources
12-05 09:41:19.734  6961  6977 I BANC    : ETAPE onglet Sources : figeage max 1 ms (duree 1504 ms)
12-05 09:41:20.036  6961  6977 W BANC    : onglet introuvable : Saisie
12-05 09:41:21.536  6961  6977 I BANC    : ETAPE onglet Saisie : figeage max 0 ms (duree 1801 ms)
12-05 09:41:21.539  6961  6977 W BANC    : onglet introuvable : Personnes
12-05 09:41:23.039  6961  6977 I BANC    : ETAPE onglet Personnes : figeage max 0 ms (duree 1503 ms)
12-05 09:41:23.846  6961  6977 W BANC    : liste introuvable
12-05 09:41:24.846  6961  6977 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1806 ms)
12-05 09:41:26.474  6961  6977 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1627 ms)
12-05 09:41:29.006  6961  6977 I BANC    : ETAPE retour : figeage max 1 ms (duree 2532 ms)
12-05 09:41:30.812  6961  6977 I BANC    : ETAPE Journal : defilement : figeage max 0 ms (duree 1806 ms)
12-05 09:41:34.040  6961  6977 I BANC    : ETAPE rotation paysage : figeage max 533 ms (duree 3227 ms)
12-05 09:41:35.560  6961  6977 I BANC    : ETAPE onglet Personnes en paysage : figeage max 1 ms (duree 1520 ms)
12-05 09:41:40.296  6961  6977 I BANC    : ETAPE retour portrait : figeage max 756 ms (duree 4735 ms)
12-05 09:41:41.796  6961  6977 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1501 ms)
12-05 09:42:12.487  6961  6977 W BANC    : ecran PIN introuvable
12-05 09:42:14.487  6961  6977 I BANC    : ETAPE saisie du code PIN : figeage max 2 ms (duree 32691 ms)
12-05 09:42:19.556  6961  6977 I BANC    : BLOCAGE enregistrement initial : 5068 ms (fini=true)
12-05 09:42:20.556  6961  6977 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6068 ms)
12-05 09:42:25.629  6961  6977 I BANC    : BLOCAGE enregistrement initial : 5074 ms (fini=true)
12-05 09:42:26.630  6961  6977 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-05T09:42:27" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="366.453" timestamp="2026-12-05T09:42:27" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="180.598" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="83.442">
      <failure>java.lang.AssertionError: puce N · Naissance introuvable
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$9(BancGrosFichierTest.kt:517)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda19.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:67)
	at com.plime.geneapoche.BancGrosFichierTest.etape$default(BancGrosFichierTest.kt:64)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:516)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="102.413" />
  </testsuite>
</testsuites>

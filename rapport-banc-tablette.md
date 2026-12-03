# Rapport banc tablette
Thu Dec  3 22:02:00 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    470 Dec  3 21:51 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  18258 Dec  3 22:01 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  21932 Dec  3 22:01 /tmp/banc.log
-rw-r--r-- 1 runner runner  13568 Dec  3 21:51 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16549 Dec  3 21:51 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 153014 Dec  3 22:01 /tmp/kotlin-daemon.2026-12-03.21-52-24-786.00.log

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


BUILD FAILED in 9m 59s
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
INFO         | Activated packet streamer for bluetooth emulation
INFO         | Successfully initialized netsim WiFi
INFO         | Setting display: 0 configuration to: 2560x1800, dpi: 320x320 
INFO         | setDisplayActiveConfig: id:0, 2560x1800
INFO         | emulatorSetupEnvironment: Environment scene is not required
USER_INFO    | Emulator is performing a full startup. This may take upto two minutes, or more.
WARNING      | Failed to process .ini file /home/runner/.android/emu-update-last-check.ini for reading.
WARNING      | Failed to process .ini file /home/runner/.android/emu-update-last-check.ini for reading.
INFO         | Boot completed in 36339 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.

== logcat BANC
--------- beginning of main
12-03 21:53:51.335  7115  7130 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-03 21:53:58.908  7115  7130 I BANC    : DONNEES 5000 personnes ecrites
12-03 21:54:10.080  7115  7130 I BANC    : ETAPE demarrage et deverrouillage : figeage max 822 ms (duree 10943 ms)
12-03 21:54:12.705  7115  7130 I BANC    : BLOCAGE enregistrement initial : 2624 ms (fini=true)
12-03 21:54:13.705  7115  7130 I BANC    : ETAPE fin du chargement : figeage max 126 ms (duree 3625 ms)
12-03 21:54:15.284  7115  7130 I BANC    : ETAPE onglet Personnes : figeage max 159 ms (duree 1578 ms)
12-03 21:54:16.847  7115  7130 I BANC    : ETAPE recherche : clic dans le champ : figeage max 77 ms (duree 1563 ms)
12-03 21:54:18.603  7115  7130 I BANC    : ETAPE recherche : taper un nom : figeage max 165 ms (duree 1755 ms)
12-03 21:54:20.110  7115  7130 I BANC    : ETAPE recherche : effacer : figeage max 88 ms (duree 1508 ms)
12-03 21:54:22.272  7115  7130 I BANC    : ETAPE recherche : clavier : figeage max 57 ms (duree 2162 ms)
12-03 21:54:23.801  7115  7130 I BANC    : ETAPE recherche : taper un lieu : figeage max 20 ms (duree 1529 ms)
12-03 21:54:25.306  7115  7130 I BANC    : ETAPE recherche : effacer le lieu : figeage max 24 ms (duree 1505 ms)
12-03 21:54:26.908  7115  7130 I BANC    : ETAPE recherche : clavier 2 : figeage max 1 ms (duree 1601 ms)
12-03 21:54:28.514  7115  7130 I BANC    : ETAPE Journal : figeage max 88 ms (duree 1606 ms)
12-03 21:54:30.084  7115  7130 I BANC    : ETAPE Journal : Stat. : figeage max 238 ms (duree 1569 ms)
12-03 21:54:31.651  7115  7130 I BANC    : ETAPE Journal : Synthèse : figeage max 52 ms (duree 1567 ms)
12-03 21:54:33.212  7115  7130 I BANC    : ETAPE Journal : Recherches : figeage max 77 ms (duree 1562 ms)
12-03 21:54:33.224  7115  7130 W BANC    : puce introuvable : Priorités
12-03 21:54:34.724  7115  7130 I BANC    : ETAPE Journal : Priorités : figeage max 0 ms (duree 1512 ms)
12-03 21:54:36.326  7115  7130 I BANC    : ETAPE Journal : Manques : figeage max 184 ms (duree 1601 ms)
12-03 21:54:37.902  7115  7130 I BANC    : ETAPE Journal : Toutes : figeage max 92 ms (duree 1576 ms)
12-03 21:54:39.489  7115  7130 I BANC    : ETAPE Journal : puce Taches : figeage max 354 ms (duree 1587 ms)
12-03 21:54:41.036  7115  7130 I BANC    : ETAPE taches minutees : 5 min : figeage max 49 ms (duree 1548 ms)
12-03 21:54:42.595  7115  7130 I BANC    : ETAPE taches minutees : 10 min : figeage max 58 ms (duree 1559 ms)
12-03 21:54:44.145  7115  7130 I BANC    : ETAPE taches minutees : 20 min : figeage max 24 ms (duree 1550 ms)
12-03 21:54:45.704  7115  7130 I BANC    : ETAPE taches minutees : 30 min : figeage max 32 ms (duree 1558 ms)
12-03 21:54:47.275  7115  7130 I BANC    : ETAPE taches minutees : 60 min : figeage max 49 ms (duree 1572 ms)
12-03 21:54:48.838  7115  7130 I BANC    : ETAPE taches minutees : 10 min : figeage max 44 ms (duree 1563 ms)
12-03 21:55:05.203  7115  7130 I BANC    : ETAPE taches : defilement : figeage max 64 ms (duree 16365 ms)
12-03 21:55:06.798  7115  7130 I BANC    : ETAPE retour a Personnes : figeage max 113 ms (duree 1594 ms)
12-03 21:55:08.431  7115  7130 I BANC    : ETAPE ouvrir une fiche : figeage max 67 ms (duree 1633 ms)
12-03 21:55:08.467  7115  7130 I BANC    : FICHE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | · | 1 | LEGRAND Georges | 1975 | Fiche | ▾ | 2 | ROUSSEAU Pierre | 1943 · 1 enfant | ⚭ Épouse : ROUSSEL Élisabeth (3) | Enfants (1) | ▸ | 3 | ROUSSEL Élisabeth | 1947 · 1 enfant | 4 | ROUSSEL Georges | 1914 – 1998 · 1 enfant | 5 | ANDRE Suzanne | 1913 – 2000 · 1 enfant | 6 | ROBERT Auguste | 1919 – 1982 · 2 enfants | 7 | GARCIA Madeleine | 1913 – 1989 · 2 enfants | BERNARD Émile | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 9:55
12-03 21:55:18.599  7115  7130 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 99 ms (duree 10133 ms)
12-03 21:55:27.400  7115  7130 W BANC    : bouton Ajouter un enfant introuvable
12-03 21:55:28.900  7115  7130 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 89 ms (duree 10300 ms)
12-03 21:55:28.904  7115  7130 W BANC    : Saisir un enfant introuvable
12-03 21:55:30.404  7115  7130 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 1 ms (duree 1504 ms)
12-03 21:55:30.411  7115  7130 I BANC    : champs de saisie : 1
12-03 21:55:30.423  7115  7130 W BANC    : Enregistrer introuvable : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | ▸ | 45 | FRANCOIS Henriette | 1829 – 1909 · 1 enfant | Fiche | 46 | ANDRE Marcel | 1826 – 1888 · 1 enfant | 47 | ROUSSEL Pauline | 1828 – 1894 · 1 enfant | 48 | MERCIER Auguste | 1828 – 1921 · 2 enfants | 50 | BERNARD André | 1833 – 1909 · 1 enfant | 51 | GIRARD Suzanne | 1829 – 1895 · 1 enfant | 52 | MARTIN Louis | 1830 – 1887 · 1 enfant | 53 | VINCENT Odette | 1834 – 1915 · 1 enfant | 54 | FOURNIER François | 1828 – 1867 · 1 enfant | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 9:55
12-03 21:55:34.423  7115  7130 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 1 ms (duree 4020 ms)
12-03 21:55:35.927  7115  7130 I BANC    : ETAPE fiche : onglet Biographie : figeage max 0 ms (duree 1503 ms)
12-03 21:55:44.312  7115  7130 W BANC    : bouton Ajouter un evenement introuvable
12-03 21:55:45.812  7115  7130 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 100 ms (duree 9885 ms)
12-03 21:55:45.822  7115  7130 I BANC    : EVENEMENT textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | ▸ | 63 | NICOLAS Claire | 1830 – 1895 · 1 enfant | Fiche | 64 | DURAND Marcel | 1802 – 1851 · 1 enfant | 65 | MERCIER Henriette | 1803 – 1863 · 1 enfant | 66 | ANDRE Marcel | 67 | VINCENT Marguerite | 1801 – 1854 · 1 enfant | 68 | BERTRAND Alfred | 1805 – 1853 · 1 enfant | 69 | NICOLAS Anne | 1801 – 1858 · 1 enfant | 70 | PERRIN François | 1805 – 1863 · 1 enfant | 71 | FAURE Marie | 1802 – 1879 · 1 enfant | 72 | PETIT Marcel | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 9:55
12-03 21:55:45.831  7115  7130 W BANC    : puce Mariage introuvable
12-03 21:55:47.331  7115  7130 I BANC    : ETAPE evenement : Mariage : figeage max 1 ms (duree 1508 ms)
12-03 21:55:55.754  7115  7130 W BANC    : Enregistrer introuvable
12-03 21:55:59.754  7115  7130 I BANC    : ETAPE evenement : Enregistrer : figeage max 126 ms (duree 12423 ms)
12-03 21:56:01.512  7115  7130 I BANC    : ETAPE retour : figeage max 247 ms (duree 1758 ms)
12-03 21:56:01.516  7115  7130 W BANC    : ETAPE fiche : onglet Fiche : exception androidx.test.uiautomator.StaleObjectException
12-03 21:56:03.016  7115  7130 I BANC    : ETAPE fiche : onglet Fiche : figeage max 1 ms (duree 1504 ms)
12-03 21:56:05.066  7115  7130 I BANC    : IDENTITE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:56
12-03 21:56:07.067  7115  7130 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 140 ms (duree 4051 ms)
12-03 21:56:07.098  7115  7130 W BANC    : bouton Supprimer introuvable
12-03 21:56:10.099  7115  7130 I BANC    : ETAPE suppression : Supprimer : figeage max 1 ms (duree 3031 ms)
12-03 21:56:10.112  7115  7130 I BANC    : SUPPRESSION textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer | 9:56
12-03 21:56:10.115  7115  7130 W BANC    : confirmation introuvable
12-03 21:56:18.115  7115  7130 I BANC    : ETAPE suppression : confirmer : figeage max 1 ms (duree 8003 ms)
12-03 21:56:23.187  7115  7130 I BANC    : BLOCAGE enregistrement initial : 5071 ms (fini=true)
12-03 21:56:24.187  7115  7130 I BANC    : ETAPE apres suppression : enregistrement : figeage max 1 ms (duree 6071 ms)
12-03 21:56:25.690  7115  7130 I BANC    : ETAPE Saisie : menu : figeage max 1 ms (duree 1502 ms)
12-03 21:56:25.697  7115  7130 I BANC    : SAISIE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer | 9:56
12-03 21:56:25.701  7115  7130 W BANC    : M · Mariage introuvable
12-03 21:56:27.201  7115  7130 I BANC    : ETAPE Saisie : acte de mariage : figeage max 1 ms (duree 1504 ms)
12-03 21:56:27.206  7115  7130 I BANC    : ACTE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer | 9:56
12-03 21:56:28.208  7115  7130 I BANC    : ETAPE acte : defilement : figeage max 1 ms (duree 1002 ms)
12-03 21:56:30.754  7115  7130 I BANC    : ETAPE retour du formulaire : figeage max 21 ms (duree 2545 ms)
12-03 21:56:32.298  7115  7130 I BANC    : ETAPE Saisie : retour au menu : figeage max 25 ms (duree 1544 ms)
12-03 21:56:32.305  7115  7130 W BANC    : Source introuvable
12-03 21:56:33.805  7115  7130 I BANC    : ETAPE Saisie : Source : figeage max 0 ms (duree 1506 ms)
12-03 21:56:33.812  7115  7130 I BANC    : SAISIE-SOURCE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie | 9:56
12-03 21:56:35.366  7115  7130 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 9 ms (duree 1554 ms)
12-03 21:56:35.369  7115  7130 W BANC    : Personne complete introuvable
12-03 21:56:36.869  7115  7130 I BANC    : ETAPE Saisie : Personne complete : figeage max 0 ms (duree 1504 ms)
12-03 21:56:36.875  7115  7130 I BANC    : PERSONNE-COMPLETE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie | 9:56
12-03 21:56:38.429  7115  7130 I BANC    : ETAPE Sources : menu : figeage max 19 ms (duree 1554 ms)
12-03 21:56:38.432  7115  7130 W BANC    : Nouvelle introuvable
12-03 21:56:39.932  7115  7130 I BANC    : ETAPE Sources : Nouvelle : figeage max 0 ms (duree 1503 ms)
12-03 21:56:39.939  7115  7130 I BANC    : SOURCE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Carnet de sources | Rechercher | Nouvelle | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie | 9:56
12-03 21:56:44.965  7115  7130 I BANC    : BLOCAGE enregistrement initial : 5025 ms (fini=true)
12-03 21:56:45.279  7115  7130 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-03 21:56:45.282  7115  7130 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-03 21:56:54.596  7115  7130 I BANC    : DONNEES 5000 personnes ecrites
12-03 21:57:04.137  7115  7130 I BANC    : ETAPE demarrage et deverrouillage : figeage max 606 ms (duree 9460 ms)
12-03 21:57:09.171  7115  7130 I BANC    : BLOCAGE enregistrement initial : 5033 ms (fini=true)
12-03 21:57:10.171  7115  7130 I BANC    : ETAPE fin du chargement : figeage max 13 ms (duree 6033 ms)
12-03 21:57:10.173  7115  7130 I BANC    : DONNEES-ILLISIBLES : restauration de la copie .bak
12-03 21:57:11.438  7115  7130 W BANC    : RESTAUR-ATTENTE 0 textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Données illisibles | Fermer | Restaurer la copie .bak | 9:57
12-03 21:57:26.458  7115  7130 W BANC    : RESTAUR-ATTENTE 3 textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Données illisibles | Fermer | Restaurer la copie .bak | 9:57
12-03 21:57:41.477  7115  7130 W BANC    : RESTAUR-ATTENTE 6 textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Données illisibles | Fermer | Restaurer la copie .bak | 9:57
12-03 21:57:56.499  7115  7130 W BANC    : RESTAUR-ATTENTE 9 textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Données illisibles | Fermer | Restaurer la copie .bak | 9:57
12-03 21:58:11.522  7115  7130 W BANC    : RESTAUR-ATTENTE 12 textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Données illisibles | Fermer | Restaurer la copie .bak | 9:58
12-03 21:58:26.546  7115  7130 W BANC    : RESTAUR-ATTENTE 15 textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Données illisibles | Fermer | Restaurer la copie .bak | 9:58
12-03 21:58:41.565  7115  7130 W BANC    : RESTAUR-ATTENTE 18 textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Données illisibles | Fermer | Restaurer la copie .bak | 9:58
12-03 21:58:56.597  7115  7130 W BANC    : RESTAUR-ATTENTE 21 textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Données illisibles | Fermer | Restaurer la copie .bak | 9:58
12-03 21:59:11.624  7115  7130 W BANC    : RESTAUR-ATTENTE 24 textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Données illisibles | Fermer | Restaurer la copie .bak | 9:59
12-03 21:59:26.644  7115  7130 W BANC    : RESTAUR-ATTENTE 27 textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Données illisibles | Fermer | Restaurer la copie .bak | 9:59
12-03 21:59:41.664  7115  7130 W BANC    : RESTAUR-ATTENTE 30 textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Données illisibles | Fermer | Restaurer la copie .bak | 9:59
12-03 21:59:56.687  7115  7130 W BANC    : RESTAUR-ATTENTE 33 textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Données illisibles | Fermer | Restaurer la copie .bak | 9:59
12-03 22:00:11.710  7115  7130 W BANC    : RESTAURATION-KO textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | Données illisibles | Fermer | Restaurer la copie .bak | 10:00
12-03 22:00:16.713  7115  7130 I BANC    : BLOCAGE enregistrement initial : 5003 ms (fini=true)
12-03 22:00:17.379  7115  7130 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-03 22:00:26.107  7115  7130 I BANC    : DONNEES 5000 personnes ecrites
12-03 22:00:36.068  7115  7130 I BANC    : ETAPE demarrage et deverrouillage : figeage max 442 ms (duree 9867 ms)
12-03 22:00:41.122  7115  7130 I BANC    : BLOCAGE enregistrement initial : 5054 ms (fini=true)
12-03 22:00:42.123  7115  7130 I BANC    : ETAPE fin du chargement : figeage max 10 ms (duree 6054 ms)
12-03 22:00:42.125  7115  7130 W BANC    : onglet introuvable : Personnes
12-03 22:00:43.626  7115  7130 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-03 22:00:43.629  7115  7130 W BANC    : onglet introuvable : Journal
12-03 22:00:45.129  7115  7130 I BANC    : ETAPE onglet Journal : figeage max 1 ms (duree 1503 ms)
12-03 22:00:45.132  7115  7130 W BANC    : onglet introuvable : Arbre
12-03 22:00:46.632  7115  7130 I BANC    : ETAPE onglet Arbre : figeage max 0 ms (duree 1503 ms)
12-03 22:00:46.634  7115  7130 W BANC    : onglet introuvable : Outils
12-03 22:00:48.134  7115  7130 I BANC    : ETAPE onglet Outils : figeage max 1 ms (duree 1502 ms)
12-03 22:00:48.137  7115  7130 W BANC    : onglet introuvable : Sources
12-03 22:00:49.637  7115  7130 I BANC    : ETAPE onglet Sources : figeage max 1 ms (duree 1502 ms)
12-03 22:00:49.640  7115  7130 W BANC    : onglet introuvable : Saisie
12-03 22:00:51.140  7115  7130 I BANC    : ETAPE onglet Saisie : figeage max 0 ms (duree 1502 ms)
12-03 22:00:51.143  7115  7130 W BANC    : onglet introuvable : Personnes
12-03 22:00:52.644  7115  7130 I BANC    : ETAPE onglet Personnes : figeage max 0 ms (duree 1504 ms)
12-03 22:00:53.450  7115  7130 W BANC    : liste introuvable
12-03 22:00:54.450  7115  7130 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1806 ms)
12-03 22:00:56.070  7115  7130 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1621 ms)
12-03 22:00:58.605  7115  7130 I BANC    : ETAPE retour : figeage max 1 ms (duree 2534 ms)
12-03 22:01:00.411  7115  7130 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1806 ms)
12-03 22:01:04.972  7115  7130 I BANC    : ETAPE rotation paysage : figeage max 596 ms (duree 4561 ms)
12-03 22:01:06.496  7115  7130 I BANC    : ETAPE onglet Personnes en paysage : figeage max 1 ms (duree 1524 ms)
12-03 22:01:09.604  7115  7130 I BANC    : ETAPE retour portrait : figeage max 330 ms (duree 3108 ms)
12-03 22:01:11.105  7115  7130 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1501 ms)
12-03 22:01:41.727  7115  7130 W BANC    : ecran PIN introuvable
12-03 22:01:43.727  7115  7130 I BANC    : ETAPE saisie du code PIN : figeage max 5 ms (duree 32621 ms)
12-03 22:01:48.813  7115  7130 I BANC    : BLOCAGE enregistrement initial : 5087 ms (fini=true)
12-03 22:01:49.813  7115  7130 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6087 ms)
12-03 22:01:54.832  7115  7130 I BANC    : BLOCAGE enregistrement initial : 5019 ms (fini=true)
12-03 22:01:55.536  7115  7130 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-03T22:01:55" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="484.256" timestamp="2026-12-03T22:01:55" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="173.980" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="212.086">
      <failure>java.lang.AssertionError: retour a l'ecran d'accueil apres restauration impossible
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$2(BancGrosFichierTest.kt:393)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda13.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:66)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:374)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="98.190" />
  </testsuite>
</testsuites>

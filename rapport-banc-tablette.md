# Rapport banc tablette
Sat Dec  5 21:42:29 UTC 2026

== etat de /tmp
-rw-r----- 1 runner runner    468 Dec  5 21:33 /tmp/adb.1001.log
-rw-r--r-- 1 runner runner  20197 Dec  5 21:42 /tmp/banc-logcat.txt
-rw-r--r-- 1 runner runner  21932 Dec  5 21:42 /tmp/banc.log
-rw-r--r-- 1 runner runner  13901 Dec  5 21:39 /tmp/emulateur.log
-rw-r--r-- 1 runner runner  16549 Dec  5 21:33 /tmp/etape-emulateur.log
-rw-r--r-- 1 runner runner 153020 Dec  5 21:42 /tmp/kotlin-daemon.2026-12-05.21-33-58-316.00.log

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
INFO         | Boot completed in 42861 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.
ERROR        | Failed to find ColorBuffer: 213
ERROR        | Failed to bind to texture: invalid color buffer.
ERROR        | Failed to find ColorBuffer: 281
ERROR        | Failed to bind to texture: invalid color buffer.
ERROR        | Failed to find ColorBuffer: 285
ERROR        | Failed to bind to texture: invalid color buffer.

== logcat BANC
--------- beginning of main
12-05 21:35:47.473  6263  6278 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-05 21:35:56.917  6263  6278 I BANC    : DONNEES 5000 personnes ecrites
12-05 21:36:09.567  6263  6278 I BANC    : ETAPE demarrage et deverrouillage : figeage max 1133 ms (duree 12449 ms)
12-05 21:36:13.313  6263  6278 I BANC    : BLOCAGE enregistrement initial : 3747 ms (fini=true)
12-05 21:36:14.314  6263  6278 I BANC    : ETAPE fin du chargement : figeage max 190 ms (duree 4747 ms)
12-05 21:36:15.877  6263  6278 I BANC    : ETAPE onglet Personnes : figeage max 194 ms (duree 1563 ms)
12-05 21:36:17.459  6263  6278 I BANC    : ETAPE recherche : clic dans le champ : figeage max 57 ms (duree 1581 ms)
12-05 21:36:19.734  6263  6278 I BANC    : ETAPE recherche : taper un nom : figeage max 179 ms (duree 2271 ms)
12-05 21:36:21.849  6263  6278 I BANC    : ETAPE recherche : effacer : figeage max 152 ms (duree 2116 ms)
12-05 21:36:24.070  6263  6278 I BANC    : ETAPE recherche : clavier : figeage max 39 ms (duree 2220 ms)
12-05 21:36:25.603  6263  6278 I BANC    : ETAPE recherche : taper un lieu : figeage max 12 ms (duree 1534 ms)
12-05 21:36:27.116  6263  6278 I BANC    : ETAPE recherche : effacer le lieu : figeage max 83 ms (duree 1512 ms)
12-05 21:36:28.762  6263  6278 I BANC    : ETAPE recherche : clavier 2 : figeage max 1 ms (duree 1646 ms)
12-05 21:36:30.386  6263  6278 I BANC    : ETAPE Journal : figeage max 151 ms (duree 1624 ms)
12-05 21:36:30.448  6263  6278 W BANC    : puce introuvable : Stat.
12-05 21:36:31.948  6263  6278 I BANC    : ETAPE Journal : Stat. : figeage max 44 ms (duree 1561 ms)
12-05 21:36:33.565  6263  6278 I BANC    : ETAPE Journal : Synthèse : figeage max 14 ms (duree 1617 ms)
12-05 21:36:35.143  6263  6278 I BANC    : ETAPE Journal : Recherches : figeage max 115 ms (duree 1578 ms)
12-05 21:36:35.186  6263  6278 W BANC    : puce introuvable : Priorités
12-05 21:36:36.686  6263  6278 I BANC    : ETAPE Journal : Priorités : figeage max 1 ms (duree 1543 ms)
12-05 21:36:38.279  6263  6278 I BANC    : ETAPE Journal : Manques : figeage max 269 ms (duree 1592 ms)
12-05 21:36:39.866  6263  6278 I BANC    : ETAPE Journal : Toutes : figeage max 161 ms (duree 1587 ms)
12-05 21:36:41.461  6263  6278 I BANC    : ETAPE Journal : puce Taches : figeage max 434 ms (duree 1596 ms)
12-05 21:36:41.582  6263  6278 W BANC    : duree introuvable : 5 min : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:36 | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | Que faire en 10 minutes ce soir ? | 5 min | 10 min | 20 min | 30 min | 60 min | Toutes les tâches : 5484 | + Nouvelle tâche | Toutes (5484) | À faire (5484) | En cours (0) | En attente (0) | En retard (0) | 1 | Rechercher l'acte de mariage de LEGRAND Georges | LEGRAND Georges · À faire · priorité normale | Rechercher le conjoint de LEGRAND Georges | Rechercher les enfants de LEGRAND Georges | 6.2.1 | Rechercher l'acte de mariage de GARCIA Charles | GARCIA Charles · À faire · priorité normale | Rechercher le conjoint de GARCIA Charles | Rechercher les enfants de GARCIA Charles | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 21:36:43.082  6263  6278 I BANC    : ETAPE taches minutees : 5 min : figeage max 1 ms (duree 1621 ms)
12-05 21:36:44.707  6263  6278 I BANC    : ETAPE taches minutees : 10 min : figeage max 5 ms (duree 1625 ms)
12-05 21:36:46.279  6263  6278 I BANC    : ETAPE taches minutees : 20 min : figeage max 51 ms (duree 1571 ms)
12-05 21:36:47.820  6263  6278 I BANC    : ETAPE taches minutees : 30 min : figeage max 48 ms (duree 1541 ms)
12-05 21:36:49.391  6263  6278 I BANC    : ETAPE taches minutees : 60 min : figeage max 62 ms (duree 1570 ms)
12-05 21:36:50.960  6263  6278 I BANC    : ETAPE taches minutees : 10 min : figeage max 25 ms (duree 1570 ms)
12-05 21:37:07.512  6263  6278 I BANC    : ETAPE taches : defilement : figeage max 119 ms (duree 16552 ms)
12-05 21:37:09.055  6263  6278 I BANC    : ETAPE retour a Personnes : figeage max 78 ms (duree 1542 ms)
12-05 21:37:10.676  6263  6278 I BANC    : ETAPE ouvrir une fiche : figeage max 127 ms (duree 1622 ms)
12-05 21:37:10.693  6263  6278 I BANC    : FICHE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:37 | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | Que faire en 30 minutes ce soir ? | 5 min | 10 min | 20 min | 30 min | 60 min | Toutes les tâches : 5484 | + Nouvelle tâche | Toutes (5484) | À faire (5484) | En cours (0) | En attente (0) | En retard (0) | 1 | Rechercher l'acte de mariage de LEGRAND Georges | LEGRAND Georges · À faire · priorité normale | Rechercher le conjoint de LEGRAND Georges | Rechercher les enfants de LEGRAND Georges | 6.2.1 | Rechercher l'acte de mariage de GARCIA Charles | GARCIA Charles · À faire · priorité normale | Rechercher le conjoint de GARCIA Charles | Rechercher les enfants de GARCIA Charles | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 21:37:21.577  6263  6278 I BANC    : ETAPE fiche : deplier Enfant(s) : figeage max 157 ms (duree 10883 ms)
12-05 21:37:31.376  6263  6278 W BANC    : bouton Ajouter un enfant introuvable
12-05 21:37:32.876  6263  6278 I BANC    : ETAPE fiche : Ajouter un enfant : figeage max 140 ms (duree 11299 ms)
12-05 21:37:32.919  6263  6278 W BANC    : Saisir un enfant introuvable
12-05 21:37:34.420  6263  6278 I BANC    : ETAPE enfant : Saisir un enfant : figeage max 1 ms (duree 1544 ms)
12-05 21:37:34.423  6263  6278 I BANC    : champs de saisie : 1
12-05 21:37:34.446  6263  6278 W BANC    : Enregistrer introuvable : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:37 | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | ▸ | 45 | 1829 – 1909 · 1 enfant | Fiche | 46 | ANDRE Marcel | 1826 – 1888 · 1 enfant | 47 | ROUSSEL Pauline | 1828 – 1894 · 1 enfant | 48 | MERCIER Auguste | 1828 – 1921 · 2 enfants | 49 | ROBERT Marie | 1826 – 1900 · 2 enfants | 50 | BERNARD André | 1833 – 1909 · 1 enfant | 51 | GIRARD Suzanne | 1829 – 1895 · 1 enfant | 52 | MARTIN Louis | 1830 – 1887 · 1 enfant | 53 | VINCENT Odette | 1834 – 1915 · 1 enfant | 54 | FOURNIER François | 1828 – 1867 · 1 enfant | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 21:37:38.447  6263  6278 I BANC    : ETAPE enfant : remplir et enregistrer : figeage max 1 ms (duree 4027 ms)
12-05 21:37:39.952  6263  6278 I BANC    : ETAPE fiche : onglet Biographie : figeage max 1 ms (duree 1505 ms)
12-05 21:37:49.174  6263  6278 W BANC    : bouton Ajouter un evenement introuvable
12-05 21:37:50.674  6263  6278 I BANC    : ETAPE fiche : Ajouter un evenement : figeage max 124 ms (duree 10722 ms)
12-05 21:37:50.690  6263  6278 I BANC    : EVENEMENT textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:37 | Rechercher un nom ou un lieu | Aboville (1023) | A–Z (5000) | Autres (1288) | ▸ | 63 | NICOLAS Claire | 1830 – 1895 · 1 enfant | Fiche | 64 | DURAND Marcel | 1802 – 1851 · 1 enfant | 65 | MERCIER Henriette | 1803 – 1863 · 1 enfant | 66 | ANDRE Marcel | 67 | VINCENT Marguerite | 1801 – 1854 · 1 enfant | 68 | BERTRAND Alfred | 1805 – 1853 · 1 enfant | 69 | NICOLAS Anne | 1801 – 1858 · 1 enfant | 70 | PERRIN François | 1805 – 1863 · 1 enfant | 71 | FAURE Marie | 1802 – 1879 · 1 enfant | 72 | PETIT Marcel | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 21:37:50.704  6263  6278 W BANC    : puce Mariage introuvable
12-05 21:37:52.204  6263  6278 I BANC    : ETAPE evenement : Mariage : figeage max 1 ms (duree 1515 ms)
12-05 21:38:01.058  6263  6278 W BANC    : Enregistrer introuvable
12-05 21:38:05.058  6263  6278 I BANC    : ETAPE evenement : Enregistrer : figeage max 125 ms (duree 12853 ms)
12-05 21:38:07.632  6263  6278 I BANC    : ETAPE retour : figeage max 390 ms (duree 2574 ms)
12-05 21:38:07.639  6263  6278 W BANC    : ETAPE fiche : onglet Fiche : exception androidx.test.uiautomator.StaleObjectException
12-05 21:38:09.139  6263  6278 I BANC    : ETAPE fiche : onglet Fiche : figeage max 1 ms (duree 1506 ms)
12-05 21:38:11.318  6263  6278 I BANC    : IDENTITE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:38 | Synthèse | Recherches | Stat. | Toutes | Priorités | Tâches | Manques | Que faire en 10 minutes ce soir ? | 5 min | 10 min | Toutes les tâches : 5484
12-05 21:38:13.318  6263  6278 I BANC    : ETAPE fiche : appui long sur l'identite : figeage max 160 ms (duree 4179 ms)
12-05 21:38:13.403  6263  6278 W BANC    : bouton Supprimer introuvable
12-05 21:38:16.403  6263  6278 I BANC    : ETAPE suppression : Supprimer : figeage max 4 ms (duree 3085 ms)
12-05 21:38:16.426  6263  6278 I BANC    : SUPPRESSION textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:38 | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer
12-05 21:38:16.429  6263  6278 W BANC    : confirmation introuvable
12-05 21:38:24.430  6263  6278 I BANC    : ETAPE suppression : confirmer : figeage max 1 ms (duree 8003 ms)
12-05 21:38:29.449  6263  6278 I BANC    : BLOCAGE enregistrement initial : 5019 ms (fini=true)
12-05 21:38:30.449  6263  6278 I BANC    : ETAPE apres suppression : enregistrement : figeage max 2 ms (duree 6019 ms)
12-05 21:38:31.954  6263  6278 I BANC    : ETAPE Saisie : menu : figeage max 1 ms (duree 1504 ms)
12-05 21:38:31.962  6263  6278 I BANC    : SAISIE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:38 | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer
12-05 21:38:31.966  6263  6278 W BANC    : M · Mariage introuvable
12-05 21:38:33.466  6263  6278 I BANC    : ETAPE Saisie : acte de mariage : figeage max 1 ms (duree 1504 ms)
12-05 21:38:33.475  6263  6278 I BANC    : ACTE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:38 | Rechercher l'acte de mariage de LEGRAND Georges | Statut | À faire | En cours | En attente | Priorité | Haute | Normale | Basse | Durée estimée | ? | 5 min | 10 min | 20 min | 30 min | 60 min | Échéance (jj/mm/aaaa) | Ouvrir la fiche | Faire la recherche | Annuler | Enregistrer
12-05 21:38:34.478  6263  6278 I BANC    : ETAPE acte : defilement : figeage max 1 ms (duree 1003 ms)
12-05 21:38:37.041  6263  6278 I BANC    : ETAPE retour du formulaire : figeage max 70 ms (duree 2563 ms)
12-05 21:38:38.653  6263  6278 I BANC    : ETAPE Saisie : retour au menu : figeage max 71 ms (duree 1611 ms)
12-05 21:38:38.665  6263  6278 W BANC    : Source introuvable
12-05 21:38:40.165  6263  6278 I BANC    : ETAPE Saisie : Source : figeage max 1 ms (duree 1512 ms)
12-05 21:38:40.175  6263  6278 I BANC    : SAISIE-SOURCE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:38 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 21:38:41.726  6263  6278 I BANC    : ETAPE Saisie : retour au menu 2 : figeage max 18 ms (duree 1550 ms)
12-05 21:38:41.732  6263  6278 W BANC    : Personne complete introuvable
12-05 21:38:43.232  6263  6278 I BANC    : ETAPE Saisie : Personne complete : figeage max 1 ms (duree 1506 ms)
12-05 21:38:43.241  6263  6278 I BANC    : PERSONNE-COMPLETE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:38 | Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 21:38:44.785  6263  6278 I BANC    : ETAPE Sources : menu : figeage max 36 ms (duree 1545 ms)
12-05 21:38:46.354  6263  6278 I BANC    : ETAPE Sources : Nouvelle : figeage max 36 ms (duree 1569 ms)
12-05 21:38:46.398  6263  6278 I BANC    : SOURCE textes : Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:38 | Carnet de sources | Retour | Nouvelle source | Titre (référence complète) | Suggérer le titre à partir des champs | Type de document | Acte de naissance | Acte de baptême | Acte de mariage | Acte de décès | Acte de sépulture | Recensement | Acte notarié | Registre militaire | Autre document | Commune | Période (1872, 1860-1872) | Dépôt (Archives départementales du Cher...) | Cote (4 E 1234) | Lien Internet (facultatif, jamais nécessaire) | Transcription | Notes | Ma généalogie dans ma poche – v0.176 | Personnes | Journal | Arbre | Outils | Sources | Saisie
12-05 21:38:51.480  6263  6278 I BANC    : BLOCAGE enregistrement initial : 5083 ms (fini=true)
12-05 21:38:52.084  6263  6278 I BANC    : BILAN SAISIES 51 etapes, 0 au-dessus de 4000 ms
12-05 21:38:52.107  6263  6278 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-05 21:39:02.841  6263  6278 I BANC    : DONNEES 5000 personnes ecrites
12-05 21:39:02.841  6263  6278 I BANC    : INVENTAIRE[apres preparation test 2] personnes.bin 8647872o t--1796506362s
12-05 21:39:13.358  6263  6278 I BANC    : ETAPE demarrage et deverrouillage : figeage max 824 ms (duree 10368 ms)
12-05 21:39:14.671  6263  6278 I BANC    : BLOCAGE enregistrement initial : 1313 ms (fini=true)
12-05 21:39:15.672  6263  6278 I BANC    : ETAPE fin du chargement : figeage max 59 ms (duree 2314 ms)
12-05 21:39:16.723  6263  6278 I BANC    : ETAPE donnees illisibles : restaurer si present : figeage max 2 ms (duree 1052 ms)
12-05 21:39:16.723  6263  6278 I BANC    : BILAN etape de recuperation exclue : donnees illisibles : restaurer si present = 2 ms
12-05 21:39:18.302  6263  6278 I BANC    : ETAPE Saisie : onglet : figeage max 61 ms (duree 1578 ms)
12-05 21:39:18.317  6263  6278 I BANC    : SAISIE-V0176 textes : Image à transcrire |   Personne complète |   Source |   Acte rapide (30 secondes) | Actes | N · Naissance | B · Baptême | M · Mariage | D · Décès | S · Sépulture | E · Événement | Militaire | Recensement | Enfant | Personnes | Journal | Arbre | Outils | Sources | Saisie | Gmail | Chrome | YouTube | Photos | GénéaPoche | Messages | 9:39
12-05 21:39:19.876  6263  6278 I BANC    : ETAPE acte rapide : ouvrir le dialogue : figeage max 132 ms (duree 1559 ms)
12-05 21:39:21.982  6263  6278 I BANC    : ETAPE acte rapide : recherche de la personne : figeage max 15 ms (duree 2106 ms)
12-05 21:39:21.996  6263  6278 I BANC    : CANDIDAT : MARTINEZ Paul – N. 14/12/1858 – D. 30/10/1919
12-05 21:39:23.552  6263  6278 I BANC    : ETAPE acte rapide : choisir un candidat : figeage max 6 ms (duree 1570 ms)
12-05 21:39:24.069  6263  6278 I BANC    : ETAPE acte rapide : date : figeage max 22 ms (duree 518 ms)
12-05 21:39:37.451  6263  6278 I BANC    : ANNULATION-ENREGISTREMENT ok=false message=
12-05 21:39:42.460  6263  6278 I BANC    : BLOCAGE enregistrement initial : 5010 ms (fini=true)
12-05 21:40:03.466  6263  6278 I BANC    : ACTE-RAPIDE-VERIFIE-DANS-FICHE
12-05 21:40:03.966  6263  6278 I BANC    : ETAPE acte rapide : enregistrer : figeage max 262 ms (duree 39896 ms)
12-05 21:40:07.115  6263  6278 I BANC    : ETAPE retour a la Saisie : figeage max 107 ms (duree 3149 ms)
12-05 21:40:08.675  6263  6278 I BANC    : ETAPE acte naissance : ouvrir le formulaire : figeage max 269 ms (duree 1560 ms)
12-05 21:40:08.693  6263  6278 I BANC    : ACTE champs de saisie : 1
12-05 21:40:09.196  6263  6278 I BANC    : ETAPE acte naissance : remplir le formulaire : figeage max 167 ms (duree 520 ms)
12-05 21:40:19.778  6263  6278 I BANC    : ETAPE acte naissance : enregistrer : figeage max 1 ms (duree 10582 ms)
12-05 21:40:24.806  6263  6278 I BANC    : BLOCAGE enregistrement initial : 5027 ms (fini=true)
12-05 21:40:26.306  6263  6278 I BANC    : ETAPE acte naissance : enregistrement en arriere-plan : figeage max 3 ms (duree 6527 ms)
12-05 21:40:36.737  6263  6278 I BANC    : ETAPE verification : la fiche creee est dans Personnes : figeage max 106 ms (duree 10430 ms)
12-05 21:40:38.327  6263  6278 I BANC    : ETAPE Sources : onglet : figeage max 34 ms (duree 1590 ms)
12-05 21:40:43.417  6263  6278 I BANC    : BLOCAGE enregistrement initial : 5066 ms (fini=true)
12-05 21:40:44.274  6263  6278 I BANC    : APPAREIL Google sdk_gphone64_x86_64 Android 13 (API 33) 2560x1680 dpi 320
12-05 21:40:54.998  6263  6278 I BANC    : DONNEES 5000 personnes ecrites
12-05 21:41:05.880  6263  6278 I BANC    : ETAPE demarrage et deverrouillage : figeage max 688 ms (duree 10712 ms)
12-05 21:41:10.905  6263  6278 I BANC    : BLOCAGE enregistrement initial : 5024 ms (fini=true)
12-05 21:41:11.905  6263  6278 I BANC    : ETAPE fin du chargement : figeage max 22 ms (duree 6025 ms)
12-05 21:41:11.909  6263  6278 W BANC    : onglet introuvable : Personnes
12-05 21:41:13.409  6263  6278 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1503 ms)
12-05 21:41:13.413  6263  6278 W BANC    : onglet introuvable : Journal
12-05 21:41:14.913  6263  6278 I BANC    : ETAPE onglet Journal : figeage max 1 ms (duree 1504 ms)
12-05 21:41:14.917  6263  6278 W BANC    : onglet introuvable : Arbre
12-05 21:41:16.417  6263  6278 I BANC    : ETAPE onglet Arbre : figeage max 1 ms (duree 1504 ms)
12-05 21:41:16.421  6263  6278 W BANC    : onglet introuvable : Outils
12-05 21:41:17.921  6263  6278 I BANC    : ETAPE onglet Outils : figeage max 1 ms (duree 1504 ms)
12-05 21:41:17.924  6263  6278 W BANC    : onglet introuvable : Sources
12-05 21:41:19.425  6263  6278 I BANC    : ETAPE onglet Sources : figeage max 1 ms (duree 1504 ms)
12-05 21:41:19.429  6263  6278 W BANC    : onglet introuvable : Saisie
12-05 21:41:20.930  6263  6278 I BANC    : ETAPE onglet Saisie : figeage max 1 ms (duree 1505 ms)
12-05 21:41:20.934  6263  6278 W BANC    : onglet introuvable : Personnes
12-05 21:41:22.434  6263  6278 I BANC    : ETAPE onglet Personnes : figeage max 1 ms (duree 1504 ms)
12-05 21:41:23.241  6263  6278 W BANC    : liste introuvable
12-05 21:41:24.241  6263  6278 I BANC    : ETAPE liste des personnes : defilement : figeage max 1 ms (duree 1808 ms)
12-05 21:41:25.878  6263  6278 I BANC    : ETAPE ouvrir une fiche (toucher le milieu) : figeage max 1 ms (duree 1636 ms)
12-05 21:41:28.427  6263  6278 I BANC    : ETAPE retour : figeage max 1 ms (duree 2550 ms)
12-05 21:41:30.236  6263  6278 I BANC    : ETAPE Journal : defilement : figeage max 1 ms (duree 1808 ms)
12-05 21:41:33.454  6263  6278 I BANC    : ETAPE rotation paysage : figeage max 634 ms (duree 3218 ms)
12-05 21:41:34.971  6263  6278 I BANC    : ETAPE onglet Personnes en paysage : figeage max 1 ms (duree 1517 ms)
12-05 21:41:38.180  6263  6278 I BANC    : ETAPE retour portrait : figeage max 676 ms (duree 3209 ms)
12-05 21:41:39.681  6263  6278 I BANC    : ETAPE verrouillage : figeage max 1 ms (duree 1501 ms)
12-05 21:42:10.362  6263  6278 W BANC    : ecran PIN introuvable
12-05 21:42:12.362  6263  6278 I BANC    : ETAPE saisie du code PIN : figeage max 1 ms (duree 32682 ms)
12-05 21:42:17.444  6263  6278 I BANC    : BLOCAGE enregistrement initial : 5081 ms (fini=true)
12-05 21:42:18.444  6263  6278 I BANC    : ETAPE apres le PIN : attente : figeage max 1 ms (duree 6081 ms)
12-05 21:42:23.530  6263  6278 I BANC    : BLOCAGE enregistrement initial : 5086 ms (fini=true)
12-05 21:42:24.978  6263  6278 I BANC    : BILAN 19 etapes, 0 au-dessus de 4000 ms

== fichiers de resultats de test
app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml

== extraits XML
--- app/build/outputs/androidTest-results/connected/debug/TEST-banc(AVD) - 13.xml
<?xml version='1.0' encoding='UTF-8' ?>
<testsuites tests="3" failures="1" errors="0" skipped="0" time="0.000" timestamp="2026-12-05T21:42:25" hostname="localhost">
  <testsuite name="com.plime.geneapoche.BancGrosFichierTest" tests="3" failures="1" errors="0" skipped="0" time="397.588" timestamp="2026-12-05T21:42:25" hostname="localhost">
    <properties>
      <property name="device" value="emulator-5554" />
    </properties>
    <testcase name="saisiesRecherchesEtEnregistrements" classname="com.plime.geneapoche.BancGrosFichierTest" time="184.706" />
    <testcase name="acteEtSourceDeBoutEnBout" classname="com.plime.geneapoche.BancGrosFichierTest" time="112.163">
      <failure>java.lang.AssertionError: bouton Nouvelle introuvable
	at org.junit.Assert.fail(Assert.java:89)
	at org.junit.Assert.assertTrue(Assert.java:42)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout$lambda$16(BancGrosFichierTest.kt:608)
	at com.plime.geneapoche.BancGrosFichierTest$$ExternalSyntheticLambda7.invoke(D8$$SyntheticClass:0)
	at com.plime.geneapoche.BancGrosFichierTest.etape(BancGrosFichierTest.kt:67)
	at com.plime.geneapoche.BancGrosFichierTest.etape$default(BancGrosFichierTest.kt:64)
	at com.plime.geneapoche.BancGrosFichierTest.acteEtSourceDeBoutEnBout(BancGrosFichierTest.kt:608)
</failure>
    </testcase>
    <testcase name="parcoursSurCinqMillePersonnes" classname="com.plime.geneapoche.BancGrosFichierTest" time="100.719" />
  </testsuite>
</testsuites>

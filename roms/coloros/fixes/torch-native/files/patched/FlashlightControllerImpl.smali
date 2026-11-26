.class public Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;
.super Ljava/lang/Object;
.source "go/retraceme fd74bf9514dd0739b92d67a6d48a51eb10aaf8df760d83496b8dcfcf83e5f698"

# interfaces
.implements Lcom/android/systemui/statusbar/policy/FlashlightController;


# static fields
.field public static final mStrengthMaxLevel:Ljava/util/concurrent/atomic/AtomicInteger;


# instance fields
.field public mCameraDefaultLevel:Z

.field public final mCameraId:Ljava/util/concurrent/atomic/AtomicReference;

.field public final mCameraManager:Landroid/hardware/camera2/CameraManager;

.field public mDefaultLevel:I

.field public final mExecutor:Ljava/util/concurrent/Executor;

.field public mExt:Lcom/android/systemui/qs/OplusFlashLightControllerEx;

.field public mFlashlightEnabled:Z

.field public mFlashlightLevel:I

.field public final mFlashlightMemoryLevelController:Lcom/android/systemui/statusbar/policy/FlashlightMemoryLevelController;

.field public final mHasFlashlight:Z

.field public mIsSuperPowerSaveMode:Z

.field public mLevelAdjustSupport:Z

.field public final mListeners:Ljava/util/ArrayList;

.field public mMemoryFlashlightLevel:I

.field public final mSecureSettings:Lcom/android/systemui/util/settings/SecureSettings;

.field public mTorchAvailable:Z

.field public final mTorchCallback:Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$2;

.field public mTorchLimited:Z

.field public mTorchValue:I

.field public final mTriggerOffByManual:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final mUserCallback:Lcom/android/systemui/settings/UserTracker$Callback;

.field public mUserInteraction:Z

.field public useNoLazy:Z


# direct methods
.method public static $r8$lambda$Tg52KqU0V7WN8YyLdqR6Wubie2M(Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;)V
    .registers 4

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "tryInitCamera: mCameraId = "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mCameraId:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "QuickSettings"

    const-string v2, "FlashlightController"

    invoke-static {v1, v2, v0}, Lcom/oplusos/systemui/common/util/LogUtil;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iget-boolean v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mHasFlashlight:Z

    if-eqz v0, :cond_45

    iget-object v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mCameraId:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_24

    goto :goto_45

    :cond_24
    :try_start_24
    iget-object v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mCameraId:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {p0}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->getCameraId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V
    :try_end_2d
    .catchall {:try_start_24 .. :try_end_2d} :catchall_3f

    iget-object v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mCameraId:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_45

    iget-object v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mCameraManager:Landroid/hardware/camera2/CameraManager;

    iget-object v1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mExecutor:Ljava/util/concurrent/Executor;

    iget-object p0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mTorchCallback:Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$2;

    invoke-virtual {v0, v1, p0}, Landroid/hardware/camera2/CameraManager;->registerTorchCallback(Ljava/util/concurrent/Executor;Landroid/hardware/camera2/CameraManager$TorchCallback;)V

    return-void

    :catchall_3f
    move-exception p0

    const-string v0, "Couldn\'t initialize."

    invoke-static {v2, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_45
    :goto_45
    return-void
.end method

.method public static bridge synthetic -$$Nest$mgetOplusFlashLightControllerEx(Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;)Lcom/android/systemui/qs/OplusFlashLightControllerEx;
    .registers 1

    invoke-direct {p0}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->getOplusFlashLightControllerEx()Lcom/android/systemui/qs/OplusFlashLightControllerEx;

    move-result-object p0

    return-object p0
.end method

.method public static -$$Nest$mupdateFlashlightLevel(Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;I)V
    .registers 6

    const-string/jumbo v0, "updateFlashlightLevel newLightLevel="

    const-string v1, " mFlashlightLevel= "

    invoke-static {p1, v0, v1}, Landroidx/appcompat/widget/ListPopupWindow$$ExternalSyntheticOutline0;->m(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mFlashlightLevel:I

    const-string v2, "QuickSettings"

    const-string v3, "FlashlightController"

    invoke-static {v1, v2, v3, v0}, Lcom/android/systemui/navigationbar/gestural/EdgeBackGestureHandler$$ExternalSyntheticOutline0;->m(ILjava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    if-eqz p1, :cond_1c

    sget-object v0, Lcom/oplusos/systemui/qs/util/FlashlightUsageDailyStatisticHelper;->INSTANCE:Lcom/oplusos/systemui/qs/util/FlashlightUsageDailyStatisticHelper;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lcom/oplusos/systemui/qs/util/FlashlightUsageDailyStatisticHelper;->recordFlashlightOnLevelIfNeed(I)V

    :cond_1c
    iget v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mFlashlightLevel:I

    if-eq v0, p1, :cond_2d

    iput p1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mFlashlightLevel:I

    const/4 v0, 0x3

    invoke-virtual {p0, v0, p1}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->dispatchIntValueListeners(II)V

    invoke-direct {p0}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->getOplusFlashLightControllerEx()Lcom/android/systemui/qs/OplusFlashLightControllerEx;

    move-result-object p0

    invoke-virtual {p0, p1}, Lcom/android/systemui/qs/OplusFlashLightControllerEx;->onFlashlightLevelChanged(I)V

    :cond_2d
    return-void
.end method

.method static constructor <clinit>()V
    .registers 2

    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    sput-object v0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mStrengthMaxLevel:Ljava/util/concurrent/atomic/AtomicInteger;

    return-void
.end method

.method public constructor <init>(Lcom/android/systemui/dump/DumpManager;Landroid/hardware/camera2/CameraManager;Ljava/util/concurrent/Executor;Lcom/android/systemui/util/settings/SecureSettings;Lcom/android/systemui/broadcast/BroadcastSender;Lcom/android/systemui/statusbar/policy/FlashlightMemoryLevelController;Landroid/content/pm/PackageManager;)V
    .registers 12

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p5, Ljava/util/ArrayList;

    const/4 v0, 0x1

    invoke-direct {p5, v0}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p5, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mListeners:Ljava/util/ArrayList;

    new-instance p5, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {p5, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p5, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mTriggerOffByManual:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance p5, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {p5, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-boolean v1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->useNoLazy:Z

    iput v1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mFlashlightLevel:I

    iput v1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mMemoryFlashlightLevel:I

    iput v1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mDefaultLevel:I

    new-instance v2, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-object p0, v2, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$1;->this$0:Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;

    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    iput-object v2, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mUserCallback:Lcom/android/systemui/settings/UserTracker$Callback;

    new-instance v3, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$2;

    invoke-direct {v3, p0}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$2;-><init>(Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;)V

    iput-object v3, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mTorchCallback:Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$2;

    iput-object p2, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mCameraManager:Landroid/hardware/camera2/CameraManager;

    iput-object p3, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mExecutor:Ljava/util/concurrent/Executor;

    new-instance p2, Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v3, 0x0

    invoke-direct {p2, v3}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object p2, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mCameraId:Ljava/util/concurrent/atomic/AtomicReference;

    iput-object p4, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mSecureSettings:Lcom/android/systemui/util/settings/SecureSettings;

    iput-object p6, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mFlashlightMemoryLevelController:Lcom/android/systemui/statusbar/policy/FlashlightMemoryLevelController;

    const-string p2, "android.hardware.camera.flash"

    invoke-virtual {p7, p2}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    move-result p2

    iput-boolean p2, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mHasFlashlight:Z

    new-instance p2, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda0;

    invoke-direct {p2, v0}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda0;-><init>(I)V

    iput-object p0, p2, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda0;->f$0:Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;

    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    invoke-interface {p3, p2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    invoke-virtual {p5, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    move-result p2

    if-nez p2, :cond_79

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, p2, p0}, Lcom/android/systemui/dump/DumpManager;->registerDumpable(Ljava/lang/String;Lcom/android/systemui/Dumpable;)V

    new-instance p1, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda0;

    invoke-direct {p1, v1}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda0;-><init>(I)V

    iput-object p0, p1, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda0;->f$0:Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;

    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    invoke-interface {p3, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    invoke-virtual {p6, p3, v2}, Lcom/android/systemui/statusbar/policy/FlashlightMemoryLevelController;->addUserChangedCallback(Ljava/util/concurrent/Executor;Lcom/android/systemui/settings/UserTracker$Callback;)V

    :cond_79
    return-void
.end method

.method private getCameraId()Ljava/lang/String;
    .registers 12
    .annotation system Ldalvik/annotation/Throws;
    .end annotation

    const-class v0, [I

    iget-object v1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mCameraManager:Landroid/hardware/camera2/CameraManager;

    invoke-virtual {v1}, Landroid/hardware/camera2/CameraManager;->getCameraIdList()[Ljava/lang/String;

    move-result-object v1

    array-length v2, v1

    const-string v3, "QuickSettings"

    const-string v4, "FlashlightController"

    if-nez v2, :cond_1e

    iget-boolean v2, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->useNoLazy:Z

    if-eqz v2, :cond_1e

    const-string v1, "getCameraId: useNoLazy"

    invoke-static {v3, v4, v1}, Lcom/oplusos/systemui/common/util/LogUtil;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mCameraManager:Landroid/hardware/camera2/CameraManager;

    invoke-virtual {v1}, Landroid/hardware/camera2/CameraManager;->getCameraIdListNoLazy()[Ljava/lang/String;

    move-result-object v1

    :cond_1e
    array-length v2, v1

    const/4 v5, 0x0

    move v6, v5

    :goto_21
    if-ge v6, v2, :cond_da

    aget-object v7, v1, v6

    iget-object v8, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mCameraManager:Landroid/hardware/camera2/CameraManager;

    invoke-virtual {v8, v7}, Landroid/hardware/camera2/CameraManager;->getCameraCharacteristics(Ljava/lang/String;)Landroid/hardware/camera2/CameraCharacteristics;

    move-result-object v8

    sget-object v9, Landroid/hardware/camera2/CameraCharacteristics;->FLASH_INFO_AVAILABLE:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v8, v9}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Boolean;

    sget-object v10, Landroid/hardware/camera2/CameraCharacteristics;->LENS_FACING:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v8, v10}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Integer;

    if-eqz v9, :cond_d6

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    if-eqz v9, :cond_d6

    if-eqz v10, :cond_d6

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v9

    const/4 v10, 0x1

    if-ne v9, v10, :cond_d6

    :try_start_4c
    new-instance v1, Landroid/hardware/camera2/CameraCharacteristics$Key;

    const-string v2, "com.oplus.flashStrengthEnable"

    invoke-direct {v1, v2, v0}, Landroid/hardware/camera2/CameraCharacteristics$Key;-><init>(Ljava/lang/String;Ljava/lang/Class;)V

    invoke-virtual {v8, v1}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [I

    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    aget v1, v1, v5
    :try_end_5e
    .catchall {:try_start_4c .. :try_end_5e} :catchall_64

    if-le v1, v10, :cond_62

    move v2, v10

    goto :goto_6c

    :cond_62
    move v2, v5

    goto :goto_6c

    :catchall_64
    move-exception v1

    const-string v2, "Couldn\'t get."

    invoke-static {v4, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    move v1, v5

    move v2, v1

    :goto_6c
    if-nez v2, :cond_85

    sget v6, Lcom/oplus/os/OplusBuild$VERSION;->SDK_VERSION:I

    const/16 v9, 0x1e

    if-le v6, v9, :cond_85

    sget-object v1, Landroid/hardware/camera2/CameraCharacteristics;->FLASH_INFO_STRENGTH_MAXIMUM_LEVEL:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v8, v1}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-le v1, v10, :cond_84

    move v2, v10

    goto :goto_85

    :cond_84
    move v2, v5

    :cond_85
    :goto_85
    # --- Starlight PATCH: force level-adjust support (Xiaomi camx HAL reports strengthMaximumLevel=1) ---
    const/4 v2, 0x1
    new-instance v6, Ljava/lang/StringBuilder;

    const-string v9, "getCameraId() mLevelAdjustSupport= "

    invoke-direct {v6, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v9, " strengthMaxLevel= "

    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v4, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    iput-boolean v2, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mLevelAdjustSupport:Z

    const-string v1, "get defaultLevel:"

    :try_start_a2
    new-instance v2, Landroid/hardware/camera2/CameraCharacteristics$Key;

    const-string v6, "com.oplus.torchStrengthUIDefaultLevel"

    invoke-direct {v2, v6, v0}, Landroid/hardware/camera2/CameraCharacteristics$Key;-><init>(Ljava/lang/String;Ljava/lang/Class;)V

    invoke-virtual {v8, v2}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [I

    aget v0, v0, v5

    iput v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mDefaultLevel:I

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mDefaultLevel:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v4, v0}, Lcom/oplusos/systemui/common/util/LogUtil;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iget v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mDefaultLevel:I

    if-le v0, v10, :cond_c9

    goto :goto_ca

    :cond_c9
    move v10, v5

    :goto_ca
    iput-boolean v10, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mCameraDefaultLevel:Z
    :try_end_cc
    .catchall {:try_start_a2 .. :try_end_cc} :catchall_cd

    goto :goto_d5

    :catchall_cd
    move-exception v0

    iput-boolean v5, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mCameraDefaultLevel:Z

    const-string p0, "defaultLevel Couldn\'t get."

    invoke-static {v4, p0, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_d5
    return-object v7

    :cond_d6
    add-int/lit8 v6, v6, 0x1

    goto/16 :goto_21

    :cond_da
    const/4 p0, 0x0

    return-object p0
.end method

.method private getOplusFlashLightControllerEx()Lcom/android/systemui/qs/OplusFlashLightControllerEx;
    .registers 3

    iget-object v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mExt:Lcom/android/systemui/qs/OplusFlashLightControllerEx;

    if-nez v0, :cond_14

    const-class v0, Lcom/android/systemui/qs/OplusQuickSettingsEx;

    sget-object v1, Lcom/android/systemui/DependencyEx;->sDependency:Lcom/android/systemui/DependencyEx;

    invoke-virtual {v1, v0}, Lcom/android/systemui/DependencyEx;->getDependency(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/android/systemui/qs/OplusQuickSettingsEx;

    invoke-virtual {v0}, Lcom/android/systemui/qs/OplusQuickSettingsEx;->getOplusFlashLightControllerEx()Lcom/android/systemui/qs/OplusFlashLightControllerEx;

    move-result-object v0

    iput-object v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mExt:Lcom/android/systemui/qs/OplusFlashLightControllerEx;

    :cond_14
    iget-object p0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mExt:Lcom/android/systemui/qs/OplusFlashLightControllerEx;

    return-object p0
.end method

.method private setLevel(I)V
    .registers 6

    # --- Starlight PATCH: redirect slider level to vendor.torch.set (HAL caps torch strength at 1) ---
    const/4 v2, 0x1

    if-ge p1, v2, :cond_level

    const/4 p1, 0x1

    :cond_level
    const/4 v2, 0x4

    if-le p1, v2, :cond_ok

    const/4 p1, 0x4

    :cond_ok
    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v0

    const-string v1, "vendor.torch.set"

    invoke-static {v1, v0}, Landroid/os/SystemProperties;->set(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final addCallback(Ljava/lang/Object;)V
    .registers 6

    check-cast p1, Lcom/android/systemui/statusbar/policy/FlashlightController$FlashlightListener;

    iget-object v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mListeners:Ljava/util/ArrayList;

    monitor-enter v0

    :try_start_5
    iget-object v1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mCameraId:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_20

    iget-object v1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mExecutor:Ljava/util/concurrent/Executor;

    new-instance v2, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda0;

    const/4 v3, 0x2

    invoke-direct {v2, v3}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda0;-><init>(I)V

    iput-object p0, v2, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda0;->f$0:Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;

    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    goto :goto_20

    :catchall_1e
    move-exception p0

    goto :goto_49

    :cond_20
    :goto_20
    invoke-virtual {p0, p1}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->cleanUpListenersLocked(Lcom/android/systemui/statusbar/policy/FlashlightController$FlashlightListener;)V

    iget-object v1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mListeners:Ljava/util/ArrayList;

    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->isAvailable()Z

    move-result v1

    invoke-interface {p1, v1}, Lcom/android/systemui/statusbar/policy/FlashlightController$FlashlightListener;->onFlashlightAvailabilityChanged(Z)V

    invoke-virtual {p0}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->isEnabled()Z

    move-result v1

    invoke-interface {p1, v1}, Lcom/android/systemui/statusbar/policy/FlashlightController$FlashlightListener;->onFlashlightChanged(Z)V

    invoke-virtual {p0}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->getFlashlightLevel()I

    move-result v1

    invoke-interface {p1, v1}, Lcom/android/systemui/statusbar/policy/FlashlightController$FlashlightListener;->onFlashlightLevelChanged(I)V

    iget p0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mTorchValue:I

    invoke-interface {p1, p0}, Lcom/android/systemui/statusbar/policy/FlashlightController$FlashlightListener;->onFlashlightTorchValueChanged(I)V

    monitor-exit v0

    return-void

    :goto_49
    monitor-exit v0
    :try_end_4a
    .catchall {:try_start_5 .. :try_end_4a} :catchall_1e

    throw p0
.end method

.method public final cleanUpListenersLocked(Lcom/android/systemui/statusbar/policy/FlashlightController$FlashlightListener;)V
    .registers 4

    iget-object v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mListeners:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_8
    if-ltz v0, :cond_24

    iget-object v1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mListeners:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/android/systemui/statusbar/policy/FlashlightController$FlashlightListener;

    if-eqz v1, :cond_1c

    if-ne v1, p1, :cond_21

    :cond_1c
    iget-object v1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mListeners:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    :cond_21
    add-int/lit8 v0, v0, -0x1

    goto :goto_8

    :cond_24
    return-void
.end method

.method public final dispatchIntValueListeners(II)V
    .registers 10

    iget-object v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mListeners:Ljava/util/ArrayList;

    monitor-enter v0

    :try_start_3
    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mListeners:Ljava/util/ArrayList;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v3, 0x0

    move v4, v3

    :goto_10
    if-ge v3, v2, :cond_34

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/ref/WeakReference;

    invoke-virtual {v5}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/android/systemui/statusbar/policy/FlashlightController$FlashlightListener;

    if-eqz v5, :cond_30

    const/4 v6, 0x3

    if-ne p1, v6, :cond_29

    invoke-interface {v5, p2}, Lcom/android/systemui/statusbar/policy/FlashlightController$FlashlightListener;->onFlashlightLevelChanged(I)V

    goto :goto_31

    :catchall_27
    move-exception p0

    goto :goto_3c

    :cond_29
    const/4 v6, 0x4

    if-ne p1, v6, :cond_31

    invoke-interface {v5, p2}, Lcom/android/systemui/statusbar/policy/FlashlightController$FlashlightListener;->onFlashlightTorchValueChanged(I)V

    goto :goto_31

    :cond_30
    const/4 v4, 0x1

    :cond_31
    :goto_31
    add-int/lit8 v3, v3, 0x1

    goto :goto_10

    :cond_34
    if-eqz v4, :cond_3a

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->cleanUpListenersLocked(Lcom/android/systemui/statusbar/policy/FlashlightController$FlashlightListener;)V

    :cond_3a
    monitor-exit v0

    return-void

    :goto_3c
    monitor-exit v0
    :try_end_3d
    .catchall {:try_start_3 .. :try_end_3d} :catchall_27

    throw p0
.end method

.method public final dispatchListeners(IZ)V
    .registers 10

    iget-object v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mListeners:Ljava/util/ArrayList;

    monitor-enter v0

    :try_start_3
    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mListeners:Ljava/util/ArrayList;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v3, 0x0

    move v4, v3

    :goto_10
    if-ge v3, v2, :cond_45

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/ref/WeakReference;

    invoke-virtual {v5}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/android/systemui/statusbar/policy/FlashlightController$FlashlightListener;

    const/4 v6, 0x1

    if-eqz v5, :cond_41

    if-nez p1, :cond_29

    invoke-interface {v5}, Lcom/android/systemui/statusbar/policy/FlashlightController$FlashlightListener;->onFlashlightError()V

    goto :goto_42

    :catchall_27
    move-exception p0

    goto :goto_4d

    :cond_29
    if-ne p1, v6, :cond_2f

    invoke-interface {v5, p2}, Lcom/android/systemui/statusbar/policy/FlashlightController$FlashlightListener;->onFlashlightChanged(Z)V

    goto :goto_42

    :cond_2f
    const/4 v6, 0x2

    if-ne p1, v6, :cond_36

    invoke-interface {v5, p2}, Lcom/android/systemui/statusbar/policy/FlashlightController$FlashlightListener;->onFlashlightAvailabilityChanged(Z)V

    goto :goto_42

    :cond_36
    const/4 v6, 0x5

    if-ne p1, v6, :cond_3a

    goto :goto_42

    :cond_3a
    const/4 v6, 0x6

    if-ne p1, v6, :cond_42

    invoke-interface {v5, p2}, Lcom/android/systemui/statusbar/policy/FlashlightController$FlashlightListener;->onNightLightStateChanged(Z)V

    goto :goto_42

    :cond_41
    move v4, v6

    :cond_42
    :goto_42
    add-int/lit8 v3, v3, 0x1

    goto :goto_10

    :cond_45
    if-eqz v4, :cond_4b

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->cleanUpListenersLocked(Lcom/android/systemui/statusbar/policy/FlashlightController$FlashlightListener;)V

    :cond_4b
    monitor-exit v0

    return-void

    :goto_4d
    monitor-exit v0
    :try_end_4e
    .catchall {:try_start_3 .. :try_end_4e} :catchall_27

    throw p0
.end method

.method public final dump(Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .registers 3

    const-string p2, "FlashlightController state:"

    invoke-virtual {p1, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    const-string p2, "  mCameraId="

    invoke-virtual {p1, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-object p2, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mCameraId:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    const-string p2, "  mFlashlightEnabled="

    invoke-virtual {p1, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-boolean p2, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mFlashlightEnabled:Z

    invoke-virtual {p1, p2}, Ljava/io/PrintWriter;->println(Z)V

    const-string p2, "  mTorchAvailable="

    invoke-virtual {p1, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-boolean p2, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mTorchAvailable:Z

    invoke-virtual {p1, p2}, Ljava/io/PrintWriter;->println(Z)V

    const-string p2, "  mFlashlightLevel="

    invoke-virtual {p1, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget p2, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mFlashlightLevel:I

    invoke-virtual {p1, p2}, Ljava/io/PrintWriter;->println(I)V

    const-string p2, " mAdjustLevelSupport="

    invoke-virtual {p1, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-boolean p2, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mLevelAdjustSupport:Z

    invoke-virtual {p1, p2}, Ljava/io/PrintWriter;->println(Z)V

    const-string p2, " memoryFlashLightLevel="

    invoke-virtual {p1, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget p0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mMemoryFlashlightLevel:I

    invoke-virtual {p1, p0}, Ljava/io/PrintWriter;->println(I)V

    return-void
.end method

.method public getFlashlightLevel()I
    .registers 2

    iget-boolean v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mFlashlightEnabled:Z

    if-eqz v0, :cond_7

    iget p0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mFlashlightLevel:I

    return p0

    :cond_7
    const/4 p0, 0x0

    return p0
.end method

.method public final declared-synchronized isAvailable()Z
    .registers 2

    monitor-enter p0

    :try_start_1
    iget-boolean v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mTorchAvailable:Z
    :try_end_3
    .catchall {:try_start_1 .. :try_end_3} :catchall_5

    monitor-exit p0

    return v0

    :catchall_5
    move-exception v0

    :try_start_6
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_6 .. :try_end_7} :catchall_5

    throw v0
.end method

.method public final declared-synchronized isEnabled()Z
    .registers 2

    monitor-enter p0

    :try_start_1
    iget-boolean v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mFlashlightEnabled:Z
    :try_end_3
    .catchall {:try_start_1 .. :try_end_3} :catchall_5

    monitor-exit p0

    return v0

    :catchall_5
    move-exception v0

    :try_start_6
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_6 .. :try_end_7} :catchall_5

    throw v0
.end method

.method public final removeCallback(Ljava/lang/Object;)V
    .registers 3

    check-cast p1, Lcom/android/systemui/statusbar/policy/FlashlightController$FlashlightListener;

    iget-object v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mListeners:Ljava/util/ArrayList;

    monitor-enter v0

    :try_start_5
    invoke-virtual {p0, p1}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->cleanUpListenersLocked(Lcom/android/systemui/statusbar/policy/FlashlightController$FlashlightListener;)V

    monitor-exit v0

    return-void

    :catchall_a
    move-exception p0

    monitor-exit v0
    :try_end_c
    .catchall {:try_start_5 .. :try_end_c} :catchall_a

    throw p0
.end method

.method public setFlashlight(Z)V
    .registers 3

    const/4 v0, 0x0

    .line 68
    invoke-virtual {p0, p1, v0}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->setFlashlight(ZZ)V

    return-void
.end method

.method public final setFlashlight(ZZ)V
    .registers 6

    iget-boolean v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mHasFlashlight:Z

    if-nez v0, :cond_5

    return-void

    :cond_5
    iget-object v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mCameraId:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_1d

    iget-object v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mExecutor:Ljava/util/concurrent/Executor;

    new-instance v1, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda0;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda0;-><init>(I)V

    iput-object p0, v1, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda0;->f$0:Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;

    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    :cond_1d
    if-nez p2, :cond_32

    sget-object p2, Lcom/oplusos/systemui/common/feature/FlavorOneFeatureOption;->INSTANCE:Lcom/oplusos/systemui/common/feature/FlavorOneFeatureOption;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/oplusos/systemui/common/feature/FlavorOneFeatureOption;->isThreeFlashSupport()Z

    move-result p2

    if-eqz p2, :cond_32

    invoke-direct {p0}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->getOplusFlashLightControllerEx()Lcom/android/systemui/qs/OplusFlashLightControllerEx;

    move-result-object p0

    invoke-virtual {p0, p1}, Lcom/android/systemui/qs/OplusFlashLightControllerEx;->setFlashLightEnabled(Z)V

    return-void

    :cond_32
    iget-object p2, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mExecutor:Ljava/util/concurrent/Executor;

    new-instance v0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda4;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object p0, v0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda4;->f$0:Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;

    iput-boolean p1, v0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda4;->f$1:Z

    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    invoke-interface {p2, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public setFlashlightColorTemperature(I)V
    .registers 8

    iget v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mFlashlightLevel:I

    const-string v1, "FlashlightController"

    const-string v2, "QuickSettings"

    if-ltz v0, :cond_b

    const/4 v3, 0x4

    if-le v0, v3, :cond_17

    :cond_b
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "setFlashlightColorTemperature, wrong value!!!! level:"

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v3, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mFlashlightLevel:I

    invoke-static {v3, v2, v1, v0}, Lcom/android/systemui/navigationbar/gestural/EdgeBackGestureHandler$$ExternalSyntheticOutline0;->m(ILjava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    :cond_17
    and-int/lit8 v0, p1, 0x7

    if-nez v0, :cond_2f

    iget v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mFlashlightLevel:I

    add-int/2addr v0, p1

    iget-object v3, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mExecutor:Ljava/util/concurrent/Executor;

    new-instance v4, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda0;

    const/4 v5, 0x3

    invoke-direct {v4, v5}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda0;-><init>(I)V

    iput-object p0, v4, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda0;->f$0:Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;

    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    invoke-interface {v3, v4}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    goto :goto_30

    :cond_2f
    move v0, p1

    :goto_30
    const-string v3, "setFlashlightColorTemperature, value:"

    const-string v4, " level:"

    invoke-static {p1, v3, v4}, Landroidx/appcompat/widget/ListPopupWindow$$ExternalSyntheticOutline0;->m(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget v3, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mFlashlightLevel:I

    const-string v4, " finalValue:"

    invoke-static {p1, v3, v0, v4}, Landroidx/fragment/app/Fragment$5$$ExternalSyntheticOutline0;->m(Ljava/lang/StringBuilder;IILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, v1, p1}, Lcom/oplusos/systemui/common/util/LogUtil;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iget-boolean p1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mHasFlashlight:Z

    if-nez p1, :cond_48

    return-void

    :cond_48
    iget-object p1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mCameraId:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_60

    iget-object p1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mExecutor:Ljava/util/concurrent/Executor;

    new-instance v1, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda0;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda0;-><init>(I)V

    iput-object p0, v1, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda0;->f$0:Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;

    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    invoke-interface {p1, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    :cond_60
    iget-object p1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mExecutor:Ljava/util/concurrent/Executor;

    new-instance v1, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda1;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda1;-><init>(I)V

    iput-object p0, v1, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda1;->f$0:Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;

    iput v0, v1, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl$$ExternalSyntheticLambda1;->f$1:I

    invoke-static {}, Ljava/lang/invoke/VarHandle;->storeStoreFence()V

    invoke-interface {p1, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public setFlashlightFromUser(Z)V
    .registers 2

    iput-boolean p1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mUserInteraction:Z

    invoke-virtual {p0, p1}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->setFlashlight(Z)V

    return-void
.end method

.method public final setFlashlightLevel(IZ)V
    .registers 5

    iget-boolean v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mLevelAdjustSupport:Z

    if-eqz v0, :cond_36

    const/4 v0, 0x1

    if-ge p1, v0, :cond_8

    goto :goto_36

    :cond_8
    iput p1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mMemoryFlashlightLevel:I

    iget-object v1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mFlashlightMemoryLevelController:Lcom/android/systemui/statusbar/policy/FlashlightMemoryLevelController;

    invoke-virtual {v1, p1}, Lcom/android/systemui/statusbar/policy/FlashlightMemoryLevelController;->saveMemoryFlashlightLevel(I)V

    invoke-virtual {p0}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->isEnabled()Z

    move-result v1

    if-nez v1, :cond_23

    invoke-virtual {p0, v0}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->setFlashlightFromUser(Z)V

    if-eqz p2, :cond_36

    sget-object p0, Lcom/oplusos/systemui/qs/util/FlashlightUsageDailyStatisticHelper;->INSTANCE:Lcom/oplusos/systemui/qs/util/FlashlightUsageDailyStatisticHelper;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/oplusos/systemui/qs/util/FlashlightUsageDailyStatisticHelper;->trackFlashlightOn()V

    return-void

    :cond_23
    iput-boolean v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mUserInteraction:Z

    if-eqz p2, :cond_33

    invoke-direct {p0, p1}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->setLevel(I)V

    sget-object p0, Lcom/oplusos/systemui/qs/util/FlashlightUsageDailyStatisticHelper;->INSTANCE:Lcom/oplusos/systemui/qs/util/FlashlightUsageDailyStatisticHelper;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, v0}, Lcom/oplusos/systemui/qs/util/FlashlightUsageDailyStatisticHelper;->trackAdjustFlashlightLevel(II)V

    return-void

    :cond_33
    invoke-direct {p0, p1}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->setLevel(I)V

    :cond_36
    :goto_36
    return-void
.end method

.method public setFlashlightTorchValue(I)V
    .registers 8

    const-string v0, "FlashlightController"

    const-string v1, "setFlashlightTorchValue torchValue="

    const-string v2, "QuickSettings"

    invoke-static {p1, v1, v2, v0}, Lcom/android/systemui/qs/deprecated/PagedTileLayout$2$$ExternalSyntheticOutline0;->m(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mTorchLimited:Z

    iput p1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mTorchValue:I

    sget-boolean v0, Lcom/oplusos/systemui/common/feature/FeatureOption;->isSupportMultiModeFlashLight:Z

    const/4 v1, 0x4

    const/4 v2, 0x1

    if-eqz v0, :cond_38

    if-le p1, v2, :cond_34

    const/16 v0, 0xb

    if-gt p1, v0, :cond_34

    iput-boolean v2, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mTorchLimited:Z

    iget v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mFlashlightLevel:I

    add-int/lit8 v3, v0, -0x1

    div-int/lit8 v4, v3, 0x5

    add-int/2addr v4, v2

    add-int/lit8 v5, p1, -0x1

    if-gt v4, v5, :cond_28

    goto :goto_31

    :cond_28
    add-int/lit8 v0, p1, -0x2

    mul-int/lit8 v0, v0, 0x5

    rem-int/lit8 v3, v3, 0x5

    add-int/2addr v3, v0

    add-int/lit8 v0, v3, 0x1

    :goto_31
    invoke-direct {p0, v0}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->setLevel(I)V

    :cond_34
    invoke-virtual {p0, v1, p1}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->dispatchIntValueListeners(II)V

    return-void

    :cond_38
    const/4 v0, 0x2

    if-eq p1, v2, :cond_41

    if-eq p1, v0, :cond_41

    const/4 v3, 0x3

    if-eq p1, v3, :cond_41

    goto :goto_56

    :cond_41
    iput-boolean v2, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mTorchLimited:Z

    iget-boolean v2, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mFlashlightEnabled:Z

    if-eqz v2, :cond_56

    iget v2, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mFlashlightLevel:I

    if-le v2, v0, :cond_56

    invoke-direct {p0, v0}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->setLevel(I)V

    sget-object v2, Lcom/oplusos/systemui/qs/util/FlashlightUsageDailyStatisticHelper;->INSTANCE:Lcom/oplusos/systemui/qs/util/FlashlightUsageDailyStatisticHelper;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, v0}, Lcom/oplusos/systemui/qs/util/FlashlightUsageDailyStatisticHelper;->trackAdjustFlashlightLevel(II)V

    :cond_56
    :goto_56
    invoke-virtual {p0, v1, p1}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->dispatchIntValueListeners(II)V

    return-void
.end method

.method public setFlashlightWithUsageTrack(Z)V
    .registers 4

    if-nez p1, :cond_8

    iget-object v0, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mTriggerOffByManual:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    :cond_8
    invoke-virtual {p0, p1}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->setFlashlightFromUser(Z)V

    if-eqz p1, :cond_15

    sget-object p0, Lcom/oplusos/systemui/qs/util/FlashlightUsageDailyStatisticHelper;->INSTANCE:Lcom/oplusos/systemui/qs/util/FlashlightUsageDailyStatisticHelper;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/oplusos/systemui/qs/util/FlashlightUsageDailyStatisticHelper;->trackFlashlightOn()V

    :cond_15
    return-void
.end method

.method public setMemoryFlashLevel(I)V
    .registers 2

    iput p1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mMemoryFlashlightLevel:I

    return-void
.end method

.method public final updateSuperPowerSaveMode(Z)V
    .registers 3

    iput-boolean p1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mIsSuperPowerSaveMode:Z

    if-nez p1, :cond_5

    goto :goto_14

    :cond_5
    iget p1, p0, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->mFlashlightLevel:I

    invoke-static {}, Lcom/oplusos/systemui/common/flashlight/OplusFlashLightLevelHelper;->getSuperSaveLightLevel()I

    move-result v0

    if-le p1, v0, :cond_14

    invoke-static {}, Lcom/oplusos/systemui/common/flashlight/OplusFlashLightLevelHelper;->getSuperSaveLightLevel()I

    move-result p1

    invoke-direct {p0, p1}, Lcom/android/systemui/statusbar/policy/FlashlightControllerImpl;->setLevel(I)V

    :cond_14
    :goto_14
    return-void
.end method

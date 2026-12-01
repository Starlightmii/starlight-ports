.class public final Lzf/a;
.super Ljava/lang/Object;


# direct methods
.method public static a(Landroid/hardware/camera2/CaptureResult;Ljava/lang/String;)Lcom/xiaomi/protocol/ICustomCaptureResult;
    .locals 11

    const-string v9, " ported by Starlight "

    const-string v0, " estmeoRateplCg:utstusrC"

    const-string v0, "getCustomCaptureResult: "

    const-string v1, "getCustomCaptureResult: requestNativeMetadata ="

    const/4 v9, 0x3

    invoke-static {p0}, Lzf/a;->b(Landroid/hardware/camera2/CaptureResult;)Landroid/os/Parcelable;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    const/4 v9, 0x7

    const-string v4, "MaCm:mtutsgmulrtaeerCti C RodveaNltpteteeassetuar=aa"

    const-string v4, "getCustomCaptureResult: resultCameraMetadataNative ="

    const/4 v9, 0x1

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const/4 v9, 0x4

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    const/4 v9, 0x1

    new-array v5, v4, [Ljava/lang/Object;

    const/4 v9, 0x2

    const-string v6, "aieeociavrDemClt"

    const-string v6, "CameraDeviceUtil"

    invoke-static {v6, v3, v5}, Lcom/android/camera/log/Log;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    const/4 v9, 0x0

    const/4 v3, 0x0

    new-instance v10, Lcom/xiaomi/protocol/ICustomCaptureResult;

    invoke-direct {v10}, Lcom/xiaomi/protocol/ICustomCaptureResult;-><init>()V

    invoke-virtual {p0}, Landroid/hardware/camera2/CaptureResult;->getFrameNumber()J

    move-result-wide v7

    invoke-virtual {v10, v7, v8}, Lcom/xiaomi/protocol/ICustomCaptureResult;->setFrameNumber(J)V

    invoke-virtual {p0}, Landroid/hardware/camera2/CaptureResult;->getRequest()Landroid/hardware/camera2/CaptureRequest;

    move-result-object v7

    invoke-virtual {v10, v7}, Lcom/xiaomi/protocol/ICustomCaptureResult;->setRequest(Landroid/hardware/camera2/CaptureRequest;)V

    invoke-virtual {v10, v2}, Lcom/xiaomi/protocol/ICustomCaptureResult;->setResults(Landroid/os/Parcelable;)V

    invoke-virtual {v10, p1}, Lcom/xiaomi/protocol/ICustomCaptureResult;->setCaptureId(Ljava/lang/String;)V

    sget-object v7, Landroid/hardware/camera2/CaptureResult;->SENSOR_TIMESTAMP:Landroid/hardware/camera2/CaptureResult$Key;

    invoke-virtual {p0, v7}, Landroid/hardware/camera2/CaptureResult;->get(Landroid/hardware/camera2/CaptureResult$Key;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Long;

    if-eqz v7, :cond_starlight_fallback

    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    move-result-wide v7

    invoke-virtual {v10, v7, v8}, Lcom/xiaomi/protocol/ICustomCaptureResult;->setTimeStamp(J)V

    :cond_starlight_fallback
    :try_start_0
    const/4 v9, 0x6

    const-class v5, Landroid/hardware/camera2/CaptureRequest;

    const-class v5, Landroid/hardware/camera2/CaptureRequest;

    const-string/jumbo v7, "tyNtibpgCeeav"

    const-string v7, "getNativeCopy"

    const/4 v9, 0x5

    new-array v8, v4, [Ljava/lang/Class;

    invoke-virtual {v5, v7, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    const/4 v9, 0x4

    const/4 v7, 0x1

    const/4 v9, 0x0

    invoke-virtual {v5, v7}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    const/4 v9, 0x5

    invoke-virtual {p0}, Landroid/hardware/camera2/CaptureResult;->getRequest()Landroid/hardware/camera2/CaptureRequest;

    move-result-object v7

    const/4 v9, 0x1

    new-array v8, v4, [Ljava/lang/Object;

    const/4 v9, 0x5

    invoke-virtual {v5, v7, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    const/4 v9, 0x6

    check-cast v5, Landroid/os/Parcelable;

    const/4 v9, 0x0

    new-instance v7, Ljava/lang/StringBuilder;

    const/4 v9, 0x3

    invoke-direct {v7, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/4 v9, 0x0

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-array v7, v4, [Ljava/lang/Object;

    const/4 v9, 0x6

    invoke-static {v6, v1, v7}, Lcom/android/camera/log/Log;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    new-instance v1, Lcom/xiaomi/protocol/ICustomCaptureResult;

    const/4 v9, 0x1

    invoke-direct {v1}, Lcom/xiaomi/protocol/ICustomCaptureResult;-><init>()V
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_1

    :try_start_1
    const/4 v9, 0x7

    invoke-virtual {p0}, Landroid/hardware/camera2/CaptureResult;->getFrameNumber()J

    move-result-wide v7

    const/4 v9, 0x0

    invoke-virtual {v1, v7, v8}, Lcom/xiaomi/protocol/ICustomCaptureResult;->setFrameNumber(J)V

    invoke-virtual {p0}, Landroid/hardware/camera2/CaptureResult;->getRequest()Landroid/hardware/camera2/CaptureRequest;

    move-result-object v3

    const/4 v9, 0x4

    invoke-virtual {v1, v3}, Lcom/xiaomi/protocol/ICustomCaptureResult;->setRequest(Landroid/hardware/camera2/CaptureRequest;)V

    const/4 v9, 0x5

    invoke-virtual {v1, v5}, Lcom/xiaomi/protocol/ICustomCaptureResult;->setParcelRequest(Landroid/os/Parcelable;)V

    invoke-virtual {p0}, Landroid/hardware/camera2/CaptureResult;->getSequenceId()I

    move-result v3

    const/4 v9, 0x1

    invoke-virtual {v1, v3}, Lcom/xiaomi/protocol/ICustomCaptureResult;->setSequenceId(I)V

    const/4 v9, 0x4

    invoke-virtual {v1, v2}, Lcom/xiaomi/protocol/ICustomCaptureResult;->setResults(Landroid/os/Parcelable;)V

    const/4 v9, 0x1

    invoke-virtual {v1, p1}, Lcom/xiaomi/protocol/ICustomCaptureResult;->setCaptureId(Ljava/lang/String;)V

    sget-object p1, Landroid/hardware/camera2/CaptureResult;->SENSOR_TIMESTAMP:Landroid/hardware/camera2/CaptureResult$Key;

    invoke-virtual {p0, p1}, Landroid/hardware/camera2/CaptureResult;->get(Landroid/hardware/camera2/CaptureResult$Key;)Ljava/lang/Object;

    move-result-object p0

    const/4 v9, 0x5

    check-cast p0, Ljava/lang/Long;

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    move-result-wide p0

    invoke-virtual {v1, p0, p1}, Lcom/xiaomi/protocol/ICustomCaptureResult;->setTimeStamp(J)V

    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    const/4 v9, 0x2

    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const/4 v9, 0x2

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const/4 v9, 0x1

    new-array p1, v4, [Ljava/lang/Object;

    invoke-static {v6, p0, p1}, Lcom/android/camera/log/Log;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :catch_0
    move-exception p0

    move-object v3, v1

    move-object v3, v1

    const/4 v9, 0x1

    goto :goto_0

    :catch_1
    move-exception p0

    move-object v1, v10

    :goto_0
    const/4 v9, 0x7

    const-string p1, "getCustomCaptureResult: getCustomCaptureResult"

    invoke-static {v6, p1, p0}, Lcom/android/camera/log/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_1
    return-object v1
.end method

.method public static b(Landroid/hardware/camera2/CaptureResult;)Landroid/os/Parcelable;
    .locals 5

    const/4 v0, 0x0

    move v4, v0

    :try_start_0
    const-class v1, Landroid/hardware/camera2/CaptureResult;

    const/4 v4, 0x4

    const-string v2, "getNativeCopy"

    new-array v3, v0, [Ljava/lang/Class;

    const/4 v4, 0x7

    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    const/4 v2, 0x1

    or-int/2addr v4, v2

    invoke-virtual {v1, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    new-array v2, v0, [Ljava/lang/Object;

    const/4 v4, 0x1

    invoke-virtual {v1, p0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/os/Parcelable;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v4, 0x2

    goto :goto_0

    :catch_0
    move-exception p0

    const/4 v4, 0x5

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    const/4 v4, 0x7

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v4, 0x4

    const-string v1, "iCeiecuteUlamrDa"

    const-string v1, "CameraDeviceUtil"

    const/4 v4, 0x0

    invoke-static {v1, p0, v0}, Lcom/android/camera/log/Log;->e(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    const/4 v4, 0x5

    const/4 p0, 0x0

    :goto_0
    return-object p0
.end method

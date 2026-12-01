.class public final Lcom/android/camera/b$b;
.super Landroid/os/Binder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/android/camera/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# static fields
.field public static final synthetic g:I


# instance fields
.field public final a:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public b:Lrg/t;

.field public c:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lna/e;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Ljava/lang/Object;

.field public e:Z

.field public final synthetic f:Lcom/android/camera/b;


# direct methods
.method public constructor <init>(Lcom/android/camera/b;)V
    .locals 3

    const/4 v2, 0x3

    iput-object p1, p0, Lcom/android/camera/b$b;->f:Lcom/android/camera/b;

    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    new-instance p1, Ljava/util/concurrent/CopyOnWriteArrayList;

    const/4 v2, 0x6

    invoke-direct {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object p1, p0, Lcom/android/camera/b$b;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance p1, Ljava/lang/Object;

    const/4 v2, 0x4

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/android/camera/b$b;->d:Ljava/lang/Object;

    const/4 v2, 0x0

    invoke-static {}, Lcom/xiaomi/camera/basic/Global;->getApplication()Landroid/app/Application;

    move-result-object p1

    const/4 v2, 0x3

    invoke-static {p1}, Lcom/xiaomi/camera/imagecodec/ReprocessorFactory;->init(Landroid/content/Context;)V

    const/4 v2, 0x4

    sget-boolean p1, Lkc/b;->i:Z

    sget-object p1, Lkc/b$b;->a:Lkc/b;

    const/4 v2, 0x6

    invoke-virtual {p1}, Lkc/b;->A0()Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 v2, 0x7

    invoke-static {}, Li7/e;->R()Li7/e;

    move-result-object p1

    invoke-virtual {p1}, Li7/e;->L()I

    move-result p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    const/4 v2, 0x3

    invoke-static {}, Li7/e;->R()Li7/e;

    move-result-object v0

    invoke-virtual {v0}, Li7/e;->i()I

    move-result v0

    const/4 v2, 0x3

    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x7

    invoke-static {}, Lcom/android/camera/b;->b()Lcom/xiaomi/camera/imagecodec/Reprocessor;

    move-result-object v1

    const/4 v2, 0x0

    invoke-interface {v1, p1, v0}, Lcom/xiaomi/camera/imagecodec/Reprocessor;->setVirtualCameraIds(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    invoke-static {}, Lcom/android/camera/b;->b()Lcom/xiaomi/camera/imagecodec/Reprocessor;

    move-result-object p1

    invoke-static {}, Lcom/xiaomi/camera/basic/Global;->getApplication()Landroid/app/Application;

    move-result-object v0

    const/4 v2, 0x4

    invoke-interface {p1, v0}, Lcom/xiaomi/camera/imagecodec/Reprocessor;->init(Landroid/content/Context;)V

    invoke-static {}, Lio/reactivex/schedulers/Schedulers;->io()Lio/reactivex/Scheduler;

    move-result-object p1

    const/4 v2, 0x5

    new-instance v0, Landroidx/activity/b;

    const/4 v2, 0x2

    const/4 v1, 0x4

    invoke-direct {v0, p0, v1}, Landroidx/activity/b;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1, v0}, Lde/b;->p(Lio/reactivex/Scheduler;Ljava/lang/Runnable;)Lio/reactivex/disposables/Disposable;

    return-void
.end method

.method public static j(Landroid/util/SparseArray;Landroid/util/SparseArray;)Z
    .locals 6
    .annotation build Lcom/android/camera/jacoco/JacocoForceIgnore;
    .end annotation

    const-string v5, " ported by Starlight "

    const/4 v0, 0x0

    if-nez p1, :cond_0

    const/4 v5, 0x0

    goto :goto_1

    :cond_0
    const/4 v5, 0x6

    invoke-virtual {p0}, Landroid/util/SparseArray;->size()I

    move-result v1

    const/4 v5, 0x1

    if-eqz v1, :cond_6

    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result v1

    if-nez v1, :cond_1

    const/4 v5, 0x1

    goto :goto_1

    :cond_1
    const/4 v5, 0x2

    invoke-virtual {p0}, Landroid/util/SparseArray;->size()I

    move-result v1

    const/4 v5, 0x7

    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result v2

    const/4 v5, 0x2

    if-eq v1, v2, :cond_2

    return v0

    :cond_2
    move v1, v0

    move v1, v0

    move v2, v1

    move v2, v1

    :goto_0
    invoke-virtual {p0}, Landroid/util/SparseArray;->size()I

    move-result v3

    const/4 v5, 0x4

    if-ge v1, v3, :cond_5

    const/4 v5, 0x5

    invoke-virtual {p0, v1}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v3

    const/4 v5, 0x3

    invoke-virtual {p1, v3}, Landroid/util/SparseArray;->indexOfKey(I)I

    move-result v4

    const/4 v5, 0x6

    if-gez v4, :cond_3

    return v0

    :cond_3
    const/4 v5, 0x2

    invoke-virtual {p0, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v4

    const/4 v5, 0x4

    check-cast v4, Lna/e;

    invoke-virtual {p1, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v3

    const/4 v5, 0x4

    check-cast v3, Lna/e;

    invoke-virtual {v4, v3}, Lna/e;->equals(Ljava/lang/Object;)Z

    move-result v3

    const/4 v5, 0x7

    if-nez v3, :cond_4

    const/4 v5, 0x2

    return v0

    :cond_4
    const/4 v5, 0x7

    add-int/lit8 v2, v2, 0x1

    const/4 v5, 0x0

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_5
    const/4 v5, 0x5

    invoke-virtual {p0}, Landroid/util/SparseArray;->size()I

    move-result p0

    const/4 v5, 0x0

    if-ne p0, v2, :cond_6

    const/4 v0, 0x6

    const/4 v0, 0x1

    :cond_6
    :goto_1
    const/4 v5, 0x5

    return v0
.end method


# virtual methods
.method public final a(Landroid/util/SparseArray;II)Landroid/util/SparseArray;
    .locals 10
    .param p1    # Landroid/util/SparseArray;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Lna/e;",
            ">;II)",
            "Landroid/util/SparseArray<",
            "Lna/e;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    const/4 v9, 0x4

    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result v0

    if-lez v0, :cond_a

    iget-object v0, p0, Lcom/android/camera/b$b;->d:Ljava/lang/Object;

    monitor-enter v0

    :goto_0
    :try_start_0
    iget-boolean v1, p0, Lcom/android/camera/b$b;->e:Z

    const/4 v2, 0x1

    const/4 v2, 0x0

    const/4 v9, 0x1

    if-nez v1, :cond_0

    const-string v1, "LocalParallelService"

    const-string/jumbo v3, "igs .giwatn.v.eiinmine"

    const-string/jumbo v3, "waiting mivi engine..."

    new-array v4, v2, [Ljava/lang/Object;

    invoke-static {v1, v3, v4}, Lcom/android/camera/log/Log;->i(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_b

    :try_start_1
    iget-object v1, p0, Lcom/android/camera/b$b;->d:Ljava/lang/Object;

    const/4 v9, 0x2

    const-wide/16 v3, 0x32

    invoke-virtual {v1, v3, v4}, Ljava/lang/Object;->wait(J)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_b

    goto :goto_0

    :catch_0
    move-exception v1

    :try_start_2
    const/4 v9, 0x7

    const-string v3, "LocalParallelService"

    const/4 v9, 0x7

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    new-array v2, v2, [Ljava/lang/Object;

    const/4 v9, 0x2

    invoke-static {v3, v1, v2}, Lcom/android/camera/log/Log;->e(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    const/4 v9, 0x3

    goto :goto_0

    :cond_0
    const/4 v9, 0x1

    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_b

    const/4 v9, 0x7

    monitor-enter p0

    :try_start_3
    iget-object v0, p0, Lcom/android/camera/b$b;->c:Landroid/util/SparseArray;

    const/4 v9, 0x0

    invoke-static {p1, v0}, Lcom/android/camera/b$b;->j(Landroid/util/SparseArray;Landroid/util/SparseArray;)Z

    move-result v0

    const/4 v9, 0x4

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    const/4 v9, 0x5

    iget-object v0, p0, Lcom/android/camera/b$b;->b:Lrg/t;

    const/4 v9, 0x4

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lrg/t;->k()Z

    move-result v0

    if-eqz v0, :cond_1

    const-string p1, "LocalParallelService"

    new-instance v0, Ljava/lang/StringBuilder;

    const/4 v9, 0x4

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v9, 0x6

    const-string v3, "configCaptureOutputBuffer: reuse current processor: "

    const/4 v9, 0x1

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v9, 0x3

    iget-object v3, p0, Lcom/android/camera/b$b;->b:Lrg/t;

    const/4 v9, 0x6

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v9, 0x6

    new-array v2, v2, [Ljava/lang/Object;

    const/4 v9, 0x6

    invoke-static {p1, v0, v2}, Lcom/android/camera/log/Log;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/android/camera/b$b;->b:Lrg/t;

    iget-object v0, p1, Lrg/t;->j:Ljava/lang/Object;

    monitor-enter v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    const/4 v9, 0x4

    iput p2, p1, Lrg/t;->o:I

    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    :try_start_5
    const/4 v9, 0x3

    iget-object p1, p0, Lcom/android/camera/b$b;->b:Lrg/t;

    iget-object p2, p1, Lrg/t;->j:Ljava/lang/Object;

    monitor-enter p2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :try_start_6
    iput p3, p1, Lrg/t;->n:I

    monitor-exit p2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    :try_start_7
    iget-object p1, p0, Lcom/android/camera/b$b;->b:Lrg/t;

    const/4 v9, 0x1

    iget-object p2, p1, Lrg/t;->j:Ljava/lang/Object;

    const/4 v9, 0x5

    monitor-enter p2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    :try_start_8
    const/4 v9, 0x7

    iget-object p1, p1, Lrg/t;->e:Landroid/util/SparseArray;

    const/4 v9, 0x4

    monitor-exit p2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    :try_start_9
    invoke-static {p1}, Lna/d;->b(Landroid/util/SparseArray;)Landroid/util/SparseArray;

    move-result-object p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    const/4 v9, 0x2

    goto/16 :goto_6

    :catchall_0
    move-exception p1

    :try_start_a
    const/4 v9, 0x7

    monitor-exit p2
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    :try_start_b
    throw p1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    :catchall_1
    move-exception p1

    const/4 v9, 0x1

    goto/16 :goto_7

    :catchall_2
    move-exception p1

    :try_start_c
    const/4 v9, 0x3

    monitor-exit p2
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_2

    :try_start_d
    const/4 v9, 0x5

    throw p1
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_1

    :catchall_3
    move-exception p1

    :try_start_e
    const/4 v9, 0x0

    monitor-exit v0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_3

    :try_start_f
    throw p1

    :cond_1
    const-string v0, "PacmlaeerlvSlolicera"

    const-string v0, "LocalParallelService"

    const/4 v9, 0x5

    new-instance v3, Ljava/lang/StringBuilder;

    const/4 v9, 0x6

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "configCaptureOutputBuffer: active PostProcessor size: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v9, 0x6

    iget-object v4, p0, Lcom/android/camera/b$b;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v4}, Ljava/util/concurrent/CopyOnWriteArrayList;->size()I

    move-result v4

    const/4 v9, 0x7

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/4 v9, 0x1

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const/4 v9, 0x6

    new-array v4, v2, [Ljava/lang/Object;

    const/4 v9, 0x0

    invoke-static {v0, v3, v4}, Lcom/android/camera/log/Log;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    move v0, v2

    move v0, v2

    :goto_1
    iget-object v3, p0, Lcom/android/camera/b$b;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v3}, Ljava/util/concurrent/CopyOnWriteArrayList;->size()I

    move-result v3

    const/4 v9, 0x1

    if-ge v0, v3, :cond_6

    const/4 v9, 0x7

    iget-object v3, p0, Lcom/android/camera/b$b;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    const/4 v9, 0x7

    invoke-virtual {v3, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lrg/t;

    const/4 v9, 0x0

    iget-object v4, v3, Lrg/t;->j:Ljava/lang/Object;

    monitor-enter v4
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_1

    :try_start_10
    const/4 v9, 0x4

    iget v5, v3, Lrg/t;->v:I

    const/4 v6, 0x3

    move v9, v6

    const/4 v7, 0x1

    const/4 v9, 0x5

    if-ne v6, v5, :cond_2

    move v5, v7

    const/4 v9, 0x0

    goto :goto_2

    :cond_2
    const/4 v9, 0x0

    move v5, v2

    move v5, v2

    :goto_2
    monitor-exit v4
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    const/4 v9, 0x7

    if-eqz v5, :cond_3

    const/4 v9, 0x2

    goto :goto_3

    :cond_3
    :try_start_11
    const/4 v9, 0x4

    iget-object v4, v3, Lrg/t;->j:Ljava/lang/Object;

    const/4 v9, 0x1

    monitor-enter v4
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_1

    :try_start_12
    const/4 v9, 0x2

    iget-object v5, v3, Lrg/t;->e:Landroid/util/SparseArray;

    monitor-exit v4
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_7

    :try_start_13
    const/4 v9, 0x7

    invoke-static {p1, v5}, Lcom/android/camera/b$b;->j(Landroid/util/SparseArray;Landroid/util/SparseArray;)Z

    move-result v4

    const/4 v9, 0x0

    if-eqz v4, :cond_5

    invoke-virtual {v3}, Lrg/t;->k()Z

    move-result v4

    if-eqz v4, :cond_5

    const/4 v9, 0x1

    const-string v0, "eceaocSLlvorearlllPa"

    const-string v0, "LocalParallelService"

    new-instance v4, Ljava/lang/StringBuilder;

    const/4 v9, 0x7

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v9, 0x1

    const-string v5, "configCaptureOutputBuffer: reuse active processor: "

    const/4 v9, 0x2

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v9, 0x5

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const/4 v9, 0x0

    new-array v5, v2, [Ljava/lang/Object;

    invoke-static {v0, v4, v5}, Lcom/android/camera/log/Log;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object v0, v3, Lrg/t;->j:Ljava/lang/Object;

    monitor-enter v0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_1

    :try_start_14
    const/4 v9, 0x2

    iput p2, v3, Lrg/t;->o:I

    monitor-exit v0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_6

    :try_start_15
    iget-object v0, v3, Lrg/t;->j:Ljava/lang/Object;

    const/4 v9, 0x2

    monitor-enter v0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_1

    :try_start_16
    const/4 v9, 0x3

    iput p3, v3, Lrg/t;->n:I

    const/4 v9, 0x6

    monitor-exit v0
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_5

    :try_start_17
    iget-object v0, p0, Lcom/android/camera/b$b;->b:Lrg/t;

    if-eqz v0, :cond_4

    const/4 v9, 0x6

    if-eq v0, v3, :cond_4

    move-object v1, v0

    :cond_4
    iput-object p1, p0, Lcom/android/camera/b$b;->c:Landroid/util/SparseArray;

    const/4 v9, 0x3

    iput-object v3, p0, Lcom/android/camera/b$b;->b:Lrg/t;

    const/4 v9, 0x7

    iget-object v0, v3, Lrg/t;->j:Ljava/lang/Object;

    const/4 v9, 0x7

    monitor-enter v0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_1

    :try_start_18
    const/4 v9, 0x3

    iget-object v3, v3, Lrg/t;->e:Landroid/util/SparseArray;

    const/4 v9, 0x3

    monitor-exit v0
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_4

    :try_start_19
    invoke-static {v3}, Lna/d;->b(Landroid/util/SparseArray;)Landroid/util/SparseArray;

    move-result-object v0
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_1

    move-object v8, v1

    move-object v1, v0

    move-object v0, v8

    const/4 v9, 0x4

    goto :goto_4

    :catchall_4
    move-exception p1

    :try_start_1a
    monitor-exit v0
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_4

    :try_start_1b
    throw p1
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_1

    :catchall_5
    move-exception p1

    :try_start_1c
    const/4 v9, 0x5

    monitor-exit v0
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_5

    :try_start_1d
    throw p1
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_1

    :catchall_6
    move-exception p1

    :try_start_1e
    const/4 v9, 0x4

    monitor-exit v0
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_6

    :try_start_1f
    const/4 v9, 0x4

    throw p1
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_1

    :cond_5
    :goto_3
    const/4 v9, 0x5

    add-int/lit8 v0, v0, 0x1

    const/4 v9, 0x3

    goto/16 :goto_1

    :catchall_7
    move-exception p1

    :try_start_20
    monitor-exit v4
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_7

    :try_start_21
    throw p1
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_1

    :catchall_8
    move-exception p1

    :try_start_22
    const/4 v9, 0x0

    monitor-exit v4
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_8

    :try_start_23
    const/4 v9, 0x0

    throw p1

    :cond_6
    move-object v0, v1

    const/4 v9, 0x1

    move v7, v2

    move v7, v2

    :goto_4
    if-nez v7, :cond_8

    const/4 v9, 0x3

    invoke-virtual {p0}, Lcom/android/camera/b$b;->f()Lrg/t;

    move-result-object v1

    const/4 v9, 0x3

    iget-object v3, v1, Lrg/t;->j:Ljava/lang/Object;

    monitor-enter v3
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_1

    :try_start_24
    const/4 v9, 0x5

    iput p2, v1, Lrg/t;->o:I

    const/4 v9, 0x0

    monitor-exit v3
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_a

    :try_start_25
    const/4 v9, 0x5

    iget-object p2, v1, Lrg/t;->j:Ljava/lang/Object;

    const/4 v9, 0x5

    monitor-enter p2
    :try_end_25
    .catchall {:try_start_25 .. :try_end_25} :catchall_1

    :try_start_26
    iput p3, v1, Lrg/t;->n:I

    const/4 v9, 0x3

    monitor-exit p2
    :try_end_26
    .catchall {:try_start_26 .. :try_end_26} :catchall_9

    :try_start_27
    iget-object p2, p0, Lcom/android/camera/b$b;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    const/4 v9, 0x2

    invoke-virtual {p2, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    const-string p2, "PlLllbSvacriaeeeroal"

    const-string p2, "LocalParallelService"

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v3, "teooigun:c s:efutrfwnfs rperauOBeppuour ct"

    const-string v3, "configCaptureOutputBuffer: new processor: "

    invoke-virtual {p3, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v9, 0x1

    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    new-array v2, v2, [Ljava/lang/Object;

    const/4 v9, 0x2

    invoke-static {p2, p3, v2}, Lcom/android/camera/log/Log;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/android/camera/b$b;->b:Lrg/t;

    const/4 v9, 0x6

    if-eqz p2, :cond_7

    const/4 v9, 0x2

    goto :goto_5

    :cond_7
    move-object p2, v0

    move-object p2, v0

    :goto_5
    const/4 v9, 0x4

    iput-object p1, p0, Lcom/android/camera/b$b;->c:Landroid/util/SparseArray;

    iput-object v1, p0, Lcom/android/camera/b$b;->b:Lrg/t;

    invoke-virtual {v1, p1}, Lrg/t;->m(Landroid/util/SparseArray;)Landroid/util/SparseArray;

    move-result-object p1
    :try_end_27
    .catchall {:try_start_27 .. :try_end_27} :catchall_1

    move-object v1, p2

    const/4 v9, 0x2

    goto :goto_6

    :catchall_9
    move-exception p1

    :try_start_28
    monitor-exit p2
    :try_end_28
    .catchall {:try_start_28 .. :try_end_28} :catchall_9

    :try_start_29
    const/4 v9, 0x1

    throw p1
    :try_end_29
    .catchall {:try_start_29 .. :try_end_29} :catchall_1

    :catchall_a
    move-exception p1

    :try_start_2a
    const/4 v9, 0x2

    monitor-exit v3
    :try_end_2a
    .catchall {:try_start_2a .. :try_end_2a} :catchall_a

    :try_start_2b
    const/4 v9, 0x5

    throw p1

    :cond_8
    move-object p1, v1

    move-object v1, v0

    :goto_6
    const/4 v9, 0x7

    monitor-exit p0
    :try_end_2b
    .catchall {:try_start_2b .. :try_end_2b} :catchall_1

    if-eqz v1, :cond_9

    const/4 v9, 0x3

    invoke-virtual {v1}, Lrg/t;->o()V

    :cond_9
    return-object p1

    :goto_7
    :try_start_2c
    const/4 v9, 0x2

    monitor-exit p0
    :try_end_2c
    .catchall {:try_start_2c .. :try_end_2c} :catchall_1

    throw p1

    :catchall_b
    move-exception p0

    :try_start_2d
    monitor-exit v0
    :try_end_2d
    .catchall {:try_start_2d .. :try_end_2d} :catchall_b

    const/4 v9, 0x6

    throw p0

    :cond_a
    new-instance p0, Landroid/os/RemoteException;

    const-string p1, "List is empty"

    invoke-direct {p0, p1}, Landroid/os/RemoteException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public final b(Lcom/xiaomi/engine/BufferFormat;)V
    .locals 9
    .param p1    # Lcom/xiaomi/engine/BufferFormat;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    invoke-virtual {p0}, Lcom/android/camera/b$b;->c()Lrg/t;

    move-result-object p0

    const/4 v8, 0x1

    const/4 v0, 0x0

    const/4 v8, 0x2

    if-eqz p0, :cond_9

    iget-object v1, p0, Lrg/t;->j:Ljava/lang/Object;

    const/4 v8, 0x3

    monitor-enter v1

    :try_start_0
    iget v2, p0, Lrg/t;->v:I

    const/4 v8, 0x3

    const/4 v3, 0x3

    const/4 v8, 0x7

    if-ne v3, v2, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v8, 0x0

    move v2, v0

    move v2, v0

    :goto_0
    const/4 v8, 0x0

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    const/4 v8, 0x2

    if-eqz v2, :cond_1

    goto/16 :goto_4

    :cond_1
    const/4 v8, 0x3

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    const/4 v8, 0x5

    invoke-static {}, Lrg/c;->b()Lrg/c;

    move-result-object v3

    const/4 v8, 0x0

    const/16 v4, 0x12c

    const/4 v8, 0x7

    const/4 v5, 0x6

    invoke-virtual {v3, v4, v5}, Lrg/c;->f(II)I

    move-result v3

    const-string v4, "configCaptureSession: X. reuse image processor: "

    const-string v5, "PostProcessor"

    const/4 v8, 0x5

    new-instance v6, Ljava/lang/StringBuilder;

    const/4 v8, 0x2

    const-string v7, "m:sucs.pnfCtapi ESo  iorfen =reato"

    const-string v7, "configCaptureSession: E. format = "

    const/4 v8, 0x4

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const/4 v8, 0x0

    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    new-array v7, v0, [Ljava/lang/Object;

    invoke-static {v5, v6, v7}, Lcom/android/camera/log/Log;->i(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object v5, p0, Lrg/t;->j:Ljava/lang/Object;

    monitor-enter v5

    :try_start_1
    const/4 v8, 0x7

    iget-object v6, p0, Lrg/t;->c:Ljava/util/HashMap;

    const/4 v8, 0x4

    invoke-virtual {v6, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    const/4 v8, 0x6

    check-cast v6, Lrg/n;

    const/4 v8, 0x5

    if-eqz v6, :cond_4

    invoke-virtual {v6}, Lrg/n;->n()Z

    move-result v7

    const/4 v8, 0x3

    if-nez v7, :cond_4

    invoke-virtual {v6}, Lrg/n;->x()Z

    move-result v7

    if-eqz v7, :cond_4

    iget-object p1, p0, Lrg/t;->b:Lrg/n;

    if-eq p1, v6, :cond_3

    if-eqz p1, :cond_2

    const/4 v8, 0x1

    invoke-virtual {p1}, Lrg/n;->w()V

    :cond_2
    iput-object v6, p0, Lrg/t;->b:Lrg/n;

    :cond_3
    const-string p0, "PostProcessor"

    const/4 v8, 0x1

    new-instance p1, Ljava/lang/StringBuilder;

    const/4 v8, 0x5

    invoke-direct {p1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const/4 v8, 0x7

    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v8, 0x0

    invoke-static {p0, p1, v0}, Lcom/android/camera/log/Log;->i(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    monitor-exit v5

    goto :goto_2

    :cond_4
    iget-object v4, p0, Lrg/t;->b:Lrg/n;

    if-eqz v4, :cond_5

    const/4 v8, 0x1

    invoke-virtual {v4}, Lrg/n;->w()V

    :cond_5
    const/4 v8, 0x6

    iget-object v4, p0, Lrg/t;->c:Ljava/util/HashMap;

    const/4 v8, 0x2

    invoke-virtual {v4}, Ljava/util/HashMap;->isEmpty()Z

    move-result v4

    const/4 v8, 0x1

    if-nez v4, :cond_6

    const/4 v8, 0x5

    invoke-virtual {p0}, Lrg/t;->p()V

    :cond_6
    const/4 v8, 0x7

    invoke-virtual {p1}, Lcom/xiaomi/engine/BufferFormat;->getGraphDescriptor()Lcom/xiaomi/engine/GraphDescriptorBean;

    move-result-object v4

    const/4 v8, 0x2

    invoke-virtual {v4}, Lcom/xiaomi/engine/GraphDescriptorBean;->getStreamNumber()I

    move-result v4

    const/4 v8, 0x2

    const/4 v6, 0x2

    if-ne v4, v6, :cond_7

    const/4 v8, 0x5

    new-instance v4, Lrg/h;

    const/4 v8, 0x4

    iget-object v6, p0, Lrg/t;->C:Lrg/t$e;

    const/4 v8, 0x2

    invoke-direct {v4, v6, p1}, Lrg/h;-><init>(Lrg/t$e;Lcom/xiaomi/engine/BufferFormat;)V

    const/4 v8, 0x0

    goto :goto_1

    :catchall_0
    move-exception p0

    const/4 v8, 0x6

    goto :goto_3

    :cond_7
    new-instance v4, Lrg/b0;

    const/4 v8, 0x3

    iget-object v6, p0, Lrg/t;->C:Lrg/t$e;

    const/4 v8, 0x5

    invoke-direct {v4, v6, p1}, Lrg/b0;-><init>(Lrg/t$e;Lcom/xiaomi/engine/BufferFormat;)V

    :goto_1
    iget v6, p0, Lrg/t;->a:I

    const/4 v8, 0x5

    if-lez v6, :cond_8

    const/4 v8, 0x2

    iput v6, v4, Lrg/n;->a:I

    :cond_8
    const/4 v8, 0x2

    iput v6, v4, Lrg/n;->e:I

    const/4 v8, 0x6

    invoke-virtual {v4}, Lrg/b;->J()V

    const/4 v8, 0x3

    invoke-virtual {v4, p1}, Lrg/n;->b(Lcom/xiaomi/engine/BufferFormat;)Ljava/util/ArrayList;

    move-result-object v6

    const/4 v8, 0x6

    iget-object v7, p0, Lrg/t;->y:Lrg/t$a;

    invoke-static {p1, v6, v7}, Lcom/xiaomi/engine/MiCameraAlgo;->createSessionByOutputConfigurations(Lcom/xiaomi/engine/BufferFormat;Ljava/util/List;Lcom/xiaomi/engine/TaskSession$SessionStatusCallback;)Lcom/xiaomi/engine/TaskSession;

    move-result-object v6

    invoke-virtual {v4, v6}, Lrg/b;->I(Lcom/xiaomi/engine/TaskSession;)V

    iget-object v6, p0, Lrg/t;->c:Ljava/util/HashMap;

    invoke-virtual {v6, p1, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v4, p0, Lrg/t;->b:Lrg/n;

    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const-string p0, "PostProcessor"

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v5, "configCaptureSession: X. new image processor: "

    invoke-direct {p1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v8, 0x5

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v8, 0x6

    invoke-static {p0, p1, v0}, Lcom/android/camera/log/Log;->i(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_2
    const/4 v8, 0x0

    invoke-static {}, Lrg/c;->b()Lrg/c;

    move-result-object p0

    const/4 v8, 0x2

    invoke-virtual {p0, v3}, Lrg/c;->i(I)V

    const-string p0, "LocalParallelService"

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "configCaptureSession: cost="

    const/4 v8, 0x6

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const/4 v8, 0x1

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    const/4 v8, 0x3

    sub-long/2addr v3, v1

    const/4 v8, 0x5

    invoke-virtual {p1, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1}, Lcom/android/camera/log/LogK;->i(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v8, 0x0

    return-void

    :goto_3
    :try_start_2
    const/4 v8, 0x6

    monitor-exit v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    const/4 v8, 0x5

    throw p0

    :catchall_1
    move-exception p0

    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw p0

    :cond_9
    :goto_4
    const-string p1, "LcevrllPqlaolraSeaci"

    const-string p1, "LocalParallelService"

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "l.srPpiTpsTpo cAaoEnrss Psnece:uooo S_SrutC: TsierfreclDsr EoogOSn"

    const-string v2, "configCaptureSession: null processor or STATE_STOPPED. processor: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const/4 v8, 0x7

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v8, 0x0

    invoke-static {p1, p0, v0}, Lcom/android/camera/log/Log;->w(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    const/4 v8, 0x7

    return-void
.end method

.method public final c()Lrg/t;
    .locals 2

    const/4 v1, 0x4

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lcom/android/camera/b$b;->b:Lrg/t;

    monitor-exit p0

    const/4 v1, 0x6

    return-object v0

    :catchall_0
    move-exception v0

    const/4 v1, 0x6

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v1, 0x0

    throw v0
.end method

.method public final d()I
    .locals 6
    .annotation build Lcom/android/camera/jacoco/JacocoIgnore;
        ignore = false
        key = "supportHHTAlgo"
        type = 0x0
    .end annotation

    invoke-virtual {p0}, Lcom/android/camera/b$b;->c()Lrg/t;

    move-result-object p0

    const/4 v5, 0x0

    const/4 v0, 0x0

    if-eqz p0, :cond_0

    const-string v1, "isIdle: processor = "

    iget-object v2, p0, Lrg/t;->l:Ljava/lang/Object;

    const/4 v5, 0x5

    monitor-enter v2

    :try_start_0
    const-string v3, "PostProcessor"

    const/4 v5, 0x1

    new-instance v4, Ljava/lang/StringBuilder;

    const/4 v5, 0x0

    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "at mk ,Nsu ="

    const-string v1, ", taskNum = "

    const/4 v5, 0x7

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lrg/t;->k:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->size()I

    move-result v1

    const/4 v5, 0x4

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v5, 0x5

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v5, 0x0

    invoke-static {v3, v1, v0}, Lcom/android/camera/log/Log;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object p0, p0, Lrg/t;->k:Ljava/util/HashMap;

    invoke-virtual {p0}, Ljava/util/HashMap;->size()I

    move-result p0

    const/4 v5, 0x0

    monitor-exit v2

    return p0

    :catchall_0
    move-exception p0

    const/4 v5, 0x0

    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0

    :cond_0
    const/4 v5, 0x2

    const-string p0, "aalioaLoPlceeclrvelr"

    const-string p0, "LocalParallelService"

    const/4 v5, 0x7

    const-string v1, "preeabss ualcuPronmaloeNk llr:tsTl"

    const-string v1, "getParallelTaskNum: null processor"

    const/4 v5, 0x2

    new-array v2, v0, [Ljava/lang/Object;

    const/4 v5, 0x2

    invoke-static {p0, v1, v2}, Lcom/android/camera/log/Log;->w(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    return v0
.end method

.method public final e()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lrg/t;",
            ">;"
        }
    .end annotation

    const/4 v1, 0x3

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lcom/android/camera/b$b;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    const/4 v1, 0x5

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    const/4 v1, 0x0

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final f()Lrg/t;
    .locals 4

    new-instance v0, Lrg/t;

    invoke-static {}, Lcom/xiaomi/camera/basic/Global;->getApplication()Landroid/app/Application;

    const/4 v3, 0x4

    iget-object p0, p0, Lcom/android/camera/b$b;->f:Lcom/android/camera/b;

    iget-object v1, p0, Lcom/android/camera/b;->e:Lcom/android/camera/b$a;

    invoke-direct {v0, v1}, Lrg/t;-><init>(Lcom/android/camera/b$a;)V

    iget v1, p0, Lcom/android/camera/b;->c:I

    const/4 v3, 0x0

    if-lez v1, :cond_0

    iput v1, v0, Lrg/t;->a:I

    :cond_0
    const/4 v3, 0x1

    iget-boolean v1, p0, Lcom/android/camera/b;->d:Z

    iput-boolean v1, v0, Lrg/t;->p:Z

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "ePst=tuslaotierRee ancs P:ouirPNlsqxbra eomurl"

    const-string v2, "initPostProcessor: maxParallelRequestNumber = "

    const/4 v3, 0x0

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, p0, Lcom/android/camera/b;->c:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/4 v3, 0x7

    const-string v2, ",ceriq p eus r=eeSsRRpo"

    const-string v2, ", SRRequireReprocess = "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v3, 0x6

    iget-boolean p0, p0, Lcom/android/camera/b;->d:Z

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const/4 v3, 0x2

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const/4 v3, 0x7

    const/4 v1, 0x0

    const/4 v3, 0x4

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v3, 0x4

    const-string v2, "LocalParallelService"

    const/4 v3, 0x5

    invoke-static {v2, p0, v1}, Lcom/android/camera/log/Log;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v0
.end method

.method public final g()Z
    .locals 8

    invoke-virtual {p0}, Lcom/android/camera/b$b;->c()Lrg/t;

    move-result-object p0

    const/4 v7, 0x4

    const/4 v0, 0x0

    if-eqz p0, :cond_4

    iget-object v1, p0, Lrg/t;->l:Ljava/lang/Object;

    const/4 v7, 0x4

    monitor-enter v1

    :try_start_0
    iget-object p0, p0, Lrg/t;->k:Ljava/util/HashMap;

    const/4 v7, 0x5

    invoke-virtual {p0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object p0

    const/4 v7, 0x2

    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    const/4 v7, 0x4

    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    const/4 v7, 0x7

    check-cast v2, Lrg/q;

    iget v3, v2, Lrg/q;->A:I

    const/4 v7, 0x5

    const/4 v4, 0x1

    const/4 v7, 0x3

    if-eqz v3, :cond_2

    if-eq v3, v4, :cond_2

    const/16 v5, 0x14

    const/4 v7, 0x2

    if-eq v3, v5, :cond_2

    const/16 v5, 0x8

    const/4 v7, 0x1

    if-eq v3, v5, :cond_2

    const/4 v7, 0x1

    const/16 v5, 0xa

    const/4 v7, 0x3

    if-eq v3, v5, :cond_2

    const/16 v5, 0x11

    if-eq v3, v5, :cond_2

    const/16 v5, 0x12

    const/4 v7, 0x1

    if-eq v3, v5, :cond_2

    const/16 v5, 0x18

    const/4 v7, 0x0

    if-eq v3, v5, :cond_2

    invoke-static {v3}, Lzf/c;->a(I)Z

    move-result v3

    const/4 v7, 0x4

    if-eqz v3, :cond_1

    goto :goto_0

    :cond_1
    move v3, v0

    goto :goto_1

    :cond_2
    :goto_0
    const/4 v7, 0x6

    move v3, v4

    move v3, v4

    :goto_1
    if-nez v3, :cond_0

    iget-boolean v3, v2, Lrg/q;->x:Z

    const/4 v7, 0x4

    if-eqz v3, :cond_0

    const/4 v7, 0x7

    const-string/jumbo p0, "sstcooPrqsorP"

    const-string p0, "PostProcessor"

    new-instance v3, Ljava/lang/StringBuilder;

    const/4 v7, 0x2

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v7, 0x0

    const-string v5, "TisettasBat elA oenuqRpk::dgeyylaDoascs"

    const-string v5, "isAnyRequestBlocked: taskData algoType:"

    const/4 v7, 0x0

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v5, v2, Lrg/q;->A:I

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    const-string v5, "pimmtmesat ,"

    const-string v5, ", timestamp:"

    const/4 v7, 0x0

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x5

    iget-wide v5, v2, Lrg/q;->e:J

    const/4 v7, 0x6

    invoke-virtual {v3, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v7, 0x5

    new-array v0, v0, [Ljava/lang/Object;

    invoke-static {p0, v2, v0}, Lcom/android/camera/log/Log;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    monitor-exit v1

    move v0, v4

    move v0, v4

    goto :goto_2

    :cond_3
    const/4 v7, 0x7

    monitor-exit v1

    :goto_2
    return v0

    :catchall_0
    move-exception p0

    const/4 v7, 0x6

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0

    :cond_4
    const-string/jumbo p0, "rvelocSllLrcPaeiaole"

    const-string p0, "LocalParallelService"

    const/4 v7, 0x6

    const-string/jumbo v1, "qlsnub roBedc npelctkReAyls:osoiure"

    const-string v1, "isAnyRequestBlocked: null processor"

    const/4 v7, 0x5

    new-array v2, v0, [Ljava/lang/Object;

    invoke-static {p0, v1, v2}, Lcom/android/camera/log/Log;->w(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    const/4 v7, 0x7

    return v0
.end method

.method public final h()Z
    .locals 4

    const/4 v3, 0x0

    invoke-virtual {p0}, Lcom/android/camera/b$b;->c()Lrg/t;

    move-result-object p0

    const/4 v0, 0x0

    if-eqz p0, :cond_2

    iget-object v1, p0, Lrg/t;->l:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    const/4 v3, 0x3

    iget-object p0, p0, Lrg/t;->k:Ljava/util/HashMap;

    invoke-virtual {p0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object p0

    const/4 v3, 0x3

    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    const/4 v3, 0x1

    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    const/4 v3, 0x1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    const/4 v3, 0x2

    check-cast v2, Lrg/q;

    iget-boolean v2, v2, Lrg/q;->w:Z

    if-eqz v2, :cond_0

    const/4 v3, 0x5

    monitor-exit v1

    const/4 v0, 0x3

    const/4 v0, 0x1

    const/4 v3, 0x4

    goto :goto_0

    :cond_1
    monitor-exit v1

    :goto_0
    return v0

    :catchall_0
    move-exception p0

    const/4 v3, 0x2

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0

    :cond_2
    const/4 v3, 0x3

    const-string p0, "LocalParallelService"

    const-string v1, "nRtc RusgrseslioIcueqnoArnWPyue sMFe:oNrspsHsl"

    const-string v1, "isAnyRequestIsHWMFNRProcessing: null processor"

    const/4 v3, 0x2

    new-array v2, v0, [Ljava/lang/Object;

    const/4 v3, 0x0

    invoke-static {p0, v1, v2}, Lcom/android/camera/log/Log;->w(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    const/4 v3, 0x5

    return v0
.end method

.method public final i()Z
    .locals 2

    const/4 v1, 0x1

    invoke-virtual {p0}, Lcom/android/camera/b$b;->e()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v1, 0x7

    if-eqz v0, :cond_1

    const/4 v1, 0x3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x0

    check-cast v0, Lrg/t;

    invoke-virtual {v0}, Lrg/t;->t()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p0, 0x3

    const/4 p0, 0x0

    return p0

    :cond_1
    const/4 v1, 0x1

    const/4 p0, 0x1

    return p0
.end method

.method public final k()Z
    .locals 9

    const/4 v8, 0x1

    invoke-virtual {p0}, Lcom/android/camera/b$b;->c()Lrg/t;

    move-result-object p0

    const/4 v8, 0x3

    const/4 v0, 0x0

    const/4 v8, 0x0

    if-eqz p0, :cond_9

    invoke-static {}, Lcom/xiaomi/camera/imagecodec/ImagePool;->getHalPoolInstance()Lcom/xiaomi/camera/imagecodec/ImagePool;

    move-result-object v1

    const/4 v2, 0x4

    const/4 v8, 0x0

    invoke-virtual {v1, v2}, Lcom/xiaomi/camera/imagecodec/ImagePool;->isImageQueueFull(I)Z

    move-result v1

    const/4 v8, 0x3

    if-eqz v1, :cond_0

    const/4 v8, 0x2

    new-array v2, v0, [Ljava/lang/Object;

    const-string/jumbo v3, "rssroPcpoPoet"

    const-string v3, "PostProcessor"

    const/4 v8, 0x3

    const-string/jumbo v4, "rCd:tIerqaoeu  nisgtrlaeuenmWet"

    const-string v4, "needWaitImageClose: return true"

    invoke-static {v3, v4, v2}, Lcom/android/camera/log/Log;->i(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_0
    const/4 v8, 0x0

    const/4 v2, 0x1

    if-nez v1, :cond_8

    sget-boolean v1, Lkc/b;->i:Z

    sget-object v1, Lkc/b$b;->a:Lkc/b;

    const/4 v8, 0x4

    iget-object v1, v1, Lkc/b;->e:Ldevice_common;

    const/4 v8, 0x0

    invoke-virtual {v1}, Ldevice_common;->D6()Z

    move-result v1

    const/4 v8, 0x6

    if-eqz v1, :cond_5

    iget-object v1, p0, Lrg/t;->b:Lrg/n;

    iget-object v3, p0, Lrg/t;->l:Ljava/lang/Object;

    const/4 v8, 0x6

    monitor-enter v3

    :try_start_0
    iget-object v4, p0, Lrg/t;->k:Ljava/util/HashMap;

    invoke-virtual {v4}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v4

    const/4 v8, 0x7

    invoke-interface {v4}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v4

    const/4 v8, 0x4

    move v5, v0

    move v5, v0

    :cond_1
    :goto_0
    const/4 v8, 0x0

    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    const/4 v8, 0x5

    if-eqz v6, :cond_4

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lrg/q;

    const/4 v8, 0x6

    iget-object v7, v6, Lrg/q;->P:Ljava/lang/Object;

    if-ne v7, v1, :cond_1

    iget-boolean v7, v6, Lrg/q;->x:Z

    if-nez v7, :cond_3

    iget v6, v6, Lrg/q;->Q:I

    const/4 v8, 0x1

    if-ne v2, v6, :cond_2

    move v6, v2

    goto :goto_1

    :cond_2
    const/4 v8, 0x1

    move v6, v0

    :goto_1
    const/4 v8, 0x2

    if-eqz v6, :cond_1

    :cond_3
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_4
    const/4 v8, 0x5

    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p0, p0, Lrg/t;->b:Lrg/n;

    if-eqz p0, :cond_6

    invoke-virtual {p0, v5}, Lrg/n;->o(I)Z

    move-result p0

    const/4 v8, 0x2

    if-eqz p0, :cond_6

    goto :goto_2

    :catchall_0
    move-exception p0

    :try_start_1
    const/4 v8, 0x2

    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p0

    :cond_5
    iget-object p0, p0, Lrg/t;->b:Lrg/n;

    if-eqz p0, :cond_6

    const/4 v8, 0x0

    invoke-virtual {p0}, Lrg/n;->k()Z

    move-result p0

    const/4 v8, 0x5

    if-eqz p0, :cond_6

    :goto_2
    const/4 v8, 0x5

    move p0, v2

    move p0, v2

    goto :goto_3

    :cond_6
    const/4 v8, 0x0

    move p0, v0

    :goto_3
    if-eqz p0, :cond_7

    const-string v1, "PcssortseoPrs"

    const-string v1, "PostProcessor"

    const/4 v8, 0x1

    const-string/jumbo v3, "temmugtnrEtnintdleAoregari r:u Wieen"

    const-string v3, "needWaitAlgorithmEngine: return true"

    new-array v4, v0, [Ljava/lang/Object;

    invoke-static {v1, v3, v4}, Lcom/android/camera/log/Log;->i(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_7
    if-eqz p0, :cond_a

    :cond_8
    const/4 v8, 0x7

    move v0, v2

    goto :goto_4

    :cond_9
    const-string p0, "LocalParallelService"

    const/4 v8, 0x1

    const-string v1, "needWaitProcess: null processor"

    new-array v2, v0, [Ljava/lang/Object;

    invoke-static {p0, v1, v2}, Lcom/android/camera/log/Log;->w(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_a
    :goto_4
    const/4 v8, 0x0

    return v0
.end method

.method public final l(Lcom/xiaomi/protocol/ICustomCaptureResult;Z)V
    .locals 4

    if-nez p1, :cond_starlight_result

    const-string v0, "onCaptureCompleted: null ICustomCaptureResult"

    invoke-static {v0}, Lcom/android/camera/debug/CameraDebug;->e(Ljava/lang/String;)V

    return-void

    :cond_starlight_result
    const/4 v3, 0x3

    invoke-virtual {p0}, Lcom/android/camera/b$b;->c()Lrg/t;

    move-result-object p0

    const/4 v3, 0x1

    const/4 v0, 0x0

    const/4 v3, 0x5

    if-eqz p0, :cond_0

    iget-object p0, p0, Lrg/t;->m:Lrg/t$g;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v3, 0x2

    new-instance p0, Ljava/lang/StringBuilder;

    const/4 v3, 0x2

    const-string/jumbo v1, "tl tou: oset[rmap0= md iCotpae]Cmeen"

    const-string v1, "[0] onCaptureCompleted: timestamp = "

    invoke-direct {p0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const/4 v3, 0x7

    invoke-virtual {p1}, Lcom/xiaomi/protocol/ICustomCaptureResult;->getTimeStamp()J

    move-result-wide v1

    const/4 v3, 0x5

    invoke-virtual {p0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, " frameNo = "

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v3, 0x3

    invoke-virtual {p1}, Lcom/xiaomi/protocol/ICustomCaptureResult;->getFrameNumber()J

    move-result-wide v1

    const/4 v3, 0x1

    invoke-virtual {p0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    new-array v0, v0, [Ljava/lang/Object;

    const-string v1, "eotrsbPrososP"

    const-string v1, "PostProcessor"

    const/4 v3, 0x6

    invoke-static {v1, p0, v0}, Lcom/android/camera/log/Log;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    sget-object p0, Lrg/p$f;->a:Lrg/p;

    invoke-virtual {p0, p1, p2}, Lrg/p;->f(Lcom/xiaomi/protocol/ICustomCaptureResult;Z)V

    goto :goto_0

    :cond_0
    const-string p0, ":pern uuo rcaloeutdeptosplremonCCs"

    const-string p0, "onCaptureCompleted: null processor"

    new-array p1, v0, [Ljava/lang/Object;

    const/4 v3, 0x2

    const-string p2, "LocalParallelService"

    invoke-static {p2, p0, p1}, Lcom/android/camera/log/Log;->w(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_0
    return-void
.end method

.method public final m(IJ)V
    .locals 5
    .annotation build Lcom/android/camera/jacoco/JacocoForceIgnore;
    .end annotation

    invoke-virtual {p0}, Lcom/android/camera/b$b;->c()Lrg/t;

    move-result-object p0

    const/4 v4, 0x2

    const/4 v0, 0x0

    const/4 v4, 0x5

    if-eqz p0, :cond_1

    iget-object p0, p0, Lrg/t;->m:Lrg/t$g;

    const/4 v4, 0x2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v4, 0x5

    const-string v1, "PostProcessor"

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "[0] onCaptureFailed: reason = "

    const/4 v4, 0x6

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, "m T ettp= rsiamisp"

    const-string p1, " firstTimestamp = "

    const/4 v4, 0x7

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v4, 0x3

    invoke-virtual {v2, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v4, 0x4

    new-array v2, v0, [Ljava/lang/Object;

    const/4 v4, 0x6

    invoke-static {v1, p1, v2}, Lcom/android/camera/log/Log;->w(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    sget-object p1, Lrg/p$f;->a:Lrg/p;

    new-instance v1, Lrg/v;

    const/4 v4, 0x0

    iget-object p0, p0, Lrg/t$g;->a:Lrg/t;

    const/4 v4, 0x3

    iget-object p0, p0, Lrg/t;->z:Lrg/t$b;

    const/4 v4, 0x0

    const/4 v2, 0x1

    invoke-direct {v1, p2, p3, p0, v2}, Lrg/v;-><init>(JLrg/t$b;Z)V

    const-string p0, "postCaptureFail: timestamp = "

    monitor-enter p1

    :try_start_0
    const-string v2, "ParallelDataZipper"

    const/4 v4, 0x6

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    new-array p2, v0, [Ljava/lang/Object;

    const/4 v4, 0x3

    invoke-static {v2, p0, p2}, Lcom/android/camera/log/Log;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    const/4 v4, 0x6

    iget-object p0, p1, Lrg/p;->a:Landroid/os/HandlerThread;

    invoke-virtual {p0}, Ljava/lang/Thread;->isAlive()Z

    move-result p0

    const/4 v4, 0x6

    if-eqz p0, :cond_0

    iget-object p0, p1, Lrg/p;->b:Lrg/p$a;

    if-eqz p0, :cond_0

    const/4 p2, 0x2

    const/4 v4, 0x5

    invoke-virtual {p0, p2, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p0

    const/4 v4, 0x7

    iget-object p2, p1, Lrg/p;->b:Lrg/p$a;

    const/4 v4, 0x5

    invoke-virtual {p2, p0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    goto :goto_0

    :cond_0
    const-string p0, "ParallelDataZipper"

    const-string p2, "postCaptureFail: worker thread has died"

    new-array p3, v0, [Ljava/lang/Object;

    const/4 v4, 0x0

    invoke-static {p0, p2, p3}, Lcom/android/camera/log/Log;->w(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {p1, v1}, Lrg/p;->i(Lrg/v;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    monitor-exit p1

    goto :goto_1

    :catchall_0
    move-exception p0

    monitor-exit p1

    throw p0

    :cond_1
    const-string p0, "iPclcelvqeeaLlorSaal"

    const-string p0, "LocalParallelService"

    const-string p1, "onCaptureFailed: null processor"

    const/4 v4, 0x4

    new-array p2, v0, [Ljava/lang/Object;

    invoke-static {p0, p1, p2}, Lcom/android/camera/log/Log;->w(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_1
    const/4 v4, 0x3

    return-void
.end method

.method public final n(Lrg/q;)V
    .locals 17

    move-object/from16 v0, p1

    move-object/from16 v0, p1

    invoke-virtual/range {p0 .. p0}, Lcom/android/camera/b$b;->c()Lrg/t;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_7

    iget-object v1, v1, Lrg/t;->m:Lrg/t$g;

    iget-object v3, v1, Lrg/t$g;->a:Lrg/t;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lrg/c;->b()Lrg/c;

    move-result-object v4

    const/16 v5, 0x1388

    const/4 v6, 0x2

    invoke-virtual {v4, v5, v6}, Lrg/c;->f(II)I

    move-result v4

    iput v4, v3, Lrg/t;->x:I

    iget-wide v11, v0, Lrg/q;->e:J

    iget-object v3, v0, Lrg/q;->L:Lcg/d;

    iget-object v4, v0, Lrg/q;->p:Ljava/lang/String;

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v7, "[0] onCaptureStarted: timestamp = "

    invoke-direct {v5, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v7, "h st av,e aP="

    const-string v7, ", savePath = "

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "= umfo p,nisy e"

    const-string v4, ", fusionType = "

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const-string/jumbo v5, "sPPsorsrootce"

    const-string v5, "PostProcessor"

    invoke-static {v5, v4}, Lcom/android/camera/log/LogK;->i(Ljava/lang/String;Ljava/lang/String;)V

    iget-boolean v4, v0, Lrg/q;->G:Z

    const/4 v15, 0x1

    if-nez v4, :cond_2

    iget-object v4, v1, Lrg/t$g;->a:Lrg/t;

    invoke-static {v4, v11, v12, v0}, Lrg/t;->i(Lrg/t;JLrg/q;)V

    iget-object v4, v0, Lrg/q;->s0:Lrg/q$a;

    if-eqz v4, :cond_0

    check-cast v4, Lcom/android/camera/module/Camera2Module$c;

    invoke-virtual {v4}, Lcom/android/camera/module/Camera2Module$c;->a()V

    :cond_0
    iget v4, v0, Lrg/q;->A:I

    const/4 v7, 0x4

    if-eq v4, v7, :cond_1

    iput-boolean v15, v0, Lrg/q;->x:Z

    :cond_1
    iget-object v4, v1, Lrg/t$g;->a:Lrg/t;

    iget-object v4, v4, Lrg/t;->b:Lrg/n;

    iput-object v4, v0, Lrg/q;->P:Ljava/lang/Object;

    :cond_2
    iget-object v4, v1, Lrg/t$g;->a:Lrg/t;

    iget-object v4, v4, Lrg/t;->b:Lrg/n;

    instance-of v7, v4, Lrg/h;

    if-eqz v7, :cond_3

    move v9, v6

    move v9, v6

    goto :goto_0

    :cond_3
    move v9, v15

    move v9, v15

    :goto_0
    iget v10, v0, Lrg/q;->B:I

    iget-boolean v14, v0, Lrg/q;->G:Z

    new-instance v6, Lcg/b;

    iget v8, v0, Lrg/q;->A:I

    iget-object v13, v0, Lrg/q;->Z:Ljava/lang/String;

    move-object v7, v6

    move-object v7, v6

    move/from16 v16, v15

    move-object v15, v4

    invoke-direct/range {v7 .. v15}, Lcg/b;-><init>(IIIJLjava/lang/String;ZLrg/n;)V

    iget v4, v0, Lrg/q;->h0:I

    iput v4, v6, Lcg/b;->x:I

    iget-object v4, v1, Lrg/t$g;->a:Lrg/t;

    iget-object v4, v4, Lrg/t;->z:Lrg/t$b;

    iput-object v4, v6, Lcg/b;->q:Lrg/p$e;

    iget-boolean v4, v0, Lrg/q;->J:Z

    iput-boolean v4, v6, Lcg/b;->l:Z

    iput-object v3, v6, Lcg/b;->o:Lcg/d;

    iget-object v3, v0, Lrg/q;->f0:Lcg/a;

    iput-object v3, v6, Lcg/b;->v:Lcg/a;

    iget-boolean v3, v0, Lrg/q;->O:Z

    iput-boolean v3, v6, Lcg/b;->m:Z

    invoke-static {}, Li7/e;->R()Li7/e;

    move-result-object v3

    invoke-virtual {v3}, Li7/e;->O()Lea/c;

    move-result-object v3

    invoke-static {v3}, Lea/d;->W0(Lea/c;)Z

    move-result v3

    if-eqz v3, :cond_5

    iget v3, v0, Lrg/q;->A:I

    const/16 v4, 0xa

    if-ne v4, v3, :cond_4

    move/from16 v15, v16

    goto :goto_1

    :cond_4
    move v15, v2

    move v15, v2

    :goto_1
    const-string/jumbo v3, "s atPboetrli:sscaer"

    const-string/jumbo v3, "setPartialProcess: "

    invoke-static {v3, v15}, La0/c0;->d(Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object v3

    new-array v4, v2, [Ljava/lang/Object;

    const-string v7, "erauaputCDt"

    const-string v7, "CaptureData"

    invoke-static {v7, v3, v4}, Lcom/android/camera/log/Log;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    iput-boolean v15, v6, Lcg/b;->s:Z

    :cond_5
    sget-object v3, Lrg/p$f;->a:Lrg/p;

    iget-object v3, v3, Lrg/p;->b:Lrg/p$a;

    if-eqz v3, :cond_6

    new-instance v2, Landroidx/room/e;

    const/4 v4, 0x5

    invoke-direct {v2, v4, v1, v6, v0}, Landroidx/room/e;-><init>(ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_2

    :cond_6
    const-string v0, "error in zipper handler"

    new-array v1, v2, [Ljava/lang/Object;

    invoke-static {v5, v0, v1}, Lcom/android/camera/log/Log;->e(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_2

    :cond_7
    new-array v0, v2, [Ljava/lang/Object;

    const-string v1, "allraLapSoiePercclev"

    const-string v1, "LocalParallelService"

    const-string v2, "onCaptureStarted: null processor"

    invoke-static {v1, v2, v0}, Lcom/android/camera/log/Log;->w(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_2
    return-void
.end method

.method public final o()V
    .locals 14

    invoke-virtual {p0}, Lcom/android/camera/b$b;->c()Lrg/t;

    move-result-object p0

    const/4 v13, 0x3

    const/4 v0, 0x0

    if-eqz p0, :cond_6

    const/4 v13, 0x0

    iget-object p0, p0, Lrg/t;->m:Lrg/t$g;

    iget-object p0, p0, Lrg/t$g;->a:Lrg/t;

    iget-object v1, p0, Lrg/t;->l:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, p0, Lrg/t;->k:Ljava/util/HashMap;

    const/4 v13, 0x3

    invoke-virtual {v2}, Ljava/util/HashMap;->isEmpty()Z

    move-result v2

    const/4 v13, 0x6

    if-eqz v2, :cond_0

    const/4 v13, 0x0

    monitor-exit v1

    goto/16 :goto_2

    :cond_0
    const/4 v13, 0x0

    iget-object v2, p0, Lrg/t;->k:Ljava/util/HashMap;

    invoke-virtual {v2}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v2

    const/4 v13, 0x6

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const/4 v13, 0x2

    const-wide/16 v3, 0x0

    move-wide v5, v3

    :cond_1
    :goto_0
    const/4 v13, 0x2

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    const/4 v13, 0x5

    const/4 v8, 0x1

    const/4 v13, 0x0

    if-eqz v7, :cond_4

    const/4 v13, 0x4

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    const/4 v13, 0x4

    check-cast v7, Ljava/util/Map$Entry;

    const/4 v13, 0x2

    invoke-interface {v7}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v9

    const/4 v13, 0x7

    check-cast v9, Ljava/lang/Long;

    const/4 v13, 0x6

    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    move-result-wide v9

    const/4 v13, 0x5

    invoke-interface {v7}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v7

    const/4 v13, 0x0

    check-cast v7, Lrg/q;

    const/4 v13, 0x2

    iget v11, v7, Lrg/q;->c:I

    const/16 v12, 0x9

    const/4 v13, 0x3

    if-eq v11, v12, :cond_2

    const/4 v13, 0x4

    goto :goto_0

    :cond_2
    const/4 v13, 0x7

    cmp-long v11, v9, v5

    if-lez v11, :cond_3

    move-wide v5, v9

    :cond_3
    const/4 v13, 0x1

    iget-boolean v7, v7, Lrg/q;->C:Z

    if-eqz v7, :cond_1

    move v2, v8

    move v2, v8

    goto :goto_1

    :cond_4
    const/4 v13, 0x2

    move v2, v0

    :goto_1
    if-nez v2, :cond_5

    cmp-long v2, v5, v3

    const/4 v13, 0x1

    if-lez v2, :cond_5

    const/4 v13, 0x7

    const-string v2, "eossPotcqrPos"

    const-string v2, "PostProcessor"

    const/4 v13, 0x3

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v4, "lksaa lafPar aprettdsuad :atTDoeal"

    const-string/jumbo v4, "updateParallelTaskData : data for "

    const/4 v13, 0x5

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v4, " e muapmlibstTadNndueeh"

    const-string v4, " update isNeedThumbnail"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const/4 v13, 0x4

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v13, 0x6

    invoke-static {v2, v3, v0}, Lcom/android/camera/log/Log;->d(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    const/4 v13, 0x4

    iget-object p0, p0, Lrg/t;->k:Ljava/util/HashMap;

    const/4 v13, 0x3

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    const/4 v13, 0x6

    invoke-virtual {p0, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lrg/q;

    iput-boolean v8, p0, Lrg/q;->C:Z

    :cond_5
    monitor-exit v1

    const/4 v13, 0x0

    goto :goto_2

    :catchall_0
    move-exception p0

    const/4 v13, 0x5

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v13, 0x7

    throw p0

    :cond_6
    const-string p0, "cairoellSraPelceaolL"

    const-string p0, "LocalParallelService"

    const-string v1, "onRepeatingCaptureEnd: null processor"

    const/4 v13, 0x4

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v13, 0x0

    invoke-static {p0, v1, v0}, Lcom/android/camera/log/Log;->w(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_2
    const/4 v13, 0x3

    return-void
.end method

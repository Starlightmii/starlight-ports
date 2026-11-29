package com.oplus.drs.track.init;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f7836a = new ThreadLocal();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ExecutorService f7837b = Executors.newSingleThreadExecutor(new com.heytap.nearx.tangramconfig.datasource.task.a(2));

    public static void a(Runnable runnable) {
        f7837b.execute(new com.heytap.nearx.tangramconfig.observable.b(runnable, 1));
    }
}

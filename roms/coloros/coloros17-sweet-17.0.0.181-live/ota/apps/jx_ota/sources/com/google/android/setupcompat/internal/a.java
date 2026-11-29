package com.google.android.setupcompat.internal;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f5933b;
    public static final a c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadPoolExecutor f5934a;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f5933b = new a(new ThreadPoolExecutor(1, 1, 0L, timeUnit, new ArrayBlockingQueue(50), new androidx.emoji2.text.a("SetupCompatServiceInvoker", 1)));
        c = new a(new ThreadPoolExecutor(1, 1, 0L, timeUnit, new ArrayBlockingQueue(1), new androidx.emoji2.text.a("SetupBindbackServiceExecutor", 1)));
    }

    public a(ThreadPoolExecutor threadPoolExecutor) {
        this.f5934a = threadPoolExecutor;
    }
}

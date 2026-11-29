package com.oplus.systemui.plugins.r8;

import android.os.Handler;
import android.os.Looper;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ga, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0202ga implements Thread.UncaughtExceptionHandler {
    public static volatile C0202ga g;
    public final C0035aa a = new C0035aa();
    public final HashSet c = new HashSet();
    public final ExecutorService d = Executors.newSingleThreadExecutor();
    public final Handler e = new Handler(Looper.getMainLooper());
    public int f = 0;
    public final Thread.UncaughtExceptionHandler b = Thread.getDefaultUncaughtExceptionHandler();

    public C0202ga() {
        Thread.setDefaultUncaughtExceptionHandler(this);
        this.e.postDelayed(new M2(5, this), 5000L);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.b;
        FutureTask futureTask = new FutureTask(new CallableC0174fa(this, new HashSet(this.c), thread, th));
        this.d.execute(futureTask);
        try {
            futureTask.get();
        } catch (Exception unused) {
        } finally {
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        }
    }
}

package com.heytap.usercenter.accountsdk.http;

import android.os.Looper;
import com.platform.usercenter.basic.core.mvvm.AppExecutors;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class a implements IAsyncTaskExecutor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f7191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f7192b;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f7193a = new a();
    }

    public static a a() {
        return b.f7193a;
    }

    @Override // com.heytap.usercenter.accountsdk.http.IAsyncTaskExecutor
    public Executor asyncExecutor() {
        return this.f7191a;
    }

    @Override // com.heytap.usercenter.accountsdk.http.IAsyncTaskExecutor
    public Executor diskExecutor() {
        return this.f7191a;
    }

    @Override // com.heytap.usercenter.accountsdk.http.IAsyncTaskExecutor
    public boolean isMainThread() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    @Override // com.heytap.usercenter.accountsdk.http.IAsyncTaskExecutor
    public Executor mainThread() {
        return this.f7192b;
    }

    @Override // com.heytap.usercenter.accountsdk.http.IAsyncTaskExecutor
    public void runOnAsyncExecutor(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        this.f7191a.execute(runnable);
    }

    @Override // com.heytap.usercenter.accountsdk.http.IAsyncTaskExecutor
    public void runOnDiskExecutor(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        this.f7191a.execute(runnable);
    }

    @Override // com.heytap.usercenter.accountsdk.http.IAsyncTaskExecutor
    public void runOnMainThread(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        this.f7192b.execute(runnable);
    }

    @Override // com.heytap.usercenter.accountsdk.http.IAsyncTaskExecutor
    public void shutDown() {
    }

    private a() {
        this.f7192b = AppExecutors.getInstance().mainThread();
        this.f7191a = AppExecutors.getInstance().networkIO();
    }
}

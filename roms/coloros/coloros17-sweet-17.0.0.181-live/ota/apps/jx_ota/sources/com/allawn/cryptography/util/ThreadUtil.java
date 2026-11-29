package com.allawn.cryptography.util;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class ThreadUtil {
    private static volatile Handler sMainThreadHandler;
    private static volatile ExecutorService sThreadExecutor;

    public static Handler getMainThreadHandler() {
        if (sMainThreadHandler == null) {
            sMainThreadHandler = new Handler(Looper.getMainLooper());
        }
        return sMainThreadHandler;
    }

    private static synchronized ExecutorService getThreadExecutor() {
        try {
            if (sThreadExecutor == null) {
                sThreadExecutor = Executors.newCachedThreadPool();
            }
        } catch (Throwable th) {
            throw th;
        }
        return sThreadExecutor;
    }

    public static Future<?> postOnBackgroundThread(Runnable runnable) {
        return getThreadExecutor().submit(runnable);
    }

    public static Future<?> postOnBackgroundThread(Callable<?> callable) {
        return getThreadExecutor().submit(callable);
    }
}

package com.oplus.utrace.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class SafeHandlerThread extends Thread {
    private Thread.UncaughtExceptionHandler exceptionHandler;
    private Handler mHandler;
    private Looper mLooper;
    private int mPriority;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafeHandlerThread(String name) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
    }

    private final boolean testMessageQueue() {
        Handler handler = getHandler();
        if (handler != null) {
            return handler.sendEmptyMessageAtTime(IntCompanionObject.MAX_VALUE, SystemClock.uptimeMillis());
        }
        return false;
    }

    public final Thread.UncaughtExceptionHandler getExceptionHandler() {
        return this.exceptionHandler;
    }

    public final Handler getHandler() {
        Looper looper;
        if (this.mHandler == null) {
            synchronized (this) {
                try {
                    if (this.mHandler == null && (looper = getLooper()) != null) {
                        this.mHandler = new Handler(looper);
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.mHandler;
    }

    public final Looper getLooper() {
        boolean z;
        if (!isAlive()) {
            return null;
        }
        synchronized (this) {
            z = false;
            while (isAlive() && this.mLooper == null) {
                try {
                    Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                    wait();
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
            Unit unit = Unit.a;
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return this.mLooper;
    }

    public final boolean quit() {
        Looper looper = getLooper();
        if (looper == null) {
            return false;
        }
        looper.quit();
        return true;
    }

    public final boolean quitSafely() {
        Looper looper = getLooper();
        if (looper == null) {
            return false;
        }
        looper.quitSafely();
        return true;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Object objA;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        Looper.prepare();
        synchronized (this) {
            this.mLooper = Looper.myLooper();
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
            Unit unit = Unit.a;
        }
        Process.setThreadPriority(this.mPriority);
        do {
            try {
                Looper.loop();
                objA = Unit.a;
            } catch (Throwable th) {
                objA = b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null && (uncaughtExceptionHandler = this.exceptionHandler) != null) {
                uncaughtExceptionHandler.uncaughtException(this, thA);
            }
        } while (testMessageQueue());
        Log.i("UTrace.Sdk.Thread", "thread '" + getName() + "' is quiting");
    }

    public final void setExceptionHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.exceptionHandler = uncaughtExceptionHandler;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SafeHandlerThread(String name, int i) {
        this(name);
        Intrinsics.checkNotNullParameter(name, "name");
        this.mPriority = i;
    }
}

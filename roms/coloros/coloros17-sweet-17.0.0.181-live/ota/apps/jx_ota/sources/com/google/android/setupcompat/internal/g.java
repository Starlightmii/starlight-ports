package com.google.android.setupcompat.internal;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.util.Log;
import com.google.android.setupcompat.ISetupCompatService;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Intent f5943e = new Intent().setPackage("com.google.android.setupwizard").setAction("com.google.android.setupcompat.SetupCompatService.BIND");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile g f5944f;
    public final Context c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f5945a = new d(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile f f5946b = new f(SetupCompatServiceProvider$State.NOT_STARTED, null);
    public final AtomicReference d = new AtomicReference();

    public g(Context context) {
        this.c = context.getApplicationContext();
    }

    public static ISetupCompatService a(Context context, long j2, TimeUnit timeUnit) {
        re.c.h(context, "Context object cannot be null.");
        g gVar = f5944f;
        if (gVar == null) {
            synchronized (g.class) {
                try {
                    gVar = f5944f;
                    if (gVar == null) {
                        gVar = new g(context.getApplicationContext());
                        f5944f = gVar;
                        f5944f.b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IllegalStateException("getService blocks and should not be called from the main thread.");
        }
        f fVar = gVar.f5946b;
        switch (e.f5940a[fVar.f5941a.ordinal()]) {
            case 1:
                return fVar.f5942b;
            case 2:
            case 3:
                return null;
            case 4:
            case 5:
                return gVar.d(j2, timeUnit);
            case 6:
                gVar.b();
                return gVar.d(j2, timeUnit);
            case 7:
                throw new IllegalStateException("NOT_STARTED state only possible before instance is created.");
            default:
                throw new IllegalStateException("Unknown state = " + fVar.f5941a);
        }
    }

    public final synchronized void b() {
        boolean zBindService;
        SetupCompatServiceProvider$State setupCompatServiceProvider$State = this.f5946b.f5941a;
        if (setupCompatServiceProvider$State == SetupCompatServiceProvider$State.CONNECTED) {
            Log.i("SucServiceProvider", "Refusing to rebind since current state is already connected");
            return;
        }
        if (setupCompatServiceProvider$State != SetupCompatServiceProvider$State.NOT_STARTED) {
            Log.i("SucServiceProvider", "Unbinding existing service connection.");
            this.c.unbindService(this.f5945a);
        }
        try {
            zBindService = this.c.bindService(f5943e, this.f5945a, 1);
        } catch (SecurityException e3) {
            Log.e("SucServiceProvider", "Unable to bind to compat service", e3);
            zBindService = false;
        }
        if (!zBindService) {
            c(new f(SetupCompatServiceProvider$State.BIND_FAILED, null));
            Log.e("SucServiceProvider", "Context#bindService did not succeed, is the manifest missing com.google.android.setupwizard.SETUP_COMPAT_SERVICE permission?");
        } else if (this.f5946b.f5941a != SetupCompatServiceProvider$State.CONNECTED) {
            c(new f(SetupCompatServiceProvider$State.BINDING, null));
            Log.i("SucServiceProvider", "Context#bindService went through, now waiting for service connection");
        }
    }

    public final void c(f fVar) {
        if (Log.isLoggable("SucServiceProvider", 4)) {
            Log.i("SucServiceProvider", "State changed: " + this.f5946b.f5941a + " -> " + fVar.f5941a);
        }
        this.f5946b = fVar;
        CountDownLatch countDownLatch = (CountDownLatch) this.d.getAndSet(null);
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    public final ISetupCompatService d(long j2, TimeUnit timeUnit) throws TimeoutException {
        AtomicReference atomicReference;
        CountDownLatch countDownLatch;
        f fVar = this.f5946b;
        if (fVar.f5941a == SetupCompatServiceProvider$State.CONNECTED) {
            return fVar.f5942b;
        }
        do {
            atomicReference = this.d;
            countDownLatch = (CountDownLatch) atomicReference.get();
            if (countDownLatch != null) {
                break;
            }
            countDownLatch = new CountDownLatch(1);
        } while (!atomicReference.compareAndSet(null, countDownLatch));
        Log.i("SucServiceProvider", "Waiting for service to get connected");
        if (countDownLatch.await(j2, timeUnit)) {
            f fVar2 = this.f5946b;
            if (Log.isLoggable("SucServiceProvider", 4)) {
                Log.i("SucServiceProvider", "Finished waiting for service to get connected. Current state = " + fVar2.f5941a);
            }
            return fVar2.f5942b;
        }
        b();
        throw new TimeoutException("Failed to acquire connection after [" + j2 + " " + timeUnit + "]");
    }
}

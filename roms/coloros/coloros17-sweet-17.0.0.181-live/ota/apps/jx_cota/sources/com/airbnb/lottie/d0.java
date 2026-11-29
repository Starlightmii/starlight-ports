package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ExecutorService f2793e = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f2794a = new LinkedHashSet(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f2795b = new LinkedHashSet(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f2796c = new Handler(Looper.getMainLooper());
    public volatile b0 d = null;

    public d0(j jVar) {
        c(new b0(jVar));
    }

    public final synchronized void a(z zVar) {
        Throwable th;
        try {
            b0 b0Var = this.d;
            if (b0Var != null && (th = b0Var.f2787b) != null) {
                zVar.a(th);
            }
            this.f2795b.add(zVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(z zVar) {
        j jVar;
        try {
            b0 b0Var = this.d;
            if (b0Var != null && (jVar = b0Var.f2786a) != null) {
                zVar.a(jVar);
            }
            this.f2794a.add(zVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c(b0 b0Var) {
        if (this.d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.d = b0Var;
        this.f2796c.post(new androidx.activity.b(9, this));
    }

    public d0(Callable callable, boolean z10) {
        if (z10) {
            try {
                c((b0) callable.call());
                return;
            } catch (Throwable th) {
                c(new b0(th));
                return;
            }
        }
        f2793e.execute(new c0(this, callable, 0));
    }
}

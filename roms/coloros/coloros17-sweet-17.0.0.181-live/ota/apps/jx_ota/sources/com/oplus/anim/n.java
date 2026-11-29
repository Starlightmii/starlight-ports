package com.oplus.anim;

import android.os.Handler;
import android.os.Looper;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ExecutorService f7318e = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f7319a = new LinkedHashSet(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f7320b = new LinkedHashSet(1);
    public volatile l d = null;
    public final Handler c = new Handler(Looper.getMainLooper());

    public n(Callable callable, boolean z10) {
        if (!z10) {
            f7318e.execute(new m(this, callable));
            return;
        }
        try {
            c((l) callable.call());
        } catch (Throwable th) {
            c(new l(th));
        }
    }

    public final synchronized void a(j jVar) {
        Throwable th;
        try {
            l lVar = this.d;
            if (lVar != null && (th = lVar.f7306b) != null) {
                jVar.onResult(th);
            }
            this.f7320b.add(jVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(j jVar) {
        Object obj;
        try {
            l lVar = this.d;
            if (lVar != null && (obj = lVar.f7305a) != null) {
                jVar.onResult(obj);
            }
            this.f7319a.add(jVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c(l lVar) {
        if (this.d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.d = lVar;
        this.c.post(new androidx.view.b(this, 11));
    }
}

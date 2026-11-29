package com.oplus.anim;

import android.os.Handler;
import android.os.Looper;
import com.airbnb.lottie.c0;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ExecutorService f5211e = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f5212a = new LinkedHashSet(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f5213b = new LinkedHashSet(1);
    public volatile l d = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f5214c = new Handler(Looper.getMainLooper());

    public m(Callable callable, boolean z10) {
        if (!z10) {
            f5211e.execute(new c0(this, callable, 1));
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
            if (lVar != null && (th = lVar.f5210b) != null) {
                jVar.a(th);
            }
            this.f5213b.add(jVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(j jVar) {
        Object obj;
        try {
            l lVar = this.d;
            if (lVar != null && (obj = lVar.f5209a) != null) {
                jVar.a(obj);
            }
            this.f5212a.add(jVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c(l lVar) {
        if (this.d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.d = lVar;
        this.f5214c.post(new androidx.activity.b(10, this));
    }
}

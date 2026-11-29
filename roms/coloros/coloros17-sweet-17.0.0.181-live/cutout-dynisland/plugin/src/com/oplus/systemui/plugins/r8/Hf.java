package com.oplus.systemui.plugins.r8;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class Hf {
    public static final ExecutorService e = Executors.newCachedThreadPool(new If());
    public final LinkedHashSet a = new LinkedHashSet(1);
    public final LinkedHashSet b = new LinkedHashSet(1);
    public final Handler c = new Handler(Looper.getMainLooper());
    public volatile Ff d = null;

    public Hf(C0346lf c0346lf) {
        d(new Ff(c0346lf));
    }

    public final synchronized void a(Cf cf) {
        Throwable th;
        try {
            Ff ff = this.d;
            if (ff != null && (th = ff.b) != null) {
                cf.onResult(th);
            }
            this.b.add(cf);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(Cf cf) {
        C0346lf c0346lf;
        try {
            Ff ff = this.d;
            if (ff != null && (c0346lf = ff.a) != null) {
                cf.onResult(c0346lf);
            }
            this.a.add(cf);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c() {
        Ff ff = this.d;
        if (ff == null) {
            return;
        }
        C0346lf c0346lf = ff.a;
        int i = 0;
        if (c0346lf != null) {
            synchronized (this) {
                ArrayList arrayList = new ArrayList(this.a);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((Cf) obj).onResult(c0346lf);
                }
            }
            return;
        }
        Throwable th = ff.b;
        synchronized (this) {
            ArrayList arrayList2 = new ArrayList(this.b);
            if (arrayList2.isEmpty()) {
                AbstractC0068bf.c("Lottie encountered an error but no failure listener was added:", th);
                return;
            }
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ((Cf) obj2).onResult(th);
            }
        }
    }

    public final void d(Ff ff) {
        if (this.d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.d = ff;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            c();
        } else {
            this.c.post(new com.oplus.systemui.livealert.seedling.origin.x(11, this));
        }
    }

    public Hf(Callable callable, boolean z) {
        if (z) {
            try {
                d((Ff) callable.call());
                return;
            } catch (Throwable th) {
                d(new Ff(th));
                return;
            }
        }
        ExecutorService executorService = e;
        Gf gf = new Gf(callable);
        gf.b = this;
        executorService.execute(gf);
    }
}

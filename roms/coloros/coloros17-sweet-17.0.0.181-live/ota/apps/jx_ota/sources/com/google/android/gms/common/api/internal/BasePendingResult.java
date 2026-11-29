package com.google.android.gms.common.api.internal;

import a8.b;
import android.os.Looper;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.l;
import g4.d;
import g4.q;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
@KeepName
public abstract class BasePendingResult<R extends l> extends a.a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final b f5046y = new b(3);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public l f5051t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Status f5052u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public volatile boolean f5053v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f5054w;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Object f5047p = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final CountDownLatch f5048q = new CountDownLatch(1);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList f5049r = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AtomicReference f5050s = new AtomicReference();
    public boolean x = false;

    public BasePendingResult(q qVar) {
        new d(qVar != null ? qVar.f9128a.f5041f : Looper.getMainLooper(), 2);
        new WeakReference(qVar);
    }

    public final void V(k kVar) {
        synchronized (this.f5047p) {
            try {
                if (Y()) {
                    kVar.a(this.f5052u);
                } else {
                    this.f5049r.add(kVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract l W(Status status);

    public final void X(Status status) {
        synchronized (this.f5047p) {
            try {
                if (!Y()) {
                    Z(W(status));
                    this.f5054w = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean Y() {
        return this.f5048q.getCount() == 0;
    }

    public final void Z(l lVar) {
        synchronized (this.f5047p) {
            try {
                if (this.f5054w) {
                    return;
                }
                Y();
                i4.l.f("Results have already been set", !Y());
                i4.l.f("Result has already been consumed", !this.f5053v);
                this.f5051t = lVar;
                this.f5052u = lVar.a();
                this.f5048q.countDown();
                ArrayList arrayList = this.f5049r;
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    ((k) arrayList.get(i9)).a(this.f5052u);
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

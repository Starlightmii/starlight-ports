package com.bumptech.glide;

import a8.m;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import com.bumptech.glide.manager.o;
import com.bumptech.glide.manager.p;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class l implements ComponentCallbacks2, com.bumptech.glide.manager.e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final o3.e f2939k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f2940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f2941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.manager.d f2942c;
    public final o d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.bumptech.glide.manager.i f2943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p f2944f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m f2945g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.bumptech.glide.manager.b f2946h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f2947i;
    public final o3.e j;

    static {
        o3.e eVar = (o3.e) new o3.e().c(Bitmap.class);
        eVar.f7542l = true;
        f2939k = eVar;
        ((o3.e) new o3.e().c(k3.c.class)).f7542l = true;
    }

    public l(b bVar, com.bumptech.glide.manager.d dVar, com.bumptech.glide.manager.i iVar, Context context) {
        o3.e eVar;
        o oVar = new o();
        w6.e eVar2 = bVar.f2900f;
        this.f2944f = new p();
        m mVar = new m(4, this);
        this.f2945g = mVar;
        this.f2940a = bVar;
        this.f2942c = dVar;
        this.f2943e = iVar;
        this.d = oVar;
        this.f2941b = context;
        Context applicationContext = context.getApplicationContext();
        k kVar = new k(this, oVar);
        eVar2.getClass();
        boolean z10 = applicationContext.checkPermission("android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z10 ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        com.bumptech.glide.manager.b cVar = z10 ? new com.bumptech.glide.manager.c(applicationContext, kVar) : new com.bumptech.glide.manager.g();
        this.f2946h = cVar;
        synchronized (bVar.f2901g) {
            if (bVar.f2901g.contains(this)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            bVar.f2901g.add(this);
        }
        char[] cArr = s3.o.f8879a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            dVar.c(this);
        } else {
            s3.o.f().post(mVar);
        }
        dVar.c(cVar);
        this.f2947i = new CopyOnWriteArrayList(bVar.f2898c.f2907e);
        e eVar3 = bVar.f2898c;
        synchronized (eVar3) {
            try {
                if (eVar3.j == null) {
                    eVar3.d.getClass();
                    o3.e eVar4 = new o3.e();
                    eVar4.f7542l = true;
                    eVar3.j = eVar4;
                }
                eVar = eVar3.j;
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this) {
            o3.e eVar5 = (o3.e) eVar.clone();
            if (eVar5.f7542l && !eVar5.f7543m) {
                throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
            }
            eVar5.f7543m = true;
            eVar5.f7542l = true;
            this.j = eVar5;
        }
    }

    @Override // com.bumptech.glide.manager.e
    public final synchronized void b() {
        this.f2944f.b();
        m();
    }

    @Override // com.bumptech.glide.manager.e
    public final synchronized void h() {
        n();
        this.f2944f.h();
    }

    @Override // com.bumptech.glide.manager.e
    public final synchronized void i() {
        int i7;
        this.f2944f.i();
        synchronized (this) {
            try {
                ArrayList arrayListE = s3.o.e(this.f2944f.f2994a);
                int size = arrayListE.size();
                i7 = 0;
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayListE.get(i10);
                    i10++;
                    l((p3.d) obj);
                }
                this.f2944f.f2994a.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        o oVar = this.d;
        ArrayList arrayListE2 = s3.o.e((Set) oVar.f2993c);
        int size2 = arrayListE2.size();
        while (i7 < size2) {
            Object obj2 = arrayListE2.get(i7);
            i7++;
            oVar.a((o3.c) obj2);
        }
        ((HashSet) oVar.d).clear();
        this.f2942c.d(this);
        this.f2942c.d(this.f2946h);
        s3.o.f().removeCallbacks(this.f2945g);
        b bVar = this.f2940a;
        synchronized (bVar.f2901g) {
            if (!bVar.f2901g.contains(this)) {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
            bVar.f2901g.remove(this);
        }
    }

    public final void l(p3.d dVar) {
        if (dVar == null) {
            return;
        }
        boolean zO = o(dVar);
        o3.c cVarE = dVar.e();
        if (zO) {
            return;
        }
        b bVar = this.f2940a;
        synchronized (bVar.f2901g) {
            try {
                ArrayList arrayList = bVar.f2901g;
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    if (((l) obj).o(dVar)) {
                        return;
                    }
                }
                if (cVarE != null) {
                    dVar.c(null);
                    cVarE.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void m() {
        o oVar = this.d;
        oVar.f2992b = true;
        ArrayList arrayListE = s3.o.e((Set) oVar.f2993c);
        int size = arrayListE.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayListE.get(i7);
            i7++;
            o3.c cVar = (o3.c) obj;
            if (cVar.isRunning()) {
                cVar.h();
                ((HashSet) oVar.d).add(cVar);
            }
        }
    }

    public final synchronized void n() {
        o oVar = this.d;
        int i7 = 0;
        oVar.f2992b = false;
        ArrayList arrayListE = s3.o.e((Set) oVar.f2993c);
        int size = arrayListE.size();
        while (i7 < size) {
            Object obj = arrayListE.get(i7);
            i7++;
            o3.c cVar = (o3.c) obj;
            if (!cVar.k() && !cVar.isRunning()) {
                cVar.i();
            }
        }
        ((HashSet) oVar.d).clear();
    }

    public final synchronized boolean o(p3.d dVar) {
        o3.c cVarE = dVar.e();
        if (cVarE == null) {
            return true;
        }
        if (!this.d.a(cVarE)) {
            return false;
        }
        this.f2944f.f2994a.remove(dVar);
        dVar.c(null);
        return true;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i7) {
    }

    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.d + ", treeNode=" + this.f2943e + "}";
    }
}

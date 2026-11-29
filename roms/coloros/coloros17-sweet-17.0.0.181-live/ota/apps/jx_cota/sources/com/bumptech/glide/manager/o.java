package com.bumptech.glide.manager;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Trace;
import android.util.Log;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class o implements s3.h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile o f2990e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2993c;
    public final AbstractCollection d;

    public o() {
        this.f2991a = 3;
        this.f2993c = Collections.newSetFromMap(new WeakHashMap());
        this.d = new HashSet();
    }

    public static o b(Context context) {
        if (f2990e == null) {
            synchronized (o.class) {
                try {
                    if (f2990e == null) {
                        f2990e = new o(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f2990e;
    }

    public boolean a(o3.c cVar) {
        boolean z10 = true;
        if (cVar == null) {
            return true;
        }
        boolean zRemove = ((Set) this.f2993c).remove(cVar);
        if (!((HashSet) this.d).remove(cVar) && !zRemove) {
            z10 = false;
        }
        if (z10) {
            cVar.clear();
        }
        return z10;
    }

    public void c() {
        if (this.f2992b || ((HashSet) this.d).isEmpty()) {
            return;
        }
        n nVar = (n) this.f2993c;
        a.a aVar = (a.a) nVar.f2989c;
        boolean z10 = false;
        nVar.f2987a = ((ConnectivityManager) aVar.get()).getActiveNetwork() != null;
        try {
            ((ConnectivityManager) aVar.get()).registerDefaultNetworkCallback((m) nVar.d);
            z10 = true;
        } catch (RuntimeException e10) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register callback", e10);
            }
        }
        this.f2992b = z10;
    }

    @Override // s3.h
    public Object get() {
        if (this.f2992b) {
            throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
        }
        Trace.beginSection("Glide registry");
        this.f2992b = true;
        try {
            return androidx.appcompat.app.b.b((com.bumptech.glide.b) this.f2993c, (ArrayList) this.d);
        } finally {
            this.f2992b = false;
            Trace.endSection();
        }
    }

    public String toString() {
        switch (this.f2991a) {
            case 3:
                return super.toString() + "{numRequests=" + ((Set) this.f2993c).size() + ", isPaused=" + this.f2992b + "}";
            default:
                return super.toString();
        }
    }

    public o(androidx.activity.j jVar, androidx.activity.c cVar) {
        this.f2991a = 1;
        this.f2993c = new Object();
        this.d = new ArrayList();
    }

    public o(Context context) {
        this.f2991a = 0;
        this.d = new HashSet();
        a.a aVar = new a.a(new j(context, 0));
        k kVar = new k(this);
        n nVar = new n();
        nVar.d = new m(0, nVar);
        nVar.f2989c = aVar;
        nVar.f2988b = kVar;
        this.f2993c = nVar;
    }

    public o(com.bumptech.glide.b bVar, ArrayList arrayList, z7.d dVar) {
        this.f2991a = 2;
        this.f2993c = bVar;
        this.d = arrayList;
    }
}

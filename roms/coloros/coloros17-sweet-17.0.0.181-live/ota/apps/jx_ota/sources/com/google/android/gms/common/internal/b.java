package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import androidx.appcompat.widget.c0;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.g;
import com.google.android.gms.common.api.h;
import com.oplus.ota.shelf.r;
import i4.i;
import i4.j;
import i4.l;
import i4.n;
import i4.o;
import i4.p;
import i4.q;
import i4.u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements com.google.android.gms.common.api.c {
    public static final Feature[] x = new Feature[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile String f5106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f5107b;
    public final Context c;
    public final u d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f5108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f5109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f5110g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public IGmsServiceBroker f5111h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public i4.a f5112i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public IInterface f5113j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f5114k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d f5115l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5116m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final i f5117n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final i f5118o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f5119p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f5120q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile String f5121r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ConnectionResult f5122s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f5123t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile zzj f5124u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final AtomicInteger f5125v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Set f5126w;

    public b(Context context, Looper looper, int i9, c0 c0Var, g gVar, h hVar) {
        synchronized (u.f9779g) {
            try {
                if (u.f9780h == null) {
                    u.f9780h = new u(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        u uVar = u.f9780h;
        Object obj = f4.a.c;
        l.d(gVar);
        l.d(hVar);
        i iVar = new i(gVar);
        i iVar2 = new i(hVar);
        String str = (String) c0Var.d;
        this.f5106a = null;
        this.f5109f = new Object();
        this.f5110g = new Object();
        this.f5114k = new ArrayList();
        this.f5116m = 1;
        this.f5122s = null;
        this.f5123t = false;
        this.f5124u = null;
        this.f5125v = new AtomicInteger(0);
        l.e(context, "Context must not be null");
        this.c = context;
        l.e(looper, "Looper must not be null");
        l.e(uVar, "Supervisor must not be null");
        this.d = uVar;
        this.f5108e = new n(this, looper);
        this.f5119p = i9;
        this.f5117n = iVar;
        this.f5118o = iVar2;
        this.f5120q = str;
        Set set = (Set) c0Var.f717b;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.f5126w = set;
    }

    @Override // com.google.android.gms.common.api.c
    public final boolean a() {
        boolean z10;
        synchronized (this.f5109f) {
            z10 = this.f5116m == 4;
        }
        return z10;
    }

    @Override // com.google.android.gms.common.api.c
    public final Set b() {
        return l() ? this.f5126w : Collections.emptySet();
    }

    @Override // com.google.android.gms.common.api.c
    public final void c(IAccountAccessor iAccountAccessor, Set set) {
        Bundle bundleP = p();
        String str = this.f5121r;
        int i9 = this.f5119p;
        int i10 = f4.b.f8798a;
        Scope[] scopeArr = GetServiceRequest.f5079u;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.f5080v;
        GetServiceRequest getServiceRequest = new GetServiceRequest(6, i9, i10, null, null, scopeArr, bundle, null, featureArr, featureArr, true, 0, false, str);
        getServiceRequest.d = this.c.getPackageName();
        getServiceRequest.f5085g = bundleP;
        if (set != null) {
            getServiceRequest.f5084f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (l()) {
            getServiceRequest.f5086h = new Account("<<default account>>", "com.google");
            if (iAccountAccessor != null) {
                getServiceRequest.f5083e = iAccountAccessor.asBinder();
            }
        }
        getServiceRequest.f5087i = x;
        getServiceRequest.f5088j = o();
        if (u()) {
            getServiceRequest.f5091s = true;
        }
        try {
            try {
                synchronized (this.f5110g) {
                    try {
                        IGmsServiceBroker iGmsServiceBroker = this.f5111h;
                        if (iGmsServiceBroker != null) {
                            iGmsServiceBroker.getService(new o(this, this.f5125v.get()), getServiceRequest);
                        } else {
                            Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (RemoteException | RuntimeException e3) {
                Log.w("GmsClient", "IGmsServiceBroker.getService failed", e3);
                int i11 = this.f5125v.get();
                p pVar = new p(this, 8, null, null);
                n nVar = this.f5108e;
                nVar.sendMessage(nVar.obtainMessage(1, i11, -1, pVar));
            }
        } catch (DeadObjectException e10) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e10);
            int i12 = this.f5125v.get();
            n nVar2 = this.f5108e;
            nVar2.sendMessage(nVar2.obtainMessage(6, i12, 3));
        } catch (SecurityException e11) {
            throw e11;
        }
    }

    @Override // com.google.android.gms.common.api.c
    public final void d(String str) {
        this.f5106a = str;
        k();
    }

    @Override // com.google.android.gms.common.api.c
    public final boolean f() {
        boolean z10;
        synchronized (this.f5109f) {
            int i9 = this.f5116m;
            z10 = true;
            if (i9 != 2 && i9 != 3) {
                z10 = false;
            }
        }
        return z10;
    }

    @Override // com.google.android.gms.common.api.c
    public final Feature[] g() {
        zzj zzjVar = this.f5124u;
        if (zzjVar == null) {
            return null;
        }
        return zzjVar.f5139b;
    }

    @Override // com.google.android.gms.common.api.c
    public final void h() {
        if (!a() || this.f5107b == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
    }

    @Override // com.google.android.gms.common.api.c
    public final void i(i4.a aVar) {
        this.f5112i = aVar;
        w(2, null);
    }

    @Override // com.google.android.gms.common.api.c
    public final String j() {
        return this.f5106a;
    }

    @Override // com.google.android.gms.common.api.c
    public final void k() {
        this.f5125v.incrementAndGet();
        ArrayList arrayList = this.f5114k;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    j jVar = (j) arrayList.get(i9);
                    synchronized (jVar) {
                        jVar.f9758a = null;
                    }
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f5110g) {
            this.f5111h = null;
        }
        w(1, null);
    }

    @Override // com.google.android.gms.common.api.c
    public boolean l() {
        return false;
    }

    @Override // com.google.android.gms.common.api.c
    public final void m(a0.d dVar) {
        ((g4.n) dVar.f31a).f9121m.f9103m.post(new db.d(dVar, 8));
    }

    public abstract IInterface n(IBinder iBinder);

    public Feature[] o() {
        return x;
    }

    public Bundle p() {
        return new Bundle();
    }

    public final IInterface q() {
        IInterface iInterface;
        synchronized (this.f5109f) {
            try {
                if (this.f5116m == 5) {
                    throw new DeadObjectException();
                }
                if (!a()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                iInterface = this.f5113j;
                l.e(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public abstract String r();

    public abstract String s();

    public boolean t() {
        return e() >= 211700000;
    }

    public boolean u() {
        return this instanceof com.google.android.gms.internal.auth.h;
    }

    public final /* synthetic */ boolean v(int i9, int i10, IInterface iInterface) {
        synchronized (this.f5109f) {
            try {
                if (this.f5116m != i9) {
                    return false;
                }
                w(i10, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void w(int i9, IInterface iInterface) {
        r rVar;
        if ((i9 == 4) != (iInterface != null)) {
            throw new IllegalArgumentException();
        }
        synchronized (this.f5109f) {
            try {
                this.f5116m = i9;
                this.f5113j = iInterface;
                Bundle bundle = null;
                if (i9 == 1) {
                    d dVar = this.f5115l;
                    if (dVar != null) {
                        u uVar = this.d;
                        String str = (String) this.f5107b.f8187b;
                        l.d(str);
                        this.f5107b.getClass();
                        if (this.f5120q == null) {
                            this.c.getClass();
                        }
                        uVar.b(str, dVar, this.f5107b.f8186a);
                        this.f5115l = null;
                    }
                } else if (i9 == 2 || i9 == 3) {
                    d dVar2 = this.f5115l;
                    if (dVar2 != null && (rVar = this.f5107b) != null) {
                        String str2 = (String) rVar.f8187b;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 70 + "com.google.android.gms".length());
                        sb2.append("Calling connect() while still connected, missing disconnect() for ");
                        sb2.append(str2);
                        sb2.append(" on com.google.android.gms");
                        Log.e("GmsClient", sb2.toString());
                        u uVar2 = this.d;
                        String str3 = (String) this.f5107b.f8187b;
                        l.d(str3);
                        this.f5107b.getClass();
                        if (this.f5120q == null) {
                            this.c.getClass();
                        }
                        uVar2.b(str3, dVar2, this.f5107b.f8186a);
                        this.f5125v.incrementAndGet();
                    }
                    d dVar3 = new d(this, this.f5125v.get());
                    this.f5115l = dVar3;
                    String strS = s();
                    boolean zT = t();
                    r rVar2 = new r();
                    rVar2.f8187b = strS;
                    rVar2.f8186a = zT;
                    this.f5107b = rVar2;
                    if (zT && e() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf((String) this.f5107b.f8187b)));
                    }
                    u uVar3 = this.d;
                    String str4 = (String) this.f5107b.f8187b;
                    l.d(str4);
                    this.f5107b.getClass();
                    String name = this.f5120q;
                    if (name == null) {
                        name = this.c.getClass().getName();
                    }
                    ConnectionResult connectionResultA = uVar3.a(new i4.r(str4, this.f5107b.f8186a), dVar3, name);
                    if (!connectionResultA.k()) {
                        String str5 = (String) this.f5107b.f8187b;
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 34 + "com.google.android.gms".length());
                        sb3.append("unable to connect to service: ");
                        sb3.append(str5);
                        sb3.append(" on com.google.android.gms");
                        Log.w("GmsClient", sb3.toString());
                        int i10 = connectionResultA.f5013b;
                        if (i10 == -1) {
                            i10 = 16;
                        }
                        if (connectionResultA.c != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", connectionResultA.c);
                        }
                        int i11 = this.f5125v.get();
                        q qVar = new q(this, i10, bundle);
                        n nVar = this.f5108e;
                        nVar.sendMessage(nVar.obtainMessage(7, i11, -1, qVar));
                    }
                } else if (i9 == 4) {
                    l.d(iInterface);
                    System.currentTimeMillis();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

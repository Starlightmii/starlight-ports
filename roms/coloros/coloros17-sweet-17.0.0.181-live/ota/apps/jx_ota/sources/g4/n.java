package g4;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.appcompat.widget.c0;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class n implements com.google.android.gms.common.api.g, com.google.android.gms.common.api.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.common.api.c f9112b;
    public final a c;
    public final aa.g d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f9115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v f9116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9117i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ e f9121m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList f9111a = new LinkedList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f9113e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f9114f = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f9118j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ConnectionResult f9119k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9120l = 0;

    public n(e eVar, com.google.android.gms.common.api.f fVar) {
        this.f9121m = eVar;
        Looper looper = eVar.f9103m.getLooper();
        sd.a aVarA = fVar.a();
        c0 c0Var = new c0((k.c) aVarA.f13067a, (String) aVarA.f13068b, (String) aVarA.c);
        v6.a aVar = (v6.a) fVar.c.f7520b;
        i4.l.d(aVar);
        com.google.android.gms.common.api.c cVarC = aVar.c(fVar.f5038a, looper, c0Var, fVar.d, this, this);
        String str = fVar.f5039b;
        if (str != null && (cVarC instanceof com.google.android.gms.common.internal.b)) {
            ((com.google.android.gms.common.internal.b) cVarC).f5121r = str;
        }
        if (str != null && (cVarC instanceof h)) {
            androidx.view.e.y(cVarC);
            throw null;
        }
        this.f9112b = cVarC;
        this.c = fVar.f5040e;
        this.d = new aa.g(8);
        this.f9115g = fVar.f5042g;
        if (!cVarC.l()) {
            this.f9116h = null;
            return;
        }
        Context context = eVar.f9095e;
        com.google.android.gms.internal.common.f fVar2 = eVar.f9103m;
        sd.a aVarA2 = fVar.a();
        this.f9116h = new v(context, fVar2, new c0((k.c) aVarA2.f13067a, (String) aVarA2.f13068b, (String) aVarA2.c));
    }

    @Override // com.google.android.gms.common.api.g
    public final void a(int i9) {
        Looper looperMyLooper = Looper.myLooper();
        e eVar = this.f9121m;
        if (looperMyLooper == eVar.f9103m.getLooper()) {
            i(i9);
        } else {
            eVar.f9103m.post(new androidx.emoji2.text.h(this, i9, 6));
        }
    }

    @Override // com.google.android.gms.common.api.g
    public final void b() {
        Looper looperMyLooper = Looper.myLooper();
        e eVar = this.f9121m;
        if (looperMyLooper == eVar.f9103m.getLooper()) {
            h();
        } else {
            eVar.f9103m.post(new db.d(this, 7));
        }
    }

    @Override // com.google.android.gms.common.api.h
    public final void c(ConnectionResult connectionResult) {
        o(connectionResult, null);
    }

    public final void d(ConnectionResult connectionResult) {
        HashSet hashSet = this.f9113e;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
        } else {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (i4.l.g(connectionResult, ConnectionResult.f5011f)) {
                this.f9112b.h();
            }
            throw null;
        }
    }

    public final void e(Status status) {
        i4.l.b(this.f9121m.f9103m);
        f(status, null, false);
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z10) {
        i4.l.b(this.f9121m.f9103m);
        if ((status == null) == (runtimeException == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f9111a.iterator();
        while (it.hasNext()) {
            z zVar = (z) it.next();
            if (!z10 || zVar.f9145a == 2) {
                if (status != null) {
                    zVar.a(status);
                } else {
                    zVar.b(runtimeException);
                }
                it.remove();
            }
        }
    }

    public final void g() {
        LinkedList linkedList = this.f9111a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            z zVar = (z) arrayList.get(i9);
            if (!this.f9112b.a()) {
                return;
            }
            if (k(zVar)) {
                linkedList.remove(zVar);
            }
        }
    }

    public final void h() {
        e eVar = this.f9121m;
        i4.l.b(eVar.f9103m);
        this.f9119k = null;
        d(ConnectionResult.f5011f);
        if (this.f9117i) {
            com.google.android.gms.internal.common.f fVar = eVar.f9103m;
            a aVar = this.c;
            fVar.removeMessages(11, aVar);
            eVar.f9103m.removeMessages(9, aVar);
            this.f9117i = false;
        }
        Iterator it = this.f9114f.values().iterator();
        if (it.hasNext()) {
            throw androidx.view.e.e(it);
        }
        g();
        j();
    }

    public final void i(int i9) {
        e eVar = this.f9121m;
        i4.l.b(eVar.f9103m);
        this.f9119k = null;
        this.f9117i = true;
        String strJ = this.f9112b.j();
        aa.g gVar = this.d;
        gVar.getClass();
        StringBuilder sb2 = new StringBuilder("The connection to Google Play services was lost");
        if (i9 == 1) {
            sb2.append(" due to service disconnection.");
        } else if (i9 == 3) {
            sb2.append(" due to dead object exception.");
        }
        if (strJ != null) {
            sb2.append(" Last reason for disconnect: ");
            sb2.append(strJ);
        }
        gVar.v(true, new Status(20, sb2.toString(), null, null));
        com.google.android.gms.internal.common.f fVar = eVar.f9103m;
        a aVar = this.c;
        fVar.sendMessageDelayed(Message.obtain(fVar, 9, aVar), 5000L);
        com.google.android.gms.internal.common.f fVar2 = eVar.f9103m;
        fVar2.sendMessageDelayed(Message.obtain(fVar2, 11, aVar), 120000L);
        ((SparseIntArray) eVar.f9097g.f7520b).clear();
        Iterator it = this.f9114f.values().iterator();
        if (it.hasNext()) {
            throw androidx.view.e.e(it);
        }
    }

    public final void j() {
        e eVar = this.f9121m;
        com.google.android.gms.internal.common.f fVar = eVar.f9103m;
        a aVar = this.c;
        fVar.removeMessages(12, aVar);
        com.google.android.gms.internal.common.f fVar2 = eVar.f9103m;
        fVar2.sendMessageDelayed(fVar2.obtainMessage(12, aVar), eVar.f9093a);
    }

    public final boolean k(z zVar) {
        Feature feature;
        if (!(zVar instanceof r)) {
            com.google.android.gms.common.api.c cVar = this.f9112b;
            zVar.d(this.d, cVar.l());
            try {
                zVar.c(this);
            } catch (DeadObjectException unused) {
                a(1);
                cVar.d("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        r rVar = (r) zVar;
        Feature[] featureArrG = rVar.g(this);
        if (featureArrG == null || featureArrG.length == 0) {
            feature = null;
            break;
        }
        Feature[] featureArrG2 = this.f9112b.g();
        if (featureArrG2 == null) {
            featureArrG2 = new Feature[0];
        }
        k.b bVar = new k.b(featureArrG2.length);
        for (Feature feature2 : featureArrG2) {
            bVar.put(feature2.f5017a, Long.valueOf(feature2.k()));
        }
        int length = featureArrG.length;
        int i9 = 0;
        while (true) {
            if (i9 >= length) {
                feature = null;
                break;
            }
            feature = featureArrG[i9];
            Long l4 = (Long) bVar.getOrDefault(feature.f5017a, null);
            if (l4 == null || l4.longValue() < feature.k()) {
                break;
            }
            i9++;
        }
        if (feature == null) {
            com.google.android.gms.common.api.c cVar2 = this.f9112b;
            zVar.d(this.d, cVar2.l());
            try {
                zVar.c(this);
            } catch (DeadObjectException unused2) {
                a(1);
                cVar2.d("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        Log.w("GoogleApiManager", this.f9112b.getClass().getName() + " could not execute call because it requires feature (" + feature.f5017a + ", " + feature.k() + ").");
        if (!this.f9121m.f9104n || !rVar.f(this)) {
            rVar.b(new UnsupportedApiCallException(feature));
            return true;
        }
        o oVar = new o(this.c, feature);
        int iIndexOf = this.f9118j.indexOf(oVar);
        if (iIndexOf >= 0) {
            o oVar2 = (o) this.f9118j.get(iIndexOf);
            this.f9121m.f9103m.removeMessages(15, oVar2);
            com.google.android.gms.internal.common.f fVar = this.f9121m.f9103m;
            fVar.sendMessageDelayed(Message.obtain(fVar, 15, oVar2), 5000L);
        } else {
            this.f9118j.add(oVar);
            com.google.android.gms.internal.common.f fVar2 = this.f9121m.f9103m;
            fVar2.sendMessageDelayed(Message.obtain(fVar2, 15, oVar), 5000L);
            com.google.android.gms.internal.common.f fVar3 = this.f9121m.f9103m;
            fVar3.sendMessageDelayed(Message.obtain(fVar3, 16, oVar), 120000L);
            ConnectionResult connectionResult = new ConnectionResult(2, null, null);
            if (!l(connectionResult)) {
                this.f9121m.b(connectionResult, this.f9115g);
            }
        }
        return false;
    }

    public final boolean l(ConnectionResult connectionResult) {
        synchronized (e.f9091q) {
            this.f9121m.getClass();
        }
        return false;
    }

    public final void m() {
        e eVar = this.f9121m;
        i4.l.b(eVar.f9103m);
        com.google.android.gms.common.api.c cVar = this.f9112b;
        if (cVar.a() || cVar.f()) {
            return;
        }
        try {
            com.oplus.drs.core.rt.c cVar2 = eVar.f9097g;
            Context context = eVar.f9095e;
            cVar2.getClass();
            i4.l.d(context);
            int iE = cVar.e();
            SparseIntArray sparseIntArray = (SparseIntArray) cVar2.f7520b;
            int iC = sparseIntArray.get(iE, -1);
            if (iC == -1) {
                iC = 0;
                int i9 = 0;
                while (true) {
                    if (i9 >= sparseIntArray.size()) {
                        iC = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray.keyAt(i9);
                    if (iKeyAt > iE && sparseIntArray.get(iKeyAt) == 0) {
                        break;
                    } else {
                        i9++;
                    }
                }
                if (iC == -1) {
                    iC = ((f4.a) cVar2.c).c(iE, context);
                }
                sparseIntArray.put(iE, iC);
            }
            if (iC != 0) {
                ConnectionResult connectionResult = new ConnectionResult(iC, null, null);
                Log.w("GoogleApiManager", "The service for " + cVar.getClass().getName() + " is not available: " + connectionResult.toString());
                o(connectionResult, null);
                return;
            }
            p pVar = new p(eVar, cVar, this.c);
            if (cVar.l()) {
                v vVar = this.f9116h;
                i4.l.d(vVar);
                z4.a aVar = vVar.f9140f;
                if (aVar != null) {
                    aVar.k();
                }
                Integer numValueOf = Integer.valueOf(System.identityHashCode(vVar));
                c0 c0Var = vVar.f9139e;
                c0Var.f719f = numValueOf;
                com.google.android.gms.internal.common.f fVar = vVar.f9138b;
                vVar.f9140f = (z4.a) vVar.c.c(vVar.f9137a, fVar.getLooper(), c0Var, (y4.a) c0Var.f718e, vVar, vVar);
                vVar.f9141g = pVar;
                Set set = vVar.d;
                if (set == null || set.isEmpty()) {
                    fVar.post(new db.d(vVar, 9));
                } else {
                    z4.a aVar2 = vVar.f9140f;
                    aVar2.getClass();
                    aVar2.i(new i4.i(aVar2));
                }
            }
            try {
                cVar.i(pVar);
            } catch (SecurityException e3) {
                o(new ConnectionResult(10, null, null), e3);
            }
        } catch (IllegalStateException e10) {
            o(new ConnectionResult(10, null, null), e10);
        }
    }

    public final void n(z zVar) {
        i4.l.b(this.f9121m.f9103m);
        boolean zA = this.f9112b.a();
        LinkedList linkedList = this.f9111a;
        if (zA) {
            if (k(zVar)) {
                j();
                return;
            } else {
                linkedList.add(zVar);
                return;
            }
        }
        linkedList.add(zVar);
        ConnectionResult connectionResult = this.f9119k;
        if (connectionResult == null || connectionResult.f5013b == 0 || connectionResult.c == null) {
            m();
        } else {
            o(connectionResult, null);
        }
    }

    public final void o(ConnectionResult connectionResult, RuntimeException runtimeException) {
        z4.a aVar;
        i4.l.b(this.f9121m.f9103m);
        v vVar = this.f9116h;
        if (vVar != null && (aVar = vVar.f9140f) != null) {
            aVar.k();
        }
        i4.l.b(this.f9121m.f9103m);
        this.f9119k = null;
        ((SparseIntArray) this.f9121m.f9097g.f7520b).clear();
        d(connectionResult);
        if ((this.f9112b instanceof k4.d) && connectionResult.f5013b != 24) {
            e eVar = this.f9121m;
            eVar.f9094b = true;
            com.google.android.gms.internal.common.f fVar = eVar.f9103m;
            fVar.sendMessageDelayed(fVar.obtainMessage(19), 300000L);
        }
        if (connectionResult.f5013b == 4) {
            e(e.f9090p);
            return;
        }
        if (this.f9111a.isEmpty()) {
            this.f9119k = connectionResult;
            return;
        }
        if (runtimeException != null) {
            i4.l.b(this.f9121m.f9103m);
            f(null, runtimeException, false);
            return;
        }
        if (!this.f9121m.f9104n) {
            e(e.c(this.c, connectionResult));
            return;
        }
        f(e.c(this.c, connectionResult), null, true);
        if (this.f9111a.isEmpty() || l(connectionResult) || this.f9121m.b(connectionResult, this.f9115g)) {
            return;
        }
        if (connectionResult.f5013b == 18) {
            this.f9117i = true;
        }
        if (!this.f9117i) {
            e(e.c(this.c, connectionResult));
            return;
        }
        e eVar2 = this.f9121m;
        a aVar2 = this.c;
        com.google.android.gms.internal.common.f fVar2 = eVar2.f9103m;
        fVar2.sendMessageDelayed(Message.obtain(fVar2, 9, aVar2), 5000L);
    }

    public final void p(ConnectionResult connectionResult) {
        i4.l.b(this.f9121m.f9103m);
        com.google.android.gms.common.api.c cVar = this.f9112b;
        cVar.d("onSignInFailed for " + cVar.getClass().getName() + " with " + String.valueOf(connectionResult));
        o(connectionResult, null);
    }

    public final void q() {
        i4.l.b(this.f9121m.f9103m);
        Status status = e.f9089o;
        e(status);
        aa.g gVar = this.d;
        gVar.getClass();
        gVar.v(false, status);
        for (g gVar2 : (g[]) this.f9114f.keySet().toArray(new g[0])) {
            n(new y(new a5.c()));
        }
        d(new ConnectionResult(4, null, null));
        com.google.android.gms.common.api.c cVar = this.f9112b;
        if (cVar.a()) {
            cVar.m(new a0.d(this));
        }
    }
}

package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class w extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i.a f1750c;
    public n d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WeakReference f1751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1753g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1754h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f1755i;

    public w(u uVar) {
        this.f1721a = new AtomicReference();
        this.f1749b = true;
        this.f1750c = new i.a();
        this.d = n.f1716b;
        this.f1755i = new ArrayList();
        this.f1751e = new WeakReference(uVar);
    }

    @Override // androidx.lifecycle.o
    public final void a(t tVar) {
        s reflectiveGenericLifecycleObserver;
        Object obj;
        u uVar;
        m mVar;
        ArrayList arrayList = this.f1755i;
        d("addObserver");
        n nVar = this.d;
        n nVar2 = n.f1715a;
        if (nVar != nVar2) {
            nVar2 = n.f1716b;
        }
        v vVar = new v();
        HashMap map = x.f1759a;
        boolean z10 = tVar instanceof s;
        boolean z11 = tVar instanceof e;
        if (z10 && z11) {
            reflectiveGenericLifecycleObserver = new DefaultLifecycleObserverAdapter((e) tVar, (s) tVar);
        } else if (z11) {
            reflectiveGenericLifecycleObserver = new DefaultLifecycleObserverAdapter((e) tVar, null);
        } else if (z10) {
            reflectiveGenericLifecycleObserver = (s) tVar;
        } else {
            Class<?> cls = tVar.getClass();
            if (x.b(cls) == 2) {
                Object obj2 = x.f1760b.get(cls);
                ka.i.b(obj2);
                List list = (List) obj2;
                if (list.size() == 1) {
                    x.a((Constructor) list.get(0), tVar);
                    throw null;
                }
                int size = list.size();
                h[] hVarArr = new h[size];
                if (size > 0) {
                    x.a((Constructor) list.get(0), tVar);
                    throw null;
                }
                reflectiveGenericLifecycleObserver = new CompositeGeneratedAdaptersObserver(hVarArr);
            } else {
                reflectiveGenericLifecycleObserver = new ReflectiveGenericLifecycleObserver(tVar);
            }
        }
        vVar.f1745b = reflectiveGenericLifecycleObserver;
        vVar.f1744a = nVar2;
        i.a aVar = this.f1750c;
        i.c cVarA = aVar.a(tVar);
        if (cVarA != null) {
            obj = cVarA.f6288b;
        } else {
            HashMap map2 = aVar.f6283e;
            i.c cVar = new i.c(tVar, vVar);
            aVar.d++;
            i.c cVar2 = aVar.f6294b;
            if (cVar2 == null) {
                aVar.f6293a = cVar;
                aVar.f6294b = cVar;
            } else {
                cVar2.f6289c = cVar;
                cVar.d = cVar2;
                aVar.f6294b = cVar;
            }
            map2.put(tVar, cVar);
            obj = null;
        }
        if (((v) obj) == null && (uVar = (u) this.f1751e.get()) != null) {
            boolean z12 = this.f1752f != 0 || this.f1753g;
            n nVarC = c(tVar);
            this.f1752f++;
            while (vVar.f1744a.compareTo(nVarC) < 0 && this.f1750c.f6283e.containsKey(tVar)) {
                arrayList.add(vVar.f1744a);
                k kVar = m.Companion;
                n nVar3 = vVar.f1744a;
                kVar.getClass();
                ka.i.e(nVar3, "state");
                int iOrdinal = nVar3.ordinal();
                if (iOrdinal == 1) {
                    mVar = m.ON_CREATE;
                } else if (iOrdinal != 2) {
                    mVar = iOrdinal != 3 ? null : m.ON_RESUME;
                } else {
                    mVar = m.ON_START;
                }
                if (mVar == null) {
                    throw new IllegalStateException("no event up from " + vVar.f1744a);
                }
                vVar.a(uVar, mVar);
                arrayList.remove(arrayList.size() - 1);
                nVarC = c(tVar);
            }
            if (!z12) {
                h();
            }
            this.f1752f--;
        }
    }

    @Override // androidx.lifecycle.o
    public final void b(t tVar) {
        ka.i.e(tVar, "observer");
        d("removeObserver");
        this.f1750c.b(tVar);
    }

    public final n c(t tVar) {
        v vVar;
        HashMap map = this.f1750c.f6283e;
        i.c cVar = map.containsKey(tVar) ? ((i.c) map.get(tVar)).d : null;
        n nVar = (cVar == null || (vVar = (v) cVar.f6288b) == null) ? null : vVar.f1744a;
        ArrayList arrayList = this.f1755i;
        n nVar2 = arrayList.isEmpty() ? null : (n) arrayList.get(arrayList.size() - 1);
        n nVar3 = this.d;
        ka.i.e(nVar3, "state1");
        if (nVar == null || nVar.compareTo(nVar3) >= 0) {
            nVar = nVar3;
        }
        return (nVar2 == null || nVar2.compareTo(nVar) >= 0) ? nVar : nVar2;
    }

    public final void d(String str) {
        if (this.f1749b) {
            h.a.q().f6111a.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(a0.c.o("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void e(m mVar) {
        ka.i.e(mVar, "event");
        d("handleLifecycleEvent");
        f(mVar.a());
    }

    public final void f(n nVar) {
        n nVar2 = this.d;
        if (nVar2 == nVar) {
            return;
        }
        n nVar3 = n.f1716b;
        n nVar4 = n.f1715a;
        if (nVar2 == nVar3 && nVar == nVar4) {
            throw new IllegalStateException(("no event down from " + this.d + " in component " + this.f1751e.get()).toString());
        }
        this.d = nVar;
        if (this.f1753g || this.f1752f != 0) {
            this.f1754h = true;
            return;
        }
        this.f1753g = true;
        h();
        this.f1753g = false;
        if (this.d == nVar4) {
            this.f1750c = new i.a();
        }
    }

    public final void g() {
        n nVar = n.f1717c;
        d("setCurrentState");
        f(nVar);
    }

    public final void h() {
        m mVar;
        u uVar = (u) this.f1751e.get();
        if (uVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            i.a aVar = this.f1750c;
            if (aVar.d != 0) {
                i.c cVar = aVar.f6293a;
                ka.i.b(cVar);
                n nVar = ((v) cVar.f6288b).f1744a;
                i.c cVar2 = this.f1750c.f6294b;
                ka.i.b(cVar2);
                n nVar2 = ((v) cVar2.f6288b).f1744a;
                if (nVar == nVar2 && this.d == nVar2) {
                    break;
                }
                this.f1754h = false;
                n nVar3 = this.d;
                i.c cVar3 = this.f1750c.f6293a;
                ka.i.b(cVar3);
                if (nVar3.compareTo(((v) cVar3.f6288b).f1744a) < 0) {
                    i.a aVar2 = this.f1750c;
                    i.b bVar = new i.b(aVar2.f6294b, aVar2.f6293a, 1);
                    aVar2.f6295c.put(bVar, Boolean.FALSE);
                    while (bVar.hasNext() && !this.f1754h) {
                        Map.Entry entry = (Map.Entry) bVar.next();
                        ka.i.d(entry, "next()");
                        t tVar = (t) entry.getKey();
                        v vVar = (v) entry.getValue();
                        while (vVar.f1744a.compareTo(this.d) > 0 && !this.f1754h && this.f1750c.f6283e.containsKey(tVar)) {
                            k kVar = m.Companion;
                            n nVar4 = vVar.f1744a;
                            kVar.getClass();
                            m mVarA = k.a(nVar4);
                            if (mVarA == null) {
                                throw new IllegalStateException("no event down from " + vVar.f1744a);
                            }
                            this.f1755i.add(mVarA.a());
                            vVar.a(uVar, mVarA);
                            ArrayList arrayList = this.f1755i;
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                i.c cVar4 = this.f1750c.f6294b;
                if (!this.f1754h && cVar4 != null && this.d.compareTo(((v) cVar4.f6288b).f1744a) > 0) {
                    i.a aVar3 = this.f1750c;
                    aVar3.getClass();
                    i.d dVar = new i.d(aVar3);
                    aVar3.f6295c.put(dVar, Boolean.FALSE);
                    while (dVar.hasNext() && !this.f1754h) {
                        Map.Entry entry2 = (Map.Entry) dVar.next();
                        t tVar2 = (t) entry2.getKey();
                        v vVar2 = (v) entry2.getValue();
                        while (vVar2.f1744a.compareTo(this.d) < 0 && !this.f1754h && this.f1750c.f6283e.containsKey(tVar2)) {
                            this.f1755i.add(vVar2.f1744a);
                            k kVar2 = m.Companion;
                            n nVar5 = vVar2.f1744a;
                            kVar2.getClass();
                            ka.i.e(nVar5, "state");
                            int iOrdinal = nVar5.ordinal();
                            if (iOrdinal == 1) {
                                mVar = m.ON_CREATE;
                            } else if (iOrdinal != 2) {
                                mVar = iOrdinal != 3 ? null : m.ON_RESUME;
                            } else {
                                mVar = m.ON_START;
                            }
                            if (mVar == null) {
                                throw new IllegalStateException("no event up from " + vVar2.f1744a);
                            }
                            vVar2.a(uVar, mVar);
                            ArrayList arrayList2 = this.f1755i;
                            arrayList2.remove(arrayList2.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.f1754h = false;
    }
}

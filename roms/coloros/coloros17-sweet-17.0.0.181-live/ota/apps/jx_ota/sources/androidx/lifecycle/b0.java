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
public final class b0 extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i.a f1815b;
    public Lifecycle$State c;
    public final WeakReference d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1818g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f1819h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f1820i;

    public b0(y yVar) {
        this.f1844a = new AtomicReference();
        this.f1815b = new i.a();
        this.f1816e = 0;
        this.f1817f = false;
        this.f1818g = false;
        this.f1819h = new ArrayList();
        this.d = new WeakReference(yVar);
        this.c = Lifecycle$State.INITIALIZED;
        this.f1820i = true;
    }

    @Override // androidx.lifecycle.r
    public final void a(x xVar) {
        w reflectiveGenericLifecycleObserver;
        y yVar;
        ArrayList arrayList = this.f1819h;
        d("addObserver");
        Lifecycle$State lifecycle$State = this.c;
        Lifecycle$State lifecycle$State2 = Lifecycle$State.DESTROYED;
        if (lifecycle$State != lifecycle$State2) {
            lifecycle$State2 = Lifecycle$State.INITIALIZED;
        }
        a0 a0Var = new a0();
        HashMap map = c0.f1823a;
        boolean z10 = xVar instanceof w;
        boolean z11 = xVar instanceof g;
        if (z10 && z11) {
            reflectiveGenericLifecycleObserver = new FullLifecycleObserverAdapter((g) xVar, (w) xVar);
        } else if (z11) {
            reflectiveGenericLifecycleObserver = new FullLifecycleObserverAdapter((g) xVar, null);
        } else if (z10) {
            reflectiveGenericLifecycleObserver = (w) xVar;
        } else {
            Class<?> cls = xVar.getClass();
            if (c0.c(cls) == 2) {
                List list = (List) c0.f1824b.get(cls);
                if (list.size() == 1) {
                    c0.a((Constructor) list.get(0), xVar);
                    reflectiveGenericLifecycleObserver = new SingleGeneratedAdapterObserver();
                } else {
                    n[] nVarArr = new n[list.size()];
                    for (int i9 = 0; i9 < list.size(); i9++) {
                        c0.a((Constructor) list.get(i9), xVar);
                        nVarArr[i9] = null;
                    }
                    reflectiveGenericLifecycleObserver = new CompositeGeneratedAdaptersObserver(nVarArr);
                }
            } else {
                reflectiveGenericLifecycleObserver = new ReflectiveGenericLifecycleObserver(xVar);
            }
        }
        a0Var.f1812b = reflectiveGenericLifecycleObserver;
        a0Var.f1811a = lifecycle$State2;
        if (((a0) this.f1815b.b(xVar, a0Var)) == null && (yVar = (y) this.d.get()) != null) {
            boolean z12 = this.f1816e != 0 || this.f1817f;
            Lifecycle$State lifecycle$StateC = c(xVar);
            this.f1816e++;
            while (a0Var.f1811a.compareTo(lifecycle$StateC) < 0 && this.f1815b.f9731e.containsKey(xVar)) {
                arrayList.add(a0Var.f1811a);
                Lifecycle$Event lifecycle$EventUpFrom = Lifecycle$Event.upFrom(a0Var.f1811a);
                if (lifecycle$EventUpFrom == null) {
                    throw new IllegalStateException("no event up from " + a0Var.f1811a);
                }
                a0Var.a(yVar, lifecycle$EventUpFrom);
                arrayList.remove(arrayList.size() - 1);
                lifecycle$StateC = c(xVar);
            }
            if (!z12) {
                g();
            }
            this.f1816e--;
        }
    }

    @Override // androidx.lifecycle.r
    public final void b(x xVar) {
        d("removeObserver");
        this.f1815b.h(xVar);
    }

    public final Lifecycle$State c(x xVar) {
        HashMap map = this.f1815b.f9731e;
        i.c cVar = map.containsKey(xVar) ? ((i.c) map.get(xVar)).d : null;
        Lifecycle$State lifecycle$State = cVar != null ? ((a0) cVar.f9735b).f1811a : null;
        ArrayList arrayList = this.f1819h;
        Lifecycle$State lifecycle$State2 = arrayList.isEmpty() ? null : (Lifecycle$State) arrayList.get(arrayList.size() - 1);
        Lifecycle$State lifecycle$State3 = this.c;
        if (lifecycle$State == null || lifecycle$State.compareTo(lifecycle$State3) >= 0) {
            lifecycle$State = lifecycle$State3;
        }
        return (lifecycle$State2 == null || lifecycle$State2.compareTo(lifecycle$State) >= 0) ? lifecycle$State : lifecycle$State2;
    }

    public final void d(String str) {
        if (this.f1820i) {
            h.a.f0().f9358i.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(dc.a.u("Method ", str, " must be called on the main thread"));
            }
        }
    }

    public final void e(Lifecycle$Event lifecycle$Event) {
        d("handleLifecycleEvent");
        f(lifecycle$Event.getTargetState());
    }

    public final void f(Lifecycle$State lifecycle$State) {
        Lifecycle$State lifecycle$State2 = this.c;
        if (lifecycle$State2 == lifecycle$State) {
            return;
        }
        if (lifecycle$State2 == Lifecycle$State.INITIALIZED && lifecycle$State == Lifecycle$State.DESTROYED) {
            throw new IllegalStateException("no event down from " + this.c);
        }
        this.c = lifecycle$State;
        if (this.f1817f || this.f1816e != 0) {
            this.f1818g = true;
            return;
        }
        this.f1817f = true;
        g();
        this.f1817f = false;
        if (this.c == Lifecycle$State.DESTROYED) {
            this.f1815b = new i.a();
        }
    }

    public final void g() {
        y yVar = (y) this.d.get();
        if (yVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            i.a aVar = this.f1815b;
            if (aVar.d != 0) {
                Object obj = aVar.f9738a.f9735b;
                Lifecycle$State lifecycle$State = ((a0) obj).f1811a;
                Lifecycle$State lifecycle$State2 = ((a0) aVar.f9739b.f9735b).f1811a;
                if (lifecycle$State != lifecycle$State2 || this.c != lifecycle$State2) {
                    this.f1818g = false;
                    if (this.c.compareTo(((a0) obj).f1811a) < 0) {
                        i.a aVar2 = this.f1815b;
                        i.b bVar = new i.b(aVar2.f9739b, aVar2.f9738a, 1);
                        aVar2.c.put(bVar, Boolean.FALSE);
                        while (bVar.hasNext() && !this.f1818g) {
                            Map.Entry entry = (Map.Entry) bVar.next();
                            a0 a0Var = (a0) entry.getValue();
                            while (a0Var.f1811a.compareTo(this.c) > 0 && !this.f1818g) {
                                if (!this.f1815b.f9731e.containsKey((x) entry.getKey())) {
                                    break;
                                }
                                Lifecycle$Event lifecycle$EventDownFrom = Lifecycle$Event.downFrom(a0Var.f1811a);
                                if (lifecycle$EventDownFrom == null) {
                                    throw new IllegalStateException("no event down from " + a0Var.f1811a);
                                }
                                this.f1819h.add(lifecycle$EventDownFrom.getTargetState());
                                a0Var.a(yVar, lifecycle$EventDownFrom);
                                ArrayList arrayList = this.f1819h;
                                arrayList.remove(arrayList.size() - 1);
                            }
                        }
                    }
                    i.c cVar = this.f1815b.f9739b;
                    if (!this.f1818g && cVar != null && this.c.compareTo(((a0) cVar.f9735b).f1811a) > 0) {
                        i.a aVar3 = this.f1815b;
                        aVar3.getClass();
                        i.d dVar = new i.d(aVar3);
                        aVar3.c.put(dVar, Boolean.FALSE);
                        while (dVar.hasNext() && !this.f1818g) {
                            Map.Entry entry2 = (Map.Entry) dVar.next();
                            a0 a0Var2 = (a0) entry2.getValue();
                            while (a0Var2.f1811a.compareTo(this.c) < 0 && !this.f1818g) {
                                if (!this.f1815b.f9731e.containsKey((x) entry2.getKey())) {
                                    break;
                                }
                                this.f1819h.add(a0Var2.f1811a);
                                Lifecycle$Event lifecycle$EventUpFrom = Lifecycle$Event.upFrom(a0Var2.f1811a);
                                if (lifecycle$EventUpFrom == null) {
                                    throw new IllegalStateException("no event up from " + a0Var2.f1811a);
                                }
                                a0Var2.a(yVar, lifecycle$EventUpFrom);
                                ArrayList arrayList2 = this.f1819h;
                                arrayList2.remove(arrayList2.size() - 1);
                            }
                        }
                    }
                } else {
                    break;
                }
            } else {
                break;
            }
        }
        this.f1818g = false;
    }
}

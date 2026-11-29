package kotlinx.coroutines.selects;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.j;
import kotlin.n;
import kotlinx.coroutines.h0;
import kotlinx.coroutines.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public class e implements kotlinx.coroutines.f, g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f11228f = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "state$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.coroutines.i f11229a;
    public Object c;
    private volatile /* synthetic */ Object state$volatile = b.f11217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f11230b = new ArrayList(2);
    public int d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f11231e = b.d;

    public e(kotlin.coroutines.i iVar) {
        this.f11229a = iVar;
    }

    @Override // kotlinx.coroutines.selects.f
    public final void a(h0 h0Var) {
        this.c = h0Var;
    }

    @Override // kotlinx.coroutines.t1
    public final void b(q qVar, int i9) {
        this.c = qVar;
        this.d = i9;
    }

    @Override // kotlinx.coroutines.selects.f
    public final boolean c(Object obj, Object obj2) {
        return l(obj, obj2) == 0;
    }

    @Override // kotlinx.coroutines.f
    public final void d(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        do {
            atomicReferenceFieldUpdater = f11228f;
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj == b.f11218b) {
                return;
            }
        } while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, b.c));
        ArrayList arrayList = this.f11230b;
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((d) it.next()).a();
        }
        this.f11231e = b.d;
        this.f11230b = null;
    }

    @Override // kotlinx.coroutines.selects.f
    public final void e(Object obj) {
        this.f11231e = obj;
    }

    public final Object f(ContinuationImpl continuationImpl) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11228f;
        Object obj = atomicReferenceFieldUpdater.get(this);
        j.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        d dVar = (d) obj;
        Object obj2 = this.f11231e;
        ArrayList<d> arrayList = this.f11230b;
        if (arrayList != null) {
            for (d dVar2 : arrayList) {
                if (dVar2 != dVar) {
                    dVar2.a();
                }
            }
            atomicReferenceFieldUpdater.set(this, b.f11218b);
            this.f11231e = b.d;
            this.f11230b = null;
        }
        Object objInvoke = dVar.c.invoke(dVar.f11221a, dVar.d, obj2);
        com.google.gson.internal.b bVar = b.f11219e;
        kotlin.a aVar = dVar.f11223e;
        return dVar.d == bVar ? ((sf.b) aVar).invoke(continuationImpl) : ((sf.c) aVar).invoke(objInvoke, continuationImpl);
    }

    public Object g(ContinuationImpl continuationImpl) {
        return f11228f.get(this) instanceof d ? f(continuationImpl) : h(continuationImpl);
    }

    @Override // kotlinx.coroutines.selects.f
    public final kotlin.coroutines.i getContext() {
        return this.f11229a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(ContinuationImpl continuationImpl) {
        SelectImplementation$doSelectSuspend$1 selectImplementation$doSelectSuspend$1;
        Object obj;
        if (continuationImpl instanceof SelectImplementation$doSelectSuspend$1) {
            selectImplementation$doSelectSuspend$1 = (SelectImplementation$doSelectSuspend$1) continuationImpl;
            int i9 = selectImplementation$doSelectSuspend$1.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                selectImplementation$doSelectSuspend$1.label = i9 - Integer.MIN_VALUE;
            } else {
                selectImplementation$doSelectSuspend$1 = new SelectImplementation$doSelectSuspend$1(this, continuationImpl);
            }
        } else {
            selectImplementation$doSelectSuspend$1 = new SelectImplementation$doSelectSuspend$1(this, continuationImpl);
        }
        Object objF = selectImplementation$doSelectSuspend$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = selectImplementation$doSelectSuspend$1.label;
        if (i10 != 0) {
            if (i10 == 1) {
                this = (e) selectImplementation$doSelectSuspend$1.L$0;
                kotlin.d.b(objF);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.d.b(objF);
            }
        }
        kotlin.d.b(objF);
        selectImplementation$doSelectSuspend$1.L$0 = this;
        selectImplementation$doSelectSuspend$1.label = 1;
        kotlinx.coroutines.i iVar = new kotlinx.coroutines.i(1, v6.a.A(selectImplementation$doSelectSuspend$1));
        iVar.v();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11228f;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            com.google.gson.internal.b bVar = b.f11217a;
            obj = n.f10928a;
            if (obj2 == bVar) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, iVar)) {
                    iVar.y(this);
                    break;
                }
            } else {
                if (!(obj2 instanceof List)) {
                    if (!(obj2 instanceof d)) {
                        throw new IllegalStateException(("unexpected state: " + obj2).toString());
                    }
                    d dVar = (d) obj2;
                    Object obj3 = this.f11231e;
                    sf.d dVar2 = dVar.f11224f;
                    iVar.l(obj, dVar2 != null ? (sf.d) dVar2.invoke(this, dVar.d, obj3) : null);
                    break;
                }
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, bVar)) {
                    Iterator it = ((Iterable) obj2).iterator();
                    while (it.hasNext()) {
                        d dVarI = i(it.next());
                        j.d(dVarI);
                        dVarI.f11225g = null;
                        dVarI.f11226h = -1;
                        k(dVarI, true);
                    }
                }
            }
        }
        Object objU = iVar.u();
        if (objU == CoroutineSingletons.COROUTINE_SUSPENDED) {
            obj = objU;
        }
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        selectImplementation$doSelectSuspend$1.L$0 = null;
        selectImplementation$doSelectSuspend$1.label = 2;
        objF = this.f(selectImplementation$doSelectSuspend$1);
        return objF == coroutineSingletons ? coroutineSingletons : objF;
    }

    public final d i(Object obj) {
        ArrayList arrayList = this.f11230b;
        Object obj2 = null;
        if (arrayList == null) {
            return null;
        }
        for (Object obj3 : arrayList) {
            if (((d) obj3).f11221a == obj) {
                obj2 = obj3;
                break;
            }
        }
        d dVar = (d) obj2;
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [kotlin.jvm.internal.FunctionReferenceImpl, sf.d] */
    /* JADX WARN: Type inference failed for: r4v1, types: [kotlin.jvm.internal.FunctionReferenceImpl, sf.d] */
    public final void j(cb.a aVar, sf.c cVar) {
        k(new d(this, (kotlinx.coroutines.channels.e) aVar.f2886a, (FunctionReferenceImpl) aVar.f2887b, (FunctionReferenceImpl) aVar.c, null, cVar, (kotlinx.coroutines.h) aVar.d), false);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.FunctionReferenceImpl, sf.d] */
    public final void k(d dVar, boolean z10) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11228f;
        if (atomicReferenceFieldUpdater.get(this) instanceof d) {
            return;
        }
        Object obj = dVar.f11221a;
        if (!z10) {
            ArrayList arrayList = this.f11230b;
            j.d(arrayList);
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((d) it.next()).f11221a == obj) {
                        throw new IllegalStateException(("Cannot use select clauses on the same object: " + obj).toString());
                    }
                }
            }
        }
        dVar.f11222b.invoke(obj, this, dVar.d);
        if (this.f11231e != b.d) {
            atomicReferenceFieldUpdater.set(this, dVar);
            return;
        }
        if (!z10) {
            ArrayList arrayList2 = this.f11230b;
            j.d(arrayList2);
            arrayList2.add(dVar);
        }
        dVar.f11225g = this.c;
        dVar.f11226h = this.d;
        this.c = null;
        this.d = -1;
    }

    public final int l(Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11228f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj3 instanceof kotlinx.coroutines.g) {
                d dVarI = i(obj);
                if (dVarI != null) {
                    sf.d dVar = dVarI.f11224f;
                    sf.d dVar2 = dVar != null ? (sf.d) dVar.invoke(this, dVarI.d, obj2) : null;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, dVarI)) {
                        kotlinx.coroutines.g gVar = (kotlinx.coroutines.g) obj3;
                        this.f11231e = obj2;
                        com.google.gson.internal.b bVarO = gVar.o(n.f10928a, dVar2);
                        if (bVarO == null) {
                            this.f11231e = b.d;
                            return 2;
                        }
                        gVar.x(bVarO);
                        return 0;
                    }
                } else {
                    continue;
                }
            } else {
                if (j.b(obj3, b.f11218b) || (obj3 instanceof d)) {
                    return 3;
                }
                if (j.b(obj3, b.c)) {
                    return 2;
                }
                if (j.b(obj3, b.f11217a)) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, o9.e.E(obj))) {
                        return 1;
                    }
                } else {
                    if (!(obj3 instanceof List)) {
                        throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                    }
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, kotlin.collections.n.G0((Collection) obj3, obj))) {
                        return 1;
                    }
                }
            }
        }
    }
}

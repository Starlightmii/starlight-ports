package kotlinx.coroutines.selects;

import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.r8.A5;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.B5;
import com.oplus.systemui.plugins.r8.C0248i0;
import com.oplus.systemui.plugins.r8.C0309k6;
import com.oplus.systemui.plugins.r8.C0352ll;
import com.oplus.systemui.plugins.r8.C5;
import com.oplus.systemui.plugins.r8.Eq;
import com.oplus.systemui.plugins.r8.InterfaceC0380ml;
import com.oplus.systemui.plugins.r8.InterfaceC0677xb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.Volatile;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b extends A5 implements InterfaceC0380ml, Eq {
    public static final AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, StatisticsTrackUtil.KEY_STATE);
    public final CoroutineContext b;
    public Object d;

    @Volatile
    private volatile Object state = c.b;
    public ArrayList c = new ArrayList(2);
    public int e = -1;
    public Object f = c.e;

    public b(CoroutineContext coroutineContext) {
        this.b = coroutineContext;
    }

    @Override // com.oplus.systemui.plugins.r8.Eq
    public final void a(C0309k6 c0309k6, int i) {
        this.d = c0309k6;
        this.e = i;
    }

    @Override // com.oplus.systemui.plugins.r8.A5
    public final void b(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        do {
            atomicReferenceFieldUpdater = g;
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj == c.c) {
                return;
            }
        } while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c.d));
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            ((C0352ll) obj2).a();
        }
        this.f = c.e;
        this.c = null;
    }

    public final Object c(ContinuationImpl continuationImpl) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        Object obj = atomicReferenceFieldUpdater.get(this);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        C0352ll c0352ll = (C0352ll) obj;
        Object obj2 = this.f;
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj3 = arrayList.get(i);
                i++;
                C0352ll c0352ll2 = (C0352ll) obj3;
                if (c0352ll2 != c0352ll) {
                    c0352ll2.a();
                }
            }
            atomicReferenceFieldUpdater.set(this, c.c);
            this.f = c.e;
            this.c = null;
        }
        Object objInvoke = c0352ll.c.invoke(c0352ll.a, c0352ll.d, obj2);
        c0352ll.getClass();
        C0248i0 c0248i0 = c.f;
        InterfaceC0677xb interfaceC0677xb = c0352ll.e;
        if (c0352ll.d == c0248i0) {
            Intrinsics.checkNotNull(interfaceC0677xb, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction0<R of kotlinx.coroutines.selects.SelectImplementation>");
            return ((Function1) interfaceC0677xb).invoke(continuationImpl);
        }
        Intrinsics.checkNotNull(interfaceC0677xb, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction1<kotlin.Any?, R of kotlinx.coroutines.selects.SelectImplementation>");
        return ((Function2) interfaceC0677xb).invoke(objInvoke, continuationImpl);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ContinuationImpl continuationImpl) {
        SelectImplementation$doSelectSuspend$1 selectImplementation$doSelectSuspend$1;
        if (continuationImpl instanceof SelectImplementation$doSelectSuspend$1) {
            selectImplementation$doSelectSuspend$1 = (SelectImplementation$doSelectSuspend$1) continuationImpl;
            int i = selectImplementation$doSelectSuspend$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                selectImplementation$doSelectSuspend$1.label = i - Integer.MIN_VALUE;
            } else {
                selectImplementation$doSelectSuspend$1 = new SelectImplementation$doSelectSuspend$1(this, continuationImpl);
            }
        } else {
            selectImplementation$doSelectSuspend$1 = new SelectImplementation$doSelectSuspend$1(this, continuationImpl);
        }
        Object obj = selectImplementation$doSelectSuspend$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = selectImplementation$doSelectSuspend$1.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            selectImplementation$doSelectSuspend$1.L$0 = this;
            selectImplementation$doSelectSuspend$1.label = 1;
            C5 c5 = new C5(1, IntrinsicsKt.intercepted(selectImplementation$doSelectSuspend$1));
            c5.o();
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
                Object obj2 = atomicReferenceFieldUpdater.get(this);
                C0248i0 c0248i0 = c.b;
                if (obj2 == c0248i0) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, c5)) {
                        c5.q(this);
                        break;
                    }
                } else {
                    if (!(obj2 instanceof List)) {
                        if (!(obj2 instanceof C0352ll)) {
                            throw new IllegalStateException(("unexpected state: " + obj2).toString());
                        }
                        Unit unit = Unit.a;
                        C0352ll c0352ll = (C0352ll) obj2;
                        Object obj3 = this.f;
                        Function3 function3 = c0352ll.f;
                        c5.v(unit, c5.d, function3 != null ? (Function1) function3.invoke(this, c0352ll.d, obj3) : null);
                        break;
                    }
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0248i0)) {
                        Iterator it = ((Iterable) obj2).iterator();
                        while (it.hasNext()) {
                            C0352ll c0352llE = e(it.next());
                            Intrinsics.checkNotNull(c0352llE);
                            c0352llE.g = null;
                            c0352llE.h = -1;
                            f(c0352llE, true);
                        }
                    }
                }
            }
            Object objN = c5.n();
            if (objN == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(selectImplementation$doSelectSuspend$1);
            }
            if (objN != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objN = Unit.a;
            }
            if (objN != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.b.b(obj);
            return obj;
        }
        this = (b) selectImplementation$doSelectSuspend$1.L$0;
        kotlin.b.b(obj);
        selectImplementation$doSelectSuspend$1.L$0 = null;
        selectImplementation$doSelectSuspend$1.label = 2;
        Object objC = this.c(selectImplementation$doSelectSuspend$1);
        return objC == coroutine_suspended ? coroutine_suspended : objC;
    }

    public final C0352ll e(Object obj) {
        ArrayList arrayList = this.c;
        Object obj2 = null;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList.get(i);
            i++;
            if (((C0352ll) obj3).a == obj) {
                obj2 = obj3;
                break;
            }
        }
        C0352ll c0352ll = (C0352ll) obj2;
        if (c0352ll != null) {
            return c0352ll;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    public final void f(C0352ll c0352ll, boolean z) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        if (atomicReferenceFieldUpdater.get(this) instanceof C0352ll) {
            return;
        }
        Object obj = c0352ll.a;
        if (!z) {
            ArrayList arrayList = this.c;
            Intrinsics.checkNotNull(arrayList);
            if (arrayList == null || !arrayList.isEmpty()) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    if (((C0352ll) obj2).a == obj) {
                        throw new IllegalStateException(("Cannot use select clauses on the same object: " + obj).toString());
                    }
                }
            }
        }
        c0352ll.b.invoke(obj, this, c0352ll.d);
        if (this.f != c.e) {
            atomicReferenceFieldUpdater.set(this, c0352ll);
            return;
        }
        if (!z) {
            ArrayList arrayList2 = this.c;
            Intrinsics.checkNotNull(arrayList2);
            arrayList2.add(c0352ll);
        }
        c0352ll.g = this.d;
        c0352ll.h = this.e;
        this.d = null;
        this.e = -1;
    }

    public final int g(Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj3 instanceof B5) {
                C0352ll c0352llE = e(obj);
                if (c0352llE != null) {
                    Function3 function3 = c0352llE.f;
                    Function1 function1 = function3 != null ? (Function1) function3.invoke(this, c0352llE.d, obj2) : null;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, c0352llE)) {
                        this.f = obj2;
                        Function3 function4 = c.a;
                        C5 c5 = (C5) ((B5) obj3);
                        if (c5.y(function1, Unit.a) == null) {
                            this.f = null;
                            return 2;
                        }
                        c5.m(c5.d);
                        return 0;
                    }
                } else {
                    continue;
                }
            } else {
                if (Intrinsics.areEqual(obj3, c.c) ? true : obj3 instanceof C0352ll) {
                    return 3;
                }
                if (Intrinsics.areEqual(obj3, c.d)) {
                    return 2;
                }
                if (Intrinsics.areEqual(obj3, c.b)) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, AbstractC0324kl.B(obj))) {
                        return 1;
                    }
                } else {
                    if (!(obj3 instanceof List)) {
                        throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                    }
                    Collection collection = (Collection) obj3;
                    Intrinsics.checkNotNullParameter(collection, "<this>");
                    ArrayList arrayList = new ArrayList(collection.size() + 1);
                    arrayList.addAll(collection);
                    arrayList.add(obj);
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, arrayList)) {
                        return 1;
                    }
                }
            }
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((Throwable) obj);
        return Unit.a;
    }
}

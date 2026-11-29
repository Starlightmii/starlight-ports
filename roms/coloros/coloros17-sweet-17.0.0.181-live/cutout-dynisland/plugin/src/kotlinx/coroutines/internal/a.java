package kotlinx.coroutines.internal;

import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.AbstractC0655wh;
import com.oplus.systemui.plugins.r8.Bj;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_next");
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_prev");
    public static final AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_removedRef");

    @Volatile
    private volatile Object _next = this;

    @Volatile
    private volatile Object _prev = this;

    @Volatile
    private volatile Object _removedRef;

    public final a d() {
        a aVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = c;
            a aVar2 = (a) atomicReferenceFieldUpdater2.get(this);
            aVar = aVar2;
            while (true) {
                a aVar3 = null;
                while (true) {
                    atomicReferenceFieldUpdater = b;
                    obj = atomicReferenceFieldUpdater.get(aVar);
                    if (obj == this) {
                        if (aVar2 != aVar && !atomicReferenceFieldUpdater2.compareAndSet(this, aVar2, aVar)) {
                            break;
                        }
                        break;
                    }
                    if (h()) {
                        return null;
                    }
                    if (obj == null) {
                        break loop0;
                    }
                    if (obj instanceof AbstractC0655wh) {
                        ((AbstractC0655wh) obj).a(aVar);
                        break;
                    }
                    if (!(obj instanceof Bj)) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                        aVar3 = aVar;
                        aVar = (a) obj;
                    } else {
                        if (aVar3 != null) {
                            break;
                        }
                        aVar = (a) atomicReferenceFieldUpdater2.get(aVar);
                    }
                }
                if (!atomicReferenceFieldUpdater.compareAndSet(aVar3, aVar, ((Bj) obj).a)) {
                    break;
                }
                aVar = aVar3;
            }
        }
        return aVar;
    }

    public final void e(a aVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        a aVar2;
        do {
            atomicReferenceFieldUpdater = c;
            aVar2 = (a) atomicReferenceFieldUpdater.get(aVar);
            if (f() != aVar) {
                return;
            }
        } while (!atomicReferenceFieldUpdater.compareAndSet(aVar, aVar2, this));
        if (h()) {
            aVar.d();
        }
    }

    public final Object f() {
        while (true) {
            Object obj = b.get(this);
            if (!(obj instanceof AbstractC0655wh)) {
                return obj;
            }
            ((AbstractC0655wh) obj).a(this);
        }
    }

    public final a g() {
        a aVar;
        Object objF = f();
        Bj bj = objF instanceof Bj ? (Bj) objF : null;
        if (bj != null && (aVar = bj.a) != null) {
            return aVar;
        }
        Intrinsics.checkNotNull(objF, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        return (a) objF;
    }

    public boolean h() {
        return f() instanceof Bj;
    }

    public String toString() {
        return new LockFreeLinkedListNode$toString$1(this, AbstractC0423o8.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + AbstractC0423o8.t(this);
    }
}

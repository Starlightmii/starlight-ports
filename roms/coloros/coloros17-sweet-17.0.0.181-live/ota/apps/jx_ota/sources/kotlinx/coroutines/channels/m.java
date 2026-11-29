package kotlinx.coroutines.channels;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlinx.coroutines.t1;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends kotlinx.coroutines.internal.q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f11050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f11051f;

    public m(long j2, m mVar, e eVar, int i9) {
        super(j2, mVar, i9);
        this.f11050e = eVar;
        this.f11051f = new AtomicReferenceArray(f.f11028b * 2);
    }

    @Override // kotlinx.coroutines.internal.q
    public final int g() {
        return f.f11028b;
    }

    @Override // kotlinx.coroutines.internal.q
    public final void h(int i9, kotlin.coroutines.i iVar) throws IllegalAccessException, InvocationTargetException {
        e eVar;
        int i10 = f.f11028b;
        boolean z10 = i9 >= i10;
        if (z10) {
            i9 -= i10;
        }
        Object obj = this.f11051f.get(i9 * 2);
        while (true) {
            Object objL = l(i9);
            boolean z11 = objL instanceof t1;
            eVar = this.f11050e;
            if (z11 || (objL instanceof x)) {
                if (k(i9, objL, z10 ? f.f11034j : f.f11035k)) {
                    n(i9, null);
                    m(i9, !z10);
                    if (z10) {
                        kotlin.jvm.internal.j.d(eVar);
                        sf.b bVar = eVar.f11026b;
                        if (bVar != null) {
                            kotlinx.coroutines.internal.a.a(bVar, obj, iVar);
                            return;
                        }
                        return;
                    }
                    return;
                }
            } else {
                if (objL == f.f11034j || objL == f.f11035k) {
                    break;
                }
                if (objL != f.f11031g && objL != f.f11030f) {
                    if (objL == f.f11033i || objL == f.d || objL == f.f11036l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objL).toString());
                }
            }
        }
        n(i9, null);
        if (z10) {
            kotlin.jvm.internal.j.d(eVar);
            sf.b bVar2 = eVar.f11026b;
            if (bVar2 != null) {
                kotlinx.coroutines.internal.a.a(bVar2, obj, iVar);
            }
        }
    }

    public final boolean k(int i9, Object obj, Object obj2) {
        return this.f11051f.compareAndSet((i9 * 2) + 1, obj, obj2);
    }

    public final Object l(int i9) {
        return this.f11051f.get((i9 * 2) + 1);
    }

    public final void m(int i9, boolean z10) {
        if (z10) {
            e eVar = this.f11050e;
            kotlin.jvm.internal.j.d(eVar);
            eVar.P((this.c * ((long) f.f11028b)) + ((long) i9));
        }
        i();
    }

    public final void n(int i9, Object obj) {
        this.f11051f.set(i9 * 2, obj);
    }

    public final void o(int i9, com.google.gson.internal.b bVar) {
        this.f11051f.set((i9 * 2) + 1, bVar);
    }
}

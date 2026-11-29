package kotlinx.coroutines.sync;

import kotlinx.coroutines.h0;
import kotlinx.coroutines.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements kotlinx.coroutines.selects.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.selects.g f11238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f11239b;
    public final /* synthetic */ e c;

    public d(e eVar, kotlinx.coroutines.selects.g gVar, Object obj) {
        this.c = eVar;
        this.f11238a = gVar;
        this.f11239b = obj;
    }

    @Override // kotlinx.coroutines.selects.f
    public final void a(h0 h0Var) {
        this.f11238a.a(h0Var);
    }

    @Override // kotlinx.coroutines.t1
    public final void b(q qVar, int i9) {
        this.f11238a.b(qVar, i9);
    }

    @Override // kotlinx.coroutines.selects.f
    public final boolean c(Object obj, Object obj2) {
        boolean zC = this.f11238a.c(obj, obj2);
        if (zC) {
            e.f11240g.set(this.c, this.f11239b);
        }
        return zC;
    }

    @Override // kotlinx.coroutines.selects.f
    public final void e(Object obj) {
        e.f11240g.set(this.c, this.f11239b);
        this.f11238a.e(obj);
    }

    @Override // kotlinx.coroutines.selects.f
    public final kotlin.coroutines.i getContext() {
        return this.f11238a.getContext();
    }
}

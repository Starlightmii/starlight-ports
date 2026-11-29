package kotlinx.coroutines.flow;

/* JADX INFO: loaded from: classes2.dex */
public final class f2 implements kotlinx.coroutines.h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h2 f11077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11078b;
    public final Object c;
    public final kotlinx.coroutines.i d;

    public f2(h2 h2Var, long j2, Object obj, kotlinx.coroutines.i iVar) {
        this.f11077a = h2Var;
        this.f11078b = j2;
        this.c = obj;
        this.d = iVar;
    }

    @Override // kotlinx.coroutines.h0
    public final void dispose() {
        h2 h2Var = this.f11077a;
        synchronized (h2Var) {
            if (this.f11078b < h2Var.o()) {
                return;
            }
            Object[] objArr = h2Var.f11082f;
            kotlin.jvm.internal.j.d(objArr);
            long j2 = this.f11078b;
            if (objArr[((int) j2) & (objArr.length - 1)] != this) {
                return;
            }
            h.a(objArr, j2, h.f11079a);
            h2Var.j();
        }
    }
}

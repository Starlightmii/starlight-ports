package kotlinx.coroutines.flow;

/* JADX INFO: loaded from: classes2.dex */
public final class i2 extends kotlinx.coroutines.flow.internal.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f11087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlinx.coroutines.i f11088b;

    @Override // kotlinx.coroutines.flow.internal.c
    public final boolean a(kotlinx.coroutines.flow.internal.a aVar) {
        h2 h2Var = (h2) aVar;
        if (this.f11087a >= 0) {
            return false;
        }
        long j2 = h2Var.f11083g;
        if (j2 < h2Var.f11084h) {
            h2Var.f11084h = j2;
        }
        this.f11087a = j2;
        return true;
    }

    @Override // kotlinx.coroutines.flow.internal.c
    public final kotlin.coroutines.c[] b(kotlinx.coroutines.flow.internal.a aVar) {
        long j2 = this.f11087a;
        this.f11087a = -1L;
        this.f11088b = null;
        return ((h2) aVar).u(j2);
    }
}

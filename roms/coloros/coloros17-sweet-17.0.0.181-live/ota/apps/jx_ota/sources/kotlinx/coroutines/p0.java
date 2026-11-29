package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p0 extends u {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f11202f = 0;
    public long c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public kotlin.collections.j f11203e;

    public final void m(boolean z10) {
        long j2 = this.c - (z10 ? 4294967296L : 1L);
        this.c = j2;
        if (j2 <= 0 && this.d) {
            shutdown();
        }
    }

    public final void n(f0 f0Var) {
        kotlin.collections.j jVar = this.f11203e;
        if (jVar == null) {
            jVar = new kotlin.collections.j();
            this.f11203e = jVar;
        }
        jVar.addLast(f0Var);
    }

    public abstract Thread o();

    public final void r(boolean z10) {
        this.c = (z10 ? 4294967296L : 1L) + this.c;
        if (z10) {
            return;
        }
        this.d = true;
    }

    public abstract void shutdown();

    public final boolean u() {
        return this.c >= 4294967296L;
    }

    public abstract long v();

    public final boolean w() {
        kotlin.collections.j jVar = this.f11203e;
        if (jVar == null) {
            return false;
        }
        f0 f0Var = (f0) (jVar.isEmpty() ? null : jVar.removeFirst());
        if (f0Var == null) {
            return false;
        }
        f0Var.run();
        return true;
    }

    public void x(long j2, m0 m0Var) {
        b0.f10997j.C(j2, m0Var);
    }
}

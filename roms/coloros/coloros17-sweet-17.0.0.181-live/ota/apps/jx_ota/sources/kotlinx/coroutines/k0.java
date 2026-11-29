package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public final class k0 extends m0 {
    public final i c;
    public final /* synthetic */ o0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(o0 o0Var, long j2, i iVar) {
        super(j2);
        this.d = o0Var;
        this.c = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.D(this.d);
    }

    @Override // kotlinx.coroutines.m0
    public final String toString() {
        return super.toString() + this.c;
    }
}

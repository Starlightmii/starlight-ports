package s1;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Boolean f8784e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f8785f;

    public e0(String str, boolean z10, Boolean bool, boolean z11) {
        super(str, z10);
        this.f8784e = bool;
        this.f8785f = z11;
    }

    @Override // s1.i
    public final boolean a(g0 g0Var, Object obj, Object obj2, Object obj3) {
        boolean zEquals = this.f8784e.equals(b(g0Var, obj, obj3));
        return !this.f8785f ? !zEquals : zEquals;
    }
}

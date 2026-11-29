package w6;

/* JADX INFO: loaded from: classes.dex */
public final class i extends e {
    public final f d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f10086e;

    public i(f fVar, float f2) {
        super(0);
        this.d = fVar;
        this.f10086e = f2;
    }

    @Override // w6.e
    public final boolean t() {
        return true;
    }

    @Override // w6.e
    public final void w(float f2, float f10, float f11, w wVar) {
        this.d.w(f2, f10 - this.f10086e, f11, wVar);
    }
}

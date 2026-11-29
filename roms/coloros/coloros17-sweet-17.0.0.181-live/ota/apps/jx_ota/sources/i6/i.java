package i6;

/* JADX INFO: loaded from: classes.dex */
public final class i extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f9825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f9826f;

    public i(f fVar, float f3) {
        super(0);
        this.f9825e = fVar;
        this.f9826f = f3;
    }

    @Override // i6.e
    public final boolean p() {
        return true;
    }

    @Override // i6.e
    public final void q(float f3, float f10, float f11, v vVar) {
        this.f9825e.q(f3, f10 - this.f9826f, f11, vVar);
    }
}

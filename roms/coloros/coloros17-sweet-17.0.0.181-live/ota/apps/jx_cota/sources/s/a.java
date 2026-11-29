package s;

/* JADX INFO: loaded from: classes.dex */
public final class a extends t.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o.m f8724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o.j f8725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o.l f8726c;

    public a() {
        o.m mVar = new o.m();
        mVar.f7429k = false;
        this.f8724a = mVar;
        this.f8726c = mVar;
    }

    @Override // t.o
    public final float a() {
        return this.f8726c.b();
    }

    public final void b(float f2, float f10, float f11, float f12, float f13, float f14) {
        o.m mVar = this.f8724a;
        this.f8726c = mVar;
        mVar.f7430l = f2;
        boolean z10 = f2 > f10;
        mVar.f7429k = z10;
        if (z10) {
            mVar.d(-f11, f2 - f10, f13, f14, f12);
        } else {
            mVar.d(f11, f10 - f2, f13, f14, f12);
        }
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f2) {
        return this.f8726c.getInterpolation(f2);
    }
}

package i6;

/* JADX INFO: loaded from: classes.dex */
public final class f extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9791e;

    public f(float f3) {
        super(0);
        this.f9791e = f3 - 0.001f;
    }

    @Override // i6.e
    public final void q(float f3, float f10, float f11, v vVar) {
        double d = this.f9791e;
        float fSqrt = (float) ((Math.sqrt(2.0d) * d) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(d, 2.0d) - Math.pow(fSqrt, 2.0d));
        vVar.e(f10 - fSqrt, ((float) (-((Math.sqrt(2.0d) * d) - d))) + fSqrt2, 270.0f, 0.0f);
        vVar.d(f10, (float) (-((Math.sqrt(2.0d) * d) - d)));
        vVar.d(f10 + fSqrt, ((float) (-((Math.sqrt(2.0d) * d) - d))) + fSqrt2);
    }
}

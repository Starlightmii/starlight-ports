package w6;

/* JADX INFO: loaded from: classes.dex */
public final class f extends e {
    public final float d;

    public f(float f2) {
        super(0);
        this.d = f2 - 0.001f;
    }

    @Override // w6.e
    public final void w(float f2, float f10, float f11, w wVar) {
        double d = this.d;
        float fSqrt = (float) ((Math.sqrt(2.0d) * d) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(d, 2.0d) - Math.pow(fSqrt, 2.0d));
        wVar.e(f10 - fSqrt, ((float) (-((Math.sqrt(2.0d) * d) - d))) + fSqrt2, 270.0f, 0.0f);
        wVar.d(f10, (float) (-((Math.sqrt(2.0d) * d) - d)));
        wVar.d(f10 + fSqrt, ((float) (-((Math.sqrt(2.0d) * d) - d))) + fSqrt2);
    }
}

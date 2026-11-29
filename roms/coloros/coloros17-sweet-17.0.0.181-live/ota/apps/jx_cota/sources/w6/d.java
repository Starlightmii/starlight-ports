package w6;

/* JADX INFO: loaded from: classes.dex */
public final class d extends pa.e {
    @Override // pa.e
    public final void l(w wVar, float f2, float f10) {
        wVar.e(0.0f, f10 * f2, 180.0f, 90.0f);
        double d = f10;
        double d2 = f2;
        wVar.d((float) (Math.sin(Math.toRadians(90.0f)) * d * d2), (float) (Math.sin(Math.toRadians(0.0f)) * d * d2));
    }
}

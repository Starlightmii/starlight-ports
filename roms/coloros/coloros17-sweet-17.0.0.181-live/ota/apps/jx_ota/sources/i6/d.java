package i6;

/* JADX INFO: loaded from: classes.dex */
public final class d extends v6.a {
    @Override // v6.a
    public final void u(v vVar, float f3, float f10) {
        vVar.e(0.0f, f10 * f3, 180.0f, 90.0f);
        double d = f10;
        double d10 = f3;
        vVar.d((float) (Math.sin(Math.toRadians(90.0f)) * d * d10), (float) (Math.sin(Math.toRadians(0.0f)) * d * d10));
    }
}

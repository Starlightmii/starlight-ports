package d8;

/* JADX INFO: loaded from: classes.dex */
public final class i extends k {
    @Override // d8.e
    public final Object g(m8.b bVar, float f3) {
        return Float.valueOf(m(bVar, f3));
    }

    public final float l() {
        return m(b(), d());
    }

    public final float m(m8.b bVar, float f3) {
        if (bVar.f11545b == null || bVar.c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        com.oplus.drs.core.rt.c cVar = this.f8496e;
        Object obj = bVar.f11545b;
        if (cVar != null) {
            Float f10 = (Float) bVar.c;
            float fE = e();
            float f11 = this.d;
            Float f12 = (Float) cVar.h(bVar.f11548g, bVar.f11549h.floatValue(), (Float) obj, f10, f3, fE, f11);
            if (f12 != null) {
                return f12.floatValue();
            }
        }
        if (bVar.f11550i == -3987645.8f) {
            bVar.f11550i = ((Float) obj).floatValue();
        }
        float f13 = bVar.f11550i;
        if (bVar.f11551j == -3987645.8f) {
            bVar.f11551j = ((Float) bVar.c).floatValue();
        }
        return l8.e.d(f13, bVar.f11551j, f3);
    }
}

package l7;

/* JADX INFO: loaded from: classes.dex */
public final class g extends i {
    @Override // l7.c
    public final Object g(v7.a aVar, float f2) {
        return Float.valueOf(m(aVar, f2));
    }

    public final float l() {
        return m(b(), d());
    }

    public final float m(v7.a aVar, float f2) {
        float f10;
        if (aVar.f9858b == null || aVar.f9859c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        q8.b bVar = this.f7010e;
        Object obj = aVar.f9858b;
        if (bVar != null) {
            Float f11 = (Float) aVar.f9859c;
            float fE = e();
            float f12 = this.d;
            f10 = f2;
            Float f13 = (Float) bVar.m(aVar.f9862g, aVar.f9863h.floatValue(), (Float) obj, f11, f10, fE, f12);
            if (f13 != null) {
                return f13.floatValue();
            }
        } else {
            f10 = f2;
        }
        if (aVar.f9864i == -3987645.8f) {
            aVar.f9864i = ((Float) obj).floatValue();
        }
        float f14 = aVar.f9864i;
        if (aVar.j == -3987645.8f) {
            aVar.j = ((Float) aVar.f9859c).floatValue();
        }
        return u7.e.d(f14, aVar.j, f10);
    }
}

package h1;

/* JADX INFO: loaded from: classes.dex */
public final class h extends j {
    @Override // h1.d
    public final Object f(r1.a aVar, float f2) {
        return Float.valueOf(l(aVar, f2));
    }

    public final float k() {
        return l(this.f6125c.d(), c());
    }

    public final float l(r1.a aVar, float f2) {
        float f10;
        if (aVar.f8478b == null || aVar.f8479c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        q8.b bVar = this.f6126e;
        Object obj = aVar.f8478b;
        if (bVar != null) {
            Float f11 = (Float) aVar.f8479c;
            float fD = d();
            float f12 = this.d;
            f10 = f2;
            Float f13 = (Float) bVar.m(aVar.f8482g, aVar.f8483h.floatValue(), (Float) obj, f11, f10, fD, f12);
            if (f13 != null) {
                return f13.floatValue();
            }
        } else {
            f10 = f2;
        }
        if (aVar.f8484i == -3987645.8f) {
            aVar.f8484i = ((Float) obj).floatValue();
        }
        float f14 = aVar.f8484i;
        if (aVar.j == -3987645.8f) {
            aVar.j = ((Float) aVar.f8479c).floatValue();
        }
        return q1.f.e(f14, aVar.j, f10);
    }
}

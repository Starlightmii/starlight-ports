package h1;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e extends j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f6130i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(List list, int i7) {
        super(list);
        this.f6130i = i7;
    }

    @Override // h1.d
    public final Object f(r1.a aVar, float f2) {
        Object obj;
        switch (this.f6130i) {
            case 0:
                return Integer.valueOf(k(aVar, f2));
            case 1:
                return Integer.valueOf(k(aVar, f2));
            default:
                q8.b bVar = this.f6126e;
                Object obj2 = aVar.f8478b;
                if (bVar == null) {
                    return (f2 != 1.0f || (obj = aVar.f8479c) == null) ? (j1.b) obj2 : (j1.b) obj;
                }
                Float f10 = aVar.f8483h;
                float fFloatValue = f10 == null ? Float.MAX_VALUE : f10.floatValue();
                j1.b bVar2 = (j1.b) obj2;
                Object obj3 = aVar.f8479c;
                return (j1.b) bVar.m(aVar.f8482g, fFloatValue, bVar2, obj3 == null ? bVar2 : (j1.b) obj3, f2, c(), this.d);
        }
    }

    public int k(r1.a aVar, float f2) {
        Float f10;
        float f11;
        switch (this.f6130i) {
            case 0:
                if (aVar.f8478b == null || aVar.f8479c == null) {
                    throw new IllegalStateException("Missing values for keyframe.");
                }
                q8.b bVar = this.f6126e;
                Object obj = aVar.f8478b;
                if (bVar != null && (f10 = aVar.f8483h) != null) {
                    Integer num = (Integer) bVar.m(aVar.f8482g, f10.floatValue(), (Integer) obj, (Integer) aVar.f8479c, f2, d(), this.d);
                    if (num != null) {
                        return num.intValue();
                    }
                }
                return com.bumptech.glide.c.e(((Integer) obj).intValue(), ((Integer) aVar.f8479c).intValue(), q1.f.b(f2, 0.0f, 1.0f));
            default:
                if (aVar.f8478b == null || aVar.f8479c == null) {
                    throw new IllegalStateException("Missing values for keyframe.");
                }
                q8.b bVar2 = this.f6126e;
                Object obj2 = aVar.f8478b;
                if (bVar2 != null) {
                    f11 = f2;
                    Integer num2 = (Integer) bVar2.m(aVar.f8482g, aVar.f8483h.floatValue(), (Integer) obj2, (Integer) aVar.f8479c, f2, d(), this.d);
                    if (num2 != null) {
                        return num2.intValue();
                    }
                } else {
                    f11 = f2;
                }
                if (aVar.f8485k == 784923401) {
                    aVar.f8485k = ((Integer) obj2).intValue();
                }
                int i7 = aVar.f8485k;
                if (aVar.f8486l == 784923401) {
                    aVar.f8486l = ((Integer) aVar.f8479c).intValue();
                }
                int i10 = aVar.f8486l;
                PointF pointF = q1.f.f8409a;
                return (int) (((i10 - i7) * f11) + i7);
        }
    }
}

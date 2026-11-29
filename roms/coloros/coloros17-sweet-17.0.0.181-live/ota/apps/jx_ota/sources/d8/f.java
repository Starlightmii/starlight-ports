package d8;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f extends k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f8500i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(List list, int i9) {
        super(list);
        this.f8500i = i9;
    }

    @Override // d8.e
    public final Object g(m8.b bVar, float f3) {
        Object obj;
        switch (this.f8500i) {
            case 0:
                return Integer.valueOf(l(bVar, f3));
            case 1:
                return Integer.valueOf(l(bVar, f3));
            default:
                com.oplus.drs.core.rt.c cVar = this.f8496e;
                Object obj2 = bVar.f11545b;
                if (cVar == null) {
                    return (f3 != 1.0f || (obj = bVar.c) == null) ? (f8.b) obj2 : (f8.b) obj;
                }
                Float f10 = bVar.f11549h;
                float fFloatValue = f10 == null ? Float.MAX_VALUE : f10.floatValue();
                f8.b bVar2 = (f8.b) obj2;
                Object obj3 = bVar.c;
                return (f8.b) cVar.h(bVar.f11548g, fFloatValue, bVar2, obj3 == null ? bVar2 : (f8.b) obj3, f3, d(), this.d);
        }
    }

    public int l(m8.b bVar, float f3) {
        switch (this.f8500i) {
            case 0:
                if (bVar.f11545b == null || bVar.c == null) {
                    throw new IllegalStateException("Missing values for keyframe.");
                }
                com.oplus.drs.core.rt.c cVar = this.f8496e;
                Object obj = bVar.f11545b;
                if (cVar != null) {
                    Integer num = (Integer) cVar.h(bVar.f11548g, bVar.f11549h.floatValue(), (Integer) obj, (Integer) bVar.c, f3, e(), this.d);
                    if (num != null) {
                        return num.intValue();
                    }
                }
                return o9.e.n(((Integer) obj).intValue(), ((Integer) bVar.c).intValue(), l8.e.b(f3, 0.0f, 1.0f));
            default:
                if (bVar.f11545b == null || bVar.c == null) {
                    throw new IllegalStateException("Missing values for keyframe.");
                }
                com.oplus.drs.core.rt.c cVar2 = this.f8496e;
                Object obj2 = bVar.f11545b;
                if (cVar2 != null) {
                    Integer num2 = (Integer) cVar2.h(bVar.f11548g, bVar.f11549h.floatValue(), (Integer) obj2, (Integer) bVar.c, f3, e(), this.d);
                    if (num2 != null) {
                        return num2.intValue();
                    }
                }
                if (bVar.f11552k == 784923401) {
                    bVar.f11552k = ((Integer) obj2).intValue();
                }
                int i9 = bVar.f11552k;
                if (bVar.f11553l == 784923401) {
                    bVar.f11553l = ((Integer) bVar.c).intValue();
                }
                int i10 = bVar.f11553l;
                PointF pointF = l8.e.f11409a;
                return (int) ((f3 * (i10 - i9)) + i9);
        }
    }
}

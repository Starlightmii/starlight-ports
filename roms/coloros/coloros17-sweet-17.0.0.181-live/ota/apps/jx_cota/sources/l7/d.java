package l7;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d extends i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f7014i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(List list, int i7) {
        super(list);
        this.f7014i = i7;
    }

    @Override // l7.c
    public final Object g(v7.a aVar, float f2) {
        Object obj;
        switch (this.f7014i) {
            case 0:
                return Integer.valueOf(l(aVar, f2));
            case 1:
                return Integer.valueOf(l(aVar, f2));
            default:
                q8.b bVar = this.f7010e;
                Object obj2 = aVar.f9858b;
                if (bVar == null) {
                    return (f2 != 1.0f || (obj = aVar.f9859c) == null) ? (n7.b) obj2 : (n7.b) obj;
                }
                Float f10 = aVar.f9863h;
                float fFloatValue = f10 == null ? Float.MAX_VALUE : f10.floatValue();
                n7.b bVar2 = (n7.b) obj2;
                Object obj3 = aVar.f9859c;
                return (n7.b) bVar.m(aVar.f9862g, fFloatValue, bVar2, obj3 == null ? bVar2 : (n7.b) obj3, f2, d(), this.d);
        }
    }

    public int l(v7.a aVar, float f2) {
        float f10;
        switch (this.f7014i) {
            case 0:
                if (aVar.f9858b == null || aVar.f9859c == null) {
                    throw new IllegalStateException("Missing values for keyframe.");
                }
                q8.b bVar = this.f7010e;
                Object obj = aVar.f9858b;
                if (bVar != null) {
                    Integer num = (Integer) bVar.m(aVar.f9862g, aVar.f9863h.floatValue(), (Integer) obj, (Integer) aVar.f9859c, f2, e(), this.d);
                    if (num != null) {
                        return num.intValue();
                    }
                }
                return com.bumptech.glide.d.g(((Integer) obj).intValue(), ((Integer) aVar.f9859c).intValue(), u7.e.b(f2, 0.0f, 1.0f));
            default:
                if (aVar.f9858b == null || aVar.f9859c == null) {
                    throw new IllegalStateException("Missing values for keyframe.");
                }
                q8.b bVar2 = this.f7010e;
                Object obj2 = aVar.f9858b;
                if (bVar2 != null) {
                    Object objM = bVar2.m(aVar.f9862g, aVar.f9863h.floatValue(), (Integer) obj2, (Integer) aVar.f9859c, f2, e(), this.d);
                    f10 = f2;
                    Integer num2 = (Integer) objM;
                    if (num2 != null) {
                        return num2.intValue();
                    }
                } else {
                    f10 = f2;
                }
                if (aVar.f9865k == 784923401) {
                    aVar.f9865k = ((Integer) obj2).intValue();
                }
                int i7 = aVar.f9865k;
                if (aVar.f9866l == 784923401) {
                    aVar.f9866l = ((Integer) aVar.f9859c).intValue();
                }
                int i10 = aVar.f9866l;
                PointF pointF = u7.e.f9682a;
                return (int) (((i10 - i7) * f10) + i7);
        }
    }
}

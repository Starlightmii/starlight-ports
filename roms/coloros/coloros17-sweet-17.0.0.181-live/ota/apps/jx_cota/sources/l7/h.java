package l7;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h extends i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f7022i;
    public final Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(List list, int i7) {
        super(list);
        this.f7022i = i7;
        switch (i7) {
            case 1:
                super(list);
                this.j = new PointF();
                break;
            case 2:
                super(list);
                this.j = new v7.b();
                break;
            default:
                p7.c cVar = (p7.c) ((v7.a) list.get(0)).f9858b;
                int length = cVar != null ? cVar.f8223b.length : 0;
                this.j = new p7.c(new float[length], new int[length]);
                break;
        }
    }

    @Override // l7.c
    public final Object g(v7.a aVar, float f2) {
        Object obj;
        float f10;
        switch (this.f7022i) {
            case 0:
                p7.c cVar = (p7.c) aVar.f9858b;
                p7.c cVar2 = (p7.c) aVar.f9859c;
                p7.c cVar3 = (p7.c) this.j;
                cVar3.getClass();
                int[] iArr = cVar.f8223b;
                int length = iArr.length;
                int[] iArr2 = cVar2.f8223b;
                if (length != iArr2.length) {
                    StringBuilder sb = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
                    sb.append(iArr.length);
                    sb.append(" vs ");
                    throw new IllegalArgumentException(okio.a.l(sb, iArr2.length, ")"));
                }
                for (int i7 = 0; i7 < iArr.length; i7++) {
                    cVar3.f8222a[i7] = u7.e.d(cVar.f8222a[i7], cVar2.f8222a[i7], f2);
                    cVar3.f8223b[i7] = com.bumptech.glide.d.g(iArr[i7], iArr2[i7], f2);
                }
                return cVar3;
            case 1:
                return l(aVar, f2, f2, f2);
            default:
                Object obj2 = aVar.f9858b;
                if (obj2 == null || (obj = aVar.f9859c) == null) {
                    throw new IllegalStateException("Missing values for keyframe.");
                }
                v7.b bVar = (v7.b) obj2;
                v7.b bVar2 = (v7.b) obj;
                q8.b bVar3 = this.f7010e;
                if (bVar3 != null) {
                    f10 = f2;
                    v7.b bVar4 = (v7.b) bVar3.m(aVar.f9862g, aVar.f9863h.floatValue(), bVar, bVar2, f10, e(), this.d);
                    if (bVar4 != null) {
                        return bVar4;
                    }
                } else {
                    f10 = f2;
                }
                float fD = u7.e.d(bVar.f9871a, bVar2.f9871a, f10);
                float fD2 = u7.e.d(bVar.f9872b, bVar2.f9872b, f10);
                v7.b bVar5 = (v7.b) this.j;
                bVar5.f9871a = fD;
                bVar5.f9872b = fD2;
                return bVar5;
        }
    }

    @Override // l7.c
    public /* bridge */ /* synthetic */ Object h(v7.a aVar, float f2, float f10, float f11) {
        switch (this.f7022i) {
            case 1:
                return l(aVar, f2, f10, f11);
            default:
                return super.h(aVar, f2, f10, f11);
        }
    }

    public PointF l(v7.a aVar, float f2, float f10, float f11) {
        Object obj;
        Object obj2 = aVar.f9858b;
        if (obj2 == null || (obj = aVar.f9859c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF = (PointF) obj2;
        PointF pointF2 = (PointF) obj;
        q8.b bVar = this.f7010e;
        if (bVar != null) {
            PointF pointF3 = (PointF) bVar.m(aVar.f9862g, aVar.f9863h.floatValue(), pointF, pointF2, f2, e(), this.d);
            if (pointF3 != null) {
                return pointF3;
            }
        }
        PointF pointF4 = (PointF) this.j;
        float f12 = pointF.x;
        float fC = okio.a.c(pointF2.x, f12, f10, f12);
        float f13 = pointF.y;
        pointF4.set(fC, okio.a.c(pointF2.y, f13, f11, f13));
        return pointF4;
    }
}

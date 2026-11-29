package d8;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j extends k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f8507i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f8508j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(List list, int i9) {
        super(list);
        this.f8507i = i9;
        switch (i9) {
            case 1:
                super(list);
                this.f8508j = new PointF();
                break;
            case 2:
                super(list);
                this.f8508j = new m8.c();
                break;
            default:
                h8.c cVar = (h8.c) ((m8.b) list.get(0)).f11545b;
                int length = cVar != null ? cVar.f9512b.length : 0;
                this.f8508j = new h8.c(new float[length], new int[length]);
                break;
        }
    }

    @Override // d8.e
    public final Object g(m8.b bVar, float f3) {
        Object obj;
        switch (this.f8507i) {
            case 0:
                h8.c cVar = (h8.c) bVar.f11545b;
                h8.c cVar2 = (h8.c) bVar.c;
                h8.c cVar3 = (h8.c) this.f8508j;
                cVar3.getClass();
                int[] iArr = cVar.f9512b;
                int length = iArr.length;
                int[] iArr2 = cVar2.f9512b;
                if (length != iArr2.length) {
                    StringBuilder sb2 = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
                    sb2.append(iArr.length);
                    sb2.append(" vs ");
                    throw new IllegalArgumentException(dc.a.h(sb2, iArr2.length, ")"));
                }
                for (int i9 = 0; i9 < iArr.length; i9++) {
                    cVar3.f9511a[i9] = l8.e.d(cVar.f9511a[i9], cVar2.f9511a[i9], f3);
                    cVar3.f9512b[i9] = o9.e.n(iArr[i9], iArr2[i9], f3);
                }
                return cVar3;
            case 1:
                return l(bVar, f3, f3, f3);
            default:
                Object obj2 = bVar.f11545b;
                if (obj2 == null || (obj = bVar.c) == null) {
                    throw new IllegalStateException("Missing values for keyframe.");
                }
                m8.c cVar4 = (m8.c) obj2;
                m8.c cVar5 = (m8.c) obj;
                com.oplus.drs.core.rt.c cVar6 = this.f8496e;
                if (cVar6 != null) {
                    m8.c cVar7 = (m8.c) cVar6.h(bVar.f11548g, bVar.f11549h.floatValue(), cVar4, cVar5, f3, e(), this.d);
                    if (cVar7 != null) {
                        return cVar7;
                    }
                }
                float fD = l8.e.d(cVar4.f11558a, cVar5.f11558a, f3);
                float fD2 = l8.e.d(cVar4.f11559b, cVar5.f11559b, f3);
                m8.c cVar8 = (m8.c) this.f8508j;
                cVar8.f11558a = fD;
                cVar8.f11559b = fD2;
                return cVar8;
        }
    }

    @Override // d8.e
    public /* bridge */ /* synthetic */ Object h(m8.b bVar, float f3, float f10, float f11) {
        switch (this.f8507i) {
            case 1:
                return l(bVar, f3, f10, f11);
            default:
                return super.h(bVar, f3, f10, f11);
        }
    }

    public PointF l(m8.b bVar, float f3, float f10, float f11) {
        Object obj;
        Object obj2 = bVar.f11545b;
        if (obj2 == null || (obj = bVar.c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF = (PointF) obj2;
        PointF pointF2 = (PointF) obj;
        com.oplus.drs.core.rt.c cVar = this.f8496e;
        if (cVar != null) {
            PointF pointF3 = (PointF) cVar.h(bVar.f11548g, bVar.f11549h.floatValue(), pointF, pointF2, f3, e(), this.d);
            if (pointF3 != null) {
                return pointF3;
            }
        }
        PointF pointF4 = (PointF) this.f8508j;
        float f12 = pointF.x;
        float fA = androidx.view.e.a(pointF2.x, f12, f10, f12);
        float f13 = pointF.y;
        pointF4.set(fA, androidx.view.e.a(pointF2.y, f13, f11, f13));
        return pointF4;
    }
}

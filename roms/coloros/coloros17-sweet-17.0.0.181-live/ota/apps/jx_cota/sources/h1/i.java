package h1;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i extends j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f6138i;
    public final Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(List list, int i7) {
        super(list);
        this.f6138i = i7;
        switch (i7) {
            case 1:
                super(list);
                this.j = new PointF();
                break;
            case 2:
                super(list);
                this.j = new r1.c();
                break;
            default:
                int iMax = 0;
                for (int i10 = 0; i10 < list.size(); i10++) {
                    l1.c cVar = (l1.c) ((r1.a) list.get(i10)).f8478b;
                    if (cVar != null) {
                        iMax = Math.max(iMax, cVar.f6881b.length);
                    }
                }
                this.j = new l1.c(new float[iMax], new int[iMax]);
                break;
        }
    }

    @Override // h1.d
    public final Object f(r1.a aVar, float f2) {
        Object obj;
        float f10;
        switch (this.f6138i) {
            case 0:
                l1.c cVar = (l1.c) aVar.f8478b;
                l1.c cVar2 = (l1.c) aVar.f8479c;
                l1.c cVar3 = (l1.c) this.j;
                cVar3.getClass();
                if (cVar.equals(cVar2) || f2 <= 0.0f) {
                    cVar3.a(cVar);
                } else if (f2 >= 1.0f) {
                    cVar3.a(cVar2);
                } else {
                    int[] iArr = cVar.f6881b;
                    int length = iArr.length;
                    int[] iArr2 = cVar2.f6881b;
                    if (length != iArr2.length) {
                        StringBuilder sb = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
                        sb.append(iArr.length);
                        sb.append(" vs ");
                        throw new IllegalArgumentException(okio.a.l(sb, iArr2.length, ")"));
                    }
                    int i7 = 0;
                    while (true) {
                        int length2 = iArr.length;
                        int[] iArr3 = cVar3.f6881b;
                        float[] fArr = cVar3.f6880a;
                        if (i7 < length2) {
                            fArr[i7] = q1.f.e(cVar.f6880a[i7], cVar2.f6880a[i7], f2);
                            iArr3[i7] = com.bumptech.glide.c.e(iArr[i7], iArr2[i7], f2);
                            i7++;
                        } else {
                            for (int length3 = iArr.length; length3 < fArr.length; length3++) {
                                fArr[length3] = fArr[iArr.length - 1];
                                iArr3[length3] = iArr3[iArr.length - 1];
                            }
                        }
                    }
                }
                return cVar3;
            case 1:
                return k(aVar, f2, f2, f2);
            default:
                Object obj2 = aVar.f8478b;
                if (obj2 == null || (obj = aVar.f8479c) == null) {
                    throw new IllegalStateException("Missing values for keyframe.");
                }
                r1.c cVar4 = (r1.c) obj2;
                r1.c cVar5 = (r1.c) obj;
                q8.b bVar = this.f6126e;
                if (bVar != null) {
                    f10 = f2;
                    r1.c cVar6 = (r1.c) bVar.m(aVar.f8482g, aVar.f8483h.floatValue(), cVar4, cVar5, f10, d(), this.d);
                    if (cVar6 != null) {
                        return cVar6;
                    }
                } else {
                    f10 = f2;
                }
                float fE = q1.f.e(cVar4.f8497a, cVar5.f8497a, f10);
                float fE2 = q1.f.e(cVar4.f8498b, cVar5.f8498b, f10);
                r1.c cVar7 = (r1.c) this.j;
                cVar7.f8497a = fE;
                cVar7.f8498b = fE2;
                return cVar7;
        }
    }

    @Override // h1.d
    public /* bridge */ /* synthetic */ Object g(r1.a aVar, float f2, float f10, float f11) {
        switch (this.f6138i) {
            case 1:
                return k(aVar, f2, f10, f11);
            default:
                return super.g(aVar, f2, f10, f11);
        }
    }

    public PointF k(r1.a aVar, float f2, float f10, float f11) {
        Object obj;
        Object obj2 = aVar.f8478b;
        if (obj2 == null || (obj = aVar.f8479c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF = (PointF) obj2;
        PointF pointF2 = (PointF) obj;
        q8.b bVar = this.f6126e;
        if (bVar != null) {
            PointF pointF3 = (PointF) bVar.m(aVar.f8482g, aVar.f8483h.floatValue(), pointF, pointF2, f2, d(), this.d);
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

package d8;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class o extends e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f8518i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final PointF f8519j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f8520k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f8521l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.oplus.drs.core.rt.c f8522m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public com.oplus.drs.core.rt.c f8523n;

    public o(i iVar, i iVar2) {
        super(Collections.emptyList());
        this.f8518i = new PointF();
        this.f8519j = new PointF();
        this.f8520k = iVar;
        this.f8521l = iVar2;
        j(this.d);
    }

    @Override // d8.e
    public final Object f() {
        return l(0.0f);
    }

    @Override // d8.e
    public final /* bridge */ /* synthetic */ Object g(m8.b bVar, float f3) {
        return l(f3);
    }

    @Override // d8.e
    public final void j(float f3) {
        i iVar = this.f8520k;
        iVar.j(f3);
        i iVar2 = this.f8521l;
        iVar2.j(f3);
        this.f8518i.set(((Float) iVar.f()).floatValue(), ((Float) iVar2.f()).floatValue());
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f8494a;
            if (i9 >= arrayList.size()) {
                return;
            }
            ((a) arrayList.get(i9)).b();
            i9++;
        }
    }

    public final PointF l(float f3) {
        Float f10;
        i iVar;
        m8.b bVarB;
        i iVar2;
        m8.b bVarB2;
        Float f11 = null;
        if (this.f8522m == null || (bVarB2 = (iVar2 = this.f8520k).b()) == null) {
            f10 = null;
        } else {
            float fD = iVar2.d();
            Float f12 = bVarB2.f11549h;
            com.oplus.drs.core.rt.c cVar = this.f8522m;
            float f13 = bVarB2.f11548g;
            f10 = (Float) cVar.h(f13, f12 == null ? f13 : f12.floatValue(), (Float) bVarB2.f11545b, (Float) bVarB2.c, f3, f3, fD);
        }
        if (this.f8523n != null && (bVarB = (iVar = this.f8521l).b()) != null) {
            float fD2 = iVar.d();
            Float f14 = bVarB.f11549h;
            com.oplus.drs.core.rt.c cVar2 = this.f8523n;
            float f15 = bVarB.f11548g;
            f11 = (Float) cVar2.h(f15, f14 == null ? f15 : f14.floatValue(), (Float) bVarB.f11545b, (Float) bVarB.c, f3, f3, fD2);
        }
        PointF pointF = this.f8518i;
        PointF pointF2 = this.f8519j;
        if (f10 == null) {
            pointF2.set(pointF.x, 0.0f);
        } else {
            pointF2.set(f10.floatValue(), 0.0f);
        }
        if (f11 == null) {
            pointF2.set(pointF2.x, pointF.y);
        } else {
            pointF2.set(pointF2.x, f11.floatValue());
        }
        return pointF2;
    }
}

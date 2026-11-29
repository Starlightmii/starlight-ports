package l7;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class m extends c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f7030i;
    public final PointF j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g f7031k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final g f7032l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public q8.b f7033m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public q8.b f7034n;

    public m(g gVar, g gVar2) {
        super(Collections.EMPTY_LIST);
        this.f7030i = new PointF();
        this.j = new PointF();
        this.f7031k = gVar;
        this.f7032l = gVar2;
        j(this.d);
    }

    @Override // l7.c
    public final Object f() {
        return l(0.0f);
    }

    @Override // l7.c
    public final /* bridge */ /* synthetic */ Object g(v7.a aVar, float f2) {
        return l(f2);
    }

    @Override // l7.c
    public final void j(float f2) {
        g gVar = this.f7031k;
        gVar.j(f2);
        g gVar2 = this.f7032l;
        gVar2.j(f2);
        this.f7030i.set(((Float) gVar.f()).floatValue(), ((Float) gVar2.f()).floatValue());
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f7007a;
            if (i7 >= arrayList.size()) {
                return;
            }
            ((a) arrayList.get(i7)).b();
            i7++;
        }
    }

    public final PointF l(float f2) {
        float f10;
        Float f11;
        g gVar;
        v7.a aVarB;
        g gVar2;
        v7.a aVarB2;
        Float f12 = null;
        if (this.f7033m == null || (aVarB2 = (gVar2 = this.f7031k).b()) == null) {
            f10 = f2;
            f11 = null;
        } else {
            float fD = gVar2.d();
            Float f13 = aVarB2.f9863h;
            q8.b bVar = this.f7033m;
            float f14 = aVarB2.f9862g;
            f10 = f2;
            f11 = (Float) bVar.m(f14, f13 == null ? f14 : f13.floatValue(), (Float) aVarB2.f9858b, (Float) aVarB2.f9859c, f2, f2, fD);
        }
        if (this.f7034n != null && (aVarB = (gVar = this.f7032l).b()) != null) {
            float fD2 = gVar.d();
            Float f15 = aVarB.f9863h;
            q8.b bVar2 = this.f7034n;
            float f16 = aVarB.f9862g;
            f12 = (Float) bVar2.m(f16, f15 == null ? f16 : f15.floatValue(), (Float) aVarB.f9858b, (Float) aVarB.f9859c, f10, f10, fD2);
        }
        PointF pointF = this.f7030i;
        PointF pointF2 = this.j;
        if (f11 == null) {
            pointF2.set(pointF.x, 0.0f);
        } else {
            pointF2.set(f11.floatValue(), 0.0f);
        }
        if (f12 == null) {
            pointF2.set(pointF2.x, pointF.y);
            return pointF2;
        }
        pointF2.set(pointF2.x, f12.floatValue());
        return pointF2;
    }
}

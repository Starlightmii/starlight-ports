package h1;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class o extends d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f6151i;
    public final PointF j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h f6152k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h f6153l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public q8.b f6154m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public q8.b f6155n;

    public o(h hVar, h hVar2) {
        super(Collections.EMPTY_LIST);
        this.f6151i = new PointF();
        this.j = new PointF();
        this.f6152k = hVar;
        this.f6153l = hVar2;
        i(this.d);
    }

    @Override // h1.d
    public final Object e() {
        return k(0.0f);
    }

    @Override // h1.d
    public final /* bridge */ /* synthetic */ Object f(r1.a aVar, float f2) {
        return k(f2);
    }

    @Override // h1.d
    public final void i(float f2) {
        h hVar = this.f6152k;
        hVar.i(f2);
        h hVar2 = this.f6153l;
        hVar2.i(f2);
        this.f6151i.set(((Float) hVar.e()).floatValue(), ((Float) hVar2.e()).floatValue());
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f6123a;
            if (i7 >= arrayList.size()) {
                return;
            }
            ((a) arrayList.get(i7)).b();
            i7++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0036  */
    public final PointF k(float f2) {
        float f10;
        Float f11;
        Float f12 = null;
        if (this.f6154m != null) {
            h hVar = this.f6152k;
            r1.a aVarD = hVar.f6125c.d();
            if (aVarD != null) {
                float fC = hVar.c();
                Float f13 = aVarD.f8483h;
                q8.b bVar = this.f6154m;
                float f14 = aVarD.f8482g;
                f10 = f2;
                f11 = (Float) bVar.m(f14, f13 == null ? f14 : f13.floatValue(), (Float) aVarD.f8478b, (Float) aVarD.f8479c, f2, f2, fC);
            } else {
                f10 = f2;
                f11 = null;
            }
        } else {
            f10 = f2;
            f11 = null;
        }
        if (this.f6155n != null) {
            h hVar2 = this.f6153l;
            r1.a aVarD2 = hVar2.f6125c.d();
            if (aVarD2 != null) {
                float fC2 = hVar2.c();
                Float f15 = aVarD2.f8483h;
                q8.b bVar2 = this.f6155n;
                float f16 = aVarD2.f8482g;
                f12 = (Float) bVar2.m(f16, f15 == null ? f16 : f15.floatValue(), (Float) aVarD2.f8478b, (Float) aVarD2.f8479c, f10, f10, fC2);
            }
        }
        PointF pointF = this.f6151i;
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

package c8;

import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.oplus.anim.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class q implements d8.a, k, n {
    public final String c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.oplus.anim.i f2851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d8.e f2852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d8.e f2853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d8.i f2854h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2857k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f2849a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f2850b = new RectF();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j8.c f2855i = new j8.c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d8.e f2856j = null;

    public q(com.oplus.anim.i iVar, i8.c cVar, h8.i iVar2) {
        this.c = (String) iVar2.f9544b;
        this.d = iVar2.d;
        this.f2851e = iVar;
        d8.e eVarC = iVar2.f9545e.c();
        this.f2852f = eVarC;
        d8.e eVarC2 = ((g8.a) iVar2.f9546f).c();
        this.f2853g = eVarC2;
        d8.e eVarC3 = iVar2.c.c();
        this.f2854h = (d8.i) eVarC3;
        cVar.d(eVarC);
        cVar.d(eVarC2);
        cVar.d(eVarC3);
        eVarC.a(this);
        eVarC2.a(this);
        eVarC3.a(this);
    }

    @Override // d8.a
    public final void b() {
        this.f2857k = false;
        this.f2851e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0034 A[SYNTHETIC] */
    @Override // c8.c
    public final void c(List list, List list2) {
        int i9 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i9 >= arrayList.size()) {
                return;
            }
            c cVar = (c) arrayList.get(i9);
            if (cVar instanceof v) {
                v vVar = (v) cVar;
                if (vVar.c == ShapeTrimPath$Type.SIMULTANEOUSLY) {
                    ((ArrayList) this.f2855i.f10402a).add(vVar);
                    vVar.d(this);
                } else if (cVar instanceof s) {
                    this.f2856j = ((s) cVar).f2867b;
                }
            } else if (cVar instanceof s) {
                this.f2856j = ((s) cVar).f2867b;
            }
            i9++;
        }
    }

    @Override // c8.n
    public final Path f() {
        d8.e eVar;
        boolean z10 = this.f2857k;
        Path path = this.f2849a;
        if (z10) {
            return path;
        }
        path.reset();
        if (this.d) {
            this.f2857k = true;
            return path;
        }
        PointF pointF = (PointF) this.f2853g.f();
        float f3 = pointF.x / 2.0f;
        float f10 = pointF.y / 2.0f;
        d8.i iVar = this.f2854h;
        float fL = iVar == null ? 0.0f : iVar.l();
        if (fL == 0.0f && (eVar = this.f2856j) != null) {
            fL = Math.min(((Float) eVar.f()).floatValue(), Math.min(f3, f10));
        }
        float fMin = Math.min(f3, f10);
        if (fL > fMin) {
            fL = fMin;
        }
        PointF pointF2 = (PointF) this.f2852f.f();
        path.moveTo(pointF2.x + f3, (pointF2.y - f10) + fL);
        path.lineTo(pointF2.x + f3, (pointF2.y + f10) - fL);
        RectF rectF = this.f2850b;
        if (fL > 0.0f) {
            float f11 = pointF2.x + f3;
            float f12 = fL * 2.0f;
            float f13 = pointF2.y + f10;
            rectF.set(f11 - f12, f13 - f12, f11, f13);
            path.arcTo(rectF, 0.0f, 90.0f, false);
        }
        path.lineTo((pointF2.x - f3) + fL, pointF2.y + f10);
        if (fL > 0.0f) {
            float f14 = pointF2.x - f3;
            float f15 = pointF2.y + f10;
            float f16 = fL * 2.0f;
            rectF.set(f14, f15 - f16, f16 + f14, f15);
            path.arcTo(rectF, 90.0f, 90.0f, false);
        }
        path.lineTo(pointF2.x - f3, (pointF2.y - f10) + fL);
        if (fL > 0.0f) {
            float f17 = pointF2.x - f3;
            float f18 = pointF2.y - f10;
            float f19 = fL * 2.0f;
            rectF.set(f17, f18, f17 + f19, f19 + f18);
            path.arcTo(rectF, 180.0f, 90.0f, false);
        }
        path.lineTo((pointF2.x + f3) - fL, pointF2.y - f10);
        if (fL > 0.0f) {
            float f20 = pointF2.x + f3;
            float f21 = fL * 2.0f;
            float f22 = pointF2.y - f10;
            rectF.set(f20 - f21, f22, f20, f21 + f22);
            path.arcTo(rectF, 270.0f, 90.0f, false);
        }
        path.close();
        this.f2855i.c(path);
        this.f2857k = true;
        return path;
    }

    @Override // f8.g
    public final void g(ColorFilter colorFilter, com.oplus.drs.core.rt.c cVar) {
        if (colorFilter == com.oplus.anim.k.f7286g) {
            this.f2853g.k(cVar);
        } else if (colorFilter == com.oplus.anim.k.f7288i) {
            this.f2852f.k(cVar);
        } else if (colorFilter == com.oplus.anim.k.f7287h) {
            this.f2854h.k(cVar);
        }
    }

    @Override // c8.c
    public final String getName() {
        return this.c;
    }

    @Override // f8.g
    public final void h(f8.f fVar, int i9, ArrayList arrayList, f8.f fVar2) {
        l8.e.e(fVar, i9, arrayList, fVar2, this);
    }
}

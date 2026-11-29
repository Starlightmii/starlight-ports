package c8;

import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.PointF;
import com.oplus.anim.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f implements n, d8.a, k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2788b;
    public final com.oplus.anim.i c;
    public final d8.j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d8.e f2789e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h8.a f2790f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2792h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f2787a = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j8.c f2791g = new j8.c();

    public f(com.oplus.anim.i iVar, i8.c cVar, h8.a aVar) {
        this.f2788b = aVar.f9508a;
        this.c = iVar;
        d8.e eVarC = aVar.c.c();
        this.d = (d8.j) eVarC;
        d8.e eVarC2 = aVar.f9509b.c();
        this.f2789e = eVarC2;
        this.f2790f = aVar;
        cVar.d(eVarC);
        cVar.d(eVarC2);
        eVarC.a(this);
        eVarC2.a(this);
    }

    @Override // d8.a
    public final void b() {
        this.f2792h = false;
        this.c.invalidateSelf();
    }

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
                    ((ArrayList) this.f2791g.f10402a).add(vVar);
                    vVar.d(this);
                }
            }
            i9++;
        }
    }

    @Override // c8.n
    public final Path f() {
        boolean z10 = this.f2792h;
        Path path = this.f2787a;
        if (z10) {
            return path;
        }
        path.reset();
        h8.a aVar = this.f2790f;
        if (aVar.f9510e) {
            this.f2792h = true;
            return path;
        }
        PointF pointF = (PointF) this.d.f();
        float f3 = pointF.x / 2.0f;
        float f10 = pointF.y / 2.0f;
        float f11 = f3 * 0.55228f;
        float f12 = f10 * 0.55228f;
        path.reset();
        if (aVar.d) {
            float f13 = -f10;
            path.moveTo(0.0f, f13);
            float f14 = 0.0f - f11;
            float f15 = -f3;
            float f16 = 0.0f - f12;
            path.cubicTo(f14, f13, f15, f16, f15, 0.0f);
            float f17 = f12 + 0.0f;
            path.cubicTo(f15, f17, f14, f10, 0.0f, f10);
            float f18 = f11 + 0.0f;
            path.cubicTo(f18, f10, f3, f17, f3, 0.0f);
            path.cubicTo(f3, f16, f18, f13, 0.0f, f13);
        } else {
            float f19 = -f10;
            path.moveTo(0.0f, f19);
            float f20 = f11 + 0.0f;
            float f21 = 0.0f - f12;
            path.cubicTo(f20, f19, f3, f21, f3, 0.0f);
            float f22 = f12 + 0.0f;
            path.cubicTo(f3, f22, f20, f10, 0.0f, f10);
            float f23 = 0.0f - f11;
            float f24 = -f3;
            path.cubicTo(f23, f10, f24, f22, f24, 0.0f);
            path.cubicTo(f24, f21, f23, f19, 0.0f, f19);
        }
        PointF pointF2 = (PointF) this.f2789e.f();
        path.offset(pointF2.x, pointF2.y);
        path.close();
        this.f2791g.c(path);
        this.f2792h = true;
        return path;
    }

    @Override // f8.g
    public final void g(ColorFilter colorFilter, com.oplus.drs.core.rt.c cVar) {
        if (colorFilter == com.oplus.anim.k.f7285f) {
            this.d.k(cVar);
        } else if (colorFilter == com.oplus.anim.k.f7288i) {
            this.f2789e.k(cVar);
        }
    }

    @Override // c8.c
    public final String getName() {
        return this.f2788b;
    }

    @Override // f8.g
    public final void h(f8.f fVar, int i9, ArrayList arrayList, f8.f fVar2) {
        l8.e.e(fVar, i9, arrayList, fVar2, this);
    }
}

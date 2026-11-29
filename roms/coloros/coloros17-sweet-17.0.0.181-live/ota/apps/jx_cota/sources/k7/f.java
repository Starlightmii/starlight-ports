package k7;

import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f implements m, l7.a, k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.oplus.anim.i f6634c;
    public final l7.h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l7.c f6635e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p7.a f6636f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6638h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f6632a = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.coui.appcompat.progressbar.q f6637g = new com.coui.appcompat.progressbar.q(11);

    public f(com.oplus.anim.i iVar, q7.b bVar, p7.a aVar) {
        this.f6633b = aVar.f8218a;
        this.f6634c = iVar;
        l7.c cVarA = aVar.f8220c.a();
        this.d = (l7.h) cVarA;
        l7.c cVarA2 = aVar.f8219b.a();
        this.f6635e = cVarA2;
        this.f6636f = aVar;
        bVar.d(cVarA);
        bVar.d(cVarA2);
        cVarA.a(this);
        cVarA2.a(this);
    }

    @Override // l7.a
    public final void b() {
        this.f6638h = false;
        this.f6634c.invalidateSelf();
    }

    @Override // k7.c
    public final void c(List list, List list2) {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i7 >= arrayList.size()) {
                return;
            }
            c cVar = (c) arrayList.get(i7);
            if (cVar instanceof t) {
                t tVar = (t) cVar;
                if (tVar.f6727c == 1) {
                    ((ArrayList) this.f6637g.f3684b).add(tVar);
                    tVar.d(this);
                }
            }
            i7++;
        }
    }

    @Override // k7.m
    public final Path f() {
        boolean z10 = this.f6638h;
        Path path = this.f6632a;
        if (z10) {
            return path;
        }
        path.reset();
        p7.a aVar = this.f6636f;
        if (aVar.f8221e) {
            this.f6638h = true;
            return path;
        }
        PointF pointF = (PointF) this.d.f();
        float f2 = pointF.x / 2.0f;
        float f10 = pointF.y / 2.0f;
        float f11 = f2 * 0.55228f;
        float f12 = f10 * 0.55228f;
        path.reset();
        if (aVar.d) {
            float f13 = -f10;
            path.moveTo(0.0f, f13);
            float f14 = 0.0f - f11;
            float f15 = -f2;
            float f16 = 0.0f - f12;
            path.cubicTo(f14, f13, f15, f16, f15, 0.0f);
            float f17 = f12 + 0.0f;
            path.cubicTo(f15, f17, f14, f10, 0.0f, f10);
            float f18 = f11 + 0.0f;
            path.cubicTo(f18, f10, f2, f17, f2, 0.0f);
            path.cubicTo(f2, f16, f18, f13, 0.0f, f13);
        } else {
            float f19 = -f10;
            path.moveTo(0.0f, f19);
            float f20 = f11 + 0.0f;
            float f21 = 0.0f - f12;
            path.cubicTo(f20, f19, f2, f21, f2, 0.0f);
            float f22 = f12 + 0.0f;
            path.cubicTo(f2, f22, f20, f10, 0.0f, f10);
            float f23 = 0.0f - f11;
            float f24 = -f2;
            path.cubicTo(f23, f10, f24, f22, f24, 0.0f);
            path.cubicTo(f24, f21, f23, f19, 0.0f, f19);
        }
        PointF pointF2 = (PointF) this.f6635e.f();
        path.offset(pointF2.x, pointF2.y);
        path.close();
        this.f6637g.g(path);
        this.f6638h = true;
        return path;
    }

    @Override // n7.g
    public final void g(n7.f fVar, int i7, ArrayList arrayList, n7.f fVar2) {
        u7.e.e(fVar, i7, arrayList, fVar2, this);
    }

    @Override // k7.c
    public final String getName() {
        return this.f6633b;
    }

    @Override // n7.g
    public final void h(ColorFilter colorFilter, q8.b bVar) {
        if (colorFilter == com.oplus.anim.k.f5189f) {
            this.d.k(bVar);
        } else if (colorFilter == com.oplus.anim.k.f5192i) {
            this.f6635e.k(bVar);
        }
    }
}

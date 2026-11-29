package g1;

import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.a0;
import com.airbnb.lottie.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g implements n, h1.a, l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f5885c;
    public final h1.i d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h1.d f5886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l1.a f5887f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5889h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f5883a = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f5888g = new c(0);

    public g(x xVar, m1.b bVar, l1.a aVar) {
        this.f5884b = aVar.f6876a;
        this.f5885c = xVar;
        h1.d dVarA = aVar.f6878c.a();
        this.d = (h1.i) dVarA;
        h1.d dVarA2 = aVar.f6877b.a();
        this.f5886e = dVarA2;
        this.f5887f = aVar;
        bVar.d(dVarA);
        bVar.d(dVarA2);
        dVarA.a(this);
        dVarA2.a(this);
    }

    @Override // h1.a
    public final void b() {
        this.f5889h = false;
        this.f5885c.invalidateSelf();
    }

    @Override // g1.d
    public final void c(List list, List list2) {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i7 >= arrayList.size()) {
                return;
            }
            d dVar = (d) arrayList.get(i7);
            if (dVar instanceof u) {
                u uVar = (u) dVar;
                if (uVar.f5982c == 1) {
                    this.f5888g.f5873a.add(uVar);
                    uVar.d(this);
                }
            }
            i7++;
        }
    }

    @Override // g1.n
    public final Path f() {
        boolean z10 = this.f5889h;
        Path path = this.f5883a;
        if (z10) {
            return path;
        }
        path.reset();
        l1.a aVar = this.f5887f;
        if (aVar.f6879e) {
            this.f5889h = true;
            return path;
        }
        PointF pointF = (PointF) this.d.e();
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
        PointF pointF2 = (PointF) this.f5886e.e();
        path.offset(pointF2.x, pointF2.y);
        path.close();
        this.f5888g.d(path);
        this.f5889h = true;
        return path;
    }

    @Override // j1.f
    public final void g(ColorFilter colorFilter, q8.b bVar) {
        if (colorFilter == a0.f2766f) {
            this.d.j(bVar);
        } else if (colorFilter == a0.f2769i) {
            this.f5886e.j(bVar);
        }
    }

    @Override // g1.d
    public final String getName() {
        return this.f5884b;
    }

    @Override // j1.f
    public final void h(j1.e eVar, int i7, ArrayList arrayList, j1.e eVar2) {
        q1.f.f(eVar, i7, arrayList, eVar2, this);
    }
}

package i6;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f9861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f9862b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f9865g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f9866h = new ArrayList();

    public v() {
        e(0.0f, 0.0f, 270.0f, 0.0f);
    }

    public final void a(float f3, float f10, float f11, float f12, float f13, float f14) {
        r rVar = new r(f3, f10, f11, f12);
        rVar.f9856f = f13;
        rVar.f9857g = f14;
        this.f9865g.add(rVar);
        p pVar = new p(rVar);
        float f15 = f13 + f14;
        boolean z10 = f14 < 0.0f;
        if (z10) {
            f13 = (f13 + 180.0f) % 360.0f;
        }
        float f16 = z10 ? (180.0f + f15) % 360.0f : f15;
        b(f13);
        this.f9866h.add(pVar);
        this.f9863e = f16;
        double d = f15;
        this.c = (((f11 - f3) / 2.0f) * ((float) Math.cos(Math.toRadians(d)))) + ((f3 + f11) * 0.5f);
        this.d = (((f12 - f10) / 2.0f) * ((float) Math.sin(Math.toRadians(d)))) + ((f10 + f12) * 0.5f);
    }

    public final void b(float f3) {
        float f10 = this.f9863e;
        if (f10 == f3) {
            return;
        }
        float f11 = ((f3 - f10) + 360.0f) % 360.0f;
        if (f11 > 180.0f) {
            return;
        }
        float f12 = this.c;
        float f13 = this.d;
        r rVar = new r(f12, f13, f12, f13);
        rVar.f9856f = this.f9863e;
        rVar.f9857g = f11;
        this.f9866h.add(new p(rVar));
        this.f9863e = f3;
    }

    public final void c(Matrix matrix, Path path) {
        ArrayList arrayList = this.f9865g;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((t) arrayList.get(i9)).a(matrix, path);
        }
    }

    public final void d(float f3, float f10) {
        s sVar = new s();
        sVar.f9858b = f3;
        sVar.c = f10;
        this.f9865g.add(sVar);
        q qVar = new q(sVar, this.c, this.d);
        float fB = qVar.b() + 270.0f;
        float fB2 = qVar.b() + 270.0f;
        b(fB);
        this.f9866h.add(qVar);
        this.f9863e = fB2;
        this.c = f3;
        this.d = f10;
    }

    public final void e(float f3, float f10, float f11, float f12) {
        this.f9861a = f3;
        this.f9862b = f10;
        this.c = f3;
        this.d = f10;
        this.f9863e = f11;
        this.f9864f = (f11 + f12) % 360.0f;
        this.f9865g.clear();
        this.f9866h.clear();
    }
}

package w6;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f10135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f10136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10137c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f10139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f10140g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f10141h = new ArrayList();

    public w() {
        e(0.0f, 0.0f, 270.0f, 0.0f);
    }

    public final void a(float f2, float f10, float f11, float f12, float f13, float f14) {
        s sVar = new s(f2, f10, f11, f12);
        sVar.f10129f = f13;
        sVar.f10130g = f14;
        this.f10140g.add(sVar);
        q qVar = new q(sVar);
        float f15 = f13 + f14;
        boolean z10 = f14 < 0.0f;
        if (z10) {
            f13 = (f13 + 180.0f) % 360.0f;
        }
        float f16 = z10 ? (180.0f + f15) % 360.0f : f15;
        b(f13);
        this.f10141h.add(qVar);
        this.f10138e = f16;
        double d = f15;
        this.f10137c = (((f11 - f2) / 2.0f) * ((float) Math.cos(Math.toRadians(d)))) + ((f2 + f11) * 0.5f);
        this.d = (((f12 - f10) / 2.0f) * ((float) Math.sin(Math.toRadians(d)))) + ((f10 + f12) * 0.5f);
    }

    public final void b(float f2) {
        float f10 = this.f10138e;
        if (f10 == f2) {
            return;
        }
        float f11 = ((f2 - f10) + 360.0f) % 360.0f;
        if (f11 > 180.0f) {
            return;
        }
        float f12 = this.f10137c;
        float f13 = this.d;
        s sVar = new s(f12, f13, f12, f13);
        sVar.f10129f = this.f10138e;
        sVar.f10130g = f11;
        this.f10141h.add(new q(sVar));
        this.f10138e = f2;
    }

    public final void c(Matrix matrix, Path path) {
        ArrayList arrayList = this.f10140g;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((u) arrayList.get(i7)).a(matrix, path);
        }
    }

    public final void d(float f2, float f10) {
        t tVar = new t();
        tVar.f10131b = f2;
        tVar.f10132c = f10;
        this.f10140g.add(tVar);
        r rVar = new r(tVar, this.f10137c, this.d);
        float fB = rVar.b() + 270.0f;
        float fB2 = rVar.b() + 270.0f;
        b(fB);
        this.f10141h.add(rVar);
        this.f10138e = fB2;
        this.f10137c = f2;
        this.d = f10;
    }

    public final void e(float f2, float f10, float f11, float f12) {
        this.f10135a = f2;
        this.f10136b = f10;
        this.f10137c = f2;
        this.d = f10;
        this.f10138e = f11;
        this.f10139f = (f11 + f12) % 360.0f;
        this.f10140g.clear();
        this.f10141h.clear();
    }
}

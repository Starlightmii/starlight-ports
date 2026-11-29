package w3;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import b4.o;
import b4.p;
import b4.v;
import java.util.ArrayList;
import ka.i;
import y3.h;

/* JADX INFO: loaded from: classes.dex */
public final class b extends p {
    public float A;
    public boolean B;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final o f9992o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final z3.a f9993p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final z3.c f9994q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final z3.c f9995r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final z3.a f9996s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f9997t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f9998u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f9999v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f10000w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f10001x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f10002y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f10003z;

    public b(Context context) {
        super(context);
        this.f9997t = 1;
        this.f10000w = true;
        this.f10001x = false;
        this.f10002y = true;
        this.f10003z = 0.5f;
        this.A = 0.5f;
        this.B = false;
        o oVar = new o();
        oVar.f2586a = 0.0f;
        oVar.f2587b = 0.0f;
        oVar.f2588c = 1.0f;
        oVar.d = 1.0f;
        oVar.f2589e = 1.0f;
        oVar.f2590f = false;
        oVar.f2591g = 0;
        oVar.f2592h = 0;
        this.f9992o = oVar;
        oVar.f2593i = this.f2597k;
        z3.a aVar = new z3.a(1);
        aVar.f11043f = 1.0f;
        this.f9993p = aVar;
        z3.c cVar = new z3.c(0);
        cVar.f11051f = 0.0f;
        cVar.f11052g = 0.0f;
        this.f9994q = cVar;
        z3.c cVar2 = new z3.c(1);
        cVar2.f11051f = 0.0f;
        cVar2.f11052g = 0.0f;
        this.f9995r = cVar2;
        z3.a aVar2 = new z3.a(0);
        aVar2.f11043f = 1.0f;
        this.f9996s = aVar2;
        b(aVar);
        b(cVar);
        b(cVar2);
        b(aVar2);
    }

    @Override // b4.p, y3.c
    public final void c() {
        o oVar = this.f9992o;
        oVar.d();
        ArrayList arrayList = this.f10751a;
        int size = arrayList.size();
        int i7 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            b4.f fVar = (b4.f) obj;
            if (fVar != null && !(fVar instanceof c)) {
                fVar.c(oVar);
            }
        }
        if (!this.B) {
            float f2 = this.f9993p.f11043f;
            float f10 = (0.5f - this.f10003z) * this.f9998u;
            float f11 = 1.0f - f2;
            float f12 = (0.5f - this.A) * this.f9999v * f11;
            oVar.c(f10 * f11, 1);
            oVar.c(f12, 2);
        }
        ArrayList arrayList2 = this.f10752b;
        int size2 = arrayList2.size();
        while (i7 < size2) {
            Object obj2 = arrayList2.get(i7);
            i7++;
            y3.b bVar = (y3.b) obj2;
            if (bVar != null) {
                bVar.a(oVar);
            }
        }
    }

    public final void s() {
        ArrayList arrayList = this.f10751a;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            b4.f fVar = (b4.f) obj;
            if (fVar != null) {
                fVar.cancel();
            }
        }
        t();
    }

    public final void t() {
        this.f9993p.cancel();
        this.f9994q.cancel();
        this.f9995r.cancel();
        this.f9996s.cancel();
        this.f9997t = 1;
    }

    public final pa.d u() {
        float f2;
        int i7 = 0;
        int i10 = -1;
        int i11 = 1;
        try {
            f2 = Resources.getSystem().getDisplayMetrics().density;
        } catch (Exception unused) {
            f2 = 2.0f;
        }
        int i12 = this.f9998u;
        int i13 = 120;
        int i14 = (i12 <= 0 || f2 <= 0.0f) ? 120 : (int) (i12 / f2);
        int i15 = this.f9999v;
        if (i15 > 0 && f2 > 0.0f) {
            i13 = (int) (i15 / f2);
        }
        if (pa.d.j == -1) {
            try {
                String str = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "persist.sys.oplus.anim_level");
                if (!TextUtils.isEmpty(str)) {
                    i.b(str);
                    int length = str.length() - 1;
                    int i16 = 0;
                    boolean z10 = false;
                    while (i16 <= length) {
                        boolean z11 = i.f(str.charAt(!z10 ? i16 : length), 32) <= 0;
                        if (z10) {
                            if (!z11) {
                                break;
                            }
                            length--;
                        } else if (z11) {
                            i16++;
                        } else {
                            z10 = true;
                        }
                    }
                    i10 = Integer.parseInt(str.subSequence(i16, length + 1).toString());
                }
            } catch (Exception e10) {
                Log.e("AnimationLevel", "getAnimLevelVersion e: " + e10);
                i10 = Integer.MIN_VALUE;
            }
            pa.d.j = i10;
        }
        int i17 = pa.d.j;
        return (1 > i17 || i17 >= 3) ? new a4.c(i14, i13, i7, this.f10001x) : new a4.c(i14, i13, i11, this.f10001x);
    }

    public final boolean v() {
        ArrayList arrayList = this.f10751a;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            b4.f fVar = (b4.f) obj;
            if (fVar != null && !fVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final void w(boolean z10) {
        ArrayList arrayList = this.f10751a;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            b4.f fVar = (b4.f) obj;
            if (fVar instanceof b4.i) {
                fVar.e(z10);
            }
        }
    }

    public final void x(float f2, float f10, float f11, float f12) {
        this.f10003z = f11 > 0.0f ? Math.max(0.0f, Math.min(1.0f, f2 / f11)) : 0.5f;
        this.A = f12 > 0.0f ? Math.max(0.0f, Math.min(1.0f, f10 / f12)) : 0.5f;
    }

    public final void y() {
        a4.b bVarF = u().f();
        int i7 = this.f9997t;
        if (i7 == 2 || i7 == 3) {
            t();
        }
        this.f9997t = 3;
        a9.a aVar = new a9.a(21, this);
        float fB = bVarF.b();
        float fC = bVarF.c();
        z3.a aVar2 = this.f9993p;
        aVar2.cancel();
        aVar2.f11049c = true;
        aVar2.k();
        float fMax = Math.max(0.0f, Math.min(aVar2.f11043f * 10000.0f, 10000.0f));
        y3.i iVar = aVar2.f11045h;
        double d = 0.0f;
        iVar.f10787i = d;
        iVar.a(fB);
        aVar2.f11045h.b(fC);
        aVar2.f11046i.j(fMax);
        h hVar = aVar2.f11046i;
        aVar2.f11048b = hVar;
        aVar2.i(hVar);
        aVar2.f11046i.k(0.0f);
        aVar2.d = null;
        if (!this.f10000w) {
            float f2 = (this.f9998u / 2.0f) * (this.f10002y ? 1 : -1);
            z3.c cVar = this.f9994q;
            cVar.f11052g = f2;
            float fD = bVarF.d();
            float fE = bVarF.e();
            cVar.cancel();
            cVar.f11049c = true;
            cVar.j();
            float f10 = cVar.f11052g;
            float fMax2 = f10 != 0.0f ? Math.max(0.0f, Math.min(((cVar.f11051f + f10) / f10) * 10000.0f, 10000.0f)) : 10000.0f;
            y3.i iVar2 = cVar.f11054i;
            iVar2.f10787i = d;
            iVar2.a(fD);
            cVar.f11054i.b(fE);
            cVar.j.j(fMax2);
            h hVar2 = cVar.j;
            cVar.f11048b = hVar2;
            cVar.i(hVar2);
            cVar.j.k(0.0f);
            cVar.d = null;
        }
        float f11 = (this.f9999v / 2.0f) * (this.f10001x ? -1 : 1);
        z3.c cVar2 = this.f9995r;
        cVar2.f11052g = f11;
        float f12 = bVarF.f();
        float fG = bVarF.g();
        cVar2.cancel();
        cVar2.f11049c = true;
        cVar2.k();
        float f13 = cVar2.f11052g;
        float fMax3 = f13 != 0.0f ? Math.max(0.0f, Math.min(((cVar2.f11051f + f13) / f13) * 10000.0f, 10000.0f)) : 10000.0f;
        y3.i iVar3 = cVar2.f11054i;
        iVar3.f10787i = d;
        iVar3.a(f12);
        cVar2.f11054i.b(fG);
        cVar2.j.j(fMax3);
        h hVar3 = cVar2.j;
        cVar2.f11048b = hVar3;
        cVar2.i(hVar3);
        cVar2.j.k(0.0f);
        cVar2.d = null;
        float fA = bVarF.a();
        z3.a aVar3 = this.f9996s;
        aVar3.cancel();
        aVar3.f11049c = true;
        aVar3.j();
        float fMax4 = Math.max(0.0f, Math.min(aVar3.f11043f * 10000.0f, 10000.0f));
        y3.i iVar4 = aVar3.f11045h;
        iVar4.f10787i = d;
        iVar4.a(0.0f);
        aVar3.f11045h.b(fA);
        aVar3.f11046i.j(fMax4);
        h hVar4 = aVar3.f11046i;
        aVar3.f11048b = hVar4;
        aVar3.i(hVar4);
        aVar3.f11046i.k(0.0f);
        aVar3.d = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0165  */
    public final void z() {
        float f2;
        float fMax;
        float fMax2;
        a4.b bVarM = u().m();
        int i7 = this.f9997t;
        if (i7 == 2 || i7 == 3) {
            t();
        }
        this.f9997t = 2;
        z3.a aVar = this.f9996s;
        z3.a aVar2 = this.f9993p;
        z3.c cVar = this.f9994q;
        z3.c cVar2 = this.f9995r;
        if (i7 == 1) {
            aVar2.f11043f = 0.0f;
            aVar.f11043f = 0.0f;
            cVar.f11051f = 0.0f;
            cVar2.f11051f = 0.0f;
        }
        cVar.f11052g = (this.f9998u / 2.0f) * (this.f10002y ? 1 : -1);
        cVar2.f11052g = (this.f9999v / 2.0f) * (this.f10001x ? -1 : 1);
        c();
        final int i10 = this.f10000w ? 3 : 4;
        final int[] iArr = {0};
        v vVar = new v() { // from class: w3.a
            @Override // b4.v
            public final void g(b4.f fVar, boolean z10, float f10, float f11) {
                b bVar = this.f9989a;
                int[] iArr2 = iArr;
                int i11 = i10;
                synchronized (bVar) {
                    try {
                        int i12 = iArr2[0] + 1;
                        iArr2[0] = i12;
                        if (i12 >= i11 && bVar.f9997t == 2) {
                            bVar.f9997t = 1;
                            v vVar2 = bVar.d;
                            if (vVar2 != null) {
                                vVar2.g(fVar, z10, f10, f11);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
        float fB = bVarM.b();
        float fC = bVarM.c();
        aVar2.cancel();
        aVar2.f11049c = true;
        aVar2.k();
        float fMax3 = Math.max(0.0f, Math.min(aVar2.f11043f * 10000.0f, 10000.0f));
        y3.i iVar = aVar2.f11045h;
        double d = 10000.0f;
        iVar.f10787i = d;
        iVar.a(fB);
        aVar2.f11045h.b(fC);
        aVar2.f11046i.j(fMax3);
        h hVar = aVar2.f11046i;
        aVar2.f11048b = hVar;
        aVar2.i(hVar);
        aVar2.f11046i.k(10000.0f);
        aVar2.d = vVar;
        if (this.f10000w) {
            f2 = 1.0f;
        } else {
            cVar.f11052g = (this.f9998u / 2.0f) * (this.f10002y ? 1 : -1);
            float fD = bVarM.d();
            float fE = bVarM.e();
            cVar.cancel();
            cVar.f11049c = true;
            cVar.j();
            float f10 = cVar.f11052g;
            if (f10 != 0.0f) {
                f2 = 1.0f;
                fMax2 = Math.abs(cVar.f11051f) <= Math.abs(f10) * 0.1f ? 0.0f : Math.max(0.0f, Math.min(((cVar.f11051f / cVar.f11052g) + 1.0f) * 10000.0f, 10000.0f));
            } else {
                f2 = 1.0f;
                fMax2 = 0.0f;
            }
            y3.i iVar2 = cVar.f11054i;
            iVar2.f10787i = d;
            iVar2.a(fD);
            cVar.f11054i.b(fE);
            cVar.j.j(fMax2);
            h hVar2 = cVar.j;
            cVar.f11048b = hVar2;
            cVar.i(hVar2);
            cVar.j.k(10000.0f);
            cVar.d = vVar;
        }
        cVar2.f11052g = (this.f9999v / 2.0f) * (this.f10001x ? -1 : 1);
        float f11 = bVarM.f();
        float fG = bVarM.g();
        cVar2.cancel();
        cVar2.f11049c = true;
        cVar2.k();
        float f12 = cVar2.f11052g;
        if (f12 != 0.0f) {
            if (Math.abs(cVar2.f11051f) <= Math.abs(f12) * 0.1f) {
                fMax = 0.0f;
            } else {
                fMax = Math.max(0.0f, Math.min(((cVar2.f11051f / cVar2.f11052g) + f2) * 10000.0f, 10000.0f));
            }
        } else {
            fMax = 0.0f;
        }
        y3.i iVar3 = cVar2.f11054i;
        iVar3.f10787i = d;
        iVar3.a(f11);
        cVar2.f11054i.b(fG);
        cVar2.j.j(fMax);
        h hVar3 = cVar2.j;
        cVar2.f11048b = hVar3;
        cVar2.i(hVar3);
        cVar2.j.k(10000.0f);
        cVar2.d = vVar;
        float fA = bVarM.a();
        aVar.cancel();
        aVar.f11049c = true;
        aVar.j();
        float fMax4 = Math.max(0.0f, Math.min(aVar.f11043f * 10000.0f, 10000.0f));
        y3.i iVar4 = aVar.f11045h;
        iVar4.f10787i = d;
        iVar4.a(0.0f);
        aVar.f11045h.b(fA);
        aVar.f11046i.j(fMax4);
        h hVar4 = aVar.f11046i;
        aVar.f11048b = hVar4;
        aVar.i(hVar4);
        aVar.f11046i.k(10000.0f);
        aVar.d = vVar;
    }
}

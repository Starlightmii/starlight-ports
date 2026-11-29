package com.oplus.systemui.plugins.r8;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.coui.appcompat.seekbar.IntentSeekBarSize;
import com.coui.appcompat.seekbar.effect.ConicLightEffectRenderer$ConicLightMode;
import com.coui.appcompat.seekbar.effect.DrawPhase;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.m7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0366m7 implements InterfaceC0176fc {
    public float A;
    public float B;
    public float C;
    public float D;
    public C0086c5 E;
    public C0086c5 F;
    public final com.coui.appcompat.seekbar.a a;
    public Wg b;
    public ConicLightEffectRenderer$ConicLightMode c;
    public IntentSeekBarSize d;
    public int e;
    public boolean f;
    public final float g;
    public final float h;
    public final float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public float w;
    public float x;
    public float y;
    public float z;

    public C0366m7(com.coui.appcompat.seekbar.a hostView) {
        Intrinsics.checkNotNullParameter(hostView, "hostView");
        this.a = hostView;
        this.c = ConicLightEffectRenderer$ConicLightMode.b;
        this.d = IntentSeekBarSize.c;
        this.e = -493674;
        this.g = 450.0f;
        this.h = 300.0f;
        this.i = 0.2f;
        this.j = 0.1f;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0176fc
    public final DrawPhase a() {
        return DrawPhase.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.systemui.plugins.r8.InterfaceC0176fc
    public final void b(Canvas canvas, C0241hl state) {
        Wg wg;
        char c;
        Pair pair;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(state, "state");
        if ((this.c != ConicLightEffectRenderer$ConicLightMode.b || this.f) && (wg = this.b) != null) {
            C0667x1 c0667x1 = (C0667x1) wg.c;
            ((C0394n7) c0667x1.c).getClass();
            com.coui.appcompat.seekbar.core.b bVar = state.U;
            if (bVar == null) {
                return;
            }
            float seekBarLength = bVar.getSeekBarLength();
            float f = 0.0f;
            if (seekBarLength <= 0.0f) {
                return;
            }
            float f2 = state.F;
            float progressStart = bVar.getProgressStart();
            canvas.save();
            float f3 = this.h;
            float f4 = this.g;
            canvas.translate(progressStart - f3, f2 - (f4 / 2.0f));
            InterfaceC0371mc interfaceC0371mc = bVar.d;
            if (interfaceC0371mc != null) {
                ((C0730z8) interfaceC0371mc).e(bVar.k, bVar.g);
            }
            float fD = seekBarLength > 0.0f ? (state.G - progressStart) / seekBarLength : AbstractC0594uc.d(state.o, 0.0f, 1.0f);
            float f5 = bVar.getLayoutDirection() == 1 ? 1.0f : 0.0f;
            C0394n7 c0394n7 = (C0394n7) c0667x1.c;
            c0394n7.C = f5;
            c0394n7.D = true;
            float f6 = this.j;
            float f7 = this.k;
            float f8 = this.i;
            if (fD > f8) {
                pair = new Pair(Float.valueOf(f6), Float.valueOf(f7));
                c = 0;
            } else {
                float fD2 = AbstractC0594uc.d(fD / (f8 + 0.01f), 0.0f, 1.0f);
                float fD3 = 0.5f;
                c = 0;
                for (int i = 0; i < 8; i++) {
                    float fMax = fD3 - (((((((((-2.0f) * fD3) + 3.0f) * fD3) + f) * fD3) + f) - fD2) / Math.max(Math.abs(((((-6.0f) * fD3) + 6.0f) * fD3) + f), 1.0E-6f));
                    f = 0.0f;
                    fD3 = AbstractC0594uc.d(fMax, 0.0f, 1.0f);
                }
                float f9 = ((((((-2.0f) * fD3) + 3.0f) * fD3) + f) * fD3) + f;
                pair = new Pair(Float.valueOf(f6 * f9), Float.valueOf(f7 * f9));
            }
            float fFloatValue = ((Number) pair.a()).floatValue();
            float fFloatValue2 = ((Number) pair.b()).floatValue();
            c0394n7.getClass();
            c0394n7.k = AbstractC0594uc.d(fFloatValue, 0.0f, 2.0f);
            c0394n7.m = true;
            c0394n7.getClass();
            c0394n7.l = AbstractC0594uc.d(fFloatValue2, 0.0f, 5.0f);
            c0394n7.m = true;
            float f10 = (f3 * 2.0f) + seekBarLength;
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            c0394n7.i = fD;
            c0394n7.m = true;
            c0394n7.j = Math.max(1.0f, seekBarLength);
            c0394n7.m = true;
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            float[] fArr = c0394n7.b;
            fArr[c] = f10;
            fArr[1] = f4;
            c0394n7.c = true;
            c0394n7.a(c);
            canvas.drawRect(0.0f, 0.0f, f10, f4, (Paint) c0667x1.d);
            canvas.restore();
        }
    }

    public final void c() {
        Wg wg = this.b;
        if (wg == null) {
            return;
        }
        float f = this.l;
        C0667x1 c0667x1 = (C0667x1) wg.c;
        C0394n7 c0394n7 = (C0394n7) c0667x1.c;
        c0394n7.getClass();
        c0394n7.w = AbstractC0594uc.d(f, 0.0f, 1.0f);
        c0394n7.A = true;
        float f2 = this.m;
        C0394n7 c0394n8 = (C0394n7) c0667x1.c;
        c0394n8.getClass();
        c0394n8.x = AbstractC0594uc.d(f2, 0.0f, 1.0f);
        c0394n8.A = true;
        float f3 = this.n;
        c0394n8.getClass();
        c0394n8.n = AbstractC0594uc.d(f3, 0.0f, 1.0f);
        c0394n8.r = true;
        float f4 = this.o;
        c0394n8.getClass();
        c0394n8.o = AbstractC0594uc.d(f4, 0.0f, 1.0f);
        c0394n8.r = true;
        float f5 = this.p;
        c0394n8.getClass();
        c0394n8.p = AbstractC0594uc.d(f5, 0.0f, 0.1f);
        c0394n8.r = true;
    }

    public final void d() {
        C0086c5 c0086c5 = this.E;
        if (c0086c5 != null && c0086c5.i) {
            c0086c5.c();
        }
        C0086c5 c0086c6 = this.F;
        if (c0086c6 == null || !c0086c6.i) {
            return;
        }
        c0086c6.c();
    }

    public final void e() {
        this.q = this.j;
        this.s = this.k;
        this.u = this.l;
        this.w = this.m;
        this.y = this.p;
        this.A = this.n;
        this.C = this.o;
    }

    public final void f() {
        if (this.f) {
            C0086c5 c0086c5 = this.E;
            boolean z = c0086c5 != null && c0086c5.i;
            C0086c5 c0086c6 = this.F;
            boolean z2 = c0086c6 != null && c0086c6.i;
            if (z || z2) {
                return;
            }
            this.f = false;
            this.a.invalidate();
        }
    }

    public final void g() {
        if (this.F != null) {
            return;
        }
        Pa pa = new Pa(0.0f);
        C0253i5 c0253i5 = new C0253i5();
        c0253i5.b(0.3f);
        c0253i5.a(0.0f);
        C0086c5 c0086c5 = new C0086c5(pa);
        c0086c5.z = c0253i5;
        this.F = c0086c5;
        c0086c5.b(new C0310k7(this, 1));
        C0086c5 c0086c6 = this.F;
        if (c0086c6 != null) {
            c0086c6.a(new C0338l7(this, 1));
        }
    }

    public final void h() {
        if (this.E != null) {
            return;
        }
        Pa pa = new Pa(0.0f);
        C0253i5 c0253i5 = new C0253i5();
        c0253i5.b(0.9f);
        c0253i5.a(0.0f);
        C0086c5 c0086c5 = new C0086c5(pa);
        c0086c5.z = c0253i5;
        this.E = c0086c5;
        c0086c5.b(new C0310k7(this, 0));
        C0086c5 c0086c6 = this.E;
        if (c0086c6 != null) {
            c0086c6.a(new C0338l7(this, 0));
        }
    }

    public final void i() {
        d();
        this.c = ConicLightEffectRenderer$ConicLightMode.b;
        this.f = false;
        this.j = 0.1f;
        this.k = 0.0f;
        this.l = 0.0f;
        this.m = 0.0f;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0.0f;
        c();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0176fc
    public final boolean isEnabled() {
        return true;
    }

    public final void j(ConicLightEffectRenderer$ConicLightMode mode) {
        C0253i5 c0253i5;
        C0253i5 c0253i6;
        C0253i5 c0253i7;
        C0253i5 c0253i8;
        float f;
        C0253i5 c0253i9;
        C0253i5 c0253i10;
        Intrinsics.checkNotNullParameter(mode, "mode");
        ConicLightEffectRenderer$ConicLightMode conicLightEffectRenderer$ConicLightMode = this.c;
        ConicLightEffectRenderer$ConicLightMode conicLightEffectRenderer$ConicLightMode2 = ConicLightEffectRenderer$ConicLightMode.c;
        boolean z = conicLightEffectRenderer$ConicLightMode == conicLightEffectRenderer$ConicLightMode2 || conicLightEffectRenderer$ConicLightMode == ConicLightEffectRenderer$ConicLightMode.d;
        boolean z2 = mode == conicLightEffectRenderer$ConicLightMode2 || mode == ConicLightEffectRenderer$ConicLightMode.d;
        this.c = mode;
        if (mode == conicLightEffectRenderer$ConicLightMode2) {
            this.f = false;
            e();
            this.r = 0.6f;
            this.t = 0.6f;
            this.v = 0.2f;
            this.x = 0.2f;
            int iOrdinal = this.d.ordinal();
            if (iOrdinal != 1) {
                f = iOrdinal != 2 ? 0.008f : 0.012f;
            } else {
                f = 0.002f;
            }
            this.z = f;
            this.B = 1.0f;
            this.D = 0.6f;
            h();
            C0086c5 c0086c5 = this.E;
            if (c0086c5 != null && (c0253i10 = c0086c5.z) != null) {
                c0253i10.b(0.9f);
                c0253i10.a(0.0f);
            }
            C0086c5 c0086c6 = this.E;
            if (c0086c6 != null) {
                c0086c6.d = 0.0f;
                c0086c6.e = true;
            }
            if (c0086c6 != null) {
                c0086c6.k(10000.0f);
            }
            g();
            C0086c5 c0086c7 = this.F;
            if (c0086c7 != null && (c0253i9 = c0086c7.z) != null) {
                c0253i9.b(0.3f);
                c0253i9.a(0.0f);
            }
            C0086c5 c0086c8 = this.F;
            if (c0086c8 != null) {
                c0086c8.d = 0.0f;
                c0086c8.e = true;
            }
            if (c0086c8 != null) {
                c0086c8.k(10000.0f);
                return;
            }
            return;
        }
        if (mode != ConicLightEffectRenderer$ConicLightMode.d) {
            if (!z || z2) {
                return;
            }
            d();
            this.f = true;
            e();
            this.r = 0.1f;
            this.t = 0.0f;
            this.v = 0.0f;
            this.x = 0.0f;
            this.z = 0.0f;
            this.B = 0.0f;
            this.D = 0.0f;
            h();
            C0086c5 c0086c9 = this.E;
            if (c0086c9 != null && (c0253i6 = c0086c9.z) != null) {
                c0253i6.b(0.4f);
                c0253i6.a(0.0f);
            }
            C0086c5 c0086c10 = this.E;
            if (c0086c10 != null) {
                c0086c10.d = 0.0f;
                c0086c10.e = true;
            }
            if (c0086c10 != null) {
                c0086c10.k(10000.0f);
            }
            g();
            C0086c5 c0086c11 = this.F;
            if (c0086c11 != null && (c0253i5 = c0086c11.z) != null) {
                c0253i5.b(0.4f);
                c0253i5.a(0.0f);
            }
            C0086c5 c0086c12 = this.F;
            if (c0086c12 != null) {
                c0086c12.d = 0.0f;
                c0086c12.e = true;
            }
            if (c0086c12 != null) {
                c0086c12.k(10000.0f);
                return;
            }
            return;
        }
        this.f = false;
        e();
        int iOrdinal2 = this.d.ordinal();
        this.r = (iOrdinal2 == 1 || iOrdinal2 == 2) ? 0.4f : 0.2f;
        this.t = 2.0f;
        this.v = 0.0f;
        this.x = 0.0f;
        int iOrdinal3 = this.d.ordinal();
        float f2 = 0.03f;
        if (iOrdinal3 != 1 && iOrdinal3 != 2) {
            f2 = 0.014f;
        }
        this.z = f2;
        this.B = 0.3f;
        this.D = 0.3f;
        h();
        C0086c5 c0086c13 = this.E;
        if (c0086c13 != null && (c0253i8 = c0086c13.z) != null) {
            c0253i8.b(0.4f);
            c0253i8.a(0.0f);
        }
        C0086c5 c0086c14 = this.E;
        if (c0086c14 != null) {
            c0086c14.d = 0.0f;
            c0086c14.e = true;
        }
        if (c0086c14 != null) {
            c0086c14.k(10000.0f);
        }
        g();
        C0086c5 c0086c15 = this.F;
        if (c0086c15 != null && (c0253i7 = c0086c15.z) != null) {
            c0253i7.b(0.4f);
            c0253i7.a(0.0f);
        }
        C0086c5 c0086c16 = this.F;
        if (c0086c16 != null) {
            c0086c16.d = 0.0f;
            c0086c16.e = true;
        }
        if (c0086c16 != null) {
            c0086c16.k(10000.0f);
        }
    }
}

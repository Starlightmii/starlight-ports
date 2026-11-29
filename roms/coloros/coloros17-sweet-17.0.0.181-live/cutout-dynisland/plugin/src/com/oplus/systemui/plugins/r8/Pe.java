package com.oplus.systemui.plugins.r8;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import com.coui.appcompat.seekbar.effect.DrawPhase;
import com.coui.appcompat.seekbar.effect.LoadingEffectRenderer$LoadingMode;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Pe implements InterfaceC0176fc {
    public final com.coui.appcompat.seekbar.a a;
    public final Me b;
    public LoadingEffectRenderer$LoadingMode c;
    public C0086c5 d;
    public float e;
    public float f;
    public final Paint g;
    public boolean h;
    public C0086c5 i;
    public float j;
    public float k;
    public final Paint l;
    public final RectF m;
    public final Path n;
    public boolean o;
    public float p;
    public float q;
    public float r;
    public float s;
    public final Matrix t;
    public LinearGradient u;
    public float v;
    public float w;
    public final int[] x;
    public final float[] y;
    public float z;

    public Pe(com.coui.appcompat.seekbar.a hostView) {
        Intrinsics.checkNotNullParameter(hostView, "hostView");
        this.a = hostView;
        this.b = new Me(2);
        this.c = LoadingEffectRenderer$LoadingMode.b;
        this.f = Float.NaN;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.g = paint;
        this.k = Float.NaN;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        this.l = paint2;
        this.m = new RectF();
        this.n = new Path();
        this.t = new Matrix();
        this.w = -1.0f;
        this.x = new int[3];
        this.y = new float[]{0.0f, 0.5f, 1.0f};
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0176fc
    public final DrawPhase a() {
        return DrawPhase.b;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0176fc
    public final void b(Canvas canvas, C0241hl state) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(state, "state");
        int iOrdinal = this.c.ordinal();
        if (iOrdinal == 1) {
            d(canvas, state);
        } else {
            if (iOrdinal != 2) {
                return;
            }
            c(canvas, state);
        }
    }

    public final void c(Canvas canvas, C0241hl state) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(state, "state");
        com.coui.appcompat.seekbar.core.b bVar = state.U;
        if (bVar == null) {
            this.z = 0.0f;
            return;
        }
        float seekBarLength = bVar.getSeekBarLength();
        this.z = seekBarLength;
        if (seekBarLength <= 0.0f) {
            return;
        }
        float progressStart = bVar.getProgressStart();
        float f = state.F;
        Intrinsics.checkNotNullParameter(state, "state");
        float f2 = state.z;
        float f3 = f2 / 2;
        float f4 = f - f3;
        float f5 = f + f3;
        float fD = AbstractC0594uc.d(state.o, 0.0f, 1.0f);
        boolean z = state.H;
        float fA = z ? com.heytap.log.a.a(1.0f, fD, seekBarLength, progressStart) : (seekBarLength * fD) + progressStart;
        float f6 = z ? fD * seekBarLength : (1.0f - fD) * seekBarLength;
        float f7 = 0.6f * seekBarLength;
        float f8 = f6 + f7;
        float fD2 = AbstractC0594uc.d(this.j, 0.0f, 1.0f);
        float f9 = state.H ? fA - (f8 * fD2) : fA + (f8 * fD2);
        float f10 = f9 - f7;
        g(progressStart, seekBarLength, f2, f, f4, f5, f3);
        canvas.save();
        canvas.clipPath(this.n);
        LinearGradient linearGradientE = e(f7);
        Matrix matrix = this.t;
        matrix.setTranslate(f10, 0.0f);
        linearGradientE.setLocalMatrix(matrix);
        Paint paint = this.l;
        paint.setShader(linearGradientE);
        canvas.drawRoundRect(f10, f4, f9, f5, f3, f3, paint);
        paint.setShader(null);
        canvas.restore();
    }

    public final void d(Canvas canvas, C0241hl state) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(state, "state");
        com.coui.appcompat.seekbar.core.b bVar = state.U;
        if (bVar == null) {
            this.z = 0.0f;
            return;
        }
        float seekBarLength = bVar.getSeekBarLength();
        this.z = seekBarLength;
        if (seekBarLength <= 0.0f) {
            return;
        }
        float progressStart = bVar.getProgressStart();
        float f3 = state.F;
        Intrinsics.checkNotNullParameter(state, "state");
        float f4 = state.z;
        float f5 = f4 / 2;
        float f6 = f3 - f5;
        float f7 = f3 + f5;
        float f8 = 0.6f * seekBarLength;
        float f9 = seekBarLength + f8;
        float fD = AbstractC0594uc.d(this.e, 0.0f, 1.0f);
        float f10 = progressStart + seekBarLength;
        if (state.H) {
            f2 = (f10 + f8) - (f9 * fD);
            f = f2 - f8;
        } else {
            f = (progressStart - f8) + (f9 * fD);
            f2 = f + f8;
        }
        float f11 = f;
        g(progressStart, seekBarLength, f4, f3, f6, f7, f5);
        canvas.save();
        canvas.clipPath(this.n);
        LinearGradient linearGradientE = e(f8);
        Matrix matrix = this.t;
        matrix.setTranslate(f11, 0.0f);
        linearGradientE.setLocalMatrix(matrix);
        Paint paint = this.g;
        paint.setShader(linearGradientE);
        canvas.drawRoundRect(f11, f6, f2, f7, f5, f5, paint);
        paint.setShader(null);
        canvas.restore();
    }

    public final LinearGradient e(float f) {
        if (this.u == null || f != this.v || 0.6f != this.w) {
            int iArgb = Color.argb(0, 255, 255, 255);
            int[] iArr = this.x;
            iArr[0] = iArgb;
            iArr[1] = Color.argb((int) (255 * 0.6f), 255, 255, 255);
            iArr[2] = Color.argb(0, 255, 255, 255);
            this.u = new LinearGradient(0.0f, 0.0f, f, 0.0f, this.x, this.y, Shader.TileMode.CLAMP);
            this.v = f;
            this.w = 0.6f;
        }
        LinearGradient linearGradient = this.u;
        Intrinsics.checkNotNull(linearGradient);
        return linearGradient;
    }

    public final void f() {
        int i = 1;
        if (this.d != null) {
            return;
        }
        Pa pa = new Pa(0.0f);
        C0253i5 c0253i5 = new C0253i5();
        P3 p3 = C0419o4.c;
        C0419o4 c0419o4 = AbstractC0447p4.a;
        Intrinsics.checkNotNullParameter(p3, "<this>");
        C0493qm c0493qm = AbstractC0447p4.a.a;
        c0253i5.b(c0493qm.b);
        c0253i5.a(c0493qm.a);
        C0086c5 c0086c5 = new C0086c5(pa);
        c0086c5.z = c0253i5;
        this.d = c0086c5;
        c0086c5.b(new Ne(this, i));
        C0086c5 c0086c6 = this.d;
        if (c0086c6 != null) {
            c0086c6.a(new Oe(this, 1));
        }
    }

    public final void g(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        if (this.o && f == this.p && f2 == this.q && f3 == this.r && f4 == this.s) {
            return;
        }
        RectF rectF = this.m;
        rectF.set(f, f5, f + f2, f6);
        Path path = this.n;
        path.reset();
        path.addRoundRect(rectF, f7, f7, Path.Direction.CW);
        this.p = f;
        this.q = f2;
        this.r = f3;
        this.s = f4;
        this.o = true;
    }

    public final boolean h(float f, float f2) {
        float f3;
        float f4 = this.z;
        if (f4 <= 0.0f) {
            f3 = 0.0f;
        } else {
            this.b.getClass();
            f3 = (0.6f * f4) + f4;
        }
        return f3 > 0.0f && !Float.isNaN(f2) && Math.abs(f - f2) * f3 < 1.0f;
    }

    public final void i() {
        C0086c5 c0086c5 = this.i;
        if (c0086c5 != null) {
            c0086c5.c();
        }
        this.j = 0.0f;
        this.k = Float.NaN;
        this.z = 0.0f;
        this.o = false;
        if (this.c == LoadingEffectRenderer$LoadingMode.d) {
            this.c = LoadingEffectRenderer$LoadingMode.b;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0176fc
    public final boolean isEnabled() {
        return this.c != LoadingEffectRenderer$LoadingMode.b;
    }

    public final void j(boolean z) {
        if (z) {
            this.h = false;
            C0086c5 c0086c5 = this.d;
            if (c0086c5 != null) {
                c0086c5.c();
            }
            this.e = 0.0f;
            this.f = Float.NaN;
            this.z = 0.0f;
            this.o = false;
            if (this.c == LoadingEffectRenderer$LoadingMode.c) {
                this.c = LoadingEffectRenderer$LoadingMode.b;
                return;
            }
            return;
        }
        if (this.c != LoadingEffectRenderer$LoadingMode.c) {
            C0086c5 c0086c6 = this.d;
            if (c0086c6 != null) {
                c0086c6.c();
            }
            if (this.h) {
                return;
            }
            this.e = 0.0f;
            return;
        }
        f();
        if (this.e >= 0.99f) {
            this.e = 0.0f;
            this.c = LoadingEffectRenderer$LoadingMode.b;
            this.h = false;
            return;
        }
        this.h = true;
        this.c = LoadingEffectRenderer$LoadingMode.b;
        C0086c5 c0086c7 = this.d;
        if ((c0086c7 == null || !c0086c7.i) && c0086c7 != null) {
            c0086c7.k(10000.0f);
        }
    }
}

package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RuntimeShader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Y4 extends Drawable {
    public final Bl b;
    public BlendMode c;
    public final Paint a = new Paint(1);
    public final boolean d = true;

    public Y4() {
        if (Build.VERSION.SDK_INT > 33) {
            this.b = new Bl();
            this.c = BlendMode.SRC_OVER;
        }
    }

    public final void a(float f) {
        Bl bl = this.b;
        if (bl != null) {
            float[] fArr = bl.s;
            fArr[6] = f;
            fArr[7] = f;
            fArr[8] = f;
            fArr[9] = f;
            bl.g = true;
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        RuntimeShader runtimeShaderD;
        float[] fArr;
        float f;
        int i;
        float f2;
        float f3;
        float f4;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.d && canvas.isHardwareAccelerated()) {
            Paint paint = this.a;
            Bl bl = this.b;
            if (bl != null) {
                if (bl.b == null) {
                    bl.b = C0730z8.d(bl.a);
                    bl.g = true;
                    bl.h = true;
                    bl.i = true;
                }
                boolean z = bl.g;
                float[] fArr2 = bl.s;
                if (z) {
                    RuntimeShader runtimeShader = bl.b;
                    if (runtimeShader != null) {
                        runtimeShader.setFloatUniform("u_commonArray", fArr2);
                    }
                    bl.g = false;
                }
                if (bl.h) {
                    boolean z2 = bl.d;
                    f = 0.34f;
                    float[] fArr3 = bl.t;
                    if (z2) {
                        Jc style = bl.q;
                        i = 3;
                        float f5 = fArr2[4];
                        f2 = 4.0f;
                        float f6 = fArr2[5];
                        float f7 = bl.l;
                        float[] fArr4 = bl.m;
                        float f8 = fArr4[0];
                        float f9 = fArr4[1];
                        float f10 = bl.n;
                        Intrinsics.checkNotNullParameter(style, "style");
                        float fMax = Math.max(1.0f, f10) * 0.34f;
                        float fMax2 = Math.max(1.0f, f5) / fMax;
                        float fMax3 = Math.max(1.0f, f6) / fMax;
                        float[] fArr5 = fArr3 == null ? new float[16] : fArr3;
                        fArr5[0] = AbstractC0510rc.a(style.b, 0, 1.0f);
                        float[] fArr6 = style.b;
                        fArr5[1] = AbstractC0510rc.a(fArr6, 1, 0.0f);
                        fArr5[2] = AbstractC0510rc.a(fArr6, 2, 0.0f);
                        float[] fArr7 = style.c;
                        fArr5[3] = AbstractC0510rc.a(fArr7, 0, 0.0f) * f8;
                        fArr5[4] = AbstractC0510rc.a(fArr7, 1, 0.0f) * f8;
                        fArr5[5] = AbstractC0510rc.a(fArr7, 2, 0.0f) * f9;
                        fArr5[6] = style.f * f7 * fMax;
                        float[] fArr8 = style.d;
                        fArr5[7] = AbstractC0510rc.a(fArr8, 0, 0.0f) * fMax;
                        fArr5[8] = AbstractC0510rc.a(fArr8, 1, 0.0f) * fMax;
                        float[] fArr9 = style.a;
                        float fA = AbstractC0510rc.a(fArr9, 0, 1.0f);
                        fArr = fArr2;
                        float[] fArr10 = style.e;
                        fArr5[9] = (((AbstractC0510rc.a(fArr10, 0, 1.0f) - 1.0f) * fA) / fMax2) + 1.0f;
                        fArr5[10] = (((AbstractC0510rc.a(fArr10, 1, 1.0f) - 1.0f) * AbstractC0510rc.a(fArr9, 1, 1.0f)) / fMax3) + 1.0f;
                        fArr5[11] = 4.0f;
                        fArr5[12] = style.g;
                        fArr5[13] = style.h * f7 * fMax;
                        fArr5[14] = style.i;
                        fArr5[15] = style.j;
                    } else {
                        fArr = fArr2;
                        i = 3;
                        f2 = 4.0f;
                        Jc style2 = bl.q;
                        float f11 = fArr[4];
                        float f12 = fArr[5];
                        float f13 = bl.n;
                        Intrinsics.checkNotNullParameter(style2, "style");
                        float fMax4 = Math.max(1.0f, f13) * 0.34f;
                        float fMax5 = Math.max(1.0f, f11) / fMax4;
                        float fMax6 = Math.max(1.0f, f12) / fMax4;
                        float[] fArr11 = fArr3 == null ? new float[16] : fArr3;
                        fArr11[0] = AbstractC0510rc.a(style2.b, 0, 1.0f);
                        float[] fArr12 = style2.b;
                        fArr11[1] = AbstractC0510rc.a(fArr12, 1, 0.0f);
                        fArr11[2] = AbstractC0510rc.a(fArr12, 2, 0.0f);
                        float[] fArr13 = style2.c;
                        fArr11[3] = AbstractC0510rc.a(fArr13, 0, 0.0f);
                        fArr11[4] = AbstractC0510rc.a(fArr13, 1, 0.0f);
                        fArr11[5] = AbstractC0510rc.a(fArr13, 2, 0.0f);
                        fArr11[6] = style2.f * fMax4;
                        float[] fArr14 = style2.d;
                        fArr11[7] = AbstractC0510rc.a(fArr14, 0, 0.0f) * fMax4;
                        fArr11[8] = AbstractC0510rc.a(fArr14, 1, 0.0f) * fMax4;
                        float[] fArr15 = style2.a;
                        float fA2 = AbstractC0510rc.a(fArr15, 0, 1.0f);
                        float[] fArr16 = style2.e;
                        fArr11[9] = (((AbstractC0510rc.a(fArr16, 0, 1.0f) - 1.0f) * fA2) / fMax5) + 1.0f;
                        fArr11[10] = (((AbstractC0510rc.a(fArr16, 1, 1.0f) - 1.0f) * AbstractC0510rc.a(fArr15, 1, 1.0f)) / fMax6) + 1.0f;
                        fArr11[11] = 4.0f;
                        fArr11[12] = style2.g;
                        fArr11[13] = style2.h * fMax4;
                        fArr11[14] = style2.i;
                        fArr11[15] = style2.j;
                    }
                    RuntimeShader runtimeShader2 = bl.b;
                    if (runtimeShader2 != null) {
                        runtimeShader2.setFloatUniform("u_shadow", bl.c ? 1.0f : 0.0f);
                    }
                    RuntimeShader runtimeShader3 = bl.b;
                    if (runtimeShader3 != null) {
                        runtimeShader3.setFloatUniform("u_shadowArray", fArr3);
                    }
                    bl.h = false;
                } else {
                    fArr = fArr2;
                    f = 0.34f;
                    i = 3;
                    f2 = 4.0f;
                }
                if (bl.i) {
                    boolean z3 = bl.f;
                    float[] fArr17 = bl.u;
                    if (z3) {
                        Ob style3 = bl.r;
                        float f14 = fArr[4];
                        float f15 = fArr[5];
                        float f16 = bl.j;
                        float f17 = bl.k;
                        float f18 = bl.n;
                        Intrinsics.checkNotNullParameter(style3, "style");
                        float fMax7 = Math.max(1.0f, f18) * f;
                        float fA3 = fr.a(style3.c, 0, 1.0f);
                        float fA4 = fr.a(style3.c, 1, 6.0f);
                        float[] fArr18 = style3.d;
                        float fA5 = fr.a(fArr18, 0, 1.0f);
                        float fA6 = fr.a(fArr18, 1, f2);
                        float fMax8 = Math.max(1.0f, f14) / fMax7;
                        float fMax9 = Math.max(1.0f, f15) / fMax7;
                        float[] fArr19 = style3.a;
                        float fA7 = fr.a(fArr19, 0, fMax8);
                        float f19 = fA7 < 1.0f ? 1.0f : fA7;
                        float fA8 = fr.a(fArr19, 1, fMax9);
                        float f20 = fA8 < 1.0f ? 1.0f : fA8;
                        float fMax10 = Math.max(fA3 + fA4, fA5 + fA6);
                        if (fMax10 < 1.0E-4f) {
                            fMax10 = 1.0E-4f;
                        }
                        if (Float.isNaN(f16) || f16 <= 0.0f) {
                            f16 = fMax10;
                        }
                        float f21 = f16 / fMax10;
                        float[] fArr20 = fArr17 == null ? new float[16] : fArr17;
                        float[] fArr21 = style3.b;
                        fArr20[0] = fr.a(fArr21, 0, 1.0f);
                        fArr20[1] = fr.a(fArr21, 1, 0.0f);
                        fArr20[2] = fr.a(fArr21, 2, 0.0f);
                        float f22 = fA3 * f21;
                        if (f22 < 2.0f) {
                            f22 = 2.0f;
                        }
                        fArr20[i] = f22;
                        float f23 = fA4 * f21;
                        if (f23 < 2.0f) {
                            f23 = 2.0f;
                        }
                        fArr20[4] = f23;
                        float f24 = fA5 * f21;
                        if (f24 < 2.0f) {
                            f24 = 2.0f;
                        }
                        fArr20[5] = f24;
                        float f25 = fA6 * f21;
                        fArr20[6] = f25 >= 2.0f ? f25 : 2.0f;
                        float[] fArr22 = style3.e;
                        fArr20[7] = fr.a(fArr22, 0, 1.0f) * f17;
                        fArr20[8] = fr.a(fArr22, 1, 0.8f) * f17;
                        float[] fArr23 = style3.f;
                        fr.b(fr.a(fArr23, 0, 0.0f), fr.a(fArr23, 1, 0.0f), f19, f20, fMax8, fMax9, fArr20, 9, 10);
                        int i2 = i;
                        fr.b(fr.a(fArr23, 2, 1.0f), fr.a(fArr23, i2, 0.0f), f19, f20, fMax8, fMax9, fArr20, 11, 12);
                        fArr20[4] = fArr20[4] + fArr20[i2];
                        fArr20[6] = fArr20[6] + fArr20[5];
                        fArr20[10] = fArr20[10] + fArr20[9];
                        fArr20[12] = fArr20[12] + fArr20[11];
                        fArr20[13] = 0.0f;
                        fArr20[14] = 4.0f;
                        fArr20[15] = 0.8f;
                        f3 = 1.0f;
                        f4 = 0.0f;
                    } else {
                        Ob style4 = bl.r;
                        float f26 = fArr[4];
                        float f27 = fArr[5];
                        float f28 = bl.n;
                        Intrinsics.checkNotNullParameter(style4, "style");
                        float fMax11 = Math.max(1.0f, f28) * f;
                        float fMax12 = Math.max(1.0f, f26) / fMax11;
                        float fMax13 = Math.max(1.0f, f27) / fMax11;
                        float fA9 = fr.a(style4.a, 0, fMax12);
                        float f29 = fA9 < 1.0f ? 1.0f : fA9;
                        float fA10 = fr.a(style4.a, 1, fMax13);
                        float f30 = fA10 < 1.0f ? 1.0f : fA10;
                        float[] fArr24 = fArr17 == null ? new float[16] : fArr17;
                        float[] fArr25 = style4.b;
                        fArr24[0] = fr.a(fArr25, 0, 1.0f);
                        fArr24[1] = fr.a(fArr25, 1, 0.0f);
                        fArr24[2] = fr.a(fArr25, 2, 0.0f);
                        float[] fArr26 = style4.c;
                        fArr24[3] = fr.a(fArr26, 0, 1.0f) * fMax11;
                        fArr24[4] = fr.a(fArr26, 1, 6.0f) * fMax11;
                        float[] fArr27 = style4.d;
                        fArr24[5] = fr.a(fArr27, 0, 1.0f) * fMax11;
                        fArr24[6] = fr.a(fArr27, 1, 4.0f) * fMax11;
                        float[] fArr28 = style4.e;
                        fArr24[7] = fr.a(fArr28, 0, 1.0f);
                        fArr24[8] = fr.a(fArr28, 1, 0.8f);
                        float[] fArr29 = style4.f;
                        float f31 = f29;
                        float f32 = f30;
                        float[] fArr30 = fArr24;
                        fr.b(fr.a(fArr29, 0, 0.0f), fr.a(fArr29, 1, 0.0f), f31, f32, fMax12, fMax13, fArr30, 9, 10);
                        f3 = 1.0f;
                        fr.b(fr.a(fArr29, 2, 1.0f), fr.a(fArr29, 3, 0.0f), f31, f32, fMax12, fMax13, fArr30, 11, 12);
                        fArr30[4] = fArr30[4] + fArr30[3];
                        fArr30[6] = fArr30[6] + fArr30[5];
                        fArr30[10] = fArr30[10] + fArr30[9];
                        fArr30[12] = fArr30[12] + fArr30[11];
                        f4 = 0.0f;
                        fArr30[13] = 0.0f;
                        fArr30[14] = 4.0f;
                        fArr30[15] = 0.8f;
                    }
                    RuntimeShader runtimeShader4 = bl.b;
                    if (runtimeShader4 != null) {
                        runtimeShader4.setFloatUniform("u_edge", bl.e ? f3 : f4);
                    }
                    RuntimeShader runtimeShader5 = bl.b;
                    if (runtimeShader5 != null) {
                        runtimeShader5.setFloatUniform("u_edgeArray", fArr17);
                    }
                    bl.i = false;
                }
                runtimeShaderD = bl.b;
                if (runtimeShaderD == null) {
                    runtimeShaderD = C0730z8.d(bl.a);
                }
            } else {
                runtimeShaderD = null;
            }
            paint.setShader(runtimeShaderD);
            paint.setBlendMode(this.c);
            canvas.drawPaint(paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        if (bounds.width() < 0 || bounds.height() < 0) {
            return;
        }
        Bl bl = this.b;
        if (bl != null) {
            float fWidth = bounds.width();
            float fHeight = bounds.height();
            float[] fArr = bl.s;
            fArr[0] = fWidth;
            fArr[1] = fHeight;
            bl.g = true;
            float fWidth2 = bounds.width();
            float fHeight2 = bounds.height();
            fArr[4] = fWidth2;
            fArr[5] = fHeight2;
            bl.g = true;
            bl.h = true;
            bl.i = true;
            if (getCallback() instanceof View) {
                Drawable.Callback callback = getCallback();
                Intrinsics.checkNotNull(callback, "null cannot be cast to non-null type android.view.View");
                Context context = ((View) callback).getContext();
                if (context != null) {
                    Intrinsics.checkNotNull(context);
                    float f = context.getResources().getDisplayMetrics().density;
                    if (bl.n != f) {
                        bl.n = f;
                        bl.h = true;
                        bl.i = true;
                    }
                }
            }
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
        invalidateSelf();
    }
}

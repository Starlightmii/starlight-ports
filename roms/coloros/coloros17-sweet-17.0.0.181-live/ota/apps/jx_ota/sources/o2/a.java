package o2;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RuntimeShader;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$EdgeStyle;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$ShadowStyle;
import com.coui.appcompat.shadowedge.agsl.ShadowEdge$CornerType;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f11940a = new Paint(1);
    public boolean d = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f11941b = new g();
    public BlendMode c = BlendMode.SRC_OVER;

    public final void a(float f3) {
        g gVar = this.f11941b;
        if (gVar != null) {
            float[] fArr = gVar.f11981t;
            fArr[6] = f3;
            fArr[7] = f3;
            fArr[8] = f3;
            fArr[9] = f3;
            gVar.f11968g = true;
        }
        invalidateSelf();
    }

    public final void b() {
        g gVar = this.f11941b;
        if (gVar != null) {
            String[] strArr = p2.b.f12500a;
            ShadowEdge$CornerType shadowEdge$CornerType = ShadowEdge$CornerType.NEW_G2;
            if (gVar.f11964a != shadowEdge$CornerType) {
                gVar.f11964a = shadowEdge$CornerType;
                gVar.f11965b = te.a.j(shadowEdge$CornerType);
                gVar.f11968g = true;
                gVar.f11969h = true;
                gVar.f11970i = true;
            }
        }
        invalidateSelf();
    }

    public final void c(boolean z10) {
        if (this.d != z10) {
            this.d = z10;
            invalidateSelf();
        }
    }

    public final void d(boolean z10) {
        g gVar = this.f11941b;
        if (gVar != null) {
            gVar.f11966e = z10;
            gVar.f11970i = true;
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        RuntimeShader runtimeShaderJ;
        float f3;
        float f10;
        j.g(canvas, "canvas");
        if (this.d && canvas.isHardwareAccelerated()) {
            Paint paint = this.f11940a;
            g gVar = this.f11941b;
            if (gVar != null) {
                if (gVar.f11965b == null) {
                    gVar.f11965b = te.a.j(gVar.f11964a);
                    gVar.f11968g = true;
                    gVar.f11969h = true;
                    gVar.f11970i = true;
                }
                boolean z10 = gVar.f11968g;
                float[] fArr = gVar.f11981t;
                if (z10) {
                    RuntimeShader runtimeShader = gVar.f11965b;
                    if (runtimeShader != null) {
                        runtimeShader.setFloatUniform("u_commonArray", fArr);
                    }
                    gVar.f11968g = false;
                }
                if (gVar.f11969h) {
                    boolean z11 = gVar.d;
                    float[] fArr2 = gVar.f11982u;
                    if (z11) {
                        f style = gVar.f11979r;
                        float f11 = fArr[4];
                        float f12 = fArr[5];
                        float f13 = gVar.f11973l;
                        float[] fArr3 = gVar.f11974m;
                        float f14 = fArr3[0];
                        float f15 = fArr3[1];
                        float f16 = gVar.f11976o;
                        j.g(style, "style");
                        float fMax = Math.max(1.0f, f16) * 0.34f;
                        float fMax2 = Math.max(1.0f, f11) / fMax;
                        float fMax3 = Math.max(1.0f, f12) / fMax;
                        float[] fArr4 = fArr2 == null ? new float[16] : fArr2;
                        float[] fArr5 = style.f11957b;
                        fArr4[0] = c.b(fArr5, 0, 1.0f);
                        fArr4[1] = c.b(fArr5, 1, 0.0f);
                        fArr4[2] = c.b(fArr5, 2, 0.0f);
                        float[] fArr6 = style.c;
                        fArr4[3] = c.b(fArr6, 0, 0.0f) * f14;
                        fArr4[4] = c.b(fArr6, 1, 0.0f) * f14;
                        fArr4[5] = c.b(fArr6, 2, 0.0f) * f15;
                        fArr4[6] = style.f11959f * f13 * fMax;
                        float[] fArr7 = style.d;
                        fArr4[7] = c.b(fArr7, 0, 0.0f) * fMax;
                        fArr4[8] = c.b(fArr7, 1, 0.0f) * fMax;
                        float[] fArr8 = style.f11956a;
                        float fB = c.b(fArr8, 0, 1.0f);
                        float[] fArr9 = style.f11958e;
                        fArr4[9] = (((c.b(fArr9, 0, 1.0f) - 1.0f) * fB) / fMax2) + 1.0f;
                        fArr4[10] = (((c.b(fArr9, 1, 1.0f) - 1.0f) * c.b(fArr8, 1, 1.0f)) / fMax3) + 1.0f;
                        fArr4[11] = 4.0f;
                        fArr4[12] = style.f11960g;
                        fArr4[13] = style.f11961h * f13 * fMax;
                        fArr4[14] = style.f11962i;
                        fArr4[15] = style.f11963j;
                    } else {
                        f style2 = gVar.f11979r;
                        float f17 = fArr[4];
                        float f18 = fArr[5];
                        float f19 = gVar.f11976o;
                        j.g(style2, "style");
                        float fMax4 = Math.max(1.0f, f19) * 0.34f;
                        float fMax5 = Math.max(1.0f, f17) / fMax4;
                        float fMax6 = Math.max(1.0f, f18) / fMax4;
                        float[] fArr10 = fArr2 == null ? new float[16] : fArr2;
                        float[] fArr11 = style2.f11957b;
                        fArr10[0] = c.b(fArr11, 0, 1.0f);
                        fArr10[1] = c.b(fArr11, 1, 0.0f);
                        fArr10[2] = c.b(fArr11, 2, 0.0f);
                        float[] fArr12 = style2.c;
                        fArr10[3] = c.b(fArr12, 0, 0.0f);
                        fArr10[4] = c.b(fArr12, 1, 0.0f);
                        fArr10[5] = c.b(fArr12, 2, 0.0f);
                        fArr10[6] = style2.f11959f * fMax4;
                        float[] fArr13 = style2.d;
                        fArr10[7] = c.b(fArr13, 0, 0.0f) * fMax4;
                        fArr10[8] = c.b(fArr13, 1, 0.0f) * fMax4;
                        float[] fArr14 = style2.f11956a;
                        float fB2 = c.b(fArr14, 0, 1.0f);
                        float[] fArr15 = style2.f11958e;
                        fArr10[9] = (((c.b(fArr15, 0, 1.0f) - 1.0f) * fB2) / fMax5) + 1.0f;
                        fArr10[10] = (((c.b(fArr15, 1, 1.0f) - 1.0f) * c.b(fArr14, 1, 1.0f)) / fMax6) + 1.0f;
                        fArr10[11] = 4.0f;
                        fArr10[12] = style2.f11960g;
                        fArr10[13] = style2.f11961h * fMax4;
                        fArr10[14] = style2.f11962i;
                        fArr10[15] = style2.f11963j;
                    }
                    RuntimeShader runtimeShader2 = gVar.f11965b;
                    if (runtimeShader2 != null) {
                        runtimeShader2.setFloatUniform("u_shadow", gVar.c ? 1.0f : 0.0f);
                    }
                    RuntimeShader runtimeShader3 = gVar.f11965b;
                    if (runtimeShader3 != null) {
                        runtimeShader3.setFloatUniform("u_shadowArray", fArr2);
                    }
                    gVar.f11969h = false;
                }
                if (gVar.f11970i) {
                    boolean z12 = gVar.f11967f;
                    float[] fArr16 = gVar.f11983v;
                    if (z12) {
                        d style3 = gVar.f11980s;
                        float f20 = fArr[4];
                        float f21 = fArr[5];
                        float f22 = gVar.f11971j;
                        float f23 = gVar.f11972k;
                        float f24 = gVar.f11976o;
                        j.g(style3, "style");
                        float fMax7 = Math.max(1.0f, f24) * 0.34f;
                        float[] fArr17 = style3.c;
                        float fA = c.a(fArr17, 0, 1.0f);
                        float fA2 = c.a(fArr17, 1, 6.0f);
                        float[] fArr18 = style3.d;
                        float fA3 = c.a(fArr18, 0, 1.0f);
                        float fA4 = c.a(fArr18, 1, 4.0f);
                        float fMax8 = Math.max(1.0f, f20) / fMax7;
                        float fMax9 = Math.max(1.0f, f21) / fMax7;
                        float[] fArr19 = style3.f11952a;
                        float fG = hg.c.g(c.a(fArr19, 0, fMax8), 1.0f);
                        float fG2 = hg.c.g(c.a(fArr19, 1, fMax9), 1.0f);
                        float fG3 = hg.c.g(Math.max(fA + fA2, fA3 + fA4), 1.0E-4f);
                        if (Float.isNaN(f22) || f22 <= 0.0f) {
                            f22 = fG3;
                        }
                        float f25 = f22 / fG3;
                        float[] fArr20 = fArr16 == null ? new float[16] : fArr16;
                        float[] fArr21 = style3.f11953b;
                        fArr20[0] = c.a(fArr21, 0, 1.0f);
                        fArr20[1] = c.a(fArr21, 1, 0.0f);
                        fArr20[2] = c.a(fArr21, 2, 0.0f);
                        fArr20[3] = hg.c.g(fA * f25, 2.0f);
                        fArr20[4] = hg.c.g(fA2 * f25, 2.0f);
                        fArr20[5] = hg.c.g(fA3 * f25, 2.0f);
                        fArr20[6] = hg.c.g(fA4 * f25, 2.0f);
                        float[] fArr22 = style3.f11954e;
                        fArr20[7] = c.a(fArr22, 0, 1.0f) * f23;
                        fArr20[8] = c.a(fArr22, 1, 0.8f) * f23;
                        float[] fArr23 = style3.f11955f;
                        c.c(c.a(fArr23, 0, 0.0f), c.a(fArr23, 1, 0.0f), fG, fG2, fMax8, fMax9, fArr20, 9, 10);
                        c.c(c.a(fArr23, 2, 1.0f), c.a(fArr23, 3, 0.0f), fG, fG2, fMax8, fMax9, fArr20, 11, 12);
                        fArr20[4] = fArr20[4] + fArr20[3];
                        fArr20[6] = fArr20[6] + fArr20[5];
                        fArr20[10] = fArr20[10] + fArr20[9];
                        fArr20[12] = fArr20[12] + fArr20[11];
                        fArr20[13] = 0.0f;
                        fArr20[14] = 4.0f;
                        fArr20[15] = 0.8f;
                        f10 = 0.0f;
                        f3 = 1.0f;
                    } else {
                        d style4 = gVar.f11980s;
                        float f26 = fArr[4];
                        float f27 = fArr[5];
                        float f28 = gVar.f11976o;
                        j.g(style4, "style");
                        float fMax10 = Math.max(1.0f, f28) * 0.34f;
                        float fMax11 = Math.max(1.0f, f26) / fMax10;
                        float fMax12 = Math.max(1.0f, f27) / fMax10;
                        float[] fArr24 = style4.f11952a;
                        float fG4 = hg.c.g(c.a(fArr24, 0, fMax11), 1.0f);
                        float fG5 = hg.c.g(c.a(fArr24, 1, fMax12), 1.0f);
                        float[] fArr25 = fArr16 == null ? new float[16] : fArr16;
                        float[] fArr26 = style4.f11953b;
                        fArr25[0] = c.a(fArr26, 0, 1.0f);
                        fArr25[1] = c.a(fArr26, 1, 0.0f);
                        fArr25[2] = c.a(fArr26, 2, 0.0f);
                        float[] fArr27 = style4.c;
                        fArr25[3] = c.a(fArr27, 0, 1.0f) * fMax10;
                        fArr25[4] = c.a(fArr27, 1, 6.0f) * fMax10;
                        float[] fArr28 = style4.d;
                        fArr25[5] = c.a(fArr28, 0, 1.0f) * fMax10;
                        fArr25[6] = c.a(fArr28, 1, 4.0f) * fMax10;
                        float[] fArr29 = style4.f11954e;
                        fArr25[7] = c.a(fArr29, 0, 1.0f);
                        fArr25[8] = c.a(fArr29, 1, 0.8f);
                        float[] fArr30 = style4.f11955f;
                        c.c(c.a(fArr30, 0, 0.0f), c.a(fArr30, 1, 0.0f), fG4, fG5, fMax11, fMax12, fArr25, 9, 10);
                        f3 = 1.0f;
                        c.c(c.a(fArr30, 2, 1.0f), c.a(fArr30, 3, 0.0f), fG4, fG5, fMax11, fMax12, fArr25, 11, 12);
                        fArr25[4] = fArr25[4] + fArr25[3];
                        fArr25[6] = fArr25[6] + fArr25[5];
                        fArr25[10] = fArr25[10] + fArr25[9];
                        fArr25[12] = fArr25[12] + fArr25[11];
                        f10 = 0.0f;
                        fArr25[13] = 0.0f;
                        fArr25[14] = 4.0f;
                        fArr25[15] = 0.8f;
                    }
                    RuntimeShader runtimeShader4 = gVar.f11965b;
                    if (runtimeShader4 != null) {
                        runtimeShader4.setFloatUniform("u_edge", gVar.f11966e ? f3 : f10);
                    }
                    RuntimeShader runtimeShader5 = gVar.f11965b;
                    if (runtimeShader5 != null) {
                        runtimeShader5.setFloatUniform("u_edgeArray", fArr16);
                    }
                    gVar.f11970i = false;
                } else {
                    paint = paint;
                }
                runtimeShaderJ = gVar.f11965b;
                if (runtimeShaderJ == null) {
                    runtimeShaderJ = te.a.j(gVar.f11964a);
                }
            } else {
                paint = paint;
                runtimeShaderJ = null;
            }
            Paint paint2 = paint;
            paint2.setShader(runtimeShaderJ);
            paint2.setBlendMode(this.c);
            canvas.drawPaint(paint2);
        }
    }

    public final void e(IShadowEdgeEffect$EdgeStyle style) {
        j.g(style, "style");
        g gVar = this.f11941b;
        if (gVar != null && gVar.f11978q != style) {
            gVar.f11978q = style;
            gVar.f11980s = c.d(style, gVar.f11975n);
            gVar.f11970i = true;
        }
        invalidateSelf();
    }

    public final void f(float f3, float f10) {
        g gVar = this.f11941b;
        if (gVar != null) {
            float[] fArr = gVar.f11974m;
            fArr[0] = f3;
            fArr[1] = f10;
            gVar.f11969h = true;
        }
        invalidateSelf();
    }

    public final void g(float f3) {
        g gVar = this.f11941b;
        if (gVar != null) {
            gVar.f11973l = f3;
            gVar.f11969h = true;
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final void h(boolean z10) {
        g gVar = this.f11941b;
        if (gVar != null && gVar.f11975n != z10) {
            gVar.f11975n = z10;
            gVar.f11979r = c.e(gVar.f11977p, z10);
            gVar.f11980s = c.d(gVar.f11978q, gVar.f11975n);
            gVar.f11970i = true;
            gVar.f11969h = true;
        }
        invalidateSelf();
    }

    public final void i(float f3) {
        g gVar = this.f11941b;
        if (gVar != null) {
            gVar.f11972k = f3;
            gVar.f11970i = true;
        }
        invalidateSelf();
    }

    public final void j() {
        g gVar = this.f11941b;
        if (gVar != null) {
            gVar.f11970i = true;
        }
        invalidateSelf();
    }

    public final void k(float f3) {
        g gVar = this.f11941b;
        if (gVar != null) {
            gVar.f11971j = f3;
            gVar.f11970i = true;
        }
        invalidateSelf();
    }

    public final void l(BlendMode blendMode) {
        j.g(blendMode, "blendMode");
        this.c = blendMode;
    }

    public final void m(boolean z10) {
        g gVar = this.f11941b;
        if (gVar != null) {
            gVar.c = z10;
            gVar.f11969h = true;
        }
        invalidateSelf();
    }

    public final void n(IShadowEdgeEffect$ShadowStyle style) {
        j.g(style, "style");
        g gVar = this.f11941b;
        if (gVar != null && gVar.f11977p != style) {
            gVar.f11977p = style;
            gVar.f11979r = c.e(style, gVar.f11975n);
            gVar.f11969h = true;
        }
        invalidateSelf();
    }

    public final void o(float f3) {
        g gVar = this.f11941b;
        if (gVar != null) {
            gVar.f11981t[10] = f3;
            gVar.f11968g = true;
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        j.g(bounds, "bounds");
        super.onBoundsChange(bounds);
        if (bounds.width() < 0 || bounds.height() < 0) {
            return;
        }
        g gVar = this.f11941b;
        if (gVar != null) {
            float fWidth = bounds.width();
            float fHeight = bounds.height();
            float[] fArr = gVar.f11981t;
            fArr[0] = fWidth;
            fArr[1] = fHeight;
            gVar.f11968g = true;
            float fWidth2 = bounds.width();
            float fHeight2 = bounds.height();
            fArr[4] = fWidth2;
            fArr[5] = fHeight2;
            gVar.f11968g = true;
            gVar.f11969h = true;
            gVar.f11970i = true;
            if (getCallback() instanceof View) {
                Drawable.Callback callback = getCallback();
                j.e(callback, "null cannot be cast to non-null type android.view.View");
                Context context = ((View) callback).getContext();
                if (context != null) {
                    float f3 = context.getResources().getDisplayMetrics().density;
                    if (gVar.f11976o != f3) {
                        gVar.f11976o = f3;
                        gVar.f11969h = true;
                        gVar.f11970i = true;
                    }
                }
            }
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
        this.f11940a.setAlpha(i9);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f11940a.setColorFilter(colorFilter);
        invalidateSelf();
    }
}

package h5;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RuntimeShader;
import android.graphics.drawable.Drawable;
import ka.i;
import org.apache.commons.lang3.CharUtils;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f6207a = new Paint(1);
    public boolean d = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f6208b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BlendMode f6209c = BlendMode.SRC_OVER;

    public final void a(float f2) {
        d dVar = this.f6208b;
        if (dVar != null) {
            float[] fArr = dVar.f6237q;
            fArr[6] = f2;
            fArr[7] = f2;
            fArr[8] = f2;
            fArr[9] = f2;
            dVar.f6226e = true;
        }
        invalidateSelf();
    }

    public final void b(float f2, float f10) {
        d dVar = this.f6208b;
        if (dVar != null) {
            float[] fArr = dVar.f6237q;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
            fArr[8] = f10;
            fArr[9] = f2;
            dVar.f6226e = true;
        }
        invalidateSelf();
    }

    public final void c() {
        d dVar = this.f6208b;
        if (dVar != null) {
            dVar.f6224b = 2;
            dVar.f6226e = true;
        }
        invalidateSelf();
    }

    public final void d(b bVar) {
        d dVar = this.f6208b;
        if (dVar != null && dVar.f6234n != bVar) {
            dVar.f6234n = bVar;
            dVar.f6228g = true;
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        RuntimeShader runtimeShader;
        char c5;
        char c10;
        char c11;
        i.e(canvas, "canvas");
        if (this.d && canvas.isHardwareAccelerated()) {
            Paint paint = this.f6207a;
            d dVar = this.f6208b;
            if (dVar != null) {
                boolean z10 = dVar.f6226e;
                runtimeShader = dVar.f6223a;
                if (z10) {
                    runtimeShader.setIntUniform("u_conerType", dVar.f6224b);
                    runtimeShader.setFloatUniform("u_commonArray", dVar.f6237q);
                    dVar.f6226e = false;
                }
                if (dVar.f6227f) {
                    int iOrdinal = dVar.f6233m.ordinal();
                    if (iOrdinal == 0) {
                        dVar.f6235o = dVar.f6232l ? d.f6222z : d.f6216t;
                    } else if (iOrdinal == 1) {
                        dVar.f6235o = dVar.f6232l ? d.A : d.f6217u;
                    } else if (iOrdinal == 2) {
                        dVar.f6235o = dVar.f6232l ? d.B : d.f6218v;
                    }
                    float[] fArr = dVar.f6235o;
                    float f2 = fArr[0];
                    c10 = 15;
                    float[] fArr2 = dVar.f6238r;
                    fArr2[0] = f2;
                    fArr2[1] = fArr[1];
                    fArr2[2] = fArr[2];
                    float f10 = fArr[3];
                    c11 = 14;
                    float[] fArr3 = dVar.f6231k;
                    float f11 = fArr3[0];
                    fArr2[3] = f10 * f11;
                    fArr2[4] = fArr[4] * f11;
                    fArr2[5] = fArr[5] * fArr3[1];
                    float f12 = fArr[6];
                    c5 = CharUtils.CR;
                    float f13 = dVar.j;
                    fArr2[6] = f12 * f13;
                    fArr2[7] = fArr[7];
                    fArr2[8] = fArr[8];
                    fArr2[9] = fArr[9];
                    fArr2[10] = fArr[10];
                    fArr2[11] = fArr[11];
                    fArr2[12] = fArr[12];
                    fArr2[13] = fArr[13] * f13;
                    fArr2[14] = fArr[14];
                    fArr2[15] = fArr[15];
                    runtimeShader.setFloatUniform("u_shadow", dVar.f6225c ? 1.0f : 0.0f);
                    runtimeShader.setFloatUniform("u_shadowArray", fArr2);
                    dVar.f6227f = false;
                } else {
                    c5 = CharUtils.CR;
                    c10 = 15;
                    c11 = 14;
                }
                if (dVar.f6228g) {
                    int iOrdinal2 = dVar.f6234n.ordinal();
                    if (iOrdinal2 == 0) {
                        dVar.f6236p = dVar.f6232l ? d.C : d.f6219w;
                    } else if (iOrdinal2 == 1) {
                        dVar.f6236p = dVar.f6232l ? d.D : d.f6220x;
                    } else if (iOrdinal2 == 2) {
                        dVar.f6236p = dVar.f6232l ? d.E : d.f6221y;
                    }
                    float[] fArr4 = dVar.f6236p;
                    float f14 = fArr4[0];
                    float[] fArr5 = dVar.f6239s;
                    fArr5[0] = f14;
                    fArr5[1] = fArr4[1];
                    fArr5[2] = fArr4[2];
                    float f15 = dVar.f6229h;
                    float f16 = fArr4[3];
                    float f17 = fArr4[4];
                    fArr5[3] = (f15 / (f16 + f17)) * f16;
                    fArr5[4] = (f15 / (fArr4[3] + f17)) * f17;
                    float f18 = fArr4[5];
                    float f19 = fArr4[6];
                    fArr5[5] = (f15 / (f18 + f19)) * f18;
                    fArr5[6] = (f15 / (fArr4[5] + f19)) * f19;
                    float f20 = dVar.f6230i;
                    fArr5[7] = fArr4[7] * f20;
                    fArr5[8] = f20 * fArr4[8];
                    fArr5[9] = fArr4[9];
                    fArr5[10] = fArr4[10];
                    fArr5[11] = fArr4[11];
                    fArr5[12] = fArr4[12];
                    fArr5[c5] = 0.0f;
                    fArr5[c11] = fArr4[c11];
                    fArr5[c10] = fArr4[c10];
                    runtimeShader.setFloatUniform("u_edge", dVar.d ? 1.0f : 0.0f);
                    runtimeShader.setFloatUniform("u_edgeArray", fArr5);
                    dVar.f6228g = false;
                }
            } else {
                runtimeShader = null;
            }
            paint.setShader(runtimeShader);
            paint.setBlendMode(this.f6209c);
            canvas.drawPaint(paint);
        }
    }

    public final void e(float f2, float f10) {
        d dVar = this.f6208b;
        if (dVar != null) {
            float[] fArr = dVar.f6231k;
            fArr[0] = f2;
            fArr[1] = f10;
            dVar.f6227f = true;
        }
        invalidateSelf();
    }

    public final void f(float f2) {
        d dVar = this.f6208b;
        if (dVar != null) {
            dVar.j = f2;
            dVar.f6227f = true;
        }
        invalidateSelf();
    }

    public final void g(boolean z10) {
        d dVar = this.f6208b;
        if (dVar != null && dVar.f6232l != z10) {
            dVar.f6232l = z10;
            dVar.f6228g = true;
            dVar.f6227f = true;
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final void h(float f2) {
        d dVar = this.f6208b;
        if (dVar != null) {
            dVar.f6230i = f2;
            dVar.f6228g = true;
        }
        invalidateSelf();
    }

    public final void i() {
        d dVar = this.f6208b;
        if (dVar != null) {
            dVar.f6228g = true;
        }
        invalidateSelf();
    }

    public final void j(float f2) {
        d dVar = this.f6208b;
        if (dVar != null) {
            dVar.f6229h = f2;
            dVar.f6228g = true;
        }
        invalidateSelf();
    }

    public final void k(BlendMode blendMode) {
        i.e(blendMode, "blendMode");
        this.f6209c = blendMode;
    }

    public final void l(c cVar) {
        d dVar = this.f6208b;
        if (dVar != null && dVar.f6233m != cVar) {
            dVar.f6233m = cVar;
            dVar.f6227f = true;
        }
        invalidateSelf();
    }

    public final void m(float f2) {
        d dVar = this.f6208b;
        if (dVar != null) {
            dVar.f6237q[10] = f2;
            dVar.f6226e = true;
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        i.e(rect, "bounds");
        super.onBoundsChange(rect);
        if (rect.width() < 0 || rect.height() < 0) {
            return;
        }
        d dVar = this.f6208b;
        if (dVar != null) {
            float fWidth = rect.width();
            float fHeight = rect.height();
            float[] fArr = dVar.f6237q;
            fArr[0] = fWidth;
            fArr[1] = fHeight;
            dVar.f6226e = true;
            float fWidth2 = rect.width();
            float fHeight2 = rect.height();
            fArr[4] = fWidth2;
            fArr[5] = fHeight2;
            dVar.f6226e = true;
            dVar.f6227f = true;
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        this.f6207a.setAlpha(i7);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f6207a.setColorFilter(colorFilter);
        invalidateSelf();
    }
}

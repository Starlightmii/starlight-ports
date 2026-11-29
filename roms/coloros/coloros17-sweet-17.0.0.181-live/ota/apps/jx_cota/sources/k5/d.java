package k5;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RuntimeShader;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import ka.i;
import y3.h;

/* JADX INFO: loaded from: classes.dex */
public final class d extends Drawable {
    public boolean d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f6573a = new Paint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f6574b = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6576e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6577f = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f6575c = new c(new a9.a(3, this));

    public final void a() {
        c cVar = this.f6575c;
        if (cVar != null) {
            h hVar = cVar.f6562c;
            if (hVar != null && hVar.f10770h && hVar.l()) {
                hVar.o();
                hVar.j(0.0f);
            }
            h hVar2 = cVar.d;
            if (hVar2 != null && hVar2.f10770h && hVar2.l()) {
                hVar2.o();
                hVar2.j(0.0f);
            }
            h hVar3 = cVar.f6563e;
            if (hVar3 != null && hVar3.f10770h && hVar3.l()) {
                hVar3.o();
                hVar3.j(0.0f);
            }
        }
    }

    public final void b(MotionEvent motionEvent) {
        i.e(motionEvent, "event");
        if (this.f6576e) {
            Rect rect = this.f6574b;
            int iWidth = rect.width();
            int iHeight = rect.height();
            if (iWidth <= 0 || iHeight <= 0) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                int actionIndex = motionEvent.getActionIndex();
                this.f6577f = actionIndex;
                d(motionEvent.getX(actionIndex) / iWidth, motionEvent.getY(this.f6577f) / iHeight);
                c cVar = this.f6575c;
                if (cVar != null) {
                    cVar.a(true);
                    return;
                }
                return;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    d(motionEvent.getX(this.f6577f) / iWidth, motionEvent.getY(this.f6577f) / iHeight);
                    invalidateSelf();
                    return;
                } else if (actionMasked != 3) {
                    return;
                }
            }
            d(motionEvent.getX(this.f6577f) / iWidth, motionEvent.getY(this.f6577f) / iHeight);
            c cVar2 = this.f6575c;
            if (cVar2 != null) {
                cVar2.a(false);
            }
        }
    }

    public final void c(boolean z10) {
        this.f6576e = z10;
        if (z10) {
            return;
        }
        a();
    }

    public final void d(float f2, float f10) {
        c cVar = this.f6575c;
        if (cVar != null) {
            if (cVar.f6565g) {
                if (cVar.d == null) {
                    androidx.recyclerview.widget.f fVar = new androidx.recyclerview.widget.f(2);
                    y3.i iVar = new y3.i();
                    iVar.a(0.15f);
                    iVar.b(0.15f);
                    h hVar = new h(cVar, fVar);
                    hVar.f10778y = iVar;
                    hVar.h(0.01f);
                    cVar.d = hVar;
                }
                if (cVar.f6563e == null) {
                    androidx.recyclerview.widget.f fVar2 = new androidx.recyclerview.widget.f(3);
                    y3.i iVar2 = new y3.i();
                    iVar2.a(0.15f);
                    iVar2.b(0.15f);
                    h hVar2 = new h(cVar, fVar2);
                    hVar2.f10778y = iVar2;
                    hVar2.h(0.01f);
                    cVar.f6563e = hVar2;
                }
                h hVar3 = cVar.d;
                if (hVar3 != null) {
                    hVar3.k(f2);
                }
                h hVar4 = cVar.f6563e;
                if (hVar4 != null) {
                    hVar4.k(f10);
                }
            } else {
                f fVar3 = cVar.f6561b;
                float[] fArr = fVar3.d;
                fArr[0] = f2;
                fArr[1] = f10;
                fVar3.f6596t = true;
            }
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        c cVar;
        i.e(canvas, "canvas");
        if (canvas.isHardwareAccelerated() && (cVar = this.f6575c) != null) {
            Paint paint = this.f6573a;
            f fVar = cVar.f6561b;
            boolean z10 = fVar.f6595s;
            RuntimeShader runtimeShader = fVar.f6579a;
            float[] fArr = fVar.f6580b;
            if (z10) {
                runtimeShader.setFloatUniform("resolution", fArr[0], fArr[1]);
                fVar.f6595s = false;
                fVar.f6596t = true;
            }
            if (fVar.f6596t) {
                float[] fArr2 = fVar.d;
                runtimeShader.setFloatUniform("lightPos", fArr2[0] * fArr[0], fArr2[1] * fArr[1]);
                fVar.f6596t = false;
            }
            if (fVar.f6597u) {
                runtimeShader.setFloatUniform("lightHeight", fVar.f6582e);
                fVar.f6597u = false;
            }
            boolean z11 = fVar.f6598v;
            float f2 = fVar.f6591o;
            if (z11) {
                runtimeShader.setFloatUniform("intensity", fVar.f6583f * f2);
                fVar.f6598v = false;
            }
            if (fVar.f6599w) {
                float[] fArr3 = fVar.f6581c;
                runtimeShader.setFloatUniform("lightColor", fArr3[0], fArr3[1], fArr3[2]);
                fVar.f6599w = false;
            }
            if (fVar.f6600x) {
                runtimeShader.setFloatUniform("ambientStrength", fVar.f6584g);
                fVar.f6600x = false;
            }
            if (fVar.f6601y) {
                runtimeShader.setFloatUniform("diffuseStrength", fVar.f6585h);
                fVar.f6601y = false;
            }
            if (fVar.f6602z) {
                runtimeShader.setFloatUniform("specularStrength", fVar.f6586i);
                fVar.f6602z = false;
            }
            if (fVar.A) {
                runtimeShader.setFloatUniform("shininess", 0.0f);
                fVar.A = false;
            }
            if (fVar.B) {
                runtimeShader.setFloatUniform("lightIntensity", fVar.j);
                fVar.B = false;
            }
            if (fVar.C) {
                runtimeShader.setFloatUniform("lightRadius", fVar.f6587k * f2);
                fVar.C = false;
            }
            if (fVar.D) {
                runtimeShader.setFloatUniform("falloffType", fVar.f6588l);
                fVar.D = false;
            }
            if (fVar.E) {
                runtimeShader.setFloatUniform("falloffExponent", fVar.f6589m);
                fVar.E = false;
            }
            if (fVar.F) {
                runtimeShader.setFloatUniform("blendMode", fVar.f6590n);
                fVar.F = false;
            }
            if (fVar.G) {
                runtimeShader.setFloatUniform("isUseHDR", 0.0f);
                runtimeShader.setFloatUniform("HDRExposure", fVar.f6592p);
                fVar.G = false;
            }
            if (fVar.H) {
                runtimeShader.setFloatUniform("noise_exp", fVar.f6593q);
                fVar.H = false;
            }
            if (fVar.I) {
                runtimeShader.setFloatUniform("ditherN", fVar.f6594r);
                fVar.I = false;
            }
            paint.setShader(runtimeShader);
            paint.setBlendMode(cVar.f6571n);
            canvas.drawPaint(paint);
        }
    }

    public final void e(Context context, b bVar) {
        a aVar;
        i.e(context, "context");
        c cVar = this.f6575c;
        if (cVar != null) {
            switch (bVar.ordinal()) {
                case 0:
                    aVar = !c.b(context) ? c.f6549p : c.f6558y;
                    break;
                case 1:
                    aVar = !c.b(context) ? c.f6550q : c.f6559z;
                    break;
                case 2:
                    aVar = !c.b(context) ? c.f6551r : c.A;
                    break;
                case 3:
                    aVar = !c.b(context) ? c.f6552s : c.B;
                    break;
                case 4:
                    aVar = !c.b(context) ? c.f6553t : c.C;
                    break;
                case 5:
                    aVar = !c.b(context) ? c.f6555v : c.E;
                    break;
                case 6:
                    aVar = !c.b(context) ? c.f6554u : c.D;
                    break;
                case 7:
                    aVar = !c.b(context) ? c.f6556w : c.F;
                    break;
                case 8:
                    aVar = !c.b(context) ? c.f6557x : c.G;
                    break;
                default:
                    throw new a1.c();
            }
            cVar.f6572o = aVar;
            aVar.getClass();
            a aVar2 = cVar.f6572o;
            cVar.f6568k = aVar2.f6537b;
            cVar.f6569l = aVar2.f6538c;
            cVar.f6570m = aVar2.d;
            f fVar = cVar.f6561b;
            fVar.f6582e = aVar2.f6539e;
            fVar.f6597u = true;
            fVar.f6584g = aVar2.f6540f;
            fVar.f6600x = true;
            fVar.f6585h = aVar2.f6541g;
            fVar.f6601y = true;
            fVar.f6594r = aVar2.f6542h;
            fVar.I = true;
            fVar.f6593q = aVar2.f6543i;
            fVar.H = true;
            cVar.f6571n = aVar2.f6536a;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        Drawable.Callback callback = getCallback();
        if (callback instanceof View) {
            ((View) callback).invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        i.e(rect, "bounds");
        super.onBoundsChange(rect);
        this.f6574b.set(rect);
        float fWidth = rect.width();
        float fHeight = rect.height();
        c cVar = this.f6575c;
        if (cVar != null) {
            f fVar = cVar.f6561b;
            float[] fArr = fVar.f6580b;
            fArr[0] = fWidth;
            fArr[1] = fHeight;
            fVar.f6595s = true;
            fVar.f6596t = true;
        }
        invalidateSelf();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z10;
        i.e(iArr, "state");
        int length = iArr.length;
        int i7 = 0;
        while (true) {
            if (i7 >= length) {
                z10 = false;
                break;
            }
            if (iArr[i7] == 16842919) {
                z10 = true;
                break;
            }
            i7++;
        }
        c cVar = this.f6575c;
        if (z10 && !this.d) {
            this.d = true;
            if (cVar != null) {
                cVar.a(true);
            }
        } else if (!z10 && this.d) {
            this.d = false;
            if (cVar != null) {
                cVar.a(false);
            }
        }
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        this.f6573a.setAlpha(i7);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f6573a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspot(float f2, float f10) {
        super.setHotspot(f2, f10);
        Rect rect = this.f6574b;
        d(f2 / rect.width(), f10 / rect.height());
        invalidateSelf();
    }
}

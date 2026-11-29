package com.oplus.systemui.plugins.r8;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.b5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0058b5 extends Drawable {
    public final Paint a = new Paint(1);
    public final Rect b = new Rect();
    public final C0030a5 c = new C0030a5(new com.oplus.systemui.livealert.seedling.source.e(this));
    public boolean d;
    public boolean e;

    public final void a(float f, float f2) {
        C0030a5 c0030a5 = this.c;
        if (c0030a5 != null) {
            if (!c0030a5.h || c0030a5.i == 0.0f) {
                c0030a5.k = f;
                c0030a5.l = f2;
                C0353lm c0353lm = c0030a5.b;
                float[] fArr = c0353lm.d;
                fArr[0] = f;
                fArr[1] = f2;
                c0353lm.n = true;
            } else {
                if (c0030a5.d == null) {
                    B4 b4 = new B4("follow hand X", 1);
                    C0253i5 c0253i5 = new C0253i5();
                    c0253i5.a(0.15f);
                    c0253i5.b(0.35f);
                    C0086c5 c0086c5 = new C0086c5(c0030a5, b4);
                    c0086c5.z = c0253i5;
                    c0086c5.h(1.0E-4f);
                    c0030a5.d = c0086c5;
                }
                if (c0030a5.e == null) {
                    B4 b5 = new B4("follow hand Y", 2);
                    C0253i5 c0253i6 = new C0253i5();
                    c0253i6.a(0.15f);
                    c0253i6.b(0.35f);
                    C0086c5 c0086c6 = new C0086c5(c0030a5, b5);
                    c0086c6.z = c0253i6;
                    c0086c6.h(1.0E-4f);
                    c0030a5.e = c0086c6;
                }
                C0086c5 c0086c7 = c0030a5.d;
                if (c0086c7 != null) {
                    c0086c7.k(f);
                }
                C0086c5 c0086c8 = c0030a5.e;
                if (c0086c8 != null) {
                    c0086c8.k(f2);
                }
            }
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        C0030a5 c0030a5;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (canvas.isHardwareAccelerated() && (c0030a5 = this.c) != null) {
            if (!this.e) {
                if (c0030a5.i == 0.0f) {
                    return;
                }
            }
            Paint paint = this.a;
            C0353lm c0353lm = c0030a5.b;
            c0353lm.a();
            paint.setShader(c0353lm.a);
            paint.setBlendMode(c0030a5.s);
            canvas.drawPaint(paint);
            this.e = false;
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
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.b.set(bounds);
        float fWidth = bounds.width();
        float fHeight = bounds.height();
        C0030a5 c0030a5 = this.c;
        if (c0030a5 != null) {
            C0353lm c0353lm = c0030a5.b;
            float[] fArr = c0353lm.b;
            fArr[0] = fWidth;
            fArr[1] = fHeight;
            c0353lm.m = true;
            c0353lm.n = true;
            c0030a5.m = fWidth;
            c0030a5.n = fHeight;
        }
        invalidateSelf();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] state) {
        boolean z;
        Intrinsics.checkNotNullParameter(state, "state");
        int length = state.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            }
            if (state[i] == 16842919) {
                z = true;
                break;
            }
            i++;
        }
        C0030a5 c0030a5 = this.c;
        if (z && !this.d) {
            this.d = true;
            if (c0030a5 != null) {
                c0030a5.a(true);
            }
        } else if (!z && this.d) {
            this.d = false;
            if (c0030a5 != null) {
                c0030a5.a(false);
            }
        }
        return super.onStateChange(state);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
        Rect rect = this.b;
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        a(f / rect.width(), f2 / rect.height());
        invalidateSelf();
    }
}

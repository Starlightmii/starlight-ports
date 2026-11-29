package s2;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.SparseIntArray;
import com.support.appcompat.R$attr;

/* JADX INFO: loaded from: classes.dex */
public class a extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f12921b;
    public final h c;
    public final h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f12922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12924g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f12925h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f12926i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f12927j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f12928p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f12929r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f12930s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f12931t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f12932u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Path f12933v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public RectF f12934w;

    public a(Context context, int i9) {
        super("COUIMaskEffectDrawable");
        this.f12921b = new Paint(1);
        this.f12923f = true;
        this.f12924g = true;
        this.f12925h = true;
        this.f12926i = true;
        this.f12927j = true;
        this.f12928p = true;
        this.f12930s = 0.0f;
        this.f12931t = 0.0f;
        this.f12932u = 0.7f;
        this.f12929r = i9;
        h hVar = new h(this, null, "hover", a8.e.v(R$attr.couiColorHover, context));
        this.c = hVar;
        h hVar2 = new h(this, null, "focus", a8.e.v(R$attr.couiColorFocus, context));
        this.d = hVar2;
        h hVar3 = new h(this, null, "press", a8.e.v(R$attr.couiColorPress, context));
        this.f12922e = hVar3;
        hVar.e();
        hVar.d();
        hVar2.e();
        hVar2.d();
        hVar3.e();
        hVar3.d();
    }

    @Override // s2.g
    public final void a(Context context) {
        this.c.d = a8.e.v(R$attr.couiColorHover, context);
        this.d.d = a8.e.v(R$attr.couiColorFocus, context);
        this.f12922e.d = a8.e.v(R$attr.couiColorPress, context);
    }

    @Override // s2.g
    public final void b(boolean z10) {
        this.f12923f = z10;
    }

    @Override // s2.f
    public final void c(int i9, boolean z10, boolean z11, boolean z12) {
        this.f12967a.c(i9, z10, z11, z12);
        if (i9 == 1) {
            this.f12922e.a(z11 ? 10000.0f : 0.0f, z12);
        }
        if (i9 == 16843623) {
            this.c.a(z11 ? 10000.0f : 0.0f, z12);
        }
        if (i9 == 16842908) {
            this.d.a(z11 ? 10000.0f : 0.0f, z12);
        }
    }

    @Override // s2.f
    public final void d(int i9) {
        h hVar = this.c;
        h hVar2 = this.d;
        h hVar3 = this.f12922e;
        e eVar = this.f12967a;
        if (i9 == 16842910 && !eVar.g()) {
            hVar3.a(0.0f, false);
            hVar.a(0.0f, false);
            hVar2.a(0.0f, false);
            return;
        }
        if (eVar.g()) {
            if (!this.f12924g || i9 != 1 || eVar.j(1)) {
                boolean z10 = this.f12925h;
                SparseIntArray sparseIntArray = eVar.f12954b;
                if (z10 && i9 == 16843623 && !eVar.j(R.attr.state_hovered)) {
                    hVar.a((eVar.f12957g & sparseIntArray.get(R.attr.state_hovered)) != 0 ? 10000.0f : 0.0f, this.f12923f);
                    return;
                }
                if (this.f12927j && i9 == 16842908 && !eVar.j(R.attr.state_focused)) {
                    if (this.f12929r == 1) {
                        hVar2.a(eVar.h() ? 10000.0f : 0.0f, this.f12923f);
                        return;
                    }
                    return;
                } else {
                    if (this.f12926i && i9 == 16842913 && !eVar.j(R.attr.state_selected) && this.f12929r == 1) {
                        hVar2.a((eVar.f12957g & sparseIntArray.get(R.attr.state_selected)) != 0 ? 10000.0f : 0.0f, this.f12923f);
                        return;
                    }
                    return;
                }
            }
            int i10 = eVar.d;
            if (i10 != 0) {
                if (i10 != 1) {
                    return;
                }
                hVar3.a((eVar.f12957g & eVar.f12954b.get(1)) != 0 ? 10000.0f : 0.0f, false);
                return;
            }
            if ((eVar.f12957g & eVar.f12954b.get(1)) != 0) {
                hVar3.a(10000.0f, true);
                return;
            }
            float f3 = this.f12932u * 10000.0f;
            hVar3.b();
            hVar3.f12964g.f(hVar3.f12961b);
            g1.i iVar = hVar3.f12964g;
            if (!iVar.f9042i) {
                iVar.j(hVar3.f12962e);
                hVar3.f12964g.k(0.0f);
                hVar3.f12963f = f3;
            } else {
                float f10 = hVar3.f12962e;
                if (f10 <= f3) {
                    hVar3.f12963f = f3;
                } else {
                    iVar.j(f10);
                    hVar3.f12964g.k(0.0f);
                }
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.f12967a.f12956f) {
            int i9 = this.f12929r;
            Paint paint = this.f12921b;
            h hVar = this.f12922e;
            h hVar2 = this.c;
            if (i9 == 0) {
                int i10 = hVar2.c;
                if (i10 != 0) {
                    paint.setColor(i10);
                    h(canvas);
                }
                int i11 = hVar.c;
                if (i11 != 0) {
                    paint.setColor(i11);
                    h(canvas);
                    return;
                }
                return;
            }
            if (i9 != 1) {
                return;
            }
            int i12 = hVar2.c;
            if (i12 != 0) {
                paint.setColor(i12);
                h(canvas);
            }
            int i13 = this.d.c;
            if (i13 != 0) {
                paint.setColor(i13);
                h(canvas);
            }
            int i14 = hVar.c;
            if (i14 != 0) {
                paint.setColor(i14);
                h(canvas);
            }
        }
    }

    @Override // s2.g
    public final void g() {
        this.c.a(0.0f, false);
        this.d.a(0.0f, false);
        this.f12922e.a(0.0f, false);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    public final void h(Canvas canvas) {
        Path path = this.f12933v;
        Paint paint = this.f12921b;
        if (path != null) {
            canvas.drawPath(path, paint);
            return;
        }
        RectF rectF = this.f12934w;
        if (rectF != null) {
            canvas.drawRoundRect(rectF, this.f12930s, this.f12931t, paint);
            return;
        }
        Rect bounds = getBounds();
        float fMax = this.f12928p ? Math.max(0, Math.min(bounds.width(), bounds.height())) / 2.0f : 0.0f;
        canvas.drawRoundRect(bounds.left, bounds.top, bounds.right, bounds.bottom, fMax, fMax, paint);
    }

    public final void i(int i9) {
        this.f12922e.d = i9;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}

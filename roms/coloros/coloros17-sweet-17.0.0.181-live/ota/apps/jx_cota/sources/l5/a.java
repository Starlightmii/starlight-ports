package l5;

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
import x1.j;

/* JADX INFO: loaded from: classes.dex */
public class a extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f6952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f6953c;
    public final h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f6954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6955f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6956g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f6957h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6958i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f6959k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6960l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f6961m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f6962n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f6963o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Path f6964p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public RectF f6965q;

    public a(Context context, int i7) {
        super("COUIMaskEffectDrawable");
        this.f6952b = new Paint(1);
        this.f6955f = true;
        this.f6956g = true;
        this.f6957h = true;
        this.f6958i = true;
        this.j = true;
        this.f6959k = true;
        this.f6961m = 0.0f;
        this.f6962n = 0.0f;
        this.f6963o = 0.7f;
        this.f6960l = i7;
        h hVar = new h(this, null, "hover", j.d(context, R$attr.couiColorHover));
        this.f6953c = hVar;
        h hVar2 = new h(this, null, "focus", j.d(context, R$attr.couiColorFocus));
        this.d = hVar2;
        h hVar3 = new h(this, null, "press", j.d(context, R$attr.couiColorPress));
        this.f6954e = hVar3;
        hVar.e();
        hVar.d();
        hVar2.e();
        hVar2.d();
        hVar3.e();
        hVar3.d();
    }

    @Override // l5.g
    public final void a(Context context) {
        this.f6953c.d = j.d(context, R$attr.couiColorHover);
        this.d.d = j.d(context, R$attr.couiColorFocus);
        this.f6954e.d = j.d(context, R$attr.couiColorPress);
    }

    @Override // l5.g
    public final void b(boolean z10) {
        this.f6955f = z10;
    }

    @Override // l5.f
    public final void c(int i7, boolean z10, boolean z11, boolean z12) {
        this.f7001a.c(i7, z10, z11, z12);
        if (i7 == 1) {
            this.f6954e.a(z11 ? 10000.0f : 0.0f, z12);
        }
        if (i7 == 16843623) {
            this.f6953c.a(z11 ? 10000.0f : 0.0f, z12);
        }
        if (i7 == 16842908) {
            this.d.a(z11 ? 10000.0f : 0.0f, z12);
        }
    }

    @Override // l5.f
    public final void d(int i7) {
        h hVar = this.f6953c;
        h hVar2 = this.d;
        h hVar3 = this.f6954e;
        e eVar = this.f7001a;
        if (i7 == 16842910 && !eVar.g()) {
            hVar3.a(0.0f, false);
            hVar.a(0.0f, false);
            hVar2.a(0.0f, false);
            return;
        }
        if (eVar.g()) {
            if (!this.f6956g || i7 != 1 || eVar.i(1)) {
                boolean z10 = this.f6957h;
                SparseIntArray sparseIntArray = eVar.f6987b;
                if (z10 && i7 == 16843623 && !eVar.i(R.attr.state_hovered)) {
                    hVar.a((eVar.f6991g & sparseIntArray.get(R.attr.state_hovered)) != 0 ? 10000.0f : 0.0f, this.f6955f);
                    return;
                }
                if (this.j && i7 == 16842908 && !eVar.i(R.attr.state_focused)) {
                    if (this.f6960l == 1) {
                        hVar2.a(eVar.h() ? 10000.0f : 0.0f, this.f6955f);
                        return;
                    }
                    return;
                } else {
                    if (this.f6958i && i7 == 16842913 && !eVar.i(R.attr.state_selected) && this.f6960l == 1) {
                        hVar2.a((eVar.f6991g & sparseIntArray.get(R.attr.state_selected)) != 0 ? 10000.0f : 0.0f, this.f6955f);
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
                hVar3.a((eVar.f6991g & eVar.f6987b.get(1)) != 0 ? 10000.0f : 0.0f, false);
                return;
            }
            if ((eVar.f6991g & eVar.f6987b.get(1)) != 0) {
                hVar3.a(10000.0f, true);
                return;
            }
            float f2 = this.f6963o * 10000.0f;
            hVar3.b();
            hVar3.f6998g.f(hVar3.f6994b);
            y3.h hVar4 = hVar3.f6998g;
            if (!hVar4.f10770h) {
                hVar4.j(hVar3.f6996e);
                hVar3.f6998g.k(0.0f);
                hVar3.f6997f = f2;
            } else {
                float f10 = hVar3.f6996e;
                if (f10 <= f2) {
                    hVar3.f6997f = f2;
                } else {
                    hVar4.j(f10);
                    hVar3.f6998g.k(0.0f);
                }
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.f7001a.f6990f) {
            int i7 = this.f6960l;
            Paint paint = this.f6952b;
            h hVar = this.f6954e;
            h hVar2 = this.f6953c;
            if (i7 == 0) {
                int i10 = hVar2.f6995c;
                if (i10 != 0) {
                    paint.setColor(i10);
                    g(canvas);
                }
                int i11 = hVar.f6995c;
                if (i11 != 0) {
                    paint.setColor(i11);
                    g(canvas);
                    return;
                }
                return;
            }
            if (i7 != 1) {
                return;
            }
            int i12 = hVar2.f6995c;
            if (i12 != 0) {
                paint.setColor(i12);
                g(canvas);
            }
            int i13 = this.d.f6995c;
            if (i13 != 0) {
                paint.setColor(i13);
                g(canvas);
            }
            int i14 = hVar.f6995c;
            if (i14 != 0) {
                paint.setColor(i14);
                g(canvas);
            }
        }
    }

    public final void g(Canvas canvas) {
        Path path = this.f6964p;
        Paint paint = this.f6952b;
        if (path != null) {
            canvas.drawPath(path, paint);
            return;
        }
        RectF rectF = this.f6965q;
        if (rectF != null) {
            canvas.drawRoundRect(rectF, this.f6961m, this.f6962n, paint);
            return;
        }
        Rect bounds = getBounds();
        float fMax = this.f6959k ? Math.max(0, Math.min(bounds.width(), bounds.height())) / 2.0f : 0.0f;
        canvas.drawRoundRect(bounds.left, bounds.top, bounds.right, bounds.bottom, fMax, fMax, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    public final void h(int i7) {
        this.f6954e.d = i7;
        super.invalidateSelf();
    }

    @Override // l5.g
    public final void reset() {
        this.f6953c.a(0.0f, false);
        this.d.a(0.0f, false);
        this.f6954e.a(0.0f, false);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}

package s2;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.RippleDrawable;
import android.util.SparseIntArray;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;

/* JADX INFO: loaded from: classes.dex */
public final class b extends RippleDrawable implements f, g {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f12935p = {R.attr.state_enabled, R.attr.state_pressed};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f12936r = {R.attr.state_enabled};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f12937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f12938b;
    public final h c;
    public final h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f12939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f12940f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12941g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12942h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12943i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Path f12944j;

    public b(Context context) {
        super(ColorStateList.valueOf(0), null, null);
        this.f12937a = new e("COUIMaskRippleDrawable", this);
        this.f12938b = new Path();
        this.f12939e = new Paint(1);
        this.f12941g = true;
        this.f12940f = getBounds();
        setColor(ColorStateList.valueOf(a8.e.v(R$attr.couiColorPress, context)));
        j(0);
        h hVar = new h(this, null, "hover", a8.e.v(R$attr.couiColorHover, context));
        this.c = hVar;
        h hVar2 = new h(this, null, "focus", a8.e.v(R$attr.couiColorFocus, context));
        this.d = hVar2;
        hVar.d();
        hVar.e();
        hVar2.d();
        hVar2.e();
    }

    public static int i(int i9, Context context) {
        if (i9 == 0) {
            return context.getResources().getDimensionPixelOffset(R$dimen.icon_ripple_bg_radius);
        }
        if (i9 == 1) {
            return context.getResources().getDimensionPixelOffset(R$dimen.checkbox_ripple_bg_radius);
        }
        e2.a.c("COUIMaskRippleDrawable", "wrong mask type!");
        return 0;
    }

    @Override // s2.g
    public final void a(Context context) {
        this.c.d = a8.e.v(R$attr.couiColorHover, context);
        this.d.d = a8.e.v(R$attr.couiColorFocus, context);
        setColor(ColorStateList.valueOf(a8.e.v(R$attr.couiColorPress, context)));
    }

    @Override // s2.g
    public final void b(boolean z10) {
        this.f12941g = z10;
    }

    @Override // s2.f
    public final void c(int i9, boolean z10, boolean z11, boolean z12) {
        this.f12937a.c(i9, z10, z11, z12);
        if (i9 == 16842919) {
            e2.a.f("COUIMaskRippleDrawable", "Lock state press in COUIMaskRippleDrawable is not allowed!");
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
        e eVar = this.f12937a;
        if (eVar.g()) {
            if (i9 == 16842908 && !eVar.j(R.attr.state_focused)) {
                this.d.a(eVar.h() ? 10000.0f : 0.0f, this.f12941g);
                return;
            }
            SparseIntArray sparseIntArray = eVar.f12954b;
            if (i9 == 16843623 && !eVar.j(R.attr.state_hovered)) {
                this.c.a((eVar.f12957g & sparseIntArray.get(R.attr.state_hovered)) != 0 ? 10000.0f : 0.0f, this.f12941g);
                return;
            }
            if (i9 == 16842919) {
                if ((eVar.f12957g & sparseIntArray.get(R.attr.state_pressed)) != 0) {
                    int[] iArr = f12935p;
                    iArr[0] = eVar.g() ? 16842910 : -16842910;
                    super.onStateChange(iArr);
                } else {
                    int[] iArr2 = f12936r;
                    iArr2[0] = eVar.g() ? 16842910 : -16842910;
                    super.onStateChange(iArr2);
                }
                invalidateSelf();
            }
        }
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.f12937a.f12956f) {
            if (this.f12942h == 1) {
                canvas.save();
                Path path = this.f12944j;
                if (path != null) {
                    canvas.clipPath(path);
                } else {
                    Rect bounds = getBounds();
                    float fMax = Math.max(0, Math.min(bounds.width(), bounds.height())) / 2.0f;
                    Path path2 = this.f12938b;
                    path2.reset();
                    path2.addRoundRect(bounds.left, bounds.top, bounds.right, bounds.bottom, fMax, fMax, Path.Direction.CCW);
                    canvas.clipPath(path2);
                }
            }
            int i9 = this.c.c;
            Paint paint = this.f12939e;
            if (i9 != 0) {
                paint.setColor(i9);
                h(canvas);
            }
            int i10 = this.d.c;
            if (i10 != 0) {
                paint.setColor(i10);
                h(canvas);
            }
            super.draw(canvas);
            if (this.f12942h == 1) {
                canvas.restore();
            }
        }
    }

    @Override // s2.f
    public final void e() {
        this.f12937a.e();
    }

    @Override // s2.f
    public final void f() {
        this.f12937a.f();
    }

    @Override // s2.g
    public final void g() {
        this.c.a(0.0f, false);
        this.d.a(0.0f, false);
    }

    public final void h(Canvas canvas) {
        int i9 = this.f12942h;
        Paint paint = this.f12939e;
        if (i9 == 0) {
            Rect rect = this.f12940f;
            canvas.drawCircle(rect.centerX(), rect.centerY(), this.f12943i, paint);
        } else if (i9 == 1) {
            Path path = this.f12944j;
            if (path != null) {
                canvas.drawPath(path, paint);
                return;
            }
            Rect bounds = getBounds();
            float fMax = Math.max(0, Math.min(bounds.width(), bounds.height())) / 2.0f;
            canvas.drawRoundRect(bounds.left, bounds.top, bounds.right, bounds.bottom, fMax, fMax, paint);
        }
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        this.f12937a.getClass();
        return true;
    }

    public final void j(int i9) {
        if (i9 < 0) {
            e2.a.c("COUIMaskRippleDrawable", "radius should larger than 0!");
            return;
        }
        this.f12942h = 0;
        setRadius(i9);
        this.f12943i = i9;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        this.f12937a.l(iArr);
        return false;
    }
}

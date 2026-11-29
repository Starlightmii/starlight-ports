package l5;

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
import x1.j;

/* JADX INFO: loaded from: classes.dex */
public final class b extends RippleDrawable implements f, g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f6966k = {R.attr.state_enabled, R.attr.state_pressed};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f6967l = {R.attr.state_enabled};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f6968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f6969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f6970c;
    public final h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f6971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f6972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6974h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6975i;
    public Path j;

    public b(Context context) {
        super(ColorStateList.valueOf(0), null, null);
        this.f6968a = new e("COUIMaskRippleDrawable", this);
        this.f6969b = new Path();
        this.f6971e = new Paint(1);
        this.f6973g = true;
        this.f6972f = getBounds();
        setColor(ColorStateList.valueOf(j.d(context, R$attr.couiColorPress)));
        i(0);
        h hVar = new h(this, null, "hover", j.d(context, R$attr.couiColorHover));
        this.f6970c = hVar;
        h hVar2 = new h(this, null, "focus", j.d(context, R$attr.couiColorFocus));
        this.d = hVar2;
        hVar.d();
        hVar.e();
        hVar2.d();
        hVar2.e();
    }

    public static int h(Context context, int i7) {
        if (i7 == 0) {
            return context.getResources().getDimensionPixelOffset(R$dimen.icon_ripple_bg_radius);
        }
        if (i7 == 1) {
            return context.getResources().getDimensionPixelOffset(R$dimen.checkbox_ripple_bg_radius);
        }
        w4.a.b("COUIMaskRippleDrawable", "wrong mask type!");
        return 0;
    }

    @Override // l5.g
    public final void a(Context context) {
        this.f6970c.d = j.d(context, R$attr.couiColorHover);
        this.d.d = j.d(context, R$attr.couiColorFocus);
        setColor(ColorStateList.valueOf(j.d(context, R$attr.couiColorPress)));
    }

    @Override // l5.g
    public final void b(boolean z10) {
        this.f6973g = z10;
    }

    @Override // l5.f
    public final void c(int i7, boolean z10, boolean z11, boolean z12) {
        this.f6968a.c(i7, z10, z11, z12);
        if (i7 == 16842919) {
            w4.a.e("COUIMaskRippleDrawable", "Lock state press in COUIMaskRippleDrawable is not allowed!");
        }
        if (i7 == 16843623) {
            this.f6970c.a(z11 ? 10000.0f : 0.0f, z12);
        }
        if (i7 == 16842908) {
            this.d.a(z11 ? 10000.0f : 0.0f, z12);
        }
    }

    @Override // l5.f
    public final void d(int i7) {
        e eVar = this.f6968a;
        if (eVar.g()) {
            if (i7 == 16842908 && !eVar.i(R.attr.state_focused)) {
                this.d.a(eVar.h() ? 10000.0f : 0.0f, this.f6973g);
                return;
            }
            SparseIntArray sparseIntArray = eVar.f6987b;
            if (i7 == 16843623 && !eVar.i(R.attr.state_hovered)) {
                this.f6970c.a((eVar.f6991g & sparseIntArray.get(R.attr.state_hovered)) != 0 ? 10000.0f : 0.0f, this.f6973g);
                return;
            }
            if (i7 == 16842919) {
                if ((eVar.f6991g & sparseIntArray.get(R.attr.state_pressed)) != 0) {
                    int[] iArr = f6966k;
                    iArr[0] = eVar.g() ? 16842910 : -16842910;
                    super.onStateChange(iArr);
                } else {
                    int[] iArr2 = f6967l;
                    iArr2[0] = eVar.g() ? 16842910 : -16842910;
                    super.onStateChange(iArr2);
                }
                invalidateSelf();
            }
        }
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.f6968a.f6990f) {
            if (this.f6974h == 1) {
                canvas.save();
                Path path = this.j;
                if (path != null) {
                    canvas.clipPath(path);
                } else {
                    Rect bounds = getBounds();
                    float fMax = Math.max(0, Math.min(bounds.width(), bounds.height())) / 2.0f;
                    Path path2 = this.f6969b;
                    path2.reset();
                    path2.addRoundRect(bounds.left, bounds.top, bounds.right, bounds.bottom, fMax, fMax, Path.Direction.CCW);
                    canvas.clipPath(path2);
                }
            }
            int i7 = this.f6970c.f6995c;
            Paint paint = this.f6971e;
            if (i7 != 0) {
                paint.setColor(i7);
                g(canvas);
            }
            int i10 = this.d.f6995c;
            if (i10 != 0) {
                paint.setColor(i10);
                g(canvas);
            }
            super.draw(canvas);
            if (this.f6974h == 1) {
                canvas.restore();
            }
        }
    }

    @Override // l5.f
    public final void e() {
        this.f6968a.e();
    }

    @Override // l5.f
    public final void f() {
        this.f6968a.f();
    }

    public final void g(Canvas canvas) {
        int i7 = this.f6974h;
        Paint paint = this.f6971e;
        if (i7 == 0) {
            Rect rect = this.f6972f;
            canvas.drawCircle(rect.centerX(), rect.centerY(), this.f6975i, paint);
        } else if (i7 == 1) {
            Path path = this.j;
            if (path != null) {
                canvas.drawPath(path, paint);
                return;
            }
            Rect bounds = getBounds();
            float fMax = Math.max(0, Math.min(bounds.width(), bounds.height())) / 2.0f;
            canvas.drawRoundRect(bounds.left, bounds.top, bounds.right, bounds.bottom, fMax, fMax, paint);
        }
    }

    public final void i(int i7) {
        if (i7 < 0) {
            w4.a.b("COUIMaskRippleDrawable", "radius should larger than 0!");
            return;
        }
        this.f6974h = 0;
        setRadius(i7);
        this.f6975i = i7;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        this.f6968a.getClass();
        return true;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        this.f6968a.k(iArr);
        return false;
    }

    @Override // l5.g
    public final void reset() {
        this.f6970c.a(0.0f, false);
        this.d.a(0.0f, false);
    }
}

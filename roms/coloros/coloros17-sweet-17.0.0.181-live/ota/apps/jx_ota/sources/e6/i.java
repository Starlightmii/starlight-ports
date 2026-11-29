package e6;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public final class i extends k {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final androidx.recyclerview.widget.g f8661w = new androidx.recyclerview.widget.g("indicatorLevel", 4);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final l f8662r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final androidx.dynamicanimation.animation.j f8663s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final androidx.dynamicanimation.animation.i f8664t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f8665u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f8666v;

    public i(Context context, d dVar, l lVar) {
        super(context, dVar);
        this.f8666v = false;
        this.f8662r = lVar;
        lVar.f8679b = this;
        androidx.dynamicanimation.animation.j jVar = new androidx.dynamicanimation.animation.j();
        this.f8663s = jVar;
        jVar.a();
        jVar.b(50.0f);
        androidx.dynamicanimation.animation.i iVar = new androidx.dynamicanimation.animation.i(this, f8661w);
        this.f8664t = iVar;
        iVar.f1534k = jVar;
        if (this.f8675h != 1.0f) {
            this.f8675h = 1.0f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            l lVar = this.f8662r;
            float fB = b();
            lVar.f8678a.a();
            lVar.a(canvas, fB);
            l lVar2 = this.f8662r;
            Paint paint = this.f8676i;
            lVar2.c(canvas, paint);
            this.f8662r.b(canvas, paint, 0.0f, this.f8665u, e9.a.g(this.f8671b.c[0], this.f8677j));
            canvas.restore();
        }
    }

    @Override // e6.k
    public final boolean f(boolean z10, boolean z11, boolean z12) {
        boolean zF = super.f(z10, z11, z12);
        a aVar = this.c;
        ContentResolver contentResolver = this.f8670a.getContentResolver();
        aVar.getClass();
        float f3 = Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (f3 == 0.0f) {
            this.f8666v = true;
        } else {
            this.f8666v = false;
            this.f8663s.b(50.0f / f3);
        }
        return zF;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f8662r.d();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f8662r.e();
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.f8664t.c();
        this.f8665u = getLevel() / 10000.0f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i9) {
        boolean z10 = this.f8666v;
        androidx.dynamicanimation.animation.i iVar = this.f8664t;
        if (z10) {
            iVar.c();
            this.f8665u = i9 / 10000.0f;
            invalidateSelf();
        } else {
            iVar.f1527b = this.f8665u * 10000.0f;
            iVar.c = true;
            iVar.a(i9);
        }
        return true;
    }
}

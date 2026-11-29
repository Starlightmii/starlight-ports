package s6;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public final class i extends k {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final androidx.recyclerview.widget.f f9002q = new androidx.recyclerview.widget.f(7);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final l f9003l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q0.j f9004m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final q0.i f9005n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f9006o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f9007p;

    public i(Context context, d dVar, l lVar) {
        super(context, dVar);
        this.f9007p = false;
        this.f9003l = lVar;
        lVar.f9020b = this;
        q0.j jVar = new q0.j();
        this.f9004m = jVar;
        jVar.a(1.0f);
        jVar.b(50.0f);
        q0.i iVar = new q0.i(this, f9002q);
        this.f9005n = iVar;
        iVar.f8380r = jVar;
        if (this.f9017h != 1.0f) {
            this.f9017h = 1.0f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            l lVar = this.f9003l;
            float fB = b();
            lVar.f9019a.a();
            lVar.a(canvas, fB);
            l lVar2 = this.f9003l;
            Paint paint = this.f9018i;
            lVar2.c(canvas, paint);
            this.f9003l.b(canvas, paint, 0.0f, this.f9006o, pa.e.c(this.f9012b.f8980c[0], this.j));
            canvas.restore();
        }
    }

    @Override // s6.k
    public final boolean f(boolean z10, boolean z11, boolean z12) {
        boolean zF = super.f(z10, z11, z12);
        a aVar = this.f9013c;
        ContentResolver contentResolver = this.f9011a.getContentResolver();
        aVar.getClass();
        float f2 = Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (f2 == 0.0f) {
            this.f9007p = true;
            return zF;
        }
        this.f9007p = false;
        this.f9004m.b(50.0f / f2);
        return zF;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f9003l.d();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f9003l.e();
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.f9005n.c();
        this.f9006o = getLevel() / 10000.0f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i7) {
        boolean z10 = this.f9007p;
        q0.i iVar = this.f9005n;
        if (z10) {
            iVar.c();
            this.f9006o = i7 / 10000.0f;
            invalidateSelf();
        } else {
            iVar.f8371b = this.f9006o * 10000.0f;
            iVar.f8372c = true;
            float f2 = i7;
            if (iVar.f8374f) {
                iVar.f8381s = f2;
            } else {
                if (iVar.f8380r == null) {
                    iVar.f8380r = new q0.j(f2);
                }
                iVar.f8380r.f8390i = f2;
                iVar.d();
            }
        }
        return true;
    }
}

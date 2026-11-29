package s2;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class c extends LayerDrawable implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12946b;
    public f2.d c;

    public c(Drawable[] drawableArr) {
        super(drawableArr);
        this.f12945a = true;
        this.f12946b = false;
    }

    @Override // s2.g
    public final void a(Context context) {
        for (int i9 = 0; i9 < getNumberOfLayers(); i9++) {
            Object drawable = getDrawable(i9);
            if (drawable instanceof g) {
                ((g) drawable).a(context);
            }
        }
    }

    @Override // s2.g
    public final void b(boolean z10) {
        for (int i9 = 0; i9 < getNumberOfLayers(); i9++) {
            Object drawable = getDrawable(i9);
            if (drawable instanceof g) {
                ((g) drawable).b(z10);
            }
        }
    }

    public final void c(int i9, boolean z10, boolean z11, boolean z12) {
        for (int i10 = 0; i10 < getNumberOfLayers(); i10++) {
            Object drawable = getDrawable(i10);
            if (drawable instanceof f) {
                ((f) drawable).c(i9, z10, z11, z12);
            }
        }
    }

    public final void d(boolean z10) {
        f2.d dVar;
        for (int i9 = 0; i9 < getNumberOfLayers(); i9++) {
            Object drawable = getDrawable(i9);
            if (drawable instanceof f) {
                if (z10) {
                    ((f) drawable).f();
                } else {
                    ((f) drawable).e();
                }
            }
        }
        if (this.f12945a && this.f12946b && (dVar = this.c) != null) {
            dVar.a(z10);
        }
    }

    public final void e(Drawable drawable) {
        if (drawable == this) {
            e2.a.c("StateEffectDrawable", "Set view background failed! Should not set LayerDrawable itself as its child recusively!");
        } else {
            setDrawableByLayerId(getId(0), drawable);
        }
    }

    @Override // s2.g
    public final void g() {
        for (int i9 = 0; i9 < getNumberOfLayers(); i9++) {
            Object drawable = getDrawable(i9);
            if (drawable instanceof g) {
                ((g) drawable).g();
            }
        }
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z10;
        int length = iArr.length;
        int i9 = 0;
        while (true) {
            if (i9 >= length) {
                z10 = false;
                break;
            }
            if (iArr[i9] == 16842910) {
                z10 = true;
                break;
            }
            i9++;
        }
        if (z10 != this.f12945a) {
            this.f12945a = z10;
            if (!z10) {
                f2.d dVar = this.c;
                if (dVar != null) {
                    dVar.a(false);
                }
                g();
            }
        }
        return super.onStateChange(iArr);
    }
}

package l5;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class c extends LayerDrawable implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y4.a f6978c;

    public c(Drawable[] drawableArr) {
        super(drawableArr);
        this.f6976a = true;
        this.f6977b = false;
    }

    @Override // l5.g
    public final void a(Context context) {
        for (int i7 = 0; i7 < getNumberOfLayers(); i7++) {
            Object drawable = getDrawable(i7);
            if (drawable instanceof g) {
                ((g) drawable).a(context);
            }
        }
    }

    @Override // l5.g
    public final void b(boolean z10) {
        for (int i7 = 0; i7 < getNumberOfLayers(); i7++) {
            Object drawable = getDrawable(i7);
            if (drawable instanceof g) {
                ((g) drawable).b(z10);
            }
        }
    }

    public final void c(View view) {
        this.f6977b = true;
        y4.a aVar = this.f6978c;
        if (aVar == null) {
            this.f6978c = new y4.a(view);
        } else {
            aVar.d = view;
        }
    }

    public final void d(int i7, boolean z10, boolean z11, boolean z12) {
        for (int i10 = 0; i10 < getNumberOfLayers(); i10++) {
            Object drawable = getDrawable(i10);
            if (drawable instanceof f) {
                ((f) drawable).c(i7, z10, z11, z12);
            }
        }
    }

    public final void e(boolean z10) {
        y4.a aVar;
        for (int i7 = 0; i7 < getNumberOfLayers(); i7++) {
            Object drawable = getDrawable(i7);
            if (drawable instanceof f) {
                if (z10) {
                    ((f) drawable).f();
                } else {
                    ((f) drawable).e();
                }
            }
        }
        if (this.f6976a && this.f6977b && (aVar = this.f6978c) != null) {
            aVar.a(z10);
        }
    }

    public final void f(Drawable drawable) {
        if (drawable == this) {
            w4.a.b("StateEffectDrawable", "Set view background failed! Should not set LayerDrawable itself as its child recusively!");
        } else {
            setDrawableByLayerId(getId(0), drawable);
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
        int i7 = 0;
        while (true) {
            if (i7 >= length) {
                z10 = false;
                break;
            }
            if (iArr[i7] == 16842910) {
                z10 = true;
                break;
            }
            i7++;
        }
        if (z10 != this.f6976a) {
            this.f6976a = z10;
            if (!z10) {
                y4.a aVar = this.f6978c;
                if (aVar != null) {
                    aVar.a(false);
                }
                reset();
            }
        }
        return super.onStateChange(iArr);
    }

    @Override // l5.g
    public final void reset() {
        for (int i7 = 0; i7 < getNumberOfLayers(); i7++) {
            Object drawable = getDrawable(i7);
            if (drawable instanceof g) {
                ((g) drawable).reset();
            }
        }
    }
}

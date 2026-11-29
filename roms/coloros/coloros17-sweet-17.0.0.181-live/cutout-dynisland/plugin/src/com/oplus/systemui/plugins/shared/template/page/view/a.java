package com.oplus.systemui.plugins.shared.template.page.view;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.oplus.systemui.plugins.shared.template.animator.drawable.b;
import com.oplus.systemui.plugins.shared.template.component.light.f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Drawable implements Drawable.Callback {
    public final b b;
    public final f c;
    public boolean d;
    public boolean e;

    public a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        b bVar = new b(context);
        bVar.setCallback(this);
        this.b = bVar;
        f fVar = new f(context, "DefaultCard");
        fVar.setCallback(this);
        this.c = fVar;
    }

    public final void a() {
        boolean z = this.d;
        b bVar = this.b;
        if (!z || !this.e) {
            bVar.a();
        } else if (bVar.j != 0) {
            AnimatorSet animatorSet = bVar.i;
            if (!animatorSet.isRunning()) {
                bVar.k = true;
                animatorSet.start();
            }
        }
        boolean z2 = this.d;
        f fVar = this.c;
        if (z2) {
            fVar.k();
        } else {
            fVar.i();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.b.draw(canvas);
        this.c.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable who) {
        Intrinsics.checkNotNullParameter(who, "who");
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        this.b.setBounds(bounds);
        this.c.setBounds(bounds);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i) {
        return this.c.onLayoutDirectionChanged(i) || (this.b.onLayoutDirectionChanged(i) || super.onLayoutDirectionChanged(i));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable who, Runnable what, long j) {
        Intrinsics.checkNotNullParameter(who, "who");
        Intrinsics.checkNotNullParameter(what, "what");
        scheduleSelf(what, j);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.b.setAlpha(i);
        this.c.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
        this.c.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable who, Runnable what) {
        Intrinsics.checkNotNullParameter(who, "who");
        Intrinsics.checkNotNullParameter(what, "what");
        unscheduleSelf(what);
    }
}

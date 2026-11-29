package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.oplus.systemui.plugins.R;

/* JADX INFO: loaded from: classes2.dex */
public final class A1 extends SeekBar {
    public final B1 b;

    public A1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarStyle);
        AbstractC0689xn.a(getContext(), this);
        B1 b1 = new B1(this);
        this.b = b1;
        b1.r(attributeSet, R.attr.seekBarStyle);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        B1 b1 = this.b;
        Drawable drawable = b1.h;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        A1 a1 = b1.g;
        if (drawable.setState(a1.getDrawableState())) {
            a1.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.b.h;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.b.D(canvas);
    }
}

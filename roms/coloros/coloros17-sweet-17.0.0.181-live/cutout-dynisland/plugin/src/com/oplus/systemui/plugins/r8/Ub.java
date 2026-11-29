package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class Ub extends View {
    public Ub(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setGuidelineBegin(int i) {
        C0589u7 c0589u7 = (C0589u7) getLayoutParams();
        c0589u7.a = i;
        setLayoutParams(c0589u7);
    }

    public void setGuidelineEnd(int i) {
        C0589u7 c0589u7 = (C0589u7) getLayoutParams();
        c0589u7.b = i;
        setLayoutParams(c0589u7);
    }

    public void setGuidelinePercent(float f) {
        C0589u7 c0589u7 = (C0589u7) getLayoutParams();
        c0589u7.c = f;
        setLayoutParams(c0589u7);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
    }
}

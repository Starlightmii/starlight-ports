package com.coui.appcompat.searchview;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUISearchViewAnimate f4729a;

    public g(COUISearchViewAnimate cOUISearchViewAnimate) {
        this.f4729a = cOUISearchViewAnimate;
    }

    @Override // java.lang.Runnable
    public final void run() {
        COUISearchViewAnimate cOUISearchViewAnimate = this.f4729a;
        cOUISearchViewAnimate.f4653r.getHitRect(cOUISearchViewAnimate.f4645i);
        Rect rect = cOUISearchViewAnimate.f4645i;
        rect.right = cOUISearchViewAnimate.getPaddingStart() + rect.right;
        Rect rect2 = cOUISearchViewAnimate.f4645i;
        rect2.left = cOUISearchViewAnimate.getPaddingStart() + rect2.left;
        Rect rect3 = cOUISearchViewAnimate.f4645i;
        rect3.top = cOUISearchViewAnimate.f4655t.getTop() + rect3.top;
        Rect rect4 = cOUISearchViewAnimate.f4645i;
        rect4.bottom = cOUISearchViewAnimate.f4655t.getTop() + rect4.bottom;
        float fMax = Float.max(0.0f, cOUISearchViewAnimate.f4655t.getMeasuredHeight() - cOUISearchViewAnimate.f4645i.height());
        Rect rect5 = cOUISearchViewAnimate.f4645i;
        float f3 = fMax / 2.0f;
        rect5.top = (int) (rect5.top - f3);
        rect5.bottom = (int) (rect5.bottom + f3);
    }
}

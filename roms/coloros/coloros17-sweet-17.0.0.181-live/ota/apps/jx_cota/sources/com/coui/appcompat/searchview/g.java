package com.coui.appcompat.searchview;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUISearchViewAnimate f3912a;

    public g(COUISearchViewAnimate cOUISearchViewAnimate) {
        this.f3912a = cOUISearchViewAnimate;
    }

    @Override // java.lang.Runnable
    public final void run() {
        COUISearchViewAnimate cOUISearchViewAnimate = this.f3912a;
        cOUISearchViewAnimate.f3850l.getHitRect(cOUISearchViewAnimate.f3848i);
        Rect rect = cOUISearchViewAnimate.f3848i;
        rect.right = cOUISearchViewAnimate.getPaddingStart() + rect.right;
        Rect rect2 = cOUISearchViewAnimate.f3848i;
        rect2.left = cOUISearchViewAnimate.getPaddingStart() + rect2.left;
        Rect rect3 = cOUISearchViewAnimate.f3848i;
        rect3.top = cOUISearchViewAnimate.f3852n.getTop() + rect3.top;
        Rect rect4 = cOUISearchViewAnimate.f3848i;
        rect4.bottom = cOUISearchViewAnimate.f3852n.getTop() + rect4.bottom;
        float fMax = Float.max(0.0f, cOUISearchViewAnimate.f3852n.getMeasuredHeight() - cOUISearchViewAnimate.f3848i.height());
        Rect rect5 = cOUISearchViewAnimate.f3848i;
        float f2 = fMax / 2.0f;
        rect5.top = (int) (rect5.top - f2);
        rect5.bottom = (int) (rect5.bottom + f2);
    }
}

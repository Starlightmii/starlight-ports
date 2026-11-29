package com.oplus.systemui.plugins.r8;

import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.appcompat.widget.ContentFrameLayout;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.j1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0276j1 extends ContentFrameLayout {
    public final /* synthetic */ LayoutInflaterFactory2C0332l1 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0276j1(LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1, X7 x7) {
        super(x7, null);
        this.j = layoutInflaterFactory2C0332l1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.j.k(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (x < -5 || y < -5 || x > getWidth() + 5 || y > getHeight() + 5) {
                LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1 = this.j;
                layoutInflaterFactory2C0332l1.j(layoutInflaterFactory2C0332l1.q(0), true);
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setBackgroundResource(int i) {
        setBackgroundDrawable(fr.u(getContext(), i));
    }
}

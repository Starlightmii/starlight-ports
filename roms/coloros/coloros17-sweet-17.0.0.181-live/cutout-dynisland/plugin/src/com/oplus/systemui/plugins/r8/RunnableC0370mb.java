package com.oplus.systemui.plugins.r8;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.mb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC0370mb implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ AbstractViewOnTouchListenerC0398nb c;

    public /* synthetic */ RunnableC0370mb(AbstractViewOnTouchListenerC0398nb abstractViewOnTouchListenerC0398nb, int i) {
        this.b = i;
        this.c = abstractViewOnTouchListenerC0398nb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                ViewParent parent = this.c.e.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                AbstractViewOnTouchListenerC0398nb abstractViewOnTouchListenerC0398nb = this.c;
                abstractViewOnTouchListenerC0398nb.a();
                View view = abstractViewOnTouchListenerC0398nb.e;
                if (view.isEnabled() && !view.isLongClickable() && abstractViewOnTouchListenerC0398nb.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    abstractViewOnTouchListenerC0398nb.h = true;
                    break;
                }
                break;
        }
    }
}

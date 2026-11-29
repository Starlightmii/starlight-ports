package com.oplus.systemui.plugins.r8;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class Ie implements View.OnTouchListener {
    public final /* synthetic */ Je b;

    public Ie(Je je) {
        this.b = je;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C0639w1 c0639w1;
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        Je je = this.b;
        if (action == 0 && (c0639w1 = je.z) != null && c0639w1.isShowing() && x >= 0 && x < je.z.getWidth() && y >= 0 && y < je.z.getHeight()) {
            je.v.postDelayed(je.r, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        je.v.removeCallbacks(je.r);
        return false;
    }
}

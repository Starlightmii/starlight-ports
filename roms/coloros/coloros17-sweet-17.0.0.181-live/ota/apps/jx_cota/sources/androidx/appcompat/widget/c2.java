package androidx.appcompat.widget;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class c2 implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d2 f671a;

    public c2(d2 d2Var) {
        this.f671a = d2Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        j0 j0Var;
        int action = motionEvent.getAction();
        int x5 = (int) motionEvent.getX();
        int y5 = (int) motionEvent.getY();
        d2 d2Var = this.f671a;
        if (action == 0 && (j0Var = d2Var.f706y) != null && j0Var.isShowing() && x5 >= 0 && x5 < d2Var.f706y.getWidth() && y5 >= 0 && y5 < d2Var.f706y.getHeight()) {
            d2Var.f702u.postDelayed(d2Var.f698q, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        d2Var.f702u.removeCallbacks(d2Var.f698q);
        return false;
    }
}

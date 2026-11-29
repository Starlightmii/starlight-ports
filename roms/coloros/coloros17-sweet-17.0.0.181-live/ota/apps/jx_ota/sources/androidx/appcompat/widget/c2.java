package androidx.appcompat.widget;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class c2 implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d2 f720a;

    public c2(d2 d2Var) {
        this.f720a = d2Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        h0 h0Var;
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y6 = (int) motionEvent.getY();
        d2 d2Var = this.f720a;
        if (action == 0 && (h0Var = d2Var.E) != null && h0Var.isShowing() && x >= 0 && x < d2Var.E.getWidth() && y6 >= 0 && y6 < d2Var.E.getHeight()) {
            d2Var.A.postDelayed(d2Var.f741w, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        d2Var.A.removeCallbacks(d2Var.f741w);
        return false;
    }
}

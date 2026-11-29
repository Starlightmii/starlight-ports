package k6;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Dialog f6603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6605c;

    public a(Dialog dialog, Rect rect) {
        this.f6603a = dialog;
        this.f6604b = rect.left;
        this.f6605c = rect.top;
        ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = viewFindViewById.getLeft() + this.f6604b;
        int width = viewFindViewById.getWidth() + left;
        int top = viewFindViewById.getTop() + this.f6605c;
        if (new RectF(left, top, width, viewFindViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        view.performClick();
        return this.f6603a.onTouchEvent(motionEventObtain);
    }
}

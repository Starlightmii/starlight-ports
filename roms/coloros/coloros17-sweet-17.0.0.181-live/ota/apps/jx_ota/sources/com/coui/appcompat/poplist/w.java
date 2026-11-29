package com.coui.appcompat.poplist;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import com.customer.feedback.sdk.widget.ContainerView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4139a;

    public /* synthetic */ w(int i9) {
        this.f4139a = i9;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f4139a) {
            case 0:
                if (view == null) {
                    return false;
                }
                Drawable background = view.getBackground();
                if (motionEvent.getActionMasked() == 0 && (background instanceof s2.a)) {
                    ((s2.a) background).f();
                }
                if ((motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) || !(background instanceof s2.a)) {
                    return false;
                }
                ((s2.a) background).e();
                return false;
            case 1:
                if (motionEvent.getAction() != 0) {
                    return false;
                }
                view.performHapticFeedback(302);
                return false;
            default:
                return ContainerView.feedbacka(view, motionEvent);
        }
    }
}

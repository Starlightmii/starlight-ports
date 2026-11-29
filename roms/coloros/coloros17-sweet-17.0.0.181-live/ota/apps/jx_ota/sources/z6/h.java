package z6;

import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class h extends LinkMovementMethod implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f13788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MotionEvent f13789b;

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public final boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        this.f13789b = motionEvent;
        boolean zOnTouchEvent = super.onTouchEvent(textView, spannable, motionEvent);
        if (motionEvent.getAction() == 0) {
            this.f13788a = Selection.getSelectionStart(spannable) != -1;
        } else {
            this.f13788a = zOnTouchEvent;
        }
        return zOnTouchEvent;
    }
}

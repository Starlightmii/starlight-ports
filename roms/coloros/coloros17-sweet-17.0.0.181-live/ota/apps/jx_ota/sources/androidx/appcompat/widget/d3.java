package androidx.appcompat.widget;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class d3 extends TouchDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f745b;
    public final Rect c;
    public final Rect d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f747f;

    public d3(Rect rect, Rect rect2, View view) {
        super(rect, view);
        int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.f746e = scaledTouchSlop;
        Rect rect3 = new Rect();
        this.f745b = rect3;
        Rect rect4 = new Rect();
        this.d = rect4;
        Rect rect5 = new Rect();
        this.c = rect5;
        rect3.set(rect);
        rect4.set(rect);
        int i9 = -scaledTouchSlop;
        rect4.inset(i9, i9);
        rect5.set(rect2);
        this.f744a = view;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003e  */
    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        int x = (int) motionEvent.getX();
        int y6 = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z12 = true;
        if (action != 0) {
            if (action == 1 || action == 2) {
                z11 = this.f747f;
                if (z11 && !this.d.contains(x, y6)) {
                    z12 = z11;
                    z10 = false;
                }
            } else if (action != 3) {
                z10 = true;
                z12 = false;
            } else {
                z11 = this.f747f;
                this.f747f = false;
            }
            z12 = z11;
            z10 = true;
        } else if (this.f745b.contains(x, y6)) {
            this.f747f = true;
            z10 = true;
        } else {
            z10 = true;
            z12 = false;
        }
        if (!z12) {
            return false;
        }
        Rect rect = this.c;
        View view = this.f744a;
        if (!z10 || rect.contains(x, y6)) {
            motionEvent.setLocation(x - rect.left, y6 - rect.top);
        } else {
            motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
        }
        return view.dispatchTouchEvent(motionEvent);
    }
}

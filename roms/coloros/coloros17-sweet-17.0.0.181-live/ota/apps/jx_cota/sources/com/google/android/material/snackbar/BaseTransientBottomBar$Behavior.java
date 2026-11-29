package com.google.android.material.snackbar;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import r7.b;
import x6.a;

/* JADX INFO: loaded from: classes.dex */
public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior<View> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f4701g;

    public BaseTransientBottomBar$Behavior() {
        a aVar = new a();
        this.d = Math.min(Math.max(0.0f, 0.1f), 1.0f);
        this.f4235e = Math.min(Math.max(0.0f, 0.6f), 1.0f);
        this.f4234c = 0;
        this.f4701g = aVar;
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior
    public final boolean a(View view) {
        this.f4701g.getClass();
        return view instanceof BaseTransientBottomBar$SnackbarBaseLayout;
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior, v.b
    public final boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        this.f4701g.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                if (b.f8509b == null) {
                    b.f8509b = new b(12);
                }
                synchronized (b.f8509b.f8510a) {
                }
            }
        } else if (coordinatorLayout.u(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
            if (b.f8509b == null) {
                b.f8509b = new b(12);
            }
            synchronized (b.f8509b.f8510a) {
            }
        }
        return super.onInterceptTouchEvent(coordinatorLayout, view, motionEvent);
    }
}

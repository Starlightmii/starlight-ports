package com.google.android.material.snackbar;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.datatransport.runtime.dagger.internal.c;
import com.google.android.material.behavior.SwipeDismissBehavior;
import te.a;

/* JADX INFO: loaded from: classes.dex */
public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior<View> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f5714g;

    public BaseTransientBottomBar$Behavior() {
        a aVar = new a(18);
        this.d = Math.min(Math.max(0.0f, 0.1f), 1.0f);
        this.f5315e = Math.min(Math.max(0.0f, 0.6f), 1.0f);
        this.c = 0;
        this.f5714g = aVar;
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior
    public final boolean a(View view) {
        this.f5714g.getClass();
        return view instanceof BaseTransientBottomBar$SnackbarBaseLayout;
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior, p.b
    public final boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        this.f5714g.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                if (c.f4938b == null) {
                    c.f4938b = new c();
                }
                synchronized (c.f4938b.f4939a) {
                }
            }
        } else if (coordinatorLayout.u(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
            if (c.f4938b == null) {
                c.f4938b = new c();
            }
            synchronized (c.f4938b.f4939a) {
            }
        }
        return super.onInterceptTouchEvent(coordinatorLayout, view, motionEvent);
    }
}

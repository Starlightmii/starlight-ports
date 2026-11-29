package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import e6.a;
import i0.o0;
import java.util.WeakHashMap;
import o0.e;
import v.b;
import y8.c;

/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f4232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4234c = 2;
    public float d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4235e = 0.5f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f4236f = new a(this);

    public boolean a(View view) {
        return true;
    }

    @Override // v.b
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zU = this.f4233b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zU = coordinatorLayout.u(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f4233b = zU;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f4233b = false;
        }
        if (!zU) {
            return false;
        }
        if (this.f4232a == null) {
            this.f4232a = new e(coordinatorLayout.getContext(), coordinatorLayout, this.f4236f);
        }
        return this.f4232a.t(motionEvent);
    }

    @Override // v.b
    public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i7) {
        WeakHashMap weakHashMap = o0.f6329a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            o0.h(view, 1048576);
            o0.e(view, 0);
            if (a(view)) {
                o0.i(view, j0.b.f6399l, new c(8, this));
            }
        }
        return false;
    }

    @Override // v.b
    public final boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        e eVar = this.f4232a;
        if (eVar == null) {
            return false;
        }
        eVar.m(motionEvent);
        return true;
    }
}

package com.google.android.material.behavior;

import a0.c;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.e0;
import androidx.core.view.t0;
import androidx.customview.widget.g;
import java.util.WeakHashMap;
import p.b;
import p5.a;

/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f5313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5314b;
    public int c = 2;
    public float d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f5315e = 0.5f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f5316f = new a(this);

    public boolean a(View view) {
        return true;
    }

    @Override // p.b
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zU = this.f5314b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zU = coordinatorLayout.u(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f5314b = zU;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f5314b = false;
        }
        if (!zU) {
            return false;
        }
        if (this.f5313a == null) {
            this.f5313a = new g(coordinatorLayout.getContext(), coordinatorLayout, this.f5316f);
        }
        return this.f5313a.r(motionEvent);
    }

    @Override // p.b
    public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i9) {
        WeakHashMap weakHashMap = t0.f1408a;
        if (e0.c(view) == 0) {
            e0.s(view, 1);
            t0.h(view, 1048576);
            t0.e(view, 0);
            if (a(view)) {
                t0.i(view, c.f25l, new w9.a(this));
            }
        }
        return false;
    }

    @Override // p.b
    public final boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        g gVar = this.f5313a;
        if (gVar == null) {
            return false;
        }
        gVar.k(motionEvent);
        return true;
    }
}

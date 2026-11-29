package com.oplus.systemui.plugins.seedling.capsule.ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.oplus.systemui.plugins.common.util.o;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class FakePluginFrame extends FrameLayout {
    public View b;
    public int c;
    public Boolean d;
    public boolean e;
    public final c f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.oplus.systemui.plugins.seedling.capsule.ui.view.c] */
    public FakePluginFrame(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new ViewTreeObserver.OnDrawListener() { // from class: com.oplus.systemui.plugins.seedling.capsule.ui.view.c
            @Override // android.view.ViewTreeObserver.OnDrawListener
            public final void onDraw() {
                FakePluginFrame fakePluginFrame = this.a;
                if (fakePluginFrame.e && fakePluginFrame.a()) {
                    fakePluginFrame.invalidate();
                }
            }
        };
    }

    public final boolean a() {
        Object parent = getParent();
        View view = parent instanceof View ? (View) parent : null;
        boolean z = view != null && view.getVisibility() == 0;
        Object parent2 = getParent();
        View view2 = parent2 instanceof View ? (View) parent2 : null;
        boolean z2 = z && (((view2 != null ? view2.getAlpha() : 0.0f) > 0.0f ? 1 : ((view2 != null ? view2.getAlpha() : 0.0f) == 0.0f ? 0 : -1)) > 0);
        if (!Intrinsics.areEqual(this.d, Boolean.valueOf(z2))) {
            this.d = Boolean.valueOf(z2);
            o.d("Capsule", "FakePluginFrame", "isFakeContainerActive=" + z2 + " parent=" + getParent() + " this=" + this, null, 8);
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        View view = this.b;
        if (view != null) {
            if (!this.e || !a()) {
                view = null;
            }
            if (view != null) {
                float f = this.c;
                int iSave = canvas.save();
                canvas.translate(f, 0.0f);
                try {
                    view.draw(canvas);
                    canvas.restoreToCount(iSave);
                } catch (Throwable th) {
                    canvas.restoreToCount(iSave);
                    throw th;
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public final Boolean getLastFakeContainerActive() {
        return this.d;
    }

    public final boolean getShouldInvalidate() {
        return this.e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ViewTreeObserver viewTreeObserver;
        super.onAttachedToWindow();
        View view = this.b;
        if (view == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnDrawListener(this.f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver;
        super.onDetachedFromWindow();
        View view = this.b;
        if (view == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.removeOnDrawListener(this.f);
    }

    public final void setCapsuleContainerRoot(View view) {
        View view2;
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        o.d("Capsule", "FakePluginFrame", "setCapsuleContainerRoot " + view, null, 8);
        View view3 = this.b;
        c cVar = this.f;
        if (view3 != null && (viewTreeObserver2 = view3.getViewTreeObserver()) != null) {
            viewTreeObserver2.removeOnDrawListener(cVar);
        }
        this.b = view;
        if (!isAttachedToWindow() || (view2 = this.b) == null || (viewTreeObserver = view2.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnDrawListener(cVar);
    }

    public final void setLastFakeContainerActive(Boolean bool) {
        this.d = bool;
    }

    public final void setShouldInvalidate(boolean z) {
        this.e = z;
    }
}

package com.google.android.setupdesign.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class StickyHeaderRecyclerView extends HeaderRecyclerView {
    public View c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f5996e;

    public StickyHeaderRecyclerView(Context context) {
        super(context);
        this.d = 0;
        this.f5996e = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y6 = motionEvent.getY();
        RectF rectF = this.f5996e;
        if (!rectF.contains(x, y6)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        motionEvent.offsetLocation(-rectF.left, -rectF.top);
        return getHeader().dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.c != null) {
            View header = getHeader();
            int iSave = canvas.save();
            View view = header != null ? header : this.c;
            int top = header != null ? this.c.getTop() : 0;
            int top2 = view.getTop() + top;
            int i9 = this.d;
            RectF rectF = this.f5996e;
            if (top2 < i9 || !view.isShown()) {
                rectF.set(0.0f, (-top) + this.d, view.getWidth(), (view.getHeight() - top) + this.d);
                canvas.translate(0.0f, rectF.top);
                canvas.clipRect(0, 0, view.getWidth(), view.getHeight());
                view.draw(canvas);
            } else {
                rectF.setEmpty();
            }
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        if (getFitsSystemWindows()) {
            this.d = windowInsets.getSystemWindowInsetTop();
            windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), 0, windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return windowInsets;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        View header;
        View header2;
        super.onLayout(z10, i9, i10, i11, i12);
        if (this.c == null && (header2 = getHeader()) != null) {
            this.c = header2.findViewWithTag("sticky");
        }
        if (this.c == null || (header = getHeader()) == null || header.getHeight() != 0) {
            return;
        }
        header.layout(0, -header.getMeasuredHeight(), header.getMeasuredWidth(), 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        if (this.c != null) {
            measureChild(getHeader(), i9, i10);
        }
    }

    public StickyHeaderRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = 0;
        this.f5996e = new RectF();
    }

    public StickyHeaderRecyclerView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.d = 0;
        this.f5996e = new RectF();
    }
}

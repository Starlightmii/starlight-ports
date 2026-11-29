package com.google.android.setupdesign.view;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.widget.ListView;
import com.google.android.setupdesign.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class StickyHeaderListView extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f5994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f5995b;
    public int c;
    public final RectF d;

    public StickyHeaderListView(Context context) {
        super(context);
        this.c = 0;
        this.d = new RectF();
        a(null, R.attr.listViewStyle);
    }

    public final void a(AttributeSet attributeSet, int i9) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.SudStickyHeaderListView, i9, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SudStickyHeaderListView_sudHeader, 0);
        if (resourceId != 0) {
            addHeaderView(LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false), null, false);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y6 = motionEvent.getY();
        RectF rectF = this.d;
        if (!rectF.contains(x, y6)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        motionEvent.offsetLocation(-rectF.left, -rectF.top);
        return this.f5995b.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.AbsListView, android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f5994a != null) {
            int iSave = canvas.save();
            View view = this.f5995b;
            View view2 = view != null ? view : this.f5994a;
            int top = view != null ? this.f5994a.getTop() : 0;
            int top2 = view2.getTop() + top;
            int i9 = this.c;
            RectF rectF = this.d;
            if (top2 < i9 || !view2.isShown()) {
                rectF.set(0.0f, (-top) + this.c, view2.getWidth(), (view2.getHeight() - top) + this.c);
                canvas.translate(0.0f, rectF.top);
                canvas.clipRect(0, 0, view2.getWidth(), view2.getHeight());
                view2.draw(canvas);
            } else {
                rectF.setEmpty();
            }
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        if (getFitsSystemWindows()) {
            this.c = windowInsets.getSystemWindowInsetTop();
            windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), 0, windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return windowInsets;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        int i9 = this.f5994a != null ? 1 : 0;
        accessibilityEvent.setItemCount(accessibilityEvent.getItemCount() - i9);
        accessibilityEvent.setFromIndex(Math.max(accessibilityEvent.getFromIndex() - i9, 0));
        accessibilityEvent.setToIndex(Math.max(accessibilityEvent.getToIndex() - i9, 0));
    }

    @Override // android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        if (this.f5994a == null) {
            this.f5994a = findViewWithTag("sticky");
            this.f5995b = findViewWithTag("stickyContainer");
        }
    }

    public StickyHeaderListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = 0;
        this.d = new RectF();
        a(attributeSet, R.attr.listViewStyle);
    }

    public StickyHeaderListView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.c = 0;
        this.d = new RectF();
        a(attributeSet, i9);
    }
}

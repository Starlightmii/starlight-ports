package com.coui.appcompat.dialog.widget;

import a8.m;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.scrollview.COUINestedScrollView;
import com.support.dialog.R$dimen;
import com.support.scrollview.R$styleable;
import p4.e;
import r4.b;
import r8.y;

/* JADX INFO: loaded from: classes.dex */
public class COUIMaxHeightNestedScrollView extends COUINestedScrollView {
    public int A0;
    public int B0;
    public final int C0;
    public final int D0;
    public b E0;
    public boolean F0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final int f3205y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final int f3206z0;

    public COUIMaxHeightNestedScrollView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i7 = this.C0;
        if (i7 != 0) {
            this.A0 = getContext().getResources().getDimensionPixelSize(i7);
        } else {
            this.A0 = this.f3205y0;
        }
        int i10 = this.D0;
        if (i10 != 0) {
            this.B0 = getContext().getResources().getDimensionPixelSize(i10);
        } else {
            this.B0 = this.f3206z0;
        }
        b bVar = this.E0;
        if (bVar != null) {
            y yVar = (y) bVar;
            e eVar = (e) yVar.f8692c;
            ((ViewGroup) yVar.f8691b).setPadding(0, eVar.getContext().getResources().getDimensionPixelOffset(R$dimen.bottom_dialog_scroll_padding_top), 0, eVar.getContext().getResources().getDimensionPixelOffset(R$dimen.bottom_dialog_scroll_padding_bottom));
        }
    }

    @Override // com.coui.appcompat.scrollview.COUINestedScrollView, androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.F0 || canScrollVertically(-1) || canScrollVertically(1)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        super.onMeasure(i7, i10);
        int measuredHeight = getMeasuredHeight();
        int i11 = this.B0;
        if (i11 > 0) {
            measuredHeight = Math.max(measuredHeight, i11);
        }
        int i12 = this.A0;
        if (i12 > 0) {
            measuredHeight = Math.min(i12, measuredHeight);
        }
        if (measuredHeight != getMeasuredHeight()) {
            super.onMeasure(i7, View.MeasureSpec.makeMeasureSpec(Math.min(this.A0, measuredHeight), 1073741824));
        }
    }

    public void setConfigChangeListener(b bVar) {
        this.E0 = bVar;
    }

    public void setInterceptWhenCannotScroll(boolean z10) {
        this.F0 = z10;
    }

    public void setMaxHeight(int i7) {
        this.A0 = i7;
        if (isInLayout()) {
            post(new m(15, this));
        } else {
            requestLayout();
        }
    }

    public void setMinHeight(int i7) {
        this.B0 = i7;
        requestLayout();
    }

    public COUIMaxHeightNestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIMaxHeightNestedScrollView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.F0 = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIMaxHeightScrollView);
        int i10 = R$styleable.COUIMaxHeightScrollView_scrollViewMaxHeight;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(i10, 0);
        this.C0 = resourceId;
        int i11 = R$styleable.COUIMaxHeightScrollView_scrollViewMinHeight;
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(i11, 0);
        this.D0 = resourceId2;
        if (resourceId != 0) {
            this.A0 = context.getResources().getDimensionPixelSize(resourceId);
        } else {
            this.A0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(i10, 0);
        }
        if (resourceId2 != 0) {
            this.B0 = context.getResources().getDimensionPixelSize(resourceId2);
        } else {
            this.B0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(i11, 0);
        }
        this.F0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIMaxHeightScrollView_scrollViewInterceptWhenCannotScroll, false);
        typedArrayObtainStyledAttributes.recycle();
        this.f3205y0 = this.A0;
        this.f3206z0 = this.B0;
    }
}

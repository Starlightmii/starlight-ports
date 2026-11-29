package com.coui.appcompat.dialog.widget;

import a8.d;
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
import w1.e;
import z1.c;

/* JADX INFO: loaded from: classes.dex */
public class COUIMaxHeightNestedScrollView extends COUINestedScrollView {
    public final int E0;
    public final int F0;
    public int G0;
    public int H0;
    public final int I0;
    public final int J0;
    public c K0;
    public boolean L0;

    public COUIMaxHeightNestedScrollView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i9 = this.I0;
        if (i9 != 0) {
            this.G0 = getContext().getResources().getDimensionPixelSize(i9);
        } else {
            this.G0 = this.E0;
        }
        int i10 = this.J0;
        if (i10 != 0) {
            this.H0 = getContext().getResources().getDimensionPixelSize(i10);
        } else {
            this.H0 = this.F0;
        }
        c cVar = this.K0;
        if (cVar != null) {
            d dVar = (d) cVar;
            e eVar = (e) dVar.c;
            ((ViewGroup) dVar.f167b).setPadding(0, ((androidx.appcompat.app.e) eVar.f477b).f399a.getResources().getDimensionPixelOffset(R$dimen.bottom_dialog_scroll_padding_top), 0, ((androidx.appcompat.app.e) eVar.f477b).f399a.getResources().getDimensionPixelOffset(R$dimen.bottom_dialog_scroll_padding_bottom));
        }
    }

    @Override // com.coui.appcompat.scrollview.COUINestedScrollView, androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.L0 || canScrollVertically(-1) || canScrollVertically(1)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        int measuredHeight = getMeasuredHeight();
        int i11 = this.H0;
        if (i11 > 0) {
            measuredHeight = Math.max(measuredHeight, i11);
        }
        int i12 = this.G0;
        if (i12 > 0) {
            measuredHeight = Math.min(i12, measuredHeight);
        }
        if (measuredHeight != getMeasuredHeight()) {
            super.onMeasure(i9, View.MeasureSpec.makeMeasureSpec(Math.min(this.G0, measuredHeight), 1073741824));
        }
    }

    public void setConfigChangeListener(c cVar) {
        this.K0 = cVar;
    }

    public void setInterceptWhenCannotScroll(boolean z10) {
        this.L0 = z10;
    }

    public void setMaxHeight(int i9) {
        this.G0 = i9;
        if (isInLayout()) {
            post(new db.d(this, 29));
        } else {
            requestLayout();
        }
    }

    public void setMinHeight(int i9) {
        this.H0 = i9;
        requestLayout();
    }

    public COUIMaxHeightNestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIMaxHeightNestedScrollView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.L0 = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIMaxHeightScrollView);
        int i10 = R$styleable.COUIMaxHeightScrollView_scrollViewMaxHeight;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(i10, 0);
        this.I0 = resourceId;
        int i11 = R$styleable.COUIMaxHeightScrollView_scrollViewMinHeight;
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(i11, 0);
        this.J0 = resourceId2;
        if (resourceId != 0) {
            this.G0 = context.getResources().getDimensionPixelSize(resourceId);
        } else {
            this.G0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(i10, 0);
        }
        if (resourceId2 != 0) {
            this.H0 = context.getResources().getDimensionPixelSize(resourceId2);
        } else {
            this.H0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(i11, 0);
        }
        this.L0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIMaxHeightScrollView_scrollViewInterceptWhenCannotScroll, false);
        typedArrayObtainStyledAttributes.recycle();
        this.E0 = this.G0;
        this.F0 = this.H0;
    }
}

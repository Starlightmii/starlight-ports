package com.google.android.material.navigationrail;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.l3;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.navigation.NavigationBarMenuView;
import com.google.android.material.navigation.NavigationBarView;
import r6.b;

/* JADX INFO: loaded from: classes.dex */
public class NavigationRailView extends NavigationBarView {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4642g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f4643h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Boolean f4644i;
    public final Boolean j;

    public NavigationRailView(Context context) {
        this(context, null);
    }

    private NavigationRailMenuView getNavigationRailMenuView() {
        return (NavigationRailMenuView) getMenuView();
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public final NavigationBarMenuView a(Context context) {
        return new NavigationRailMenuView(context);
    }

    public View getHeaderView() {
        return this.f4643h;
    }

    public int getItemMinimumHeight() {
        return ((NavigationRailMenuView) getMenuView()).getItemMinimumHeight();
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getMaxItemCount() {
        return 7;
    }

    public int getMenuGravity() {
        return getNavigationRailMenuView().getMenuGravity();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        super.onLayout(z10, i7, i10, i11, i12);
        NavigationRailMenuView navigationRailMenuView = getNavigationRailMenuView();
        View view = this.f4643h;
        int i13 = 0;
        boolean z11 = (view == null || view.getVisibility() == 8) ? false : true;
        int i14 = this.f4642g;
        if (z11) {
            int bottom = this.f4643h.getBottom() + i14;
            int top = navigationRailMenuView.getTop();
            if (top < bottom) {
                i13 = bottom - top;
            }
        } else if ((navigationRailMenuView.F.gravity & 112) == 48) {
            i13 = i14;
        }
        if (i13 > 0) {
            navigationRailMenuView.layout(navigationRailMenuView.getLeft(), navigationRailMenuView.getTop() + i13, navigationRailMenuView.getRight(), navigationRailMenuView.getBottom() + i13);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        if (View.MeasureSpec.getMode(i7) != 1073741824 && suggestedMinimumWidth > 0) {
            i7 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i7), getPaddingRight() + getPaddingLeft() + suggestedMinimumWidth), 1073741824);
        }
        super.onMeasure(i7, i10);
        View view = this.f4643h;
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        measureChild(getNavigationRailMenuView(), i7, View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - this.f4643h.getMeasuredHeight()) - this.f4642g, Integer.MIN_VALUE));
    }

    public void setItemMinimumHeight(int i7) {
        ((NavigationRailMenuView) getMenuView()).setItemMinimumHeight(i7);
    }

    public void setMenuGravity(int i7) {
        getNavigationRailMenuView().setMenuGravity(i7);
    }

    public NavigationRailView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.navigationRailStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NavigationRailView(Context context, AttributeSet attributeSet, int i7) {
        int i10 = R$style.Widget_MaterialComponents_NavigationRailView;
        super(context, attributeSet, i7, i10);
        this.f4644i = null;
        this.j = null;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.mtrl_navigation_rail_margin);
        this.f4642g = dimensionPixelSize;
        l3 l3VarObtainTintedStyledAttributes = ThemeEnforcement.obtainTintedStyledAttributes(getContext(), attributeSet, R$styleable.NavigationRailView, i7, i10, new int[0]);
        int resourceId = l3VarObtainTintedStyledAttributes.f796b.getResourceId(R$styleable.NavigationRailView_headerLayout, 0);
        if (resourceId != 0) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
            View view = this.f4643h;
            if (view != null) {
                removeView(view);
                this.f4643h = null;
            }
            this.f4643h = viewInflate;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 49;
            layoutParams.topMargin = dimensionPixelSize;
            addView(viewInflate, 0, layoutParams);
        }
        int i11 = R$styleable.NavigationRailView_menuGravity;
        TypedArray typedArray = l3VarObtainTintedStyledAttributes.f796b;
        setMenuGravity(typedArray.getInt(i11, 49));
        int i12 = R$styleable.NavigationRailView_itemMinHeight;
        if (typedArray.hasValue(i12)) {
            setItemMinimumHeight(typedArray.getDimensionPixelSize(i12, -1));
        }
        int i13 = R$styleable.NavigationRailView_paddingTopSystemWindowInsets;
        if (typedArray.hasValue(i13)) {
            this.f4644i = Boolean.valueOf(typedArray.getBoolean(i13, false));
        }
        int i14 = R$styleable.NavigationRailView_paddingBottomSystemWindowInsets;
        if (typedArray.hasValue(i14)) {
            this.j = Boolean.valueOf(typedArray.getBoolean(i14, false));
        }
        l3VarObtainTintedStyledAttributes.g();
        ViewUtils.doOnApplyWindowInsets(this, new b(this));
    }
}

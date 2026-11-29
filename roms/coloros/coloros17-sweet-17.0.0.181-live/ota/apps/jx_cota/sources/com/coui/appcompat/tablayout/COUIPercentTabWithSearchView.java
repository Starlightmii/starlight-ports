package com.coui.appcompat.tablayout;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.searchview.COUISearchBar;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.support.tablayout.R$dimen;
import i0.o0;
import java.util.WeakHashMap;
import v5.f;

/* JADX INFO: loaded from: classes.dex */
public class COUIPercentTabWithSearchView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ResponsiveUIModel f3959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3960c;
    public final int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f3961e;

    public COUIPercentTabWithSearchView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f3959b.onConfigurationChanged(configuration);
        this.f3959b.chooseMargin(MarginType.MARGIN_SMALL);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        boolean z11;
        int iMargin;
        int iGutter;
        int iMargin2;
        int iGutter2;
        int iMargin3;
        int iGutter3;
        int iMargin4;
        int iGutter4;
        int height;
        int i13 = this.f3958a;
        ResponsiveUIModel responsiveUIModel = this.f3959b;
        super.onLayout(z10, i7, i10, i11, i12);
        int childCount = getChildCount();
        View view = null;
        View view2 = null;
        View view3 = null;
        for (int i14 = 0; i14 < childCount && i14 < 2; i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof COUIToolbar) {
                view = childAt;
            } else if (childAt instanceof COUITabLayout) {
                view2 = childAt;
            } else if (childAt instanceof COUISearchBar) {
                view3 = childAt;
            }
        }
        if (view3 != null) {
            WeakHashMap weakHashMap = o0.f6329a;
            z11 = getLayoutDirection() == 1;
            if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
                int height2 = view3.getHeight();
                view3.layout(0, 0, view3.getWidth(), height2);
                if (view2 != null) {
                    view2.layout(0, height2, view2.getWidth(), view2.getHeight() + height2);
                    return;
                }
                return;
            }
            if (z11) {
                if (view2 != null) {
                    if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), f.h(getContext()))) {
                        view2.layout(getMeasuredWidth() - view2.getWidth(), (getMeasuredHeight() - view2.getHeight()) / 2, getMeasuredWidth(), ((getMeasuredHeight() - view2.getHeight()) / 2) + view2.getHeight());
                    } else {
                        view2.layout((getMeasuredWidth() - view2.getWidth()) - i13, (getMeasuredHeight() - view2.getHeight()) / 2, getMeasuredWidth() - i13, ((getMeasuredHeight() - view2.getHeight()) / 2) + view2.getHeight());
                    }
                }
                if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), f.h(getContext()))) {
                    iMargin2 = responsiveUIModel.margin() + ((int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 4, 0, 0, getContext()));
                    iGutter2 = responsiveUIModel.gutter();
                } else {
                    iMargin2 = responsiveUIModel.margin() + ((int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 8, 0, 0, getContext()));
                    iGutter2 = responsiveUIModel.gutter();
                }
                int measuredWidth = getMeasuredWidth() - (iGutter2 + iMargin2);
                view3.layout(measuredWidth - view3.getWidth(), 0, measuredWidth, view3.getHeight());
                return;
            }
            if (view2 != null) {
                if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), f.h(getContext()))) {
                    view2.layout(0, (getMeasuredHeight() - view2.getHeight()) / 2, view2.getWidth(), ((getMeasuredHeight() - view2.getHeight()) / 2) + view2.getHeight());
                } else {
                    view2.layout(i13, (getMeasuredHeight() - view2.getHeight()) / 2, view2.getWidth() + i13, ((getMeasuredHeight() - view2.getHeight()) / 2) + view2.getHeight());
                }
            }
            if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), f.h(getContext()))) {
                iMargin = responsiveUIModel.margin() + ((int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 4, 0, 0, getContext()));
                iGutter = responsiveUIModel.gutter();
            } else {
                iMargin = responsiveUIModel.margin() + ((int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 8, 0, 0, getContext()));
                iGutter = responsiveUIModel.gutter();
            }
            int i15 = iGutter + iMargin;
            view3.layout(i15, 0, view3.getWidth() + i15, view3.getHeight());
            return;
        }
        WeakHashMap weakHashMap2 = o0.f6329a;
        z11 = getLayoutDirection() == 1;
        if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
            if (view != null) {
                height = view.getHeight();
                if (z11) {
                    view.layout(0, 0, view.getWidth(), height);
                } else {
                    view.layout(responsiveUIModel.margin(), 0, view.getWidth() + responsiveUIModel.margin(), height);
                }
            } else {
                height = 0;
            }
            if (view2 != null) {
                view2.layout(0, height, view2.getWidth(), view2.getHeight() + height);
                return;
            }
            return;
        }
        if (z11) {
            if (view2 != null) {
                if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), f.h(getContext()))) {
                    view2.layout(getMeasuredWidth() - view2.getWidth(), (getMeasuredHeight() - view2.getHeight()) / 2, getMeasuredWidth(), ((getMeasuredHeight() - view2.getHeight()) / 2) + view2.getHeight());
                } else {
                    view2.layout((getMeasuredWidth() - view2.getWidth()) - i13, (getMeasuredHeight() - view2.getHeight()) / 2, getMeasuredWidth() - i13, ((getMeasuredHeight() - view2.getHeight()) / 2) + view2.getHeight());
                }
            }
            if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), f.h(getContext()))) {
                iMargin4 = responsiveUIModel.margin() + ((int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 4, 0, 0, getContext()));
                iGutter4 = responsiveUIModel.gutter();
            } else {
                iMargin4 = responsiveUIModel.margin() + ((int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 8, 0, 0, getContext()));
                iGutter4 = responsiveUIModel.gutter();
            }
            int measuredWidth2 = getMeasuredWidth() - (iGutter4 + iMargin4);
            if (view != null) {
                view.layout(measuredWidth2 - view.getWidth(), 0, measuredWidth2, view.getHeight());
                return;
            }
            return;
        }
        if (view2 != null) {
            if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), f.h(getContext()))) {
                view2.layout(0, (getMeasuredHeight() - view2.getHeight()) / 2, view2.getWidth(), ((getMeasuredHeight() - view2.getHeight()) / 2) + view2.getHeight());
            } else {
                view2.layout(i13, (getMeasuredHeight() - view2.getHeight()) / 2, view2.getWidth() + i13, ((getMeasuredHeight() - view2.getHeight()) / 2) + view2.getHeight());
            }
        }
        if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), f.h(getContext()))) {
            iMargin3 = responsiveUIModel.margin() + ((int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 4, 0, 0, getContext()));
            iGutter3 = responsiveUIModel.gutter();
        } else {
            iMargin3 = responsiveUIModel.margin() + ((int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 8, 0, 0, getContext()));
            iGutter3 = responsiveUIModel.gutter();
        }
        int i16 = iGutter3 + iMargin3;
        if (view != null) {
            view.layout(i16, 0, view.getWidth() + i16, view.getHeight());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        int iCalculateWidth;
        int iCalculateWidth2;
        super.onMeasure(i7, i10);
        int measuredWidth = getMeasuredWidth();
        this.f3959b.rebuild(measuredWidth, getMeasuredHeight()).chooseMargin(MarginType.MARGIN_SMALL);
        if (COUIResponsiveUtils.isSmallScreen(getContext(), measuredWidth)) {
            this.f3960c = 0;
        } else if (COUIResponsiveUtils.isMediumScreen(getContext(), measuredWidth, f.h(getContext()))) {
            this.f3960c = 1;
        } else if (COUIResponsiveUtils.isLargeScreen(getContext(), measuredWidth, f.h(getContext()))) {
            this.f3960c = 2;
        }
        int childCount = getChildCount();
        int measuredHeight = 0;
        boolean z10 = false;
        int measuredHeight2 = 0;
        int measuredHeight3 = 0;
        for (int i11 = 0; i11 < childCount && i11 < 2; i11++) {
            View childAt = getChildAt(i11);
            if (childAt instanceof COUIToolbar) {
                if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
                    iCalculateWidth2 = this.f3959b.margin() + ((int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 4, 0, 0, getContext()));
                } else {
                    iCalculateWidth2 = (int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 4, 0, 0, getContext());
                    if (COUIResponsiveUtils.isLargeScreen(getContext(), getMeasuredWidth(), f.h(getContext()))) {
                        iCalculateWidth2 -= this.f3958a;
                    }
                }
                measureChild(childAt, ViewGroup.getChildMeasureSpec(i7, 0, Math.min(getMeasuredWidth(), this.f3959b.margin() + iCalculateWidth2)), ViewGroup.getChildMeasureSpec(i10, 0, getMeasuredHeight()));
                measuredHeight2 = childAt.getMeasuredHeight();
            } else if (childAt instanceof COUITabLayout) {
                if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
                    iCalculateWidth = (int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 4, 1, 0, getContext());
                } else {
                    iCalculateWidth = (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), f.h(getContext())) ? (int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 4, 0, 0, getContext()) : COUIResponsiveUtils.isLargeScreen(getContext(), getMeasuredWidth(), f.h(getContext())) ? ((int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 8, 0, 0, getContext())) - this.f3958a : 0) + this.f3959b.margin();
                }
                measureChild(childAt, ViewGroup.getChildMeasureSpec(i7, 0, Math.min(getMeasuredWidth(), iCalculateWidth)), ViewGroup.getChildMeasureSpec(i10, 0, getMeasuredHeight()));
                measuredHeight = childAt.getMeasuredHeight();
            } else if (childAt instanceof COUISearchBar) {
                ((COUISearchBar) childAt).setUseResponsivePadding(false);
                int measuredWidth2 = COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth()) ? getMeasuredWidth() : ((int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 4, 0, 0, getContext())) + this.f3959b.margin();
                int i12 = this.f3960c;
                childAt.setPaddingRelative(this.d[i12], 0, this.f3961e[i12], 0);
                measureChild(childAt, ViewGroup.getChildMeasureSpec(i7, 0, Math.min(getMeasuredWidth(), measuredWidth2)), ViewGroup.getChildMeasureSpec(i10, 0, getMeasuredHeight()));
                measuredHeight3 = childAt.getMeasuredHeight();
                z10 = true;
            }
        }
        if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
            int iResolveSizeAndState = View.resolveSizeAndState(View.MeasureSpec.getSize(i7), i7, 0);
            if (z10) {
                measuredHeight2 = measuredHeight3;
            }
            setMeasuredDimension(iResolveSizeAndState, measuredHeight2 + measuredHeight);
            return;
        }
        int iResolveSizeAndState2 = View.resolveSizeAndState(View.MeasureSpec.getSize(i7), i7, 0);
        if (z10) {
            measuredHeight2 = measuredHeight3;
        }
        setMeasuredDimension(iResolveSizeAndState2, Math.max(measuredHeight, measuredHeight2));
    }

    public COUIPercentTabWithSearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIPercentTabWithSearchView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f3960c = 0;
        this.d = new int[]{getContext().getResources().getDimensionPixelOffset(R$dimen.coui_tab_search_bar_padding_start_compat), getContext().getResources().getDimensionPixelOffset(R$dimen.coui_tab_search_bar_padding_start_medium), getContext().getResources().getDimensionPixelOffset(R$dimen.coui_tab_search_bar_padding_start_expanded)};
        this.f3961e = new int[]{getContext().getResources().getDimensionPixelOffset(R$dimen.coui_tab_search_bar_padding_end_compat), getContext().getResources().getDimensionPixelOffset(R$dimen.coui_tab_search_bar_padding_end_medium), getContext().getResources().getDimensionPixelOffset(R$dimen.coui_tab_search_bar_padding_end_expanded)};
        if (getContext() != null) {
            this.f3958a = getContext().getResources().getDimensionPixelSize(R$dimen.coui_tab_search_horizontal_padding);
        }
        this.f3959b = new ResponsiveUIModel(context, 0, 0);
    }
}

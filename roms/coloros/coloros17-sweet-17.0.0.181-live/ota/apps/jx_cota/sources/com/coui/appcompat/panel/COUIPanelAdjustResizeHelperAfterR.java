package com.coui.appcompat.panel;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import com.support.panel.R$id;
import y3.g;
import y3.h;
import y3.i;

/* JADX INFO: loaded from: classes.dex */
public class COUIPanelAdjustResizeHelperAfterR extends COUIAbsPanelAdjustResizeHelper {
    private static final float DEFAULT_SPRING_BOUNCE = 0.0f;
    private static final float DEFAULT_SPRING_RESPONSE = 0.3f;
    private static final String TAG = "AdjustResizeAfterR";
    private int mAnimMaxMargin;
    private int mAnimStartBottomMargin;
    private int mAnimStartOffset;
    private int mAnimStartPaddingBottom;
    private int mAnimTargetBottomMargin;
    private int mAnimTargetOffset;
    private int mAnimTargetPaddingBottom;
    private View mLastBottomDesignSheetOrPanelContentLayout;
    private View mLastCouiPanelContentLayout;
    private h mOffsetSpringAnimation;
    private q0.h mOffsetValueHolder;
    private int mWindowType = 2;
    private int mCurrentKeyboardHeight = 0;
    private int mBottomMarginOfDesignBottomSheet = 0;

    private void doMarginBottomAnim(int i7, int i10, int i11) {
        this.mAnimMaxMargin = i7;
        this.mAnimStartOffset = i10;
        this.mAnimTargetOffset = i11;
        int paddingBottom = this.mLastCouiPanelContentLayout.getPaddingBottom();
        int iMax = Math.max(0, i10 - paddingBottom);
        int iMin = Math.min(i11, i7);
        int iMax2 = Math.max(i11 - i7, 0);
        this.mAnimStartBottomMargin = iMax;
        this.mAnimStartPaddingBottom = paddingBottom;
        this.mAnimTargetBottomMargin = iMin;
        this.mAnimTargetPaddingBottom = iMax2;
        q0.h hVar = this.mOffsetValueHolder;
        if (hVar == null) {
            this.mOffsetValueHolder = new q0.h(i10);
        } else {
            hVar.f8379a = i10;
        }
        h hVar2 = this.mOffsetSpringAnimation;
        if (hVar2 == null) {
            i iVar = new i(i11);
            iVar.a(DEFAULT_SPRING_BOUNCE);
            iVar.b(DEFAULT_SPRING_RESPONSE);
            h hVar3 = new h(this.mOffsetValueHolder);
            hVar3.f10778y = iVar;
            hVar3.d = i10;
            hVar3.f10767e = true;
            this.mOffsetSpringAnimation = hVar3;
            hVar3.b(new a(1, this));
        } else {
            hVar2.j(i10);
            this.mOffsetSpringAnimation.f10778y.f10787i = i11;
            this.mAnimStartOffset = i10;
            this.mAnimTargetOffset = i11;
        }
        h hVar4 = this.mOffsetSpringAnimation;
        if (hVar4.f10770h) {
            return;
        }
        hVar4.p();
    }

    private int getCurrentBottomMargin(View view) {
        if (view == null) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }
        return 0;
    }

    private int getCurrentBottomOffset(View view, View view2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return view2.getPaddingBottom() + (layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doMarginBottomAnim$0(g gVar, float f2, float f10) {
        View view = this.mLastCouiPanelContentLayout;
        View view2 = this.mLastBottomDesignSheetOrPanelContentLayout;
        if (view2 == null || view == null) {
            return;
        }
        int i7 = this.mAnimTargetOffset;
        int i10 = this.mAnimStartOffset;
        float fMax = i7 != i10 ? Math.max(DEFAULT_SPRING_BOUNCE, Math.min(1.0f, (f2 - i10) / (i7 - i10))) : 1.0f;
        int i11 = this.mAnimStartBottomMargin;
        int iMax = Math.max(0, Math.min(i11 + ((int) ((this.mAnimTargetBottomMargin - i11) * fMax)), this.mAnimMaxMargin));
        int i12 = this.mAnimStartPaddingBottom;
        view.setPadding(0, 0, 0, Math.max(0, i12 + ((int) ((this.mAnimTargetPaddingBottom - i12) * fMax))));
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = iMax;
            view2.setLayoutParams(layoutParams);
        }
    }

    private void resetPaddingAndMargin() {
        View view = this.mLastBottomDesignSheetOrPanelContentLayout;
        if (view != null) {
            if (this.mAnimTargetPaddingBottom == 0 && this.mAnimTargetBottomMargin == 0) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = this.mBottomMarginOfDesignBottomSheet;
                this.mLastBottomDesignSheetOrPanelContentLayout.setLayoutParams(layoutParams);
            }
            View view2 = this.mLastCouiPanelContentLayout;
            if (view2 != null) {
                view2.setPadding(0, 0, 0, 0);
            }
        }
    }

    private void setMarginBottomTo(View view, int i7, WindowInsets windowInsets, View view2) {
        int currentBottomMargin;
        int i10;
        if (view != null) {
            View viewFindViewById = view2.findViewById(R$id.coui_panel_content_layout);
            if (viewFindViewById == null) {
                Log.e(TAG, "couiPanelContentLayout is null");
                return;
            }
            int measuredHeight = view2.getMeasuredHeight();
            int measuredHeight2 = view.getMeasuredHeight() - viewFindViewById.getPaddingBottom();
            if (i7 > measuredHeight * 0.9f) {
                Log.e(TAG, "KeyboardHeight > availableHeight * 0.9f, so not elevated");
                return;
            }
            Context context = view.getContext();
            View viewFindViewById2 = view2.findViewById(com.support.appcompat.R$id.design_bottom_sheet);
            this.mBottomMarginOfDesignBottomSheet = COUIPanelMultiWindowUtils.getPanelMarginBottom(context, context.getResources().getConfiguration(), windowInsets, viewFindViewById2 instanceof COUIPanelPercentFrameLayout ? ((COUIPanelPercentFrameLayout) viewFindViewById2).isIsHandlePanel() : false, isCouiPanelEdgeToEdgeEnable());
            if (i7 > 0) {
                currentBottomMargin = (measuredHeight <= 0 || measuredHeight2 <= 0 || (i10 = measuredHeight2 + i7) <= measuredHeight) ? i7 : i7 - (i10 - measuredHeight);
            } else {
                currentBottomMargin = getCurrentBottomMargin(view);
            }
            int iMax = Math.max(currentBottomMargin, this.mBottomMarginOfDesignBottomSheet);
            if (i7 == 0) {
                i7 = this.mBottomMarginOfDesignBottomSheet;
            }
            int currentBottomOffset = getCurrentBottomOffset(view, viewFindViewById);
            if (currentBottomOffset == i7 && this.mLastBottomDesignSheetOrPanelContentLayout == view && this.mLastCouiPanelContentLayout == viewFindViewById) {
                Log.w(TAG, "currentBottomOffset == targetBottomOffset, skip animation");
                return;
            }
            this.mLastBottomDesignSheetOrPanelContentLayout = view;
            this.mLastCouiPanelContentLayout = viewFindViewById;
            h hVar = this.mOffsetSpringAnimation;
            if (hVar == null || !hVar.f10770h) {
                doMarginBottomAnim(iMax, currentBottomOffset, i7);
                return;
            }
            q0.h hVar2 = this.mOffsetValueHolder;
            int i11 = (int) (hVar2 != null ? hVar2.f8379a : currentBottomOffset);
            this.mAnimMaxMargin = iMax;
            this.mAnimStartOffset = i11;
            this.mAnimTargetOffset = i7;
            this.mAnimStartBottomMargin = getCurrentBottomMargin(view);
            this.mAnimStartPaddingBottom = viewFindViewById.getPaddingBottom();
            this.mAnimTargetBottomMargin = Math.min(i7, iMax);
            this.mAnimTargetPaddingBottom = Math.max(i7 - iMax, 0);
            q0.h hVar3 = this.mOffsetValueHolder;
            if (hVar3 != null) {
                hVar3.f8379a = i11;
            }
            this.mOffsetSpringAnimation.k(i7);
        }
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public void adjustResize(Context context, ViewGroup viewGroup, WindowInsets windowInsets, View view, boolean z10) {
        if (z10) {
            int iMax = Math.max(0, windowInsets.getInsets(WindowInsets.Type.ime()).bottom - windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom);
            if (iMax != this.mCurrentKeyboardHeight) {
                this.mCurrentKeyboardHeight = iMax;
                setMarginBottomTo(viewGroup, iMax, windowInsets, view);
            } else {
                Log.w(TAG, "keyboardHeight is the same size, keyboardHeight :" + iMax);
            }
        }
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public int getMarginBottomValue() {
        return -1;
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public int getPaddingBottomOffset() {
        return -1;
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public float getTranslateOffset() {
        return -1.0f;
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public int getWindowType() {
        return this.mWindowType;
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public void recoveryScrollingParentViewPaddingBottom(COUIPanelContentLayout cOUIPanelContentLayout) {
        if (cOUIPanelContentLayout != null) {
            cOUIPanelContentLayout.setPadding(0, 0, 0, 0);
        }
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public boolean releaseData() {
        resetInnerStatus();
        h hVar = this.mOffsetSpringAnimation;
        if (hVar != null && hVar.f10770h) {
            hVar.c();
            this.mOffsetSpringAnimation = null;
        }
        this.mOffsetValueHolder = null;
        resetPaddingAndMargin();
        this.mCurrentKeyboardHeight = 0;
        this.mBottomMarginOfDesignBottomSheet = 0;
        this.mLastBottomDesignSheetOrPanelContentLayout = null;
        this.mLastCouiPanelContentLayout = null;
        return true;
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public void resetInnerStatus() {
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public void setIgnoreHideKeyboardAnim(boolean z10) {
    }

    @Override // com.coui.appcompat.panel.COUIAbsPanelAdjustResizeHelper
    public void setWindowType(int i7) {
        this.mWindowType = i7;
    }
}

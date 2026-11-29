package com.google.android.material.bottomsheet;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.internal.ViewUtils;
import i0.i1;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ViewUtils.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f4285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f4286b;

    public b(BottomSheetBehavior bottomSheetBehavior, boolean z10) {
        this.f4286b = bottomSheetBehavior;
        this.f4285a = z10;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008e  */
    @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
    public final i1 onApplyWindowInsets(View view, i1 i1Var, ViewUtils.RelativePadding relativePadding) {
        boolean z10;
        a0.f fVarF = i1Var.f6318a.f(7);
        a0.f fVarF2 = i1Var.f6318a.f(32);
        int i7 = fVarF.f11b;
        BottomSheetBehavior bottomSheetBehavior = this.f4286b;
        bottomSheetBehavior.insetTop = i7;
        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        if (bottomSheetBehavior.paddingBottomSystemWindowInsets) {
            bottomSheetBehavior.insetBottom = i1Var.a();
            paddingBottom = relativePadding.bottom + bottomSheetBehavior.insetBottom;
        }
        boolean z11 = bottomSheetBehavior.paddingLeftSystemWindowInsets;
        int i10 = fVarF.f10a;
        if (z11) {
            paddingLeft = (zIsLayoutRtl ? relativePadding.end : relativePadding.start) + i10;
        }
        boolean z12 = bottomSheetBehavior.paddingRightSystemWindowInsets;
        int i11 = fVarF.f12c;
        if (z12) {
            paddingRight = (zIsLayoutRtl ? relativePadding.start : relativePadding.end) + i11;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        boolean z13 = true;
        if (!bottomSheetBehavior.marginLeftSystemWindowInsets || marginLayoutParams.leftMargin == i10) {
            z10 = false;
        } else {
            marginLayoutParams.leftMargin = i10;
            z10 = true;
        }
        if (bottomSheetBehavior.marginRightSystemWindowInsets && marginLayoutParams.rightMargin != i11) {
            marginLayoutParams.rightMargin = i11;
            z10 = true;
        }
        if (bottomSheetBehavior.marginTopSystemWindowInsets) {
            int i12 = marginLayoutParams.topMargin;
            int i13 = fVarF.f11b;
            if (i12 != i13) {
                marginLayoutParams.topMargin = i13;
            } else {
                z13 = z10;
            }
        } else {
            z13 = z10;
        }
        if (z13) {
            view.setLayoutParams(marginLayoutParams);
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        boolean z14 = this.f4285a;
        if (z14) {
            bottomSheetBehavior.gestureInsetBottom = fVarF2.d;
        }
        if (!bottomSheetBehavior.paddingBottomSystemWindowInsets && !z14) {
            return i1Var;
        }
        bottomSheetBehavior.d(false);
        return i1Var;
    }
}

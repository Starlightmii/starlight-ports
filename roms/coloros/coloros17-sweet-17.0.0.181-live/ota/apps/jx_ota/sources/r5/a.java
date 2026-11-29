package r5;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.n1;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.ViewUtils;
import u.c;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ViewUtils.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f12766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f12767b;

    public a(BottomSheetBehavior bottomSheetBehavior, boolean z10) {
        this.f12767b = bottomSheetBehavior;
        this.f12766a = z10;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007b  */
    @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
    public final n1 onApplyWindowInsets(View view, n1 n1Var, ViewUtils.RelativePadding relativePadding) {
        boolean z10;
        c cVarF = n1Var.f1401a.f(7);
        c cVarF2 = n1Var.f1401a.f(32);
        int i9 = cVarF.f13209b;
        BottomSheetBehavior bottomSheetBehavior = this.f12767b;
        bottomSheetBehavior.f5379v = i9;
        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        if (bottomSheetBehavior.f5371n) {
            int iA = n1Var.a();
            bottomSheetBehavior.f5378u = iA;
            paddingBottom = iA + relativePadding.bottom;
        }
        boolean z11 = bottomSheetBehavior.f5372o;
        int i10 = cVarF.f13208a;
        if (z11) {
            paddingLeft = (zIsLayoutRtl ? relativePadding.end : relativePadding.start) + i10;
        }
        boolean z12 = bottomSheetBehavior.f5373p;
        int i11 = cVarF.c;
        if (z12) {
            paddingRight = (zIsLayoutRtl ? relativePadding.start : relativePadding.end) + i11;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        boolean z13 = true;
        if (!bottomSheetBehavior.f5375r || marginLayoutParams.leftMargin == i10) {
            z10 = false;
        } else {
            marginLayoutParams.leftMargin = i10;
            z10 = true;
        }
        if (bottomSheetBehavior.f5376s && marginLayoutParams.rightMargin != i11) {
            marginLayoutParams.rightMargin = i11;
            z10 = true;
        }
        if (bottomSheetBehavior.f5377t) {
            int i12 = marginLayoutParams.topMargin;
            int i13 = cVarF.f13209b;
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
        boolean z14 = this.f12766a;
        if (z14) {
            bottomSheetBehavior.f5369l = cVarF2.d;
        }
        if (bottomSheetBehavior.f5371n || z14) {
            bottomSheetBehavior.p();
        }
        return n1Var;
    }
}

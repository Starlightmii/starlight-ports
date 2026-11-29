package com.coui.appcompat.progressbar;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.dialog.widget.COUIAlertDialogClipCornerLinearLayout;
import com.coui.appcompat.dialog.widget.COUIAlertDialogMaxLinearLayout;
import com.coui.appcompat.input.COUIInputListSelectedItemLayout;
import com.coui.appcompat.searchview.SearchBarBackgroundView;
import com.coui.appcompat.searchview.SearchBarFunctionButton;
import com.google.android.material.chip.Chip;
import com.oplus.graphics.OplusOutline;
import com.support.appcompat.R$dimen;

/* JADX INFO: loaded from: classes.dex */
public final class j extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f3677b;

    public /* synthetic */ j(View view, int i7) {
        this.f3676a = i7;
        this.f3677b = view;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.f3676a) {
            case 0:
                outline.setPath(((COUIInstallLoadProgress) this.f3677b).E);
                break;
            case 1:
                outline.setPath(((SearchBarBackgroundView) this.f3677b).d);
                break;
            case 2:
                outline.setPath(((SearchBarFunctionButton) this.f3677b).f3890a);
                break;
            case 3:
                h6.d dVar = ((Chip) this.f3677b).f4366e;
                if (dVar == null) {
                    outline.setAlpha(0.0f);
                } else {
                    dVar.getOutline(outline);
                }
                break;
            case 4:
                COUICardListSelectedItemLayout cOUICardListSelectedItemLayout = (COUICardListSelectedItemLayout) this.f3677b;
                outline.setPath(cOUICardListSelectedItemLayout.f3090k);
                cOUICardListSelectedItemLayout.f3097r = true;
                break;
            case 5:
                COUIAlertDialogClipCornerLinearLayout cOUIAlertDialogClipCornerLinearLayout = (COUIAlertDialogClipCornerLinearLayout) this.f3677b;
                boolean z10 = cOUIAlertDialogClipCornerLinearLayout.f3164b && !cOUIAlertDialogClipCornerLinearLayout.f3165c;
                if (!cOUIAlertDialogClipCornerLinearLayout.d || z10) {
                    outline.setRoundRect(0, 0, cOUIAlertDialogClipCornerLinearLayout.getMeasuredWidth(), cOUIAlertDialogClipCornerLinearLayout.getMeasuredHeight(), cOUIAlertDialogClipCornerLinearLayout.f3163a);
                } else {
                    new OplusOutline(outline).setSmoothRoundRect(0, 0, cOUIAlertDialogClipCornerLinearLayout.getMeasuredWidth(), cOUIAlertDialogClipCornerLinearLayout.getMeasuredHeight(), cOUIAlertDialogClipCornerLinearLayout.f3163a, x1.j.h(cOUIAlertDialogClipCornerLinearLayout.getContext(), R$dimen.coui_round_corner_xl_weight));
                }
                w4.a.c("COUIAlertDialogClipCorner", "getOutline: notUseRoundCornerWhenBlur" + z10 + " mBlurBackgroundWindow=" + cOUIAlertDialogClipCornerLinearLayout.f3164b + " mIsSupportRoundCornerWhenBlur=" + cOUIAlertDialogClipCornerLinearLayout.f3165c + " mIsSupportSmoothRoundCorner=" + cOUIAlertDialogClipCornerLinearLayout.d + " mRadius=" + cOUIAlertDialogClipCornerLinearLayout.f3163a);
                break;
            case 6:
                ((COUIAlertDialogMaxLinearLayout) this.f3677b).setOutLineProviderInternal(outline);
                break;
            default:
                COUIInputListSelectedItemLayout cOUIInputListSelectedItemLayout = (COUIInputListSelectedItemLayout) this.f3677b;
                outline.setPath(cOUIInputListSelectedItemLayout.f3331k);
                cOUIInputListSelectedItemLayout.f3338r = true;
                break;
        }
    }
}

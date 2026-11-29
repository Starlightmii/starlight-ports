package c2;

import android.animation.ArgbEvaluator;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.dialog.widget.COUIAlertDialogClipCornerLinearLayout;
import com.coui.appcompat.dialog.widget.COUIAlertDialogMaxLinearLayout;
import com.coui.appcompat.input.COUIInputListSelectedItemLayout;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;
import com.coui.appcompat.input.COUILockScreenPwdInputView;
import com.coui.appcompat.poplist.RoundFrameLayout;
import com.coui.appcompat.progressbar.COUIInstallLoadProgress;
import com.coui.appcompat.searchview.SearchBarBackgroundView;
import com.coui.appcompat.searchview.SearchBarFunctionButton;
import com.google.android.material.chip.Chip;
import com.oplus.graphics.OplusOutline;
import com.oplus.graphics.OplusOutlineAdapter;
import com.support.appcompat.R$dimen;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f2708b;

    public /* synthetic */ a(View view, int i9) {
        this.f2707a = i9;
        this.f2708b = view;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        View view2 = this.f2708b;
        switch (this.f2707a) {
            case 0:
                COUIInputListSelectedItemLayout cOUIInputListSelectedItemLayout = (COUIInputListSelectedItemLayout) view2;
                outline.setPath(cOUIInputListSelectedItemLayout.f3734p);
                cOUIInputListSelectedItemLayout.x = true;
                break;
            case 1:
                if (o9.e.t() != 1) {
                    outline.setRoundRect(0, 0, (int) (view.getScaleX() * view.getWidth()), (int) (view.getScaleY() * view.getHeight()), (view.getScaleY() * view.getHeight()) / 2.0f);
                } else {
                    COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout = (COUILockScreenPwdInputLayout) view2;
                    if (cOUILockScreenPwdInputLayout.f3751p == null) {
                        cOUILockScreenPwdInputLayout.f3751p = new OplusOutlineAdapter(outline, 1);
                    }
                    cOUILockScreenPwdInputLayout.d.set(0, 0, (int) (view.getScaleX() * view.getWidth()), (int) (view.getScaleY() * view.getHeight()));
                    cOUILockScreenPwdInputLayout.f3751p.setSmoothRoundRect(cOUILockScreenPwdInputLayout.d, (view.getScaleY() * view.getHeight()) / 2.0f);
                }
                outline.setRoundRect(0, 0, (int) (view.getScaleX() * view.getWidth()), (int) (view.getScaleY() * view.getHeight()), (view.getScaleY() * view.getHeight()) / 2.0f);
                break;
            case 2:
                if (o9.e.t() == 1) {
                    COUILockScreenPwdInputView cOUILockScreenPwdInputView = (COUILockScreenPwdInputView) view2;
                    if (cOUILockScreenPwdInputView.Q == null) {
                        cOUILockScreenPwdInputView.Q = new OplusOutlineAdapter(outline, 1);
                    }
                    cOUILockScreenPwdInputView.K.set(0, 0, view.getWidth(), view.getHeight());
                    cOUILockScreenPwdInputView.Q.setSmoothRoundRect(cOUILockScreenPwdInputView.K, (view.getScaleY() * view.getHeight()) / 2.0f);
                } else {
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), view.getHeight() / 2.0f);
                }
                break;
            case 3:
                RoundFrameLayout roundFrameLayout = (RoundFrameLayout) view2;
                boolean zIsEmpty = roundFrameLayout.f3877b.isEmpty();
                Rect rect = roundFrameLayout.f3876a;
                if (zIsEmpty) {
                    RectF rectF = roundFrameLayout.f3880g;
                    rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                } else {
                    outline.setAlpha(roundFrameLayout.f3883j);
                    rect.set(roundFrameLayout.f3877b);
                }
                float f3 = roundFrameLayout.f3882i;
                if (f3 == 0.0f) {
                    f3 = roundFrameLayout.f3881h;
                }
                if (!o9.e.k0(roundFrameLayout.f3887t.c) || com.coui.appcompat.g.e()) {
                    outline.setRoundRect(rect, f3);
                } else if (roundFrameLayout.a()) {
                    new OplusOutline(outline).setSmoothRoundRect(rect, f3, roundFrameLayout.f3886s);
                } else if (o9.e.t() != 1) {
                    outline.setRoundRect(rect, f3);
                } else {
                    OplusOutlineAdapter oplusOutlineAdapter = new OplusOutlineAdapter(outline, 1);
                    if (s4.a.t() <= 37) {
                        if (!roundFrameLayout.f3887t.c) {
                            f3 = roundFrameLayout.c;
                        }
                        oplusOutlineAdapter.setSmoothRoundRect(rect, f3);
                    } else {
                        oplusOutlineAdapter.setSmoothRoundRect(rect, f3, roundFrameLayout.f3886s);
                    }
                }
                break;
            case 4:
                outline.setPath(((COUIInstallLoadProgress) view2).M);
                break;
            case 5:
                ArgbEvaluator argbEvaluator = SearchBarBackgroundView.f4662o0;
                SearchBarBackgroundView searchBarBackgroundView = (SearchBarBackgroundView) view2;
                if (searchBarBackgroundView.f4684r.f476a != 1) {
                    Rect rect2 = searchBarBackgroundView.f4678j;
                    outline.setRoundRect(rect2, rect2.height() / 2.0f);
                } else {
                    outline.setPath(searchBarBackgroundView.c);
                }
                break;
            case 6:
                int i9 = SearchBarFunctionButton.F;
                SearchBarFunctionButton searchBarFunctionButton = (SearchBarFunctionButton) view2;
                if (searchBarFunctionButton.f4694e.f476a != 1) {
                    RectF rectF2 = searchBarFunctionButton.f4693b;
                    outline.setRoundRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom, rectF2.height() / 2.0f);
                } else {
                    outline.setPath(searchBarFunctionButton.f4692a);
                }
                break;
            case 7:
                COUIButton cOUIButton = (COUIButton) view2;
                cOUIButton.W = new OplusOutlineAdapter(outline, 1);
                Rect rect3 = cOUIButton.f3343a0;
                RectF rectF3 = cOUIButton.P;
                rect3.left = (int) rectF3.left;
                rect3.top = (int) rectF3.top;
                rect3.right = (int) rectF3.right;
                rect3.bottom = (int) rectF3.bottom;
                if (s4.a.t() <= 37) {
                    cOUIButton.W.setSmoothRoundRect(cOUIButton.f3343a0, cOUIButton.getDrawableRadius());
                } else if (cOUIButton.G <= 0.0f) {
                    cOUIButton.W.setSmoothRoundRect(cOUIButton.f3343a0, cOUIButton.getDrawableRadius(), 1.0f);
                } else {
                    cOUIButton.W.setSmoothRoundRect(cOUIButton.f3343a0, o9.e.s(cOUIButton.getContext(), cOUIButton.G), 3.0f);
                }
                break;
            case 8:
                COUICardListSelectedItemLayout cOUICardListSelectedItemLayout = (COUICardListSelectedItemLayout) view2;
                outline.setPath(cOUICardListSelectedItemLayout.f3392p);
                cOUICardListSelectedItemLayout.x = true;
                break;
            case 9:
                t5.d dVar = ((Chip) view2).f5444e;
                if (dVar == null) {
                    outline.setAlpha(0.0f);
                } else {
                    dVar.getOutline(outline);
                }
                break;
            case 10:
                COUIAlertDialogClipCornerLinearLayout cOUIAlertDialogClipCornerLinearLayout = (COUIAlertDialogClipCornerLinearLayout) view2;
                boolean z10 = cOUIAlertDialogClipCornerLinearLayout.f3474b && !cOUIAlertDialogClipCornerLinearLayout.c;
                if (!cOUIAlertDialogClipCornerLinearLayout.d || z10) {
                    outline.setRoundRect(0, 0, cOUIAlertDialogClipCornerLinearLayout.getMeasuredWidth(), cOUIAlertDialogClipCornerLinearLayout.getMeasuredHeight(), cOUIAlertDialogClipCornerLinearLayout.f3473a);
                } else {
                    new OplusOutline(outline).setSmoothRoundRect(0, 0, cOUIAlertDialogClipCornerLinearLayout.getMeasuredWidth(), cOUIAlertDialogClipCornerLinearLayout.getMeasuredHeight(), cOUIAlertDialogClipCornerLinearLayout.f3473a, a8.e.z(R$dimen.coui_round_corner_xl_weight, cOUIAlertDialogClipCornerLinearLayout.getContext()));
                }
                e2.a.d("COUIAlertDialogClipCorner", "getOutline: notUseRoundCornerWhenBlur" + z10 + " mBlurBackgroundWindow=" + cOUIAlertDialogClipCornerLinearLayout.f3474b + " mIsSupportRoundCornerWhenBlur=" + cOUIAlertDialogClipCornerLinearLayout.c + " mIsSupportSmoothRoundCorner=" + cOUIAlertDialogClipCornerLinearLayout.d + " mRadius=" + cOUIAlertDialogClipCornerLinearLayout.f3473a);
                break;
            default:
                ((COUIAlertDialogMaxLinearLayout) view2).setOutLineProviderInternal(outline);
                break;
        }
    }
}

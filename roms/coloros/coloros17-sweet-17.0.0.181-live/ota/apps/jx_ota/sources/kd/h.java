package kd;

import com.coui.appcompat.lockview.COUINumericKeyboard;
import com.oplus.otaui.activity.fragment.ConfirmPinFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements COUINumericKeyboard.OnClickItemListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ConfirmPinFragment f10821a;

    public h(ConfirmPinFragment confirmPinFragment) {
        this.f10821a = confirmPinFragment;
    }

    @Override // com.coui.appcompat.lockview.COUINumericKeyboard.OnClickItemListener
    public final void onClickLeft() {
    }

    @Override // com.coui.appcompat.lockview.COUINumericKeyboard.OnClickItemListener
    public final void onClickNumber(int i9) {
        ConfirmPinFragment confirmPinFragment = this.f10821a;
        COUINumericKeyboard cOUINumericKeyboard = confirmPinFragment.s0;
        cOUINumericKeyboard.setRightStyle(cOUINumericKeyboard.mDeleteStyle);
        if (confirmPinFragment.f8252h0 < confirmPinFragment.f8260q0) {
            confirmPinFragment.g0(i9);
        }
    }

    @Override // com.coui.appcompat.lockview.COUINumericKeyboard.OnClickItemListener
    public final void onClickRight() {
        ConfirmPinFragment confirmPinFragment = this.f10821a;
        int i9 = confirmPinFragment.f8260q0;
        int i10 = confirmPinFragment.f8252h0;
        if (i10 < i9 && i10 > 0) {
            confirmPinFragment.f8251g0.setDeleteLast(true);
            String[] strArr = confirmPinFragment.f8253i0;
            int i11 = confirmPinFragment.f8252h0 - 1;
            strArr[i11] = "";
            confirmPinFragment.f8252h0 = i11;
            if (i11 < 0) {
                confirmPinFragment.f8252h0 = 0;
            }
        }
        if (confirmPinFragment.f8252h0 <= 0) {
            confirmPinFragment.s0.setRightStyle(null);
        }
    }
}

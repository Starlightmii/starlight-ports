package kd;

import com.coui.appcompat.lockview.COUINumericKeyboard;
import com.oplus.otaui.activity.fragment.ConfirmPasswordFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements COUINumericKeyboard.OnClickItemListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ConfirmPasswordFragment f10814a;

    public b(ConfirmPasswordFragment confirmPasswordFragment) {
        this.f10814a = confirmPasswordFragment;
    }

    @Override // com.coui.appcompat.lockview.COUINumericKeyboard.OnClickItemListener
    public final void onClickLeft() {
    }

    @Override // com.coui.appcompat.lockview.COUINumericKeyboard.OnClickItemListener
    public final void onClickNumber(int i9) {
        qd.a.e(this.f10814a.f8237o0, i9 + 7);
    }

    @Override // com.coui.appcompat.lockview.COUINumericKeyboard.OnClickItemListener
    public final void onClickRight() {
        qd.a.e(this.f10814a.f8237o0, 67);
    }
}

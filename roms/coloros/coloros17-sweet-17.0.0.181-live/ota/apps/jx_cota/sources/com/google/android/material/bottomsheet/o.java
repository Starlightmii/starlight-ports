package com.google.android.material.bottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.appcompat.app.o0;

/* JADX INFO: loaded from: classes.dex */
public class o extends o0 {
    private boolean waitingForDismissAllowingStateLoss;

    public static void access$100(o oVar) {
        if (oVar.waitingForDismissAllowingStateLoss) {
            oVar.j(true, false, false);
        } else {
            oVar.j(false, false, false);
        }
    }

    public void dismissAllowingStateLoss() {
        if (k(true)) {
            return;
        }
        j(true, false, false);
    }

    public final boolean k(boolean z10) {
        Dialog dialog = getDialog();
        if (dialog instanceof n) {
            n nVar = (n) dialog;
            BottomSheetBehavior<FrameLayout> behavior = nVar.getBehavior();
            if (behavior.isHideable() && nVar.getDismissWithAnimation()) {
                this.waitingForDismissAllowingStateLoss = z10;
                if (behavior.getState() != 5) {
                    if (getDialog() instanceof n) {
                        ((n) getDialog()).removeDefaultCallback();
                    }
                    behavior.addBottomSheetCallback(new l(1, this));
                    behavior.setState(5);
                } else if (this.waitingForDismissAllowingStateLoss) {
                    j(true, false, false);
                } else {
                    j(false, false, false);
                }
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.o0, androidx.fragment.app.q
    public Dialog onCreateDialog(Bundle bundle) {
        return new n(getContext(), getTheme());
    }
}

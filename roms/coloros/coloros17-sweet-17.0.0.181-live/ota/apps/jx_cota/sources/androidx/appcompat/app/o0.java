package androidx.appcompat.app;

import android.app.Dialog;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class o0 extends androidx.fragment.app.q {
    @Override // androidx.fragment.app.q
    public Dialog onCreateDialog(Bundle bundle) {
        return new n0(getContext(), getTheme());
    }

    @Override // androidx.fragment.app.q
    public void setupDialog(Dialog dialog, int i7) {
        if (!(dialog instanceof n0)) {
            super.setupDialog(dialog, i7);
            return;
        }
        n0 n0Var = (n0) dialog;
        if (i7 != 1 && i7 != 2) {
            if (i7 != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        n0Var.supportRequestWindowFeature(1);
    }
}

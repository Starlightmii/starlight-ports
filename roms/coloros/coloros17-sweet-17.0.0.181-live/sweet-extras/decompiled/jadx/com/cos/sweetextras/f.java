package com.cos.sweetextras;

import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public final class f implements M3E.SwitchView.OnToggleListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ SweetExtrasActivity b;

    public /* synthetic */ f(SweetExtrasActivity sweetExtrasActivity, int i) {
        this.a = i;
        this.b = sweetExtrasActivity;
    }

    @Override // com.cos.sweetextras.M3E.SwitchView.OnToggleListener
    public final void onToggle(boolean z) {
        switch (this.a) {
            case 0:
                SweetExtrasActivity sweetExtrasActivity = this.b;
                if (!sweetExtrasActivity.mSuppressExtraDim) {
                    Settings.Secure.putInt(sweetExtrasActivity.getContentResolver(), "reduce_bright_colors_activated", z ? 1 : 0);
                    break;
                }
                break;
            default:
                SweetExtrasActivity sweetExtrasActivity2 = this.b;
                if (!sweetExtrasActivity2.mSuppressExtraDim) {
                    Settings.Secure.putInt(sweetExtrasActivity2.getContentResolver(), "reduce_bright_colors_persist_across_reboots", z ? 1 : 0);
                    break;
                }
                break;
        }
    }
}

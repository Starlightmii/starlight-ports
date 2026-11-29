package com.cos.sweetextras;

import android.provider.Settings;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class d implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ SweetExtrasActivity b;

    public /* synthetic */ d(SweetExtrasActivity sweetExtrasActivity, int i) {
        this.a = i;
        this.b = sweetExtrasActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                this.b.confirmReboot();
                break;
            case M3E.ICON_BACK /* 1 */:
                SweetExtrasActivity sweetExtrasActivity = this.b;
                boolean z = !sweetExtrasActivity.mExtraDimSwitch.isChecked();
                sweetExtrasActivity.mExtraDimSwitch.setChecked(z, true);
                Settings.Secure.putInt(sweetExtrasActivity.getContentResolver(), "reduce_bright_colors_activated", z ? 1 : 0);
                break;
            case M3E.ICON_SHIELD /* 2 */:
                SweetExtrasActivity sweetExtrasActivity2 = this.b;
                boolean z2 = !sweetExtrasActivity2.mExtraDimPersistSwitch.isChecked();
                sweetExtrasActivity2.mExtraDimPersistSwitch.setChecked(z2, true);
                Settings.Secure.putInt(sweetExtrasActivity2.getContentResolver(), "reduce_bright_colors_persist_across_reboots", z2 ? 1 : 0);
                break;
            case M3E.ICON_CLOUD /* 3 */:
                this.b.finish();
                break;
            case M3E.ICON_RESET /* 4 */:
                SweetExtrasActivity.q(this.b, 101);
                break;
            case M3E.ICON_ID /* 5 */:
                this.b.runRevocationCheck();
                break;
            case M3E.ICON_PATCH /* 6 */:
                this.b.showRemoteFetchDialog(true);
                break;
            case M3E.ICON_APPS /* 7 */:
                this.b.confirmClearKeybox();
                break;
            case M3E.ICON_REFRESH /* 8 */:
                this.b.showPifMenuDialog();
                break;
            case M3E.ICON_WARN /* 9 */:
                this.b.showPatchLevelDialog();
                break;
            case M3E.ICON_BLUR /* 10 */:
                this.b.showTargetsMenuDialog();
                break;
            default:
                this.b.recycleIntegrityApps(true);
                break;
        }
    }
}

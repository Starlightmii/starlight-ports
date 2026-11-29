package com.cos.sweetextras;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class k implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ SweetExtrasActivity b;

    public /* synthetic */ k(SweetExtrasActivity sweetExtrasActivity, int i) {
        this.a = i;
        this.b = sweetExtrasActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.a) {
            case 0:
                dialogInterface.dismiss();
                SweetExtrasActivity sweetExtrasActivity = this.b;
                if (i == 0) {
                    SweetExtrasActivity.q(sweetExtrasActivity, 102);
                } else if (i == 1) {
                    sweetExtrasActivity.showEditPifDialog();
                } else if (i == 2) {
                    sweetExtrasActivity.showRemoteFetchDialog(false);
                } else if (i == 3) {
                    sweetExtrasActivity.confirmClearPif();
                }
                break;
            case M3E.ICON_BACK /* 1 */:
                dialogInterface.dismiss();
                SweetExtrasActivity sweetExtrasActivity2 = this.b;
                if (i == 0) {
                    sweetExtrasActivity2.showTargetAppsDialog();
                } else if (i == 1) {
                    sweetExtrasActivity2.showRawTargetsDialog();
                } else if (i == 2) {
                    new Thread(new l(this, 0)).start();
                }
                break;
            case M3E.ICON_SHIELD /* 2 */:
                new Thread(new l(this, 1)).start();
                break;
            case M3E.ICON_CLOUD /* 3 */:
                new Thread(new l(this, 2)).start();
                break;
            case M3E.ICON_RESET /* 4 */:
                this.b.applyBlurLevelAsync(0);
                break;
            default:
                this.b.doReboot();
                break;
        }
    }
}

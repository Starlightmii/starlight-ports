package com.cos.sweetextras;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ DialogInterface.OnClickListener b;

    public /* synthetic */ l(DialogInterface.OnClickListener onClickListener, int i) {
        this.a = i;
        this.b = onClickListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                a aVarClearTargets = ExtrasClient.clearTargets();
                SweetExtrasActivity sweetExtrasActivity = ((k) this.b).b;
                sweetExtrasActivity.toast(aVarClearTargets.a() ? "Cleared custom targets" : "Error: ".concat(aVarClearTargets.b));
                sweetExtrasActivity.refreshAllAsync();
                break;
            case M3E.ICON_BACK /* 1 */:
                SweetExtrasActivity sweetExtrasActivity2 = ((k) this.b).b;
                a aVarClearKeybox = ExtrasClient.clearKeybox();
                if (aVarClearKeybox.a()) {
                    sweetExtrasActivity2.recycleIntegrityApps(false);
                    sweetExtrasActivity2.toast("Reverted to built-in keybox");
                    sweetExtrasActivity2.refreshAllAsync();
                } else {
                    sweetExtrasActivity2.toast("Reset failed: ".concat(aVarClearKeybox.b));
                }
                break;
            case M3E.ICON_SHIELD /* 2 */:
                SweetExtrasActivity sweetExtrasActivity3 = ((k) this.b).b;
                a aVarClearPif = ExtrasClient.clearPif();
                if (aVarClearPif.a()) {
                    sweetExtrasActivity3.recycleIntegrityApps(false);
                    sweetExtrasActivity3.toast("Restored built-in PIF profile");
                    sweetExtrasActivity3.refreshAllAsync();
                } else {
                    sweetExtrasActivity3.toast("Reset failed: ".concat(aVarClearPif.b));
                }
                break;
            default:
                a patch = ExtrasClient.setPatch("all=today\n");
                p pVar = (p) ((o) this.b).b;
                ((j) pVar.c).b.toast(patch.a() ? "Set patch level to today" : "Error: ".concat(patch.b));
                ((j) pVar.c).b.refreshAllAsync();
                break;
        }
    }
}

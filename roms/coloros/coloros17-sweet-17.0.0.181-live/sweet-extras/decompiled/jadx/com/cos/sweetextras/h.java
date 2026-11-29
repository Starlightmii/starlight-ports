package com.cos.sweetextras;

import android.widget.Toast;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ SweetExtrasActivity c;

    public /* synthetic */ h(SweetExtrasActivity sweetExtrasActivity, String str, int i) {
        this.a = i;
        this.c = sweetExtrasActivity;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Toast.makeText(this.c, this.b, 1).show();
                break;
            default:
                a keybox = ExtrasClient.setKeybox(this.b);
                boolean zA = keybox.a();
                SweetExtrasActivity sweetExtrasActivity = this.c;
                if (zA) {
                    sweetExtrasActivity.recycleIntegrityApps(false);
                    sweetExtrasActivity.toast("Keybox installed & GMS restarted");
                    sweetExtrasActivity.refreshAllAsync();
                } else {
                    sweetExtrasActivity.toast("Failed to save keybox: ".concat(keybox.b));
                }
                break;
        }
    }
}

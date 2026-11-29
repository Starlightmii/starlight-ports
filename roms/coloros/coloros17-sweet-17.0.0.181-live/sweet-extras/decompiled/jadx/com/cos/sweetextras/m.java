package com.cos.sweetextras;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Uri b;
    public final /* synthetic */ SweetExtrasActivity c;

    public /* synthetic */ m(SweetExtrasActivity sweetExtrasActivity, Uri uri, int i) {
        this.a = i;
        this.c = sweetExtrasActivity;
        this.b = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                SweetExtrasActivity sweetExtrasActivity = this.c;
                try {
                    sweetExtrasActivity.validateAndInstallKeybox(sweetExtrasActivity.readUriText(this.b, 262144));
                } catch (Throwable th) {
                    sweetExtrasActivity.toast("Import failed: " + th.getMessage());
                    return;
                }
                break;
            default:
                SweetExtrasActivity sweetExtrasActivity2 = this.c;
                try {
                    sweetExtrasActivity2.validateAndInstallPif(sweetExtrasActivity2.readUriText(this.b, 32768));
                } catch (Throwable th2) {
                    sweetExtrasActivity2.toast("Import failed: " + th2.getMessage());
                }
                break;
        }
    }
}

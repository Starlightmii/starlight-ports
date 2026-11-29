package com.cos.sweetextras;

import android.app.AlertDialog;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;
    public final /* synthetic */ SweetExtrasActivity c;

    public /* synthetic */ n(SweetExtrasActivity sweetExtrasActivity, c cVar, int i) {
        this.a = i;
        this.c = sweetExtrasActivity;
        this.b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        switch (this.a) {
            case 0:
                new AlertDialog.Builder(this.c).setTitle("Invalid Keybox XML").setMessage("Validation failed:\n" + this.b.b).setPositiveButton("OK", (DialogInterface.OnClickListener) null).show();
                break;
            case M3E.ICON_BACK /* 1 */:
                c cVar = this.b;
                if (cVar.g) {
                    str = "• Certificate chain is expired (" + cVar.a() + ").\n";
                } else {
                    str = "";
                }
                new AlertDialog.Builder(this.c).setTitle("Keybox Warning").setMessage(str + (cVar.h ? "" : "• Certificate signature chain verification failed.\n") + "\nInstall anyway?").setPositiveButton("Install Anyway", new o(this, 0)).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
                break;
            default:
                this.c.runOnUiThread(new p(this, KeyboxValidator.checkGoogleStatus(this.b), 0));
                break;
        }
    }
}

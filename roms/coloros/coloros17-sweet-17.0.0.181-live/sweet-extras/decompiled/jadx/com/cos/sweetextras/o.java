package com.cos.sweetextras;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class o implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ o(Runnable runnable, int i) {
        this.a = i;
        this.b = runnable;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.a) {
            case 0:
                n nVar = (n) this.b;
                nVar.c.commitKeyboxAsync(nVar.b.c);
                break;
            case M3E.ICON_BACK /* 1 */:
                new Thread(new l(this, 3)).start();
                break;
            case M3E.ICON_SHIELD /* 2 */:
                new Thread(new p(this, SweetExtrasActivity.serializeTargetsMap(((u) this.b).c), 6)).start();
                break;
            default:
                ((w) ((p) this.b).c).b.doReboot();
                break;
        }
    }
}

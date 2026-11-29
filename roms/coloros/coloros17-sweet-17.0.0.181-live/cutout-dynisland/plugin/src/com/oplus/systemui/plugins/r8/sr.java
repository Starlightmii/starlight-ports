package com.oplus.systemui.plugins.r8;

import android.os.IBinder;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class sr implements IBinder.DeathRecipient {
    public final /* synthetic */ rr a;

    public sr(rr rrVar) {
        this.a = rrVar;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        Log.e("IDHelper", "1029");
        if (this.a.a != null) {
            this.a.a.asBinder().unlinkToDeath(this.a.i, 0);
            this.a.a = null;
        }
    }
}

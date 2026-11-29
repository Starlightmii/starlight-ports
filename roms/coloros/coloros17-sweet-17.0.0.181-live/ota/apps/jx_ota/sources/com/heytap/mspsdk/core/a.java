package com.heytap.mspsdk.core;

import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements IBinder.DeathRecipient {
    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        RelativeConnect.lambda$realCheck$0();
    }
}

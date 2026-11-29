package com.google.android.gms.internal.auth;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public final class b extends g4.c {
    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final com.google.android.gms.common.api.l W(Status status) {
        return new f(status);
    }

    @Override // g4.c
    public final /* bridge */ /* synthetic */ void a0(com.google.android.gms.common.api.c cVar) throws RemoteException {
        ((com.google.android.gms.auth.account.zze) ((h) cVar).q()).zzf(true);
        Z(new f(Status.f5029e));
    }
}

package com.google.android.gms.internal.auth;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public final class d extends g4.c {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final /* synthetic */ String f5207z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(com.oplus.drs.core.rt.c cVar, g4.q qVar, String str) {
        super(cVar, qVar);
        this.f5207z = str;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ com.google.android.gms.common.api.l W(Status status) {
        return new e(status, null);
    }

    @Override // g4.c
    public final /* bridge */ /* synthetic */ void a0(com.google.android.gms.common.api.c cVar) throws RemoteException {
        ((com.google.android.gms.auth.account.zze) ((h) cVar).q()).zzd(new c(this), this.f5207z);
    }
}

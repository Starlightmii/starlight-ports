package com.google.android.gms.internal.auth;

import android.accounts.Account;
import com.google.android.gms.auth.account.zza;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public final class c extends zza {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f5206a;

    public c(d dVar) {
        this.f5206a = dVar;
    }

    @Override // com.google.android.gms.auth.account.zzb
    public final void zzb(Account account) {
        this.f5206a.Z(new e(account != null ? Status.f5029e : g.f5211a, account));
    }

    @Override // com.google.android.gms.auth.account.zzb
    public final void zzc(boolean z10) {
        throw new UnsupportedOperationException();
    }
}

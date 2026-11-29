package com.google.android.gms.internal.amapi;

import android.accounts.AccountManagerFuture;
import kotlin.n;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
final class zzbn implements b {
    final /* synthetic */ AccountManagerFuture zza;

    public zzbn(AccountManagerFuture accountManagerFuture) {
        this.zza = accountManagerFuture;
    }

    @Override // sf.b
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        this.zza.cancel(true);
        return n.f10928a;
    }
}

package com.google.android.gms.internal.amapi;

import android.accounts.AccountManager;
import android.accounts.AccountManagerFuture;
import android.os.Bundle;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.i;
import v6.a;

/* JADX INFO: loaded from: classes.dex */
public final class zzbp {
    public static final zzbm zza = new zzbm(null);
    private static final zzajh zzb = zzajg.zza("GoogleAccountManager");
    private final AccountManager zzc;

    public zzbp(AccountManager accountManager) {
        j.g(accountManager, "accountManager");
        this.zzc = accountManager;
    }

    public final Object zzb(Bundle bundle, c cVar) {
        i iVar = new i(1, a.A(cVar));
        iVar.v();
        AccountManagerFuture<Bundle> accountManagerFutureAddAccount = this.zzc.addAccount("com.google", null, null, bundle, null, new zzbo(iVar), null);
        j.f(accountManagerFutureAddAccount, "addAccount(...)");
        iVar.k(new zzbn(accountManagerFutureAddAccount));
        Object objU = iVar.u();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objU;
    }
}

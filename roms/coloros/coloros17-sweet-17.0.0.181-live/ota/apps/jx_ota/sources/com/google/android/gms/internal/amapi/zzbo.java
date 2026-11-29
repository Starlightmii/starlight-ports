package com.google.android.gms.internal.amapi;

import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.content.Intent;
import android.os.Bundle;
import com.heytap.backup.sdk.common.utils.Constants;
import java.io.IOException;
import kotlin.Result;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.g;

/* JADX INFO: loaded from: classes.dex */
final class zzbo implements AccountManagerCallback {
    final /* synthetic */ g zza;

    public zzbo(g gVar) {
        this.zza = gVar;
    }

    @Override // android.accounts.AccountManagerCallback
    public final void run(AccountManagerFuture accountManagerFuture) {
        g gVar = this.zza;
        if (gVar.a()) {
            try {
                Object result = accountManagerFuture.getResult();
                j.f(result, "getResult(...)");
                zzbm zzbmVar = zzbp.zza;
                Intent intent = (Intent) ((Bundle) result).getParcelable(Constants.MessagerConstants.INTENT_KEY, Intent.class);
                if (intent == null) {
                    throw new IllegalStateException("AccountManager result bundle did not contain required Intent under key intent");
                }
                gVar.resumeWith(Result.m48constructorimpl(intent));
            } catch (AuthenticatorException e3) {
                this.zza.resumeWith(Result.m48constructorimpl(d.a(e3)));
            } catch (OperationCanceledException e10) {
                this.zza.resumeWith(Result.m48constructorimpl(d.a(e10)));
            } catch (IOException e11) {
                this.zza.resumeWith(Result.m48constructorimpl(d.a(e11)));
            } catch (Throwable th) {
                this.zza.resumeWith(Result.m48constructorimpl(d.a(new Exception("Failed to get intent from account manager result", th))));
            }
        }
    }
}

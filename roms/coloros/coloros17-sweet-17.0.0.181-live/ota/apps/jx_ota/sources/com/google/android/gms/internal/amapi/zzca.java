package com.google.android.gms.internal.amapi;

import android.content.ComponentName;
import c5.a;
import c5.e;
import c5.f;
import c5.g;
import c5.h;
import c5.i;
import c5.k;
import c5.l;
import com.google.android.managementapi.accountsetup.model.AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason;
import com.google.android.managementapi.accountsetup.model.AccountSetupAttempt$EnterpriseAccount$AuthenticationType;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzca {
    public static final a zza(zzef zzefVar) {
        j.g(zzefVar, "<this>");
        Object objConvert = zzbz.zza.reverse().convert(zzefVar);
        j.d(objConvert);
        zzcv zzcvVar = (zzcv) objConvert;
        g eVar = f.f2736a;
        String strZzj = zzcvVar.zzj();
        if (strZzj == null) {
            throw new NullPointerException("Null name");
        }
        ComponentName componentNameUnflattenFromString = zzcvVar.zzw() ? ComponentName.unflattenFromString(zzcvVar.zzb().zzd()) : null;
        ComponentName componentNameUnflattenFromString2 = zzcvVar.zzt() ? ComponentName.unflattenFromString(zzcvVar.zza().zzd()) : null;
        int iZzx = zzcvVar.zzx();
        int i9 = iZzx - 1;
        if (iZzx == 0) {
            throw null;
        }
        if (i9 == 0) {
            zzcvVar.zzh();
            eVar = new e(new l(), 3);
        } else if (i9 == 1) {
            zzcm zzcmVarZzc = zzcvVar.zzc();
            AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason accountSetupAttempt$AccountSetupError$AccountSetupFailureReason = AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason.ACCOUNT_SETUP_FAILURE_REASON_UNSPECIFIED;
            if (accountSetupAttempt$AccountSetupError$AccountSetupFailureReason == null) {
                throw new NullPointerException("Null failureReason");
            }
            int iOrdinal = zzcmVarZzc.zza().ordinal();
            if (iOrdinal == 1) {
                accountSetupAttempt$AccountSetupError$AccountSetupFailureReason = AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason.ACCOUNT_SETUP_FAILURE_REASON_UNKNOWN;
            } else if (iOrdinal == 2) {
                accountSetupAttempt$AccountSetupError$AccountSetupFailureReason = AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason.ACCOUNT_SETUP_FAILURE_ATTEMPT_CANCELLED;
            } else if (iOrdinal == 3) {
                accountSetupAttempt$AccountSetupError$AccountSetupFailureReason = AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason.ACCOUNT_SETUP_FAILURE_REQUIRED_ACCOUNT_NOT_IN_ENTERPRISE;
            } else if (iOrdinal == 4) {
                accountSetupAttempt$AccountSetupError$AccountSetupFailureReason = AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason.ACCOUNT_SETUP_FAILURE_NEW_ACCOUNT_NOT_IN_ENTERPRISE;
            }
            if (accountSetupAttempt$AccountSetupError$AccountSetupFailureReason == null) {
                throw new NullPointerException("Null failureReason");
            }
            eVar = new e(new i(accountSetupAttempt$AccountSetupError$AccountSetupFailureReason), 0);
        } else if (i9 == 2) {
            zzcs zzcsVarZzg = zzcvVar.zzg();
            if (AccountSetupAttempt$EnterpriseAccount$AuthenticationType.AUTHENTICATION_TYPE_UNSPECIFIED == null) {
                throw new NullPointerException("Null authenticationType");
            }
            String strZzg = zzcsVarZzg.zzg();
            if (strZzg == null) {
                throw new NullPointerException("Null emailAddress");
            }
            String strZzh = zzcsVarZzg.zzh();
            if (strZzh == null) {
                throw new NullPointerException("Null userId");
            }
            String strZze = zzcsVarZzg.zze();
            if (strZze == null) {
                throw new NullPointerException("Null deviceId");
            }
            AccountSetupAttempt$EnterpriseAccount$AuthenticationType accountSetupAttempt$EnterpriseAccount$AuthenticationTypeZza = zzbu.zza(zzcsVarZzg.zza());
            if (accountSetupAttempt$EnterpriseAccount$AuthenticationTypeZza == null) {
                throw new NullPointerException("Null authenticationType");
            }
            eVar = new e(new k(strZzg, strZzh, strZze, accountSetupAttempt$EnterpriseAccount$AuthenticationTypeZza), 1);
        } else if (i9 == 3) {
            zzco zzcoVarZzd = zzcvVar.zzd();
            eVar = new e(new c5.j(zzcoVarZzd.zzg() ? zzkx.zza(zzcoVarZzd.zzd()) : null), 2);
        }
        return new h(strZzj, componentNameUnflattenFromString, componentNameUnflattenFromString2, eVar);
    }
}

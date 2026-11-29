package com.google.android.gms.internal.amapi;

import android.content.ComponentName;
import com.google.android.managementapi.dpcmigration.model.DpcMigrationAttempt$State;
import j5.a;
import j5.b;
import j5.d;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.p;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzst {
    public static final a zza(zztd zztdVar) {
        j.g(zztdVar, "<this>");
        if (Instant.EPOCH == null) {
            throw new NullPointerException("Null createTime");
        }
        DpcMigrationAttempt$State dpcMigrationAttempt$State = DpcMigrationAttempt$State.STATE_UNSPECIFIED;
        if (dpcMigrationAttempt$State == null) {
            throw new NullPointerException("Null state");
        }
        String strZze = zztdVar.zze();
        if (strZze == null) {
            throw new NullPointerException("Null name");
        }
        zzatq zzatqVarZzd = zztdVar.zzd();
        Instant instantOfEpochSecond = Instant.ofEpochSecond(zzatqVarZzd.zzd(), zzatqVarZzd.zzc());
        if (instantOfEpochSecond == null) {
            throw new NullPointerException("Null createTime");
        }
        switch (zztdVar.zzb().ordinal()) {
            case 1:
                dpcMigrationAttempt$State = DpcMigrationAttempt$State.PREPARING_FOR_MIGRATION;
                break;
            case 2:
                dpcMigrationAttempt$State = DpcMigrationAttempt$State.RECEIVED_SERVER_RESPONSE;
                break;
            case 3:
                dpcMigrationAttempt$State = DpcMigrationAttempt$State.MIGRATING;
                break;
            case 4:
                dpcMigrationAttempt$State = DpcMigrationAttempt$State.MIGRATED;
                break;
            case 5:
                dpcMigrationAttempt$State = DpcMigrationAttempt$State.MIGRATION_TIMED_OUT;
                break;
            case 6:
                dpcMigrationAttempt$State = DpcMigrationAttempt$State.MIGRATION_TOKEN_EXPIRED;
                break;
            case 7:
                dpcMigrationAttempt$State = DpcMigrationAttempt$State.POLICY_NOT_FOUND;
                break;
            case 8:
                dpcMigrationAttempt$State = DpcMigrationAttempt$State.SERVER_ERROR;
                break;
            case 9:
                dpcMigrationAttempt$State = DpcMigrationAttempt$State.NETWORK_ERROR;
                break;
            case 10:
                dpcMigrationAttempt$State = DpcMigrationAttempt$State.UNKNOWN_ERROR;
                break;
            case 11:
                dpcMigrationAttempt$State = DpcMigrationAttempt$State.CONFIGURED_NETWORK_REMOVAL_ERROR;
                break;
            case 12:
                dpcMigrationAttempt$State = DpcMigrationAttempt$State.MIGRATION_FEATURE_NOT_ENABLED;
                break;
        }
        if (dpcMigrationAttempt$State != null) {
            return new d(strZze, instantOfEpochSecond, dpcMigrationAttempt$State);
        }
        throw new NullPointerException("Null state");
    }

    public static final zzuj zzb(b bVar, ComponentName componentName, ComponentName componentName2, zzavb zzavbVar) {
        j.g(bVar, "<this>");
        throw null;
    }

    public static final List zzc(zzuh zzuhVar) {
        j.g(zzuhVar, "<this>");
        List listZzc = zzuhVar.zzc();
        j.f(listZzc, "getDpcMigrationAttemptsList(...)");
        List<zztv> list = listZzc;
        ArrayList arrayList = new ArrayList(p.u0(list));
        for (zztv zztvVar : list) {
            j.d(zztvVar);
            arrayList.add(zza(zzsz.zza(zztvVar)));
        }
        return arrayList;
    }
}

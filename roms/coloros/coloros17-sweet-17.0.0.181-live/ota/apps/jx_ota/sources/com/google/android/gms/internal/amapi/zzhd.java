package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.commands.model.Command$CustomAppOperationStatus$OperationStatus;
import f5.a;
import f5.g;
import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public final class zzhd {
    public static a zza(zzic zzicVar) {
        Command$CustomAppOperationStatus$OperationStatus command$CustomAppOperationStatus$OperationStatus = Command$CustomAppOperationStatus$OperationStatus.OPERATION_STATUS_UNSPECIFIED;
        if (command$CustomAppOperationStatus$OperationStatus == null) {
            throw new NullPointerException("Null operationStatus");
        }
        String strZzd = zzicVar.zzd();
        if (strZzd == null) {
            throw new NullPointerException("Null packageName");
        }
        switch (zzicVar.zzh() - 2) {
            case 1:
                command$CustomAppOperationStatus$OperationStatus = Command$CustomAppOperationStatus$OperationStatus.STATUS_SUCCESS;
                break;
            case 2:
                command$CustomAppOperationStatus$OperationStatus = Command$CustomAppOperationStatus$OperationStatus.STATUS_FAILURE_INVALID;
                break;
            case 3:
                command$CustomAppOperationStatus$OperationStatus = Command$CustomAppOperationStatus$OperationStatus.STATUS_FAILURE;
                break;
            case 4:
                command$CustomAppOperationStatus$OperationStatus = Command$CustomAppOperationStatus$OperationStatus.STATUS_FAILURE_ABORTED;
                break;
            case 5:
                command$CustomAppOperationStatus$OperationStatus = Command$CustomAppOperationStatus$OperationStatus.STATUS_FAILURE_BLOCKED;
                break;
            case 6:
                command$CustomAppOperationStatus$OperationStatus = Command$CustomAppOperationStatus$OperationStatus.STATUS_FAILURE_INCOMPATIBLE;
                break;
            case 7:
                command$CustomAppOperationStatus$OperationStatus = Command$CustomAppOperationStatus$OperationStatus.STATUS_FAILURE_STORAGE;
                break;
            case 8:
                command$CustomAppOperationStatus$OperationStatus = Command$CustomAppOperationStatus$OperationStatus.STATUS_FAILURE_CONFLICT;
                break;
            case 9:
                command$CustomAppOperationStatus$OperationStatus = Command$CustomAppOperationStatus$OperationStatus.STATUS_FAILURE_NOT_CUSTOM;
                break;
            case 10:
                command$CustomAppOperationStatus$OperationStatus = Command$CustomAppOperationStatus$OperationStatus.STATUS_FAILURE_APP_NOT_FOUND;
                break;
            case 11:
                command$CustomAppOperationStatus$OperationStatus = Command$CustomAppOperationStatus$OperationStatus.STATUS_UNKNOWN;
                break;
            case 12:
                command$CustomAppOperationStatus$OperationStatus = Command$CustomAppOperationStatus$OperationStatus.STATUS_FAILURE_INCOMPATIBLE_CERTIFICATES;
                break;
            case 13:
                command$CustomAppOperationStatus$OperationStatus = Command$CustomAppOperationStatus$OperationStatus.STATUS_FAILURE_SYSTEM_APP;
                break;
            case 14:
                command$CustomAppOperationStatus$OperationStatus = Command$CustomAppOperationStatus$OperationStatus.STATUS_FAILURE_INVALID_PACKAGE_URI;
                break;
        }
        Command$CustomAppOperationStatus$OperationStatus command$CustomAppOperationStatus$OperationStatus2 = command$CustomAppOperationStatus$OperationStatus;
        if (command$CustomAppOperationStatus$OperationStatus2 == null) {
            throw new NullPointerException("Null operationStatus");
        }
        String strZze = zzicVar.zze();
        if (strZze == null) {
            throw new NullPointerException("Null statusMessage");
        }
        String strZzc = zzicVar.zzc();
        if (strZzc == null) {
            throw new NullPointerException("Null otherPackageName");
        }
        String strZzg = zzicVar.zzg();
        if (strZzg != null) {
            return new g(strZzd, command$CustomAppOperationStatus$OperationStatus2, strZze, strZzc, strZzg);
        }
        throw new NullPointerException("Null storagePath");
    }

    public static Instant zzb(zzatq zzatqVar) {
        return Instant.ofEpochSecond(zzatqVar.zzd(), zzatqVar.zzc());
    }
}

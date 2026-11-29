package com.google.android.managementapi.dpcmigration;

import com.heytap.mcssdk.mode.Message;
import kotlin.Metadata;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u001f\b\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0014\u0012\u0006\u0010\b\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\t\u0082\u0001\u0010\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, d2 = {"Lcom/google/android/managementapi/dpcmigration/DpcMigrationException;", "Ljava/lang/Exception;", Message.MESSAGE, "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "exception", "(Ljava/lang/Exception;)V", "Lcom/google/android/managementapi/dpcmigration/DpcMigrationAccessWifiStatePermissionMissingException;", "Lcom/google/android/managementapi/dpcmigration/DpcMigrationAndroidDevicePolicyNotInstalledException;", "Lcom/google/android/managementapi/dpcmigration/DpcMigrationAndroidDevicePolicyNotUpToDateException;", "Lcom/google/android/managementapi/dpcmigration/DpcMigrationApiLevelException;", "Lcom/google/android/managementapi/dpcmigration/DpcMigrationAwaitingMigrationException;", "Lcom/google/android/managementapi/dpcmigration/DpcMigrationDeviceIdMismatchException;", "Lcom/google/android/managementapi/dpcmigration/DpcMigrationDpcPackageNameMismatchException;", "Lcom/google/android/managementapi/dpcmigration/DpcMigrationDpcPackageSignatureMismatchException;", "Lcom/google/android/managementapi/dpcmigration/DpcMigrationInternalException;", "Lcom/google/android/managementapi/dpcmigration/DpcMigrationManagedAccountException;", "Lcom/google/android/managementapi/dpcmigration/DpcMigrationManagementModeMismatchException;", "Lcom/google/android/managementapi/dpcmigration/DpcMigrationTokenExpiredException;", "Lcom/google/android/managementapi/dpcmigration/DpcMigrationTokenParseException;", "Lcom/google/android/managementapi/dpcmigration/DpcMigrationTokenSignatureException;", "Lcom/google/android/managementapi/dpcmigration/DpcMigrationUnknownException;", "Lcom/google/android/managementapi/dpcmigration/DpcMigrationWifiRemovalRequestedOnCompanyOwnedDeviceException;", "java.com.google.android.libraries.enterprise.amapi.src.com.google.android.managementapi.dpcmigration_client"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DpcMigrationException extends Exception {
    public /* synthetic */ DpcMigrationException(Exception exc, f fVar) {
        this(exc.getMessage(), exc.getCause(), null);
    }

    public /* synthetic */ DpcMigrationException(String str, Throwable th, int i9, f fVar) {
        this(str, (i9 & 2) != 0 ? null : th, null);
    }

    public /* synthetic */ DpcMigrationException(String str, Throwable th, f fVar) {
        super(str, th);
    }
}

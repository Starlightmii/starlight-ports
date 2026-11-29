package com.google.android.managementapi.dpcmigration;

import com.heytap.mcssdk.mode.Message;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/android/managementapi/dpcmigration/DpcMigrationAndroidDevicePolicyNotUpToDateException;", "Lcom/google/android/managementapi/dpcmigration/DpcMigrationException;", Message.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "java.com.google.android.libraries.enterprise.amapi.src.com.google.android.managementapi.dpcmigration_client"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DpcMigrationAndroidDevicePolicyNotUpToDateException extends DpcMigrationException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DpcMigrationAndroidDevicePolicyNotUpToDateException(String message) {
        super(message, null, 2, null);
        j.g(message, "message");
    }
}

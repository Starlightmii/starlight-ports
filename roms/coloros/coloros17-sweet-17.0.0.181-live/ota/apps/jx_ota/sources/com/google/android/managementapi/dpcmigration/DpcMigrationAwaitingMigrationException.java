package com.google.android.managementapi.dpcmigration;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/managementapi/dpcmigration/DpcMigrationAwaitingMigrationException;", "Lcom/google/android/managementapi/dpcmigration/DpcMigrationException;", "<init>", "()V", "java.com.google.android.libraries.enterprise.amapi.src.com.google.android.managementapi.dpcmigration_client"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DpcMigrationAwaitingMigrationException extends DpcMigrationException {
    public static final DpcMigrationAwaitingMigrationException INSTANCE = new DpcMigrationAwaitingMigrationException();

    private DpcMigrationAwaitingMigrationException() {
        super("A migration is already in progress and another migration was attempted with a different migration token.", null, 2, null);
    }
}

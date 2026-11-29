package com.heytap.baselib.database;

import com.heytap.baselib.database.utils.DowngradeCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B)\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007¢\u0006\u0002\u0010\tB1\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fB7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/heytap/baselib/database/DbConfig;", "", "dbName", "", "dbVersion", "", "dbTableClasses", "", "Ljava/lang/Class;", "(Ljava/lang/String;I[Ljava/lang/Class;)V", "mDowngradeCallback", "Lcom/heytap/baselib/database/utils/DowngradeCallback;", "(Ljava/lang/String;I[Ljava/lang/Class;Lcom/heytap/baselib/database/utils/DowngradeCallback;)V", "mainIOCheck", "", "(Ljava/lang/String;I[Ljava/lang/Class;ZLcom/heytap/baselib/database/utils/DowngradeCallback;)V", "getDbName", "()Ljava/lang/String;", "getDbTableClasses", "()[Ljava/lang/Class;", "[Ljava/lang/Class;", "getDbVersion", "()I", "getMDowngradeCallback", "()Lcom/heytap/baselib/database/utils/DowngradeCallback;", "getMainIOCheck", "()Z", "TapDatabase"}, k = 1, mv = {1, 1, 16})
public final class DbConfig {
    private final String dbName;
    private final Class<?>[] dbTableClasses;
    private final int dbVersion;
    private final DowngradeCallback mDowngradeCallback;
    private final boolean mainIOCheck;

    public DbConfig(String dbName, int i9, Class<?>[] dbTableClasses, boolean z10, DowngradeCallback mDowngradeCallback) {
        j.h(dbName, "dbName");
        j.h(dbTableClasses, "dbTableClasses");
        j.h(mDowngradeCallback, "mDowngradeCallback");
        this.mainIOCheck = z10;
        this.dbTableClasses = dbTableClasses;
        this.dbName = dbName;
        this.dbVersion = i9;
        this.mDowngradeCallback = mDowngradeCallback;
    }

    public final String getDbName() {
        return this.dbName;
    }

    public final Class<?>[] getDbTableClasses() {
        return this.dbTableClasses;
    }

    public final int getDbVersion() {
        return this.dbVersion;
    }

    public final DowngradeCallback getMDowngradeCallback() {
        return this.mDowngradeCallback;
    }

    public final boolean getMainIOCheck() {
        return this.mainIOCheck;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DbConfig(String dbName, int i9, Class<?>[] dbTableClasses) {
        this(dbName, i9, dbTableClasses, false, new DowngradeCallback());
        j.h(dbName, "dbName");
        j.h(dbTableClasses, "dbTableClasses");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DbConfig(String dbName, int i9, Class<?>[] dbTableClasses, DowngradeCallback mDowngradeCallback) {
        this(dbName, i9, dbTableClasses, false, mDowngradeCallback);
        j.h(dbName, "dbName");
        j.h(dbTableClasses, "dbTableClasses");
        j.h(mDowngradeCallback, "mDowngradeCallback");
    }
}

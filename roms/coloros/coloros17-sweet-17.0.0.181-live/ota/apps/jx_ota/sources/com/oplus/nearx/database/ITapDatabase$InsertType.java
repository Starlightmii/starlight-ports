package com.oplus.nearx.database;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"com/oplus/nearx/database/ITapDatabase$InsertType", "", "Lcom/oplus/nearx/database/ITapDatabase$InsertType;", "TYPE_INSERT_IGNORE_ON_CONFLICT", "TYPE_INSERT_REPLACE_ON_CONFLICT", "TapDatabase_release"}, k = 1, mv = {1, 4, 0})
public final class ITapDatabase$InsertType {
    public static final ITapDatabase$InsertType TYPE_INSERT_IGNORE_ON_CONFLICT;
    public static final ITapDatabase$InsertType TYPE_INSERT_REPLACE_ON_CONFLICT;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ITapDatabase$InsertType[] f7898a;

    static {
        ITapDatabase$InsertType iTapDatabase$InsertType = new ITapDatabase$InsertType("TYPE_INSERT_IGNORE_ON_CONFLICT", 0);
        TYPE_INSERT_IGNORE_ON_CONFLICT = iTapDatabase$InsertType;
        ITapDatabase$InsertType iTapDatabase$InsertType2 = new ITapDatabase$InsertType("TYPE_INSERT_REPLACE_ON_CONFLICT", 1);
        TYPE_INSERT_REPLACE_ON_CONFLICT = iTapDatabase$InsertType2;
        f7898a = new ITapDatabase$InsertType[]{iTapDatabase$InsertType, iTapDatabase$InsertType2};
    }

    public static ITapDatabase$InsertType valueOf(String str) {
        return (ITapDatabase$InsertType) Enum.valueOf(ITapDatabase$InsertType.class, str);
    }

    public static ITapDatabase$InsertType[] values() {
        return (ITapDatabase$InsertType[]) f7898a.clone();
    }
}

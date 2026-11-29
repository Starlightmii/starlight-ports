package com.oplus.systemui.plugins.r8;

import android.database.sqlite.SQLiteStatement;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.wb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0649wb extends C0621vb implements InterfaceC0159en {
    public final SQLiteStatement c;

    public C0649wb(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.c = sQLiteStatement;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0159en
    public final int k() {
        return this.c.executeUpdateDelete();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0159en
    public final long y() {
        return this.c.executeInsert();
    }
}

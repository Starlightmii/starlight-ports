package com.oplus.systemui.plugins.r8;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.qb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0482qb implements SQLiteDatabase.CursorFactory {
    public final /* synthetic */ int a;
    public final /* synthetic */ InterfaceC0132dn b;

    public /* synthetic */ C0482qb(InterfaceC0132dn interfaceC0132dn, int i) {
        this.a = i;
        this.b = interfaceC0132dn;
    }

    @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
    public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        switch (this.a) {
            case 0:
                this.b.b(new C0621vb(sQLiteQuery));
                break;
            default:
                this.b.b(new C0621vb(sQLiteQuery));
                break;
        }
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }
}

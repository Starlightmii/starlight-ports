package com.oplus.systemui.plugins.r8;

import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import android.util.Pair;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.sb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0537sb implements DatabaseErrorHandler {
    public final /* synthetic */ C0555t1 a;
    public final /* synthetic */ C0509rb[] b;

    public C0537sb(C0555t1 c0555t1, C0509rb[] c0509rbArr) {
        this.a = c0555t1;
        this.b = c0509rbArr;
    }

    @Override // android.database.DatabaseErrorHandler
    public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
        C0509rb c0509rbA = C0565tb.a(this.b, sQLiteDatabase);
        this.a.getClass();
        Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + c0509rbA.b.getPath());
        SQLiteDatabase sQLiteDatabase2 = c0509rbA.b;
        if (!sQLiteDatabase2.isOpen()) {
            C0555t1.b(sQLiteDatabase2.getPath());
            return;
        }
        List<Pair<String, String>> attachedDbs = null;
        try {
            try {
                attachedDbs = sQLiteDatabase2.getAttachedDbs();
            } catch (SQLiteException unused) {
            }
            try {
                c0509rbA.close();
            } catch (IOException unused2) {
            }
        } finally {
            if (attachedDbs != null) {
                Iterator<Pair<String, String>> it = attachedDbs.iterator();
                while (it.hasNext()) {
                    C0555t1.b((String) it.next().second);
                }
            } else {
                C0555t1.b(sQLiteDatabase2.getPath());
            }
        }
    }
}

package com.oplus.nearx.track.internal.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f7923a = new Object();

    public static void a(Cursor cursor) {
        if (cursor != null) {
            try {
                if (cursor.isClosed()) {
                    return;
                }
                cursor.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static void b(ContentValues contentValues, ExceptionEntity exceptionEntity, ExceptionEntity exceptionEntity2) {
        contentValues.clear();
        contentValues.put("module_id", Long.valueOf(exceptionEntity.moduleId));
        contentValues.put(ClientDataEntity.COL_EVENT_TIME, Long.valueOf(exceptionEntity.eventTime));
        contentValues.put("exception", exceptionEntity.exception);
        contentValues.put("count", Long.valueOf(exceptionEntity.count + (exceptionEntity2 == null ? 0L : exceptionEntity2.count)));
        contentValues.put("module_version", exceptionEntity.moduleVersion);
        contentValues.put("md5", exceptionEntity.md5);
        contentValues.put("kv_properties", exceptionEntity.kvProperties);
    }

    public static void c(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.endTransaction();
            } catch (Throwable unused) {
            }
        }
    }
}

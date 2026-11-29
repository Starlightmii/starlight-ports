package com.oplus.nearx.track.internal.db;

import android.database.Cursor;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;

/* JADX INFO: loaded from: classes.dex */
public class ExceptionEntity {
    long _id = 0;

    @bc.a
    public long moduleId = 0;

    @bc.a
    public long eventTime = 0;

    @bc.a
    public String exception = "";

    @bc.a
    public long count = 1;

    @bc.a
    public String moduleVersion = "";

    @bc.a
    public String md5 = "";

    @bc.a
    public String kvProperties = "";

    public static ExceptionEntity convertCursor(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        ExceptionEntity exceptionEntity = new ExceptionEntity();
        exceptionEntity._id = cursor.getLong(cursor.getColumnIndex("_id"));
        exceptionEntity.moduleId = cursor.getLong(cursor.getColumnIndex("module_id"));
        exceptionEntity.eventTime = cursor.getLong(cursor.getColumnIndex(ClientDataEntity.COL_EVENT_TIME));
        exceptionEntity.exception = cursor.getString(cursor.getColumnIndex("exception"));
        exceptionEntity.count = cursor.getLong(cursor.getColumnIndex("count"));
        exceptionEntity.moduleVersion = cursor.getString(cursor.getColumnIndex("module_version"));
        exceptionEntity.md5 = cursor.getString(cursor.getColumnIndex("md5"));
        exceptionEntity.kvProperties = cursor.getString(cursor.getColumnIndex("kv_properties"));
        return exceptionEntity;
    }
}

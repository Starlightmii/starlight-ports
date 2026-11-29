package com.oplus.drs.core.db.service;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f7467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f7468b;

    public r(t tVar, boolean z10) {
        this.f7468b = tVar;
        this.f7467a = z10;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String[] strArr;
        String str;
        SQLiteDatabase readableDatabase = ((SQLiteOpenHelper) this.f7468b.f7473b.f13066a).getReadableDatabase();
        String[] strArr2 = {"_id", "event_key_long", "header_index", "common_header", "body_blob", "sequence_id", "common_appid", "common_logtag", "common_eventid", "head_switch", "event_level", "network_type", "upload_type", ClientDataEntity.COL_EVENT_TIME, "cache_flag", "event_source", "raw_size", "app_key"};
        if (this.f7467a) {
            strArr = new String[]{"0"};
            str = "cache_flag=?";
        } else {
            strArr = new String[]{"0", "0"};
            str = "cache_flag=? AND network_type=?";
        }
        Cursor cursorQuery = readableDatabase.query("common_info_rt", strArr2, str, strArr, null, null, "event_time ASC", String.valueOf(100));
        ArrayList arrayList = new ArrayList();
        long length = 0;
        for (int i9 = 0; cursorQuery.moveToNext() && i9 < 100; i9++) {
            try {
                byte[] blob = cursorQuery.getBlob(4);
                String string = cursorQuery.getString(3);
                length += ((long) (blob != null ? blob.length : 0)) + (string != null ? ((long) string.length()) * 2 : 0L);
                if (length > 1048576 && !arrayList.isEmpty()) {
                    break;
                }
                h9.c cVar = new h9.c(cursorQuery.getString(6), cursorQuery.getString(7), cursorQuery.getString(8), cursorQuery.getBlob(4), cursorQuery.getString(5), cursorQuery.getLong(13), cursorQuery.getInt(15));
                cVar.f9576a = cursorQuery.getLong(0);
                cVar.f9577b = cursorQuery.getLong(1);
                cVar.c = cursorQuery.getLong(2);
                cVar.f9578e = string;
                cVar.f9586m = cursorQuery.getInt(9);
                cVar.f9587n = cursorQuery.getInt(10);
                cVar.f9588o = cursorQuery.getInt(11);
                cVar.f9589p = cursorQuery.getInt(12);
                cVar.f9591r = cursorQuery.getInt(14);
                cVar.x = cursorQuery.getInt(16);
                cVar.f9583j = cursorQuery.getString(17);
                arrayList.add(cVar);
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        return arrayList;
    }
}

package com.oplus.drs.core.db.service;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f7469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7470b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f7471e;

    public s(t tVar, String str, int i9, boolean z10, boolean z11) {
        this.f7471e = tVar;
        this.f7469a = str;
        this.f7470b = i9;
        this.c = z10;
        this.d = z11;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i9;
        sc.c cVar = this.f7471e.f7472a;
        cVar.getClass();
        String str = this.f7469a;
        if (str == null || (i9 = this.f7470b) <= 0) {
            return new ArrayList();
        }
        SQLiteDatabase readableDatabase = ((SQLiteOpenHelper) cVar.f13066a).getReadableDatabase();
        String[] strArr = {"_id", "event_key_long", "header_index", "common_header", "body_blob", "sequence_id", "common_appid", "common_logtag", "common_eventid", "head_switch", "event_level", "network_type", "upload_type", ClientDataEntity.COL_EVENT_TIME, "cache_flag", "event_source", "raw_size", "app_key"};
        StringBuilder sb2 = new StringBuilder("cache_flag=0 AND common_appid=? AND upload_type=?");
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        arrayList.add(String.valueOf(1));
        if (!this.d) {
            sb2.append(" AND event_source NOT IN (2,4)");
        }
        if (!this.c) {
            sb2.append(" AND network_type=?");
            arrayList.add("0");
        }
        Cursor cursorQuery = readableDatabase.query("common_info_rt", strArr, sb2.toString(), (String[]) arrayList.toArray(new String[0]), null, null, "event_time ASC, _id ASC", String.valueOf(i9));
        ArrayList arrayList2 = new ArrayList();
        while (cursorQuery.moveToNext()) {
            try {
                byte[] blob = cursorQuery.getBlob(4);
                String string = cursorQuery.getString(3);
                h9.c cVar2 = new h9.c(cursorQuery.getString(6), cursorQuery.getString(7), cursorQuery.getString(8), blob, cursorQuery.getString(5), cursorQuery.getLong(13), cursorQuery.getInt(15));
                cVar2.f9576a = cursorQuery.getLong(0);
                cVar2.f9577b = cursorQuery.getLong(1);
                cVar2.c = cursorQuery.getLong(2);
                cVar2.f9578e = string;
                cVar2.f9586m = cursorQuery.getInt(9);
                cVar2.f9587n = cursorQuery.getInt(10);
                cVar2.f9588o = cursorQuery.getInt(11);
                cVar2.f9589p = cursorQuery.getInt(12);
                cVar2.f9591r = cursorQuery.getInt(14);
                cVar2.x = cursorQuery.getInt(16);
                cVar2.f9583j = cursorQuery.getString(17);
                arrayList2.add(cVar2);
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        return arrayList2;
    }
}

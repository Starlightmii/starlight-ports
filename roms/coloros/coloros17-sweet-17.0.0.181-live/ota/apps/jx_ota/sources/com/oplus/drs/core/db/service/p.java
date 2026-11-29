package com.oplus.drs.core.db.service;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7458b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f7459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f7460f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f7461g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f7462h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int[] f7463i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ t f7464j;

    public /* synthetic */ p(t tVar, String str, int i9, long j2, long j3, long j4, boolean z10, boolean z11, int[] iArr, int i10) {
        this.f7457a = i10;
        this.f7464j = tVar;
        this.f7458b = str;
        this.c = i9;
        this.d = j2;
        this.f7459e = j3;
        this.f7460f = j4;
        this.f7461g = z10;
        this.f7462h = z11;
        this.f7463i = iArr;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        long j2 = this.f7460f;
        long j3 = this.f7459e;
        boolean z10 = this.f7461g;
        boolean z11 = this.f7462h;
        long j4 = this.d;
        int i9 = this.c;
        int[] iArr = this.f7463i;
        String str = this.f7458b;
        t tVar = this.f7464j;
        switch (this.f7457a) {
            case 0:
                ra.a aVar = tVar.c;
                aVar.getClass();
                if (iArr.length == 0) {
                    return Collections.emptyList();
                }
                SQLiteDatabase readableDatabase = ((com.oplus.nearx.track.internal.db.c) aVar.f12797a).getReadableDatabase();
                String[] strArr = {"_id", "event_key_long", "header_index", "common_header", "body_blob", "sequence_id", "common_appid", "common_logtag", "common_eventid", "head_switch", "event_level", "network_type", "upload_type", ClientDataEntity.COL_EVENT_TIME, "cache_flag", "event_source", "raw_size", "app_key"};
                StringBuilder sb2 = new StringBuilder("cache_flag=0 AND common_appid=?");
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                if (i9 == 0) {
                    sb2.append(" AND event_level=0 AND event_key_long=?");
                    arrayList.add(String.valueOf(j4));
                } else {
                    sb2.append(" AND event_level!=0");
                }
                if (!z11) {
                    sb2.append(" AND event_source NOT IN (2,4)");
                }
                sb2.append(" AND ");
                sb2.append(ra.a.c(iArr.length, "upload_type"));
                for (int i10 : iArr) {
                    arrayList.add(String.valueOf(i10));
                }
                if (!z10) {
                    sb2.append(" AND network_type=0");
                }
                if (j3 > 0 || j2 > 0) {
                    sb2.append(" AND (event_time > ? OR (event_time = ? AND _id > ?))");
                    arrayList.add(String.valueOf(j3));
                    arrayList.add(String.valueOf(j3));
                    arrayList.add(String.valueOf(j2));
                }
                Cursor cursorQuery = readableDatabase.query("common_info_nr", strArr, sb2.toString(), (String[]) arrayList.toArray(new String[0]), null, null, "event_time ASC, _id ASC", String.valueOf(100));
                ArrayList arrayList2 = new ArrayList();
                long length = 0;
                for (int i11 = 0; cursorQuery.moveToNext() && i11 < 100; i11++) {
                    try {
                        byte[] blob = cursorQuery.getBlob(4);
                        String string = cursorQuery.getString(3);
                        length += ((long) (blob != null ? blob.length : 0)) + (string != null ? ((long) string.length()) * 2 : 0L);
                        if (length <= 1048576 || arrayList2.isEmpty()) {
                            h9.c cVar = new h9.c(cursorQuery.getString(6), cursorQuery.getString(7), cursorQuery.getString(8), blob, cursorQuery.getString(5), cursorQuery.getLong(13), cursorQuery.getInt(15));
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
                            arrayList2.add(cVar);
                        }
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                    break;
                }
                cursorQuery.close();
                return arrayList2;
            default:
                ra.a aVar2 = tVar.c;
                aVar2.getClass();
                if (str != null && iArr != null && iArr.length != 0) {
                    SQLiteDatabase readableDatabase2 = ((com.oplus.nearx.track.internal.db.c) aVar2.f12797a).getReadableDatabase();
                    StringBuilder sb3 = new StringBuilder("SELECT event_time, _id FROM common_info_nr WHERE cache_flag=0 AND common_appid=?");
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(str);
                    if (i9 == 0) {
                        sb3.append(" AND event_level=0 AND event_key_long=?");
                        arrayList3.add(String.valueOf(j4));
                    } else {
                        sb3.append(" AND event_level!=0");
                    }
                    if (!z11) {
                        sb3.append(" AND event_source NOT IN (2,4)");
                    }
                    if (!z10) {
                        sb3.append(" AND network_type=0");
                    }
                    sb3.append(" AND upload_type IN (");
                    for (int i12 = 0; i12 < iArr.length; i12++) {
                        if (i12 > 0) {
                            sb3.append(',');
                        }
                        sb3.append(iArr[i12]);
                    }
                    sb3.append(")");
                    if (j3 > 0 || j2 > 0) {
                        sb3.append(" AND (event_time > ? OR (event_time = ? AND _id > ?))");
                        arrayList3.add(String.valueOf(j3));
                        arrayList3.add(String.valueOf(j3));
                        arrayList3.add(String.valueOf(j2));
                    }
                    sb3.append(" ORDER BY event_time DESC, _id DESC LIMIT 1");
                    Cursor cursorRawQuery = readableDatabase2.rawQuery(sb3.toString(), (String[]) arrayList3.toArray(new String[0]));
                    try {
                        if (cursorRawQuery.moveToFirst()) {
                            return new long[]{cursorRawQuery.getLong(0), cursorRawQuery.getLong(1)};
                        }
                    } finally {
                        cursorRawQuery.close();
                    }
                }
                return null;
        }
    }
}

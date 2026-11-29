package com.oplus.drs.core.db.service;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7439b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f7440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f7441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f7442g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int[] f7443h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ t f7444i;

    public /* synthetic */ m(t tVar, String str, long j2, long j3, long j4, boolean z10, boolean z11, int[] iArr, int i9) {
        this.f7438a = i9;
        this.f7444i = tVar;
        this.f7439b = str;
        this.c = j2;
        this.d = j3;
        this.f7440e = j4;
        this.f7441f = z10;
        this.f7442g = z11;
        this.f7443h = iArr;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        long j2 = this.f7440e;
        long j3 = this.d;
        int[] iArr = this.f7443h;
        boolean z10 = this.f7441f;
        boolean z11 = this.f7442g;
        long j4 = this.c;
        String str = this.f7439b;
        t tVar = this.f7444i;
        switch (this.f7438a) {
            case 0:
                SQLiteDatabase readableDatabase = ((SQLiteOpenHelper) tVar.f7472a.f13066a).getReadableDatabase();
                String[] strArr = {"_id", "event_key_long", "header_index", "common_header", "body_blob", "sequence_id", "common_appid", "common_logtag", "common_eventid", "head_switch", "event_level", "network_type", "upload_type", ClientDataEntity.COL_EVENT_TIME, "cache_flag", "event_source", "raw_size", "app_key"};
                StringBuilder sb2 = new StringBuilder("cache_flag=0 AND common_appid=? AND event_level=0 AND event_key_long=?");
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                arrayList.add(String.valueOf(j4));
                if (!z11) {
                    sb2.append(" AND event_source NOT IN (2,4)");
                }
                if (!z10) {
                    sb2.append(" AND network_type=0");
                }
                if (iArr.length > 0) {
                    sb2.append(" AND ");
                    sb2.append(sc.c.f(iArr.length, "upload_type"));
                    for (int i9 : iArr) {
                        arrayList.add(String.valueOf(i9));
                    }
                }
                if (j3 > 0 || j2 > 0) {
                    sb2.append(" AND (event_time > ? OR (event_time = ? AND _id > ?))");
                    arrayList.add(String.valueOf(j3));
                    arrayList.add(String.valueOf(j3));
                    arrayList.add(String.valueOf(j2));
                }
                return sc.c.v(readableDatabase.query("common_info_rt", strArr, sb2.toString(), (String[]) arrayList.toArray(new String[0]), null, null, "event_time ASC, _id ASC", String.valueOf(100)));
            default:
                sc.c cVar = tVar.f7472a;
                if (str == null) {
                    cVar.getClass();
                } else {
                    SQLiteDatabase readableDatabase2 = ((SQLiteOpenHelper) cVar.f13066a).getReadableDatabase();
                    StringBuilder sb3 = new StringBuilder("SELECT event_time, _id FROM common_info_rt WHERE cache_flag=0 AND common_appid=? AND event_level=0 AND event_key_long=?");
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(str);
                    arrayList2.add(String.valueOf(j4));
                    if (!z11) {
                        sb3.append(" AND event_source NOT IN (2,4)");
                    }
                    if (!z10) {
                        sb3.append(" AND network_type=0");
                    }
                    if (iArr != null && iArr.length > 0) {
                        sb3.append(" AND ");
                        sb3.append(sc.c.f(iArr.length, "upload_type"));
                        for (int i10 : iArr) {
                            arrayList2.add(String.valueOf(i10));
                        }
                    }
                    if (j3 > 0 || j2 > 0) {
                        sb3.append(" AND (event_time > ? OR (event_time = ? AND _id > ?))");
                        arrayList2.add(String.valueOf(j3));
                        arrayList2.add(String.valueOf(j3));
                        arrayList2.add(String.valueOf(j2));
                    }
                    sb3.append(" ORDER BY event_time DESC, _id DESC LIMIT 1");
                    Cursor cursorRawQuery = readableDatabase2.rawQuery(sb3.toString(), (String[]) arrayList2.toArray(new String[0]));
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

package com.oplus.drs.core.db.service;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f7433b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f7434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashSet f7435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int[] f7436g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ t f7437h;

    public /* synthetic */ l(t tVar, long j2, long j3, boolean z10, boolean z11, HashSet hashSet, int[] iArr, int i9) {
        this.f7432a = i9;
        this.f7437h = tVar;
        this.f7433b = j2;
        this.c = j3;
        this.d = z10;
        this.f7434e = z11;
        this.f7435f = hashSet;
        this.f7436g = iArr;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f7432a) {
            case 0:
                SQLiteDatabase readableDatabase = ((SQLiteOpenHelper) this.f7437h.f7472a.f13066a).getReadableDatabase();
                StringBuilder sb2 = new StringBuilder("SELECT common_appid, upload_type, event_key_long FROM common_info_rt WHERE cache_flag=0 AND event_level=0");
                ArrayList arrayList = new ArrayList();
                if (!this.d) {
                    sb2.append(" AND network_type=0");
                }
                if (!this.f7434e) {
                    sb2.append(" AND event_source NOT IN (2,4)");
                }
                HashSet hashSet = this.f7435f;
                if (hashSet != null && !hashSet.isEmpty()) {
                    sb2.append(" AND ");
                    sb2.append(sc.c.g(hashSet.size()));
                    arrayList.addAll(hashSet);
                }
                int[] iArr = this.f7436g;
                int i9 = 0;
                if (iArr.length > 0) {
                    sb2.append(" AND ");
                    sb2.append(sc.c.f(iArr.length, "upload_type"));
                    for (int i10 : iArr) {
                        arrayList.add(String.valueOf(i10));
                    }
                }
                long j2 = this.f7433b;
                long j3 = this.c;
                if (j2 > 0 || j3 > 0) {
                    sb2.append(" AND (event_time > ? OR (event_time = ? AND _id > ?))");
                    arrayList.add(String.valueOf(j2));
                    arrayList.add(String.valueOf(j2));
                    arrayList.add(String.valueOf(j3));
                }
                sb2.append(" ORDER BY event_time ASC, _id ASC LIMIT 1");
                Cursor cursorRawQuery = readableDatabase.rawQuery(sb2.toString(), (String[]) arrayList.toArray(new String[0]));
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        return null;
                    }
                    String string = cursorRawQuery.getString(0);
                    int i11 = cursorRawQuery.getInt(1);
                    long j4 = cursorRawQuery.getLong(2);
                    if (i11 != 4 && i11 != 5) {
                        i9 = 1;
                    }
                    return new Object[]{string, Integer.valueOf(i9), Long.valueOf(j4)};
                } finally {
                    cursorRawQuery.close();
                }
            default:
                SQLiteDatabase readableDatabase2 = ((SQLiteOpenHelper) this.f7437h.f7472a.f13066a).getReadableDatabase();
                StringBuilder sb3 = new StringBuilder("SELECT common_appid, upload_type FROM common_info_rt WHERE cache_flag=0 AND event_level!=0");
                ArrayList arrayList2 = new ArrayList();
                if (!this.d) {
                    sb3.append(" AND network_type=0");
                }
                if (!this.f7434e) {
                    sb3.append(" AND event_source NOT IN (2,4)");
                }
                HashSet hashSet2 = this.f7435f;
                if (hashSet2 != null && !hashSet2.isEmpty()) {
                    sb3.append(" AND ");
                    sb3.append(sc.c.g(hashSet2.size()));
                    arrayList2.addAll(hashSet2);
                }
                int[] iArr2 = this.f7436g;
                int i12 = 0;
                if (iArr2.length > 0) {
                    sb3.append(" AND ");
                    sb3.append(sc.c.f(iArr2.length, "upload_type"));
                    for (int i13 : iArr2) {
                        arrayList2.add(String.valueOf(i13));
                    }
                }
                long j10 = this.f7433b;
                long j11 = this.c;
                if (j10 > 0 || j11 > 0) {
                    sb3.append(" AND (event_time > ? OR (event_time = ? AND _id > ?))");
                    arrayList2.add(String.valueOf(j10));
                    arrayList2.add(String.valueOf(j10));
                    arrayList2.add(String.valueOf(j11));
                }
                sb3.append(" ORDER BY event_time ASC, _id ASC LIMIT 1");
                Cursor cursorRawQuery2 = readableDatabase2.rawQuery(sb3.toString(), (String[]) arrayList2.toArray(new String[0]));
                try {
                    if (!cursorRawQuery2.moveToFirst()) {
                        return null;
                    }
                    String string2 = cursorRawQuery2.getString(0);
                    int i14 = cursorRawQuery2.getInt(1);
                    if (i14 != 4 && i14 != 5) {
                        i12 = 1;
                    }
                    return new Object[]{string2, Integer.valueOf(i12)};
                } finally {
                    cursorRawQuery2.close();
                }
        }
    }
}

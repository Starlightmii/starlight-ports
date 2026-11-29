package com.oplus.drs.core.db.service;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f7451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f7452b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f7453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashSet f7454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int[] f7455g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ t f7456h;

    public o(t tVar, long j2, long j3, boolean z10, boolean z11, boolean z12, HashSet hashSet, int[] iArr) {
        this.f7456h = tVar;
        this.f7451a = j2;
        this.f7452b = j3;
        this.c = z10;
        this.d = z11;
        this.f7453e = z12;
        this.f7454f = hashSet;
        this.f7455g = iArr;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        ra.a aVar = this.f7456h.c;
        aVar.getClass();
        int[] iArr = this.f7455g;
        Object[] objArr = null;
        if (iArr.length != 0) {
            SQLiteDatabase readableDatabase = ((com.oplus.nearx.track.internal.db.c) aVar.f12797a).getReadableDatabase();
            StringBuilder sb2 = new StringBuilder("SELECT common_appid, upload_type, event_level, event_key_long FROM common_info_nr WHERE cache_flag=0 AND upload_type IN (");
            int i9 = 0;
            for (int i10 = 0; i10 < iArr.length; i10++) {
                if (i10 > 0) {
                    sb2.append(',');
                }
                sb2.append(iArr[i10]);
            }
            sb2.append(")");
            ArrayList arrayList = new ArrayList();
            if (!this.c) {
                sb2.append(" AND network_type=0");
            }
            if (!this.f7453e) {
                sb2.append(" AND event_source NOT IN (2,4)");
            }
            HashSet hashSet = this.f7454f;
            if (hashSet != null && !hashSet.isEmpty()) {
                sb2.append(" AND ");
                int size = hashSet.size();
                StringBuilder sb3 = new StringBuilder("common_appid NOT IN (");
                for (int i11 = 0; i11 < size; i11++) {
                    if (i11 > 0) {
                        sb3.append(',');
                    }
                    sb3.append('?');
                }
                sb3.append(')');
                sb2.append(sb3.toString());
                arrayList.addAll(hashSet);
            }
            if (this.d) {
                sb2.append(" AND event_level=0");
            } else {
                sb2.append(" AND event_level!=0");
            }
            long j2 = this.f7451a;
            long j3 = this.f7452b;
            if (j2 > 0 || j3 > 0) {
                sb2.append(" AND (event_time > ? OR (event_time = ? AND _id > ?))");
                arrayList.add(String.valueOf(j2));
                arrayList.add(String.valueOf(j2));
                arrayList.add(String.valueOf(j3));
            }
            sb2.append(" ORDER BY event_time ASC, _id ASC LIMIT 1");
            Cursor cursorRawQuery = readableDatabase.rawQuery(sb2.toString(), (String[]) arrayList.toArray(new String[0]));
            try {
                if (cursorRawQuery.moveToFirst()) {
                    String string = cursorRawQuery.getString(0);
                    int i12 = cursorRawQuery.getInt(1);
                    int i13 = cursorRawQuery.getInt(2);
                    long j4 = cursorRawQuery.getLong(3);
                    if (i12 != 4 && i12 != 5) {
                        i9 = 1;
                    }
                    objArr = new Object[]{string, Integer.valueOf(i9), Integer.valueOf(i13), Long.valueOf(j4)};
                }
            } finally {
                cursorRawQuery.close();
            }
        }
        return objArr;
    }
}

package com.oplus.drs.core.db.service;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.oplus.drs.base.ChannelMode;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final sc.c f7472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final sc.c f7473b;
    public final ra.a c;
    public final com.oplus.nearx.track.internal.db.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap.KeySetView f7474e = ConcurrentHashMap.newKeySet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f7475f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicLong f7476g = new AtomicLong(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile androidx.core.view.h f7477h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile com.oplus.ota.shelf.s f7478i;

    public t(sc.c cVar, sc.c cVar2, ra.a aVar, com.oplus.nearx.track.internal.db.c cVar3) {
        this.f7472a = cVar;
        this.f7473b = cVar2;
        this.c = aVar;
        this.d = cVar3;
        if (q8.a.c != ChannelMode.STANDALONE) {
            return;
        }
        a2.k kVar = new a2.k(this, 20);
        try {
            r8.e.c().execute(kVar);
        } catch (Throwable th) {
            v8.d.d(4, "IngestRepository", "releaseStaleClaimsOnStartup async submit failed, fallback to sync", th);
            try {
                kVar.run();
            } catch (Throwable th2) {
                v8.d.d(4, "IngestRepository", "releaseStaleClaimsOnStartup fallback run failed", th2);
            }
        }
    }

    public static void a(SQLiteDatabase sQLiteDatabase, String str) {
        if (str == null) {
            return;
        }
        sQLiteDatabase.execSQL("INSERT INTO common_info_nr (event_key_long, header_index, common_header, body_blob, sequence_id, common_appid, common_logtag, common_eventid, head_switch, event_level, network_type, upload_type, event_time, cache_flag, event_source, raw_size) SELECT 0, header_index, common_header, body_blob, sequence_id, common_appid, common_logtag, common_eventid, head_switch, 1, 0, ?, event_time, ?, event_source, raw_size FROM common_info_rt WHERE common_appid=? AND event_key_long=0 AND cache_flag=? AND event_source IN (?, ?)", new Object[]{0, 1, str, 0, 1, 2});
        sQLiteDatabase.execSQL("DELETE FROM common_info_rt WHERE common_appid=? AND event_key_long=0 AND cache_flag=? AND event_source IN (?, ?)", new Object[]{str, 0, 1, 2});
        sQLiteDatabase.execSQL("UPDATE common_info_nr SET event_key_long=0, upload_type=?, cache_flag=?, event_level=?, network_type=? WHERE common_appid=? AND event_key_long=0 AND cache_flag=? AND event_source IN (?, ?)", new Object[]{0, 1, 1, 0, str, 0, 1, 2});
    }

    public static void b(List list, sc.c cVar, String str, String str2, long j2, HashSet hashSet) {
        if (cVar == null || list == null || list.isEmpty()) {
            return;
        }
        ArrayList<Long> arrayListE = e(list);
        ArrayList arrayList = new ArrayList();
        if (!arrayListE.isEmpty() && !str2.isEmpty()) {
            SQLiteDatabase writableDatabase = ((SQLiteOpenHelper) cVar.f13066a).getWritableDatabase();
            writableDatabase.beginTransaction();
            try {
                for (Long l4 : arrayListE) {
                    if (l4 != null) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("cache_flag", (Integer) 2);
                        contentValues.put("upload_claim_id", str2);
                        contentValues.put("upload_claim_time", Long.valueOf(j2));
                        if (writableDatabase.update("common_info_rt", contentValues, "_id=? AND cache_flag=?", new String[]{String.valueOf(l4), String.valueOf(0)}) == 1) {
                            arrayList.add(l4);
                        }
                    }
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            hashSet.add(str + ":" + ((Long) it.next()));
        }
    }

    public static HashMap d(List list) {
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h9.c cVar = (h9.c) it.next();
            if (cVar != null) {
                String strN = n(cVar);
                List arrayList = (List) map.get(strN);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(strN, arrayList);
                }
                arrayList.add(cVar);
            }
        }
        return map;
    }

    public static ArrayList e(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h9.c cVar = (h9.c) it.next();
            if (cVar != null) {
                arrayList.add(Long.valueOf(cVar.f9576a));
            }
        }
        return arrayList;
    }

    public static HashMap f(List list) {
        String str;
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h9.c cVar = (h9.c) it.next();
            if (cVar != null && (str = cVar.f9594u) != null && !str.isEmpty()) {
                List arrayList = (List) map.get(cVar.f9594u);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(cVar.f9594u, arrayList);
                }
                arrayList.add(Long.valueOf(cVar.f9576a));
            }
        }
        return map;
    }

    public static void g(List list, sc.c cVar, String str, long j2, HashSet hashSet) {
        if (cVar == null || list == null || list.isEmpty()) {
            return;
        }
        for (Map.Entry entry : f(list).entrySet()) {
            List<Long> list2 = (List) entry.getValue();
            String str2 = (String) entry.getKey();
            ArrayList arrayList = new ArrayList();
            if (list2 != null && !list2.isEmpty() && str2 != null && !str2.isEmpty()) {
                SQLiteDatabase writableDatabase = ((SQLiteOpenHelper) cVar.f13066a).getWritableDatabase();
                writableDatabase.beginTransaction();
                try {
                    for (Long l4 : list2) {
                        if (l4 != null) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("cache_flag", (Integer) 3);
                            contentValues.put("upload_success_time", Long.valueOf(j2));
                            if (writableDatabase.update("common_info_rt", contentValues, "_id=? AND cache_flag=? AND upload_claim_id=?", new String[]{String.valueOf(l4), String.valueOf(2), str2}) == 1) {
                                arrayList.add(l4);
                            }
                        }
                    }
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                hashSet.add(str + ":" + ((Long) it.next()));
            }
        }
    }

    public static void k(List list, sc.c cVar) {
        if (cVar == null || list == null || list.isEmpty()) {
            return;
        }
        for (Map.Entry entry : f(list).entrySet()) {
            List list2 = (List) entry.getValue();
            String str = (String) entry.getKey();
            if (list2 != null && !list2.isEmpty() && str != null && !str.isEmpty()) {
                SQLiteDatabase writableDatabase = ((SQLiteOpenHelper) cVar.f13066a).getWritableDatabase();
                ContentValues contentValues = new ContentValues();
                contentValues.put("cache_flag", (Integer) 0);
                contentValues.putNull("upload_claim_id");
                contentValues.put("upload_claim_time", (Integer) 0);
                String str2 = sc.c.f(list2.size(), "_id") + " AND cache_flag=? AND upload_claim_id=?";
                String[] strArr = new String[list2.size() + 2];
                for (int i9 = 0; i9 < list2.size(); i9++) {
                    strArr[i9] = String.valueOf(list2.get(i9));
                }
                strArr[list2.size()] = String.valueOf(2);
                strArr[list2.size() + 1] = str;
                writableDatabase.update("common_info_rt", contentValues, str2, strArr);
            }
        }
    }

    public static Object m(Callable callable) {
        try {
            return r8.e.b().submit(callable).get();
        } catch (Exception e3) {
            v8.d.d(5, "IngestRepository", "runRead() execute error", e3);
            return null;
        }
    }

    public static String n(h9.c cVar) {
        if (cVar.f9592s) {
            return "nr";
        }
        return cVar.f9593t ? "legacy_rt" : "rt";
    }

    public final ArrayList c(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        if (arrayList.isEmpty()) {
            return arrayList2;
        }
        com.oplus.nearx.track.internal.db.c cVar = this.d;
        if (cVar == null) {
            return new ArrayList(arrayList);
        }
        SQLiteDatabase writableDatabase = cVar.getWritableDatabase();
        long jCurrentTimeMillis = System.currentTimeMillis();
        writableDatabase.beginTransaction();
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                h9.c cVar2 = (h9.c) it.next();
                if (cVar2 != null) {
                    String str = cVar2.f9581h;
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("record_key", n(cVar2) + ":" + cVar2.f9576a + ":" + (str != null ? str : ""));
                    contentValues.put(ClientDataEntity.COL_APP_ID, cVar2.f9582i);
                    contentValues.put(ClientDataEntity.COL_EVENT_TIME, Long.valueOf(cVar2.f9590q));
                    contentValues.put("source_table", n(cVar2));
                    contentValues.put("local_id", Long.valueOf(cVar2.f9576a));
                    contentValues.put("sequence_id", str);
                    contentValues.put(ClientDataEntity.COL_CREATE_TIME, Long.valueOf(jCurrentTimeMillis));
                    if (writableDatabase.insertWithOnConflict("upload_success_log", null, contentValues, 4) != -1) {
                        arrayList2.add(cVar2);
                    }
                }
            }
            writableDatabase.setTransactionSuccessful();
            return arrayList2;
        } finally {
            writableDatabase.endTransaction();
        }
    }

    public final ArrayList h(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return new ArrayList();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap mapD = d(arrayList);
        HashSet hashSet = new HashSet();
        g((List) mapD.get("rt"), this.f7472a, "rt", jCurrentTimeMillis, hashSet);
        g((List) mapD.get("legacy_rt"), this.f7473b, "legacy_rt", jCurrentTimeMillis, hashSet);
        List list = (List) mapD.get("nr");
        ra.a aVar = this.c;
        if (aVar != null && list != null && !list.isEmpty()) {
            for (Map.Entry entry : f(list).entrySet()) {
                List<Long> list2 = (List) entry.getValue();
                String str = (String) entry.getKey();
                ArrayList arrayList2 = new ArrayList();
                if (list2 != null && !list2.isEmpty() && str != null && !str.isEmpty()) {
                    SQLiteDatabase writableDatabase = ((com.oplus.nearx.track.internal.db.c) aVar.f12797a).getWritableDatabase();
                    writableDatabase.beginTransaction();
                    try {
                        for (Long l4 : list2) {
                            if (l4 != null) {
                                ContentValues contentValues = new ContentValues();
                                contentValues.put("cache_flag", (Integer) 3);
                                contentValues.put("upload_success_time", Long.valueOf(jCurrentTimeMillis));
                                if (writableDatabase.update("common_info_nr", contentValues, "_id=? AND cache_flag=? AND upload_claim_id=?", new String[]{String.valueOf(l4), String.valueOf(2), str}) == 1) {
                                    arrayList2.add(l4);
                                }
                            }
                        }
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    hashSet.add("nr:" + ((Long) it.next()));
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            h9.c cVar = (h9.c) it2.next();
            if (cVar != null) {
                if (hashSet.contains(n(cVar) + ":" + cVar.f9576a)) {
                    arrayList3.add(cVar);
                }
            }
        }
        return arrayList3;
    }

    public final void i(long j2) {
        int iW;
        AtomicLong atomicLong = this.f7476g;
        long j3 = atomicLong.get();
        if (j2 - j3 >= 60000 && atomicLong.compareAndSet(j3, j2)) {
            long j4 = j2 - (q8.a.c == ChannelMode.STANDALONE ? 300000L : 1800000L);
            ra.a aVar = this.c;
            sc.c cVar = this.f7473b;
            sc.c cVar2 = this.f7472a;
            int iZ = 0;
            if (cVar2 != null) {
                try {
                    iW = cVar2.w(j4);
                } catch (Throwable th) {
                    v8.d.d(4, "IngestRepository", "recoverStaleUploadClaims failed", th);
                }
            } else {
                iW = 0;
            }
            if (cVar != null) {
                iW += cVar.w(j4);
            }
            if (aVar != null) {
                iW += aVar.r(j4);
            }
            if (iW > 0) {
                v8.d.k("IngestRepository", "recoverStaleUploadClaims recovered=" + iW);
            }
            long j10 = j2 - 300000;
            if (cVar2 != null) {
                try {
                    iZ = cVar2.z(j10);
                } catch (Throwable th2) {
                    v8.d.d(4, "IngestRepository", "sweepStaleSuccessPendingDelete failed", th2);
                    return;
                }
            }
            if (cVar != null) {
                iZ += cVar.z(j10);
            }
            if (aVar != null) {
                iZ += ((com.oplus.nearx.track.internal.db.c) aVar.f12797a).getWritableDatabase().delete("common_info_nr", "cache_flag=? AND upload_success_time>0 AND upload_success_time<?", new String[]{String.valueOf(3), String.valueOf(j10)});
            }
            if (iZ > 0) {
                v8.d.k("IngestRepository", "sweepStaleSuccessPendingDelete swept=" + iZ);
            }
        }
    }

    public final void j(ArrayList arrayList) {
        if (this.d == null || arrayList.isEmpty()) {
            return;
        }
        r8.e.i(new a(5, this, arrayList));
    }

    public final void l(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        HashMap mapD = d(list);
        k((List) mapD.get("rt"), this.f7472a);
        k((List) mapD.get("legacy_rt"), this.f7473b);
        List list2 = (List) mapD.get("nr");
        ra.a aVar = this.c;
        if (aVar == null || list2 == null || list2.isEmpty()) {
            return;
        }
        for (Map.Entry entry : f(list2).entrySet()) {
            List list3 = (List) entry.getValue();
            String str = (String) entry.getKey();
            if (list3 != null && !list3.isEmpty() && str != null && !str.isEmpty()) {
                SQLiteDatabase writableDatabase = ((com.oplus.nearx.track.internal.db.c) aVar.f12797a).getWritableDatabase();
                ContentValues contentValues = new ContentValues();
                contentValues.put("cache_flag", (Integer) 0);
                contentValues.putNull("upload_claim_id");
                contentValues.put("upload_claim_time", (Integer) 0);
                String str2 = ra.a.c(list3.size(), "_id") + " AND cache_flag=? AND upload_claim_id=?";
                String[] strArr = new String[list3.size() + 2];
                for (int i9 = 0; i9 < list3.size(); i9++) {
                    strArr[i9] = String.valueOf(list3.get(i9));
                }
                strArr[list3.size()] = String.valueOf(2);
                strArr[list3.size() + 1] = str;
                writableDatabase.update("common_info_nr", contentValues, str2, strArr);
            }
        }
    }
}

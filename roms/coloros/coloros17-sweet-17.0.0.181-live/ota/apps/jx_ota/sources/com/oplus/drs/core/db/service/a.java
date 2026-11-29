package com.oplus.drs.core.db.service;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7391b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(int i9, Object obj, Object obj2) {
        this.f7390a = i9;
        this.c = obj;
        this.f7391b = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x013f  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b9  */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        String str2;
        Iterator it;
        char c;
        boolean z10;
        int iLongForQuery;
        String str3;
        switch (this.f7390a) {
            case 0:
                c cVar = (c) this.c;
                try {
                    c.a(cVar, (CapacityGovernor$CleanupTriggerReason) this.f7391b);
                    return null;
                } finally {
                    cVar.f7408h.set(false);
                }
            case 1:
                androidx.core.view.h hVar = ((i) this.c).f7424a;
                hVar.getClass();
                h9.e eVar = new h9.e();
                List<h9.d> list = (List) this.f7391b;
                if (!list.isEmpty()) {
                    SQLiteDatabase writableDatabase = ((com.oplus.nearx.track.internal.db.c) hVar.f1387a).getWritableDatabase();
                    HashSet<String> hashSet = new HashSet();
                    for (h9.d dVar : list) {
                        if (dVar != null && (str2 = dVar.f9597a) != null) {
                            hashSet.add(str2);
                        }
                    }
                    HashSet hashSet2 = new HashSet();
                    writableDatabase.beginTransaction();
                    try {
                        HashMap mapJ = androidx.core.view.h.j(writableDatabase, hashSet);
                        for (h9.d dVar2 : list) {
                            if (dVar2 != null && (str = dVar2.f9597a) != null) {
                                String str4 = str + "#" + dVar2.c + "#" + dVar2.d;
                                h9.d dVar3 = (h9.d) mapJ.get(str4);
                                if (dVar3 == null || !dVar3.equals(dVar2)) {
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("appId", dVar2.f9597a);
                                    contentValues.put("event_key_long", Long.valueOf(dVar2.f9598b));
                                    contentValues.put("eventGroup", dVar2.c);
                                    contentValues.put(DcsCompatEventConverter.EVT_EVENT_ID, dVar2.d);
                                    contentValues.put("acceptNetType", Integer.valueOf(dVar2.f9599e));
                                    contentValues.put("headSwitch", Integer.valueOf(dVar2.f9600f));
                                    contentValues.put("eventLevel", Integer.valueOf(dVar2.f9601g));
                                    contentValues.put("uploadType", Integer.valueOf(dVar2.f9602h));
                                    contentValues.put(ClientDataEntity.COL_STATUS, Integer.valueOf(dVar2.f9603i));
                                    contentValues.put("v", Integer.valueOf(dVar2.f9605k));
                                    contentValues.put("updated_at", Long.valueOf(dVar2.f9606l));
                                    contentValues.put("sample_rate", Integer.valueOf(dVar2.f9604j));
                                    if (writableDatabase.insertWithOnConflict("event_rules", null, contentValues, 5) != -1) {
                                        eVar.f9607a.add(dVar2);
                                        mapJ.put(str4, dVar2);
                                    } else {
                                        eVar.c.add(dVar2);
                                        hashSet2.add(dVar2.f9597a);
                                    }
                                }
                            }
                        }
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                        for (String str5 : hashSet) {
                            if (!hashSet2.contains(str5) && str5 != null) {
                                eVar.f9608b.add(str5);
                            }
                        }
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                return eVar;
            case 2:
                a0.d dVar4 = ((i) this.c).f7425b;
                dVar4.getClass();
                ArrayList<h9.f> arrayList = (ArrayList) this.f7391b;
                int i9 = 0;
                if (!arrayList.isEmpty()) {
                    SQLiteDatabase writableDatabase2 = ((com.oplus.nearx.track.internal.db.c) dVar4.f31a).getWritableDatabase();
                    writableDatabase2.beginTransaction();
                    try {
                        for (h9.f fVar : arrayList) {
                            ContentValues contentValues2 = new ContentValues();
                            contentValues2.put("scope", fVar.f9609a);
                            contentValues2.put("appId", fVar.f9610b);
                            contentValues2.put("bizHost", fVar.c);
                            contentValues2.put("techHost", fVar.d);
                            contentValues2.put("v", Integer.valueOf(fVar.f9611e));
                            contentValues2.put("is_expired", Integer.valueOf(fVar.f9612f));
                            contentValues2.put("updated_at", Long.valueOf(fVar.f9613g));
                            contentValues2.put("area", fVar.f9614h);
                            if (writableDatabase2.insertWithOnConflict("host_config", null, contentValues2, 5) != -1) {
                                i9++;
                            }
                        }
                        writableDatabase2.setTransactionSuccessful();
                    } finally {
                        writableDatabase2.endTransaction();
                    }
                }
                return Integer.valueOf(i9);
            case 3:
                SQLiteDatabase writableDatabase3 = ((com.oplus.nearx.track.internal.db.c) ((i) this.c).d.f10402a).getWritableDatabase();
                ContentValues contentValues3 = new ContentValues();
                h9.a aVar = (h9.a) this.f7391b;
                contentValues3.put("appId", aVar.f9568a);
                contentValues3.put("app_key", aVar.f9569b);
                contentValues3.put("app_secret", aVar.c);
                writableDatabase3.replace("app_secrets", null, contentValues3);
                return null;
            case 4:
                SQLiteDatabase writableDatabase4 = ((com.oplus.nearx.track.internal.db.c) ((j) this.c).f7428a.f13533a).getWritableDatabase();
                ContentValues contentValues4 = new ContentValues();
                String str6 = (String) this.f7391b;
                contentValues4.put("headerJson", str6);
                contentValues4.put("created_at", Long.valueOf(System.currentTimeMillis()));
                long jInsertWithOnConflict = writableDatabase4.insertWithOnConflict("header_index", null, contentValues4, 4);
                if (jInsertWithOnConflict == -1) {
                    Cursor cursorQuery = writableDatabase4.query("header_index", new String[]{"_id"}, "headerJson=?", new String[]{str6}, null, null, null);
                    try {
                        if (cursorQuery.moveToFirst()) {
                            jInsertWithOnConflict = cursorQuery.getLong(0);
                            cursorQuery.close();
                        } else {
                            cursorQuery.close();
                            jInsertWithOnConflict = -1;
                        }
                    } catch (Throwable th2) {
                        cursorQuery.close();
                        throw th2;
                    }
                }
                return Long.valueOf(jInsertWithOnConflict);
            case 5:
                SQLiteDatabase writableDatabase5 = ((t) this.c).d.getWritableDatabase();
                HashSet hashSet3 = new HashSet();
                for (h9.d dVar5 : (ArrayList) this.f7391b) {
                    if (dVar5 != null && (str3 = dVar5.f9597a) != null) {
                        hashSet3.add(str3);
                    }
                }
                if (!hashSet3.isEmpty()) {
                    writableDatabase5.beginTransaction();
                    try {
                        Iterator it2 = hashSet3.iterator();
                        while (it2.hasNext()) {
                            t.a(writableDatabase5, (String) it2.next());
                        }
                        writableDatabase5.setTransactionSuccessful();
                        writableDatabase5.endTransaction();
                    } catch (Throwable th3) {
                        writableDatabase5.endTransaction();
                        throw th3;
                    }
                }
                HashSet hashSet4 = new HashSet();
                char c4 = 3;
                ArrayList arrayList2 = new ArrayList(3);
                ArrayList arrayList3 = new ArrayList(3);
                Iterator it3 = ((ArrayList) this.f7391b).iterator();
                int i10 = 0;
                int i11 = 0;
                while (it3.hasNext()) {
                    h9.d dVar6 = (h9.d) it3.next();
                    if (dVar6 == null) {
                        c = c4;
                        it = it3;
                    } else {
                        String str7 = dVar6.f9597a;
                        String str8 = dVar6.c;
                        String str9 = dVar6.d;
                        if (str7 == null || str8 == null || str9 == null) {
                            c = c4;
                            it = it3;
                        } else {
                            writableDatabase5.beginTransaction();
                            try {
                                it = it3;
                                if (dVar6.f9603i == 4) {
                                    if (j8.b.t(dVar6.f9604j, j8.b.j())) {
                                        ((t) this.c).f7472a.getClass();
                                        sc.c.t(writableDatabase5, dVar6);
                                        ((t) this.c).c.getClass();
                                        ra.a.q(writableDatabase5, dVar6);
                                        int i12 = dVar6.f9602h;
                                        z10 = true;
                                        if (i12 == 2 || i12 == 1) {
                                            String str10 = dVar6.f9597a;
                                            String str11 = dVar6.c;
                                            String str12 = dVar6.d;
                                            if (str10 == null || str11 == null || str12 == null) {
                                                iLongForQuery = 0;
                                            } else {
                                                Object[] objArr = {str10, str11, str12, 1, 2};
                                                writableDatabase5.execSQL("INSERT INTO common_info_rt (event_key_long, header_index, common_header, body_blob, sequence_id, common_appid, common_logtag, common_eventid, head_switch, event_level, network_type, upload_type, event_time, cache_flag, event_source, raw_size) SELECT event_key_long, header_index, common_header, body_blob, sequence_id, common_appid, common_logtag, common_eventid, head_switch, event_level, network_type, upload_type, event_time, cache_flag, event_source, raw_size FROM common_info_nr WHERE cache_flag=0 AND common_appid=? AND common_logtag=? AND common_eventid=? AND upload_type IN (?, ?)", objArr);
                                                iLongForQuery = (int) DatabaseUtils.longForQuery(writableDatabase5, "SELECT changes()", null);
                                                if (iLongForQuery <= 0) {
                                                    iLongForQuery = 0;
                                                } else {
                                                    writableDatabase5.execSQL("DELETE FROM common_info_nr WHERE cache_flag=0 AND common_appid=? AND common_logtag=? AND common_eventid=? AND upload_type IN (?, ?)", objArr);
                                                }
                                            }
                                            if (iLongForQuery > 0) {
                                            }
                                        }
                                        c = 3;
                                    } else {
                                        i10++;
                                        if (arrayList2.size() < 3) {
                                            arrayList2.add("appId=" + str7 + ", group=" + str8 + ", eventId=" + str9 + ", sampleRate=" + dVar6.f9604j);
                                        }
                                    }
                                    z10 = false;
                                    c = 3;
                                } else {
                                    i11++;
                                    c = 3;
                                    if (arrayList3.size() < 3) {
                                        arrayList3.add("appId=" + str7 + ", group=" + str8 + ", eventId=" + str9 + ", status=" + dVar6.f9603i);
                                    }
                                    z10 = false;
                                }
                                writableDatabase5.setTransactionSuccessful();
                                writableDatabase5.endTransaction();
                                if (z10) {
                                    hashSet4.add(str7);
                                }
                            } catch (Throwable th4) {
                                writableDatabase5.endTransaction();
                                throw th4;
                            }
                        }
                    }
                    c4 = c;
                    it3 = it;
                }
                androidx.core.view.h hVar2 = ((t) this.c).f7477h;
                if (hVar2 != null && !hashSet4.isEmpty()) {
                    hVar2.k(2);
                }
                if (i10 <= 0 && i11 <= 0) {
                    return null;
                }
                v8.d.k("IngestRepository", "refreshPendingByChangedRules summary: changedRules=" + ((ArrayList) this.f7391b).size() + ", samplingRejectSkipped=" + i10 + ", nonOnlineSkipped=" + i11 + ", samplingRejectSamples=" + arrayList2 + ", nonOnlineSamples=" + arrayList3);
                return null;
            default:
                ArrayList arrayList4 = (ArrayList) this.f7391b;
                SQLiteDatabase writableDatabase6 = ((com.oplus.nearx.track.internal.db.c) ((com.oplus.ota.shelf.s) this.c).f8189a).getWritableDatabase();
                int i13 = 0;
                int i14 = 0;
                while (i13 < arrayList4.size()) {
                    try {
                        int i15 = i13 + 100;
                        List listSubList = arrayList4.subList(i13, Math.min(i15, arrayList4.size()));
                        StringBuilder sb2 = new StringBuilder();
                        for (int i16 = 0; i16 < listSubList.size(); i16++) {
                            if (i16 > 0) {
                                sb2.append(",");
                            }
                            sb2.append("?");
                        }
                        String str13 = "sequence_id IN (" + ((Object) sb2) + ")";
                        String[] strArr = new String[listSubList.size()];
                        for (int i17 = 0; i17 < listSubList.size(); i17++) {
                            strArr[i17] = (String) listSubList.get(i17);
                        }
                        int iDelete = writableDatabase6.delete("data_reconciliation", str13, strArr);
                        i14 += iDelete;
                        v8.d.e("DataReconciliationDaoImpl", String.format("removeBySequenceIds batch: deleted=%d", Integer.valueOf(iDelete)));
                        i13 = i15;
                    } catch (Exception e3) {
                        v8.d.d(5, "DataReconciliationDaoImpl", "removeBySequenceIds error: " + e3.getMessage(), e3);
                        return null;
                    }
                }
                v8.d.j("DataReconciliationDaoImpl", String.format("removeBySequenceIds total: deleted=%d", Integer.valueOf(i14)));
                return null;
        }
    }
}

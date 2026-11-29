package com.oplus.drs.core.db.service;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.UUID;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class q implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7466b;

    public /* synthetic */ q(Object obj, int i9) {
        this.f7465a = i9;
        this.f7466b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f7465a) {
            case 0:
                t tVar = (t) this.f7466b;
                sc.c cVar = tVar.f7472a;
                cVar.getClass();
                ArrayList arrayList = new ArrayList();
                Cursor cursorRawQuery = ((SQLiteOpenHelper) cVar.f13066a).getReadableDatabase().rawQuery("SELECT DISTINCT common_appid FROM common_info_rt", null);
                while (cursorRawQuery.moveToNext()) {
                    try {
                        arrayList.add(cursorRawQuery.getString(0));
                    } catch (Throwable th) {
                        cursorRawQuery.close();
                        throw th;
                    }
                }
                cursorRawQuery.close();
                ra.a aVar = tVar.c;
                aVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                Cursor cursorRawQuery2 = ((com.oplus.nearx.track.internal.db.c) aVar.f12797a).getReadableDatabase().rawQuery("SELECT DISTINCT common_appid FROM common_info_nr", null);
                while (cursorRawQuery2.moveToNext()) {
                    try {
                        arrayList2.add(cursorRawQuery2.getString(0));
                    } catch (Throwable th2) {
                        cursorRawQuery2.close();
                        throw th2;
                    }
                }
                cursorRawQuery2.close();
                HashSet hashSet = new HashSet();
                hashSet.addAll(arrayList);
                hashSet.addAll(arrayList2);
                return new ArrayList(hashSet);
            default:
                SQLiteDatabase writableDatabase = ((com.oplus.nearx.track.internal.db.c) ((com.oplus.ota.shelf.s) this.f7466b).f8189a).getWritableDatabase();
                ArrayList arrayList3 = new ArrayList();
                try {
                    String string = UUID.randomUUID().toString();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    writableDatabase.beginTransaction();
                    try {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("sequence_id", string);
                        contentValues.put(ClientDataEntity.COL_UPDATE_TIME, Long.valueOf(jCurrentTimeMillis));
                        int iUpdate = writableDatabase.update("data_reconciliation", contentValues, "(sequence_id='0' OR sequence_id IS NULL)", null);
                        if (iUpdate <= 0) {
                            v8.d.e("DataReconciliationDaoImpl", "queryReconciliationList: no untagged records found");
                            writableDatabase.setTransactionSuccessful();
                            writableDatabase.endTransaction();
                        } else {
                            v8.d.e("DataReconciliationDaoImpl", String.format("queryReconciliationList: marked %d records with UUID=%s", Integer.valueOf(iUpdate), string));
                            Cursor cursorRawQuery3 = writableDatabase.rawQuery("SELECT * FROM data_reconciliation WHERE sequence_id=? ORDER BY event_time ASC", new String[]{string});
                            while (cursorRawQuery3.moveToNext()) {
                                try {
                                    arrayList3.add(com.oplus.ota.shelf.s.j(cursorRawQuery3));
                                } catch (Throwable th3) {
                                    cursorRawQuery3.close();
                                    throw th3;
                                }
                            }
                            cursorRawQuery3.close();
                            writableDatabase.setTransactionSuccessful();
                            writableDatabase.endTransaction();
                            v8.d.j("DataReconciliationDaoImpl", String.format("queryReconciliationList: queried %d records with UUID=%s", Integer.valueOf(arrayList3.size()), string));
                        }
                    } catch (Throwable th4) {
                        writableDatabase.endTransaction();
                        throw th4;
                    }
                } catch (Exception e3) {
                    v8.d.d(5, "DataReconciliationDaoImpl", "queryReconciliationList error: " + e3.getMessage(), e3);
                }
                return arrayList3;
        }
    }
}

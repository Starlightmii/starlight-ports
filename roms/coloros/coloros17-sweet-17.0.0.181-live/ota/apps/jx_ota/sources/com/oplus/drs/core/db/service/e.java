package com.oplus.drs.core.db.service;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7416a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7417b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public e(com.oplus.ota.shelf.s sVar, Map map, String str) {
        this.d = sVar;
        this.c = map;
        this.f7417b = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f7416a) {
            case 0:
                androidx.core.view.h hVar = ((i) this.d).f7424a;
                String str = this.f7417b;
                if (str == null) {
                    hVar.getClass();
                    throw new IllegalArgumentException("appId cannot be null");
                }
                SQLiteDatabase writableDatabase = ((com.oplus.nearx.track.internal.db.c) hVar.f1387a).getWritableDatabase();
                writableDatabase.beginTransaction();
                try {
                    writableDatabase.delete("event_rules", "appId=?", new String[]{str});
                    for (h9.d dVar : (ArrayList) this.c) {
                        if (dVar != null) {
                            if (!str.equals(dVar.f9597a)) {
                                throw new IllegalArgumentException("replaceAllByAppId rule appId mismatch");
                            }
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("appId", dVar.f9597a);
                            contentValues.put("event_key_long", Long.valueOf(dVar.f9598b));
                            contentValues.put("eventGroup", dVar.c);
                            contentValues.put(DcsCompatEventConverter.EVT_EVENT_ID, dVar.d);
                            contentValues.put("acceptNetType", Integer.valueOf(dVar.f9599e));
                            contentValues.put("headSwitch", Integer.valueOf(dVar.f9600f));
                            contentValues.put("eventLevel", Integer.valueOf(dVar.f9601g));
                            contentValues.put("uploadType", Integer.valueOf(dVar.f9602h));
                            contentValues.put(ClientDataEntity.COL_STATUS, Integer.valueOf(dVar.f9603i));
                            contentValues.put("v", Integer.valueOf(dVar.f9605k));
                            contentValues.put("updated_at", Long.valueOf(dVar.f9606l));
                            contentValues.put("sample_rate", Integer.valueOf(dVar.f9604j));
                            if (writableDatabase.insertWithOnConflict("event_rules", null, contentValues, 5) == -1) {
                                throw new IllegalStateException("replaceAllByAppId insert failed for appId=" + str);
                            }
                        }
                    }
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                    return null;
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            default:
                SQLiteDatabase writableDatabase2 = ((com.oplus.nearx.track.internal.db.c) ((com.oplus.ota.shelf.s) this.d).f8189a).getWritableDatabase();
                int iN = com.oplus.ota.shelf.s.n();
                writableDatabase2.beginTransaction();
                try {
                    try {
                        for (Map.Entry entry : ((Map) this.c).entrySet()) {
                            int iIntValue = entry.getValue() != null ? ((Integer) entry.getValue()).intValue() : 0;
                            if (iIntValue > 0) {
                                long jLongValue = ((Long) entry.getKey()).longValue();
                                ga.e eVarU = com.oplus.ota.shelf.s.u(writableDatabase2, this.f7417b, jLongValue, com.oplus.ota.shelf.s.o(jLongValue), iN);
                                eVarU.f9182h += (long) iIntValue;
                                eVarU.f9194t = System.currentTimeMillis();
                                com.oplus.ota.shelf.s.z(writableDatabase2, eVarU);
                            }
                        }
                        writableDatabase2.setTransactionSuccessful();
                    } finally {
                        writableDatabase2.endTransaction();
                    }
                    break;
                } catch (Exception e3) {
                    v8.d.d(5, "DataReconciliationDaoImpl", "insertOrUpdateCachedBatch error: appId=" + this.f7417b + ", " + e3.getMessage(), e3);
                }
                return null;
        }
    }

    public e(i iVar, String str, ArrayList arrayList) {
        this.d = iVar;
        this.f7417b = str;
        this.c = arrayList;
    }
}

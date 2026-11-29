package com.oplus.drs.core.db.service;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.allawn.cryptography.security.attestation.AttestationProperties;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7415b;
    public final /* synthetic */ i c;

    public /* synthetic */ d(i iVar, String str, int i9) {
        this.f7414a = i9;
        this.c = iVar;
        this.f7415b = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        boolean z10;
        switch (this.f7414a) {
            case 0:
                androidx.core.view.h hVar = this.c.f7424a;
                String str = this.f7415b;
                if (str == null) {
                    hVar.getClass();
                    z10 = false;
                } else {
                    Cursor cursorQuery = ((com.oplus.nearx.track.internal.db.c) hVar.f1387a).getReadableDatabase().query("event_rules", new String[]{"appId"}, "appId=?", new String[]{str}, null, null, null, "1");
                    try {
                        boolean zMoveToFirst = cursorQuery.moveToFirst();
                        cursorQuery.close();
                        z10 = zMoveToFirst;
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                }
                return Boolean.valueOf(z10);
            case 1:
                return this.c.f7425b.n("GLOBAL", null, this.f7415b);
            case 2:
                SQLiteDatabase readableDatabase = ((com.oplus.nearx.track.internal.db.c) this.c.f7425b.f31a).getReadableDatabase();
                ArrayList arrayList = new ArrayList();
                Cursor cursorQuery2 = readableDatabase.query("host_config", new String[]{"scope", "appId", "bizHost", "techHost", "v", "is_expired", "updated_at", "area"}, "scope=? AND (area=? OR area IS NULL)", new String[]{AttestationProperties.APP, this.f7415b}, null, null, null);
                while (cursorQuery2.moveToNext()) {
                    try {
                        h9.f fVar = new h9.f();
                        fVar.f9609a = cursorQuery2.getString(0);
                        fVar.f9610b = cursorQuery2.getString(1);
                        fVar.c = cursorQuery2.getString(2);
                        fVar.d = cursorQuery2.getString(3);
                        fVar.f9611e = cursorQuery2.getInt(4);
                        fVar.f9612f = cursorQuery2.getInt(5);
                        fVar.f9613g = cursorQuery2.getLong(6);
                        fVar.f9614h = cursorQuery2.getString(7);
                        arrayList.add(fVar);
                    } catch (Throwable th2) {
                        if (cursorQuery2 != null) {
                            try {
                                cursorQuery2.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            break;
                        }
                        throw th2;
                    }
                }
                cursorQuery2.close();
                return arrayList;
            case 3:
                return this.c.d.h(this.f7415b);
            default:
                androidx.core.view.h hVar2 = this.c.f7424a;
                String str2 = this.f7415b;
                if (str2 == null) {
                    hVar2.getClass();
                    return Collections.emptyList();
                }
                Cursor cursorQuery3 = ((com.oplus.nearx.track.internal.db.c) hVar2.f1387a).getReadableDatabase().query("event_rules", new String[]{"appId", "event_key_long", "eventGroup", DcsCompatEventConverter.EVT_EVENT_ID, "acceptNetType", "headSwitch", "eventLevel", "uploadType", ClientDataEntity.COL_STATUS, "v", "updated_at", "sample_rate"}, "appId=?", new String[]{str2}, null, null, "eventGroup ASC, eventId ASC");
                ArrayList arrayList2 = new ArrayList();
                while (cursorQuery3.moveToNext()) {
                    try {
                        h9.d dVar = new h9.d();
                        dVar.f9597a = cursorQuery3.getString(0);
                        dVar.f9598b = cursorQuery3.getLong(1);
                        dVar.c = cursorQuery3.getString(2);
                        dVar.d = cursorQuery3.getString(3);
                        dVar.f9599e = cursorQuery3.getInt(4);
                        dVar.f9600f = cursorQuery3.getInt(5);
                        dVar.f9601g = cursorQuery3.getInt(6);
                        dVar.f9602h = cursorQuery3.getInt(7);
                        dVar.f9603i = cursorQuery3.getInt(8);
                        dVar.f9605k = cursorQuery3.getInt(9);
                        dVar.f9606l = cursorQuery3.getLong(10);
                        dVar.f9604j = cursorQuery3.getInt(11);
                        arrayList2.add(dVar);
                    } catch (Throwable th4) {
                        cursorQuery3.close();
                        throw th4;
                    }
                }
                cursorQuery3.close();
                return arrayList2;
        }
    }
}

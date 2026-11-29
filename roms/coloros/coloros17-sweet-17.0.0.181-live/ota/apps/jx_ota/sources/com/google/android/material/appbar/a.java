package com.google.android.material.appbar;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.util.Log;
import androidx.appcompat.widget.c0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.heytap.mcssdk.mode.CommandMessage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements COUIViewOffsetHelper.OnAnimateUpdateListener, w3.a, v3.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5283b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a(Object obj, int i9, Object obj2, Object obj3) {
        this.f5282a = i9;
        this.f5283b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // v3.f
    public Object apply(Object obj) {
        long jInsert;
        switch (this.f5282a) {
            case 2:
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                v3.h hVar = (v3.h) this.f5283b;
                long jSimpleQueryForLong = hVar.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * hVar.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                v3.a aVar = hVar.d;
                if (jSimpleQueryForLong >= aVar.f13346a) {
                    return -1L;
                }
                q3.b bVar = (q3.b) this.c;
                Long lB = v3.h.b(sQLiteDatabase, bVar);
                if (lB != null) {
                    jInsert = lB.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", bVar.f12629a);
                    contentValues.put("priority", Integer.valueOf(y3.a.a(bVar.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = bVar.f12630b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                q3.a aVar2 = (q3.a) this.d;
                q3.d dVar = aVar2.c;
                byte[] bArr2 = dVar.f12635b;
                int length = bArr2.length;
                int i9 = aVar.f13348e;
                boolean z10 = length <= i9;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", aVar2.f12625a);
                contentValues2.put("timestamp_ms", Long.valueOf(aVar2.d));
                contentValues2.put("uptime_ms", Long.valueOf(aVar2.f12627e));
                contentValues2.put("payload_encoding", dVar.f12634a.f11829a);
                contentValues2.put(CommandMessage.CODE, aVar2.f12626b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z10));
                contentValues2.put("payload", z10 ? bArr2 : new byte[0]);
                long jInsert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z10) {
                    int iCeil = (int) Math.ceil(((double) bArr2.length) / ((double) i9));
                    for (int i10 = 1; i10 <= iCeil; i10++) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, (i10 - 1) * i9, Math.min(i10 * i9, bArr2.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i10));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(aVar2.f12628f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
            default:
                Cursor cursor = (Cursor) obj;
                v3.h hVar2 = (v3.h) this.f5283b;
                hVar2.getClass();
                while (cursor.moveToNext()) {
                    long j2 = cursor.getLong(0);
                    boolean z11 = cursor.getInt(7) != 0;
                    c0 c0Var = new c0();
                    c0Var.f719f = new HashMap();
                    String string = cursor.getString(1);
                    if (string == null) {
                        throw new NullPointerException("Null transportName");
                    }
                    c0Var.f716a = string;
                    c0Var.d = Long.valueOf(cursor.getLong(2));
                    c0Var.f718e = Long.valueOf(cursor.getLong(3));
                    if (z11) {
                        String string2 = cursor.getString(4);
                        c0Var.c = new q3.d(string2 == null ? v3.h.f13356e : new n3.a(string2), cursor.getBlob(5));
                    } else {
                        String string3 = cursor.getString(4);
                        n3.a aVar3 = string3 == null ? v3.h.f13356e : new n3.a(string3);
                        Cursor cursorQuery = hVar2.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j2)}, null, null, "sequence_num");
                        try {
                            Cursor cursor2 = cursorQuery;
                            ArrayList arrayList = new ArrayList();
                            int length2 = 0;
                            while (cursor2.moveToNext()) {
                                byte[] blob = cursor2.getBlob(0);
                                arrayList.add(blob);
                                length2 += blob.length;
                            }
                            byte[] bArr3 = new byte[length2];
                            int length3 = 0;
                            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                                byte[] bArr4 = (byte[]) arrayList.get(i11);
                                System.arraycopy(bArr4, 0, bArr3, length3, bArr4.length);
                                length3 += bArr4.length;
                            }
                            cursorQuery.close();
                            c0Var.c = new q3.d(aVar3, bArr3);
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    }
                    if (!cursor.isNull(6)) {
                        c0Var.f717b = Integer.valueOf(cursor.getInt(6));
                    }
                    ((ArrayList) this.c).add(new v3.b(j2, (q3.b) this.d, c0Var.f()));
                }
                return null;
        }
    }

    @Override // w3.a
    public Object execute() {
        t3.a aVar = (t3.a) this.f5283b;
        v3.h hVar = (v3.h) aVar.d;
        hVar.getClass();
        q3.b bVar = (q3.b) this.c;
        q3.a aVar2 = (q3.a) this.d;
        Log.d("TransportRuntime.".concat("SQLiteEventStore"), "Storing event with priority=" + bVar.c + ", name=" + aVar2.f12625a + " for destination " + bVar.f12629a);
        ((Long) hVar.c(new a(hVar, 2, bVar, aVar2))).getClass();
        aVar.f13124a.a(bVar, 1, false);
        return null;
    }

    @Override // com.google.android.material.appbar.COUIViewOffsetHelper.OnAnimateUpdateListener
    public void onAnimateUpdate(COUIViewOffsetHelper cOUIViewOffsetHelper, int i9) {
        ((COUIAppBarLayout.BaseBehavior) this.f5283b).lambda$installSpringDispatchListener$0((COUIAppBarLayout) this.c, (CoordinatorLayout) this.d, cOUIViewOffsetHelper, i9);
    }
}

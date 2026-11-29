package com.oplus.ota.shelf;

import android.app.ActivityManager;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import com.coui.appcompat.poplist.i1;
import com.google.crypto.tink.proto.KeyData$KeyMaterialType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.f0;
import com.google.crypto.tink.shaded.protobuf.w0;
import com.heytap.mcssdk.mode.Message;
import com.heytap.msp.okipc.client.Callback;
import com.heytap.msp.okipc.client.ICall;
import com.oplus.drs.base.ChannelMode;
import com.oplus.drs.base.concurrent.DeviceTier;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.ota.OTAApplication;
import io.protostuff.ProtostuffException;
import io.protostuff.runtime.l0;
import io.protostuff.runtime.n0;
import j7.s1;
import j7.t1;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class s implements j1.q, com.google.gson.internal.i, io.protostuff.q, Callback, com.google.android.datatransport.runtime.dagger.internal.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile s f8188b;
    public static final /* synthetic */ int c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f8189a;

    public /* synthetic */ s(Object obj) {
        this.f8189a = obj;
    }

    public static ga.e c(s sVar, String str, long j2) {
        return u(((com.oplus.nearx.track.internal.db.c) sVar.f8189a).getWritableDatabase(), str, j2, o(j2), n());
    }

    public static void e(s sVar, ga.e eVar) {
        z(((com.oplus.nearx.track.internal.db.c) sVar.f8189a).getWritableDatabase(), eVar);
    }

    public static JSONObject i(int i9, String str, String str2, boolean z10) throws JSONException {
        String str3;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sotaVersion", str2);
        jSONObject.put("moduleName", str);
        jSONObject.put("moduleVersion", String.valueOf(i9));
        jSONObject.put("moduleType", "apex");
        jSONObject.put("installTotalTime", ic.f.f9938f.g("sota_apex_install_total_time", 0L));
        jSONObject.put("installResultCode", ic.f.f9938f.e(0, "sota_apex_update_result_code"));
        jSONObject.put(Message.TYPE, z10);
        ArrayList arrayListT = g.t();
        if (arrayListT != null && !arrayListT.isEmpty()) {
            Iterator it = arrayListT.iterator();
            while (true) {
                if (!it.hasNext()) {
                    str3 = null;
                    break;
                }
                ShelfInfo shelfInfo = (ShelfInfo) it.next();
                if (TextUtils.equals(shelfInfo.f8131a, str)) {
                    str3 = shelfInfo.f8136h;
                    break;
                }
            }
        } else {
            str3 = null;
            break;
        }
        if (str3 == null) {
            jSONObject.put("msg", "apex_install_record_null");
        } else {
            jSONObject.put("msg", str3);
        }
        return jSONObject;
    }

    public static ga.e j(Cursor cursor) {
        ga.e eVar = new ga.e();
        eVar.f9177a = cursor.getLong(cursor.getColumnIndexOrThrow("_id"));
        eVar.f9178b = cursor.getString(cursor.getColumnIndexOrThrow(ClientDataEntity.COL_APP_ID));
        eVar.c = cursor.getLong(cursor.getColumnIndexOrThrow(ClientDataEntity.COL_EVENT_TIME));
        try {
            eVar.d = cursor.getInt(cursor.getColumnIndexOrThrow("source_process"));
        } catch (Exception unused) {
            eVar.d = 0;
        }
        eVar.f9192r = cursor.getInt(cursor.getColumnIndexOrThrow("record_date"));
        eVar.f9179e = cursor.getLong(cursor.getColumnIndexOrThrow("received_count"));
        eVar.f9180f = cursor.getString(cursor.getColumnIndexOrThrow("validation_failed_reasons"));
        eVar.f9181g = cursor.getString(cursor.getColumnIndexOrThrow("filtered_reasons"));
        eVar.f9182h = cursor.getLong(cursor.getColumnIndexOrThrow("cached_count"));
        eVar.f9183i = cursor.getLong(cursor.getColumnIndexOrThrow("cached_pending_count"));
        eVar.f9184j = cursor.getString(cursor.getColumnIndexOrThrow("flow_control_reasons"));
        eVar.f9185k = cursor.getLong(cursor.getColumnIndexOrThrow("upload_attempt_count"));
        try {
            eVar.f9186l = cursor.getLong(cursor.getColumnIndexOrThrow("upload_request_count"));
        } catch (Exception unused2) {
            eVar.f9186l = 0L;
        }
        eVar.f9187m = cursor.getString(cursor.getColumnIndexOrThrow("upload_failed_reasons"));
        eVar.f9188n = cursor.getString(cursor.getColumnIndexOrThrow("upload_retry_distribution"));
        eVar.f9189o = cursor.getLong(cursor.getColumnIndexOrThrow("uploaded_count"));
        eVar.f9190p = cursor.getString(cursor.getColumnIndexOrThrow("clear_reasons"));
        eVar.f9191q = cursor.getString(cursor.getColumnIndexOrThrow("sequence_id"));
        eVar.f9193s = cursor.getLong(cursor.getColumnIndexOrThrow(ClientDataEntity.COL_CREATE_TIME));
        eVar.f9194t = cursor.getLong(cursor.getColumnIndexOrThrow(ClientDataEntity.COL_UPDATE_TIME));
        try {
            eVar.f9195u = cursor.getInt(cursor.getColumnIndexOrThrow("app_event_version"));
        } catch (Exception unused3) {
            eVar.f9195u = 0;
        }
        return eVar;
    }

    public static ArrayMap m(Class cls) {
        Class<?>[] parameterTypes;
        ArrayMap arrayMap = new ArrayMap();
        for (Method method : cls.getDeclaredMethods()) {
            if (method != null) {
                String name = method.getName();
                if (method.getModifiers() == 9 && name != null && (parameterTypes = method.getParameterTypes()) != null && parameterTypes.length == 3 && parameterTypes[0] == sd.d.class && parameterTypes[1] == JSONObject.class && parameterTypes[2] == com.oplus.otaui.web.js.b.class) {
                    arrayMap.put(name, method);
                }
            }
        }
        return arrayMap;
    }

    public static int n() {
        try {
            ChannelMode channelMode = q8.a.c;
            if (channelMode == ChannelMode.DRS) {
                return 1;
            }
            return channelMode == ChannelMode.STANDALONE ? 2 : 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static int o(long j2) {
        return j2 <= 0 ? Integer.parseInt(new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date())) : Integer.parseInt(new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date(j2)));
    }

    public static String p(Object obj, String str) {
        String strValueOf;
        if (obj == null) {
            strValueOf = "null";
        } else {
            strValueOf = ((obj instanceof String) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Boolean) || (obj instanceof Float) || (obj instanceof Double) || (obj instanceof JSONObject)) ? String.valueOf(obj) : obj.toString();
        }
        n8.l.h("JSCallJava", dc.a.f(" call json: ", str, ", result = ", strValueOf), null);
        return strValueOf;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 4851. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static com.oplus.ota.shelf.r q(boolean r31) {
        /*
            Method dump skipped, instruction units count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.ota.shelf.s.q(boolean):com.oplus.ota.shelf.r");
    }

    public static ga.e u(SQLiteDatabase sQLiteDatabase, String str, long j2, int i9, int i10) {
        Cursor cursorQuery = sQLiteDatabase.query("data_reconciliation", null, "app_id=? AND event_time=? AND record_date=? AND source_process=? AND (sequence_id='0' OR sequence_id IS NULL)", new String[]{String.valueOf(str), String.valueOf(j2), String.valueOf(i9), String.valueOf(i10)}, null, null, null, "1");
        try {
            if (cursorQuery.moveToFirst()) {
                ga.e eVarJ = j(cursorQuery);
                cursorQuery.close();
                return eVarJ;
            }
            cursorQuery.close();
            ga.e eVar = new ga.e();
            eVar.f9178b = str;
            eVar.c = j2;
            eVar.f9192r = i9;
            eVar.d = i10;
            eVar.f9191q = "0";
            eVar.f9193s = System.currentTimeMillis();
            eVar.f9194t = System.currentTimeMillis();
            int i11 = 0;
            if (str != null && !str.isEmpty()) {
                Cursor cursorRawQuery = null;
                try {
                    cursorRawQuery = sQLiteDatabase.rawQuery("SELECT v FROM event_rules WHERE appId=? LIMIT 1", new String[]{str});
                    if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                        i11 = cursorRawQuery.getInt(0);
                    } else if (cursorRawQuery != null) {
                    }
                } catch (Throwable unused) {
                    if (cursorRawQuery != null) {
                    }
                }
                cursorRawQuery.close();
            }
            eVar.f9195u = i11;
            return eVar;
        } catch (Throwable th) {
            cursorQuery.close();
            throw th;
        }
    }

    public static Object w(Callable callable) {
        try {
            return r8.e.i(callable).get();
        } catch (Exception e3) {
            v8.d.d(5, "DataReconciliationDaoImpl", "runWrite error: " + e3.getMessage(), e3);
            return null;
        }
    }

    public static void x(int i9, String str, JSONArray jSONArray, JSONArray jSONArray2, JSONArray jSONArray3, String str2) {
        if (i9 == 1 || i9 == -25 || i9 == -1013) {
            jSONArray.put(g.a(g.d(str), g.m(str), str));
            return;
        }
        if (jSONArray2 == null || jSONArray3 == null) {
            return;
        }
        try {
            for (int length = jSONArray2.length() - 1; length >= 0; length--) {
                String string = jSONArray2.getJSONObject(length).getString("moduleName");
                if (str2.contains(string)) {
                    for (int i10 = 0; i10 < jSONArray3.length(); i10++) {
                        String string2 = jSONArray3.get(i10).toString();
                        n8.l.c("SotaUpdateResultHelper", "SotaUpdateResultHelper sotaOriginMultiInstallListItem = " + string2 + " moduleName = " + string + " pkgName = " + str);
                        if (string2.contains(string) && string2.contains(str)) {
                            jSONArray2.remove(length);
                            break;
                        }
                    }
                }
            }
        } catch (JSONException e3) {
            throw new RuntimeException(e3);
        }
    }

    public static void z(SQLiteDatabase sQLiteDatabase, ga.e eVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(ClientDataEntity.COL_APP_ID, eVar.f9178b);
        contentValues.put(ClientDataEntity.COL_EVENT_TIME, Long.valueOf(eVar.c));
        contentValues.put("record_date", Integer.valueOf(eVar.f9192r));
        contentValues.put("source_process", Integer.valueOf(eVar.d));
        contentValues.put("received_count", Long.valueOf(eVar.f9179e));
        contentValues.put("validation_failed_reasons", eVar.f9180f);
        contentValues.put("filtered_reasons", eVar.f9181g);
        contentValues.put("cached_count", Long.valueOf(eVar.f9182h));
        contentValues.put("cached_pending_count", Long.valueOf(eVar.f9183i));
        contentValues.put("flow_control_reasons", eVar.f9184j);
        contentValues.put("upload_attempt_count", Long.valueOf(eVar.f9185k));
        contentValues.put("upload_request_count", Long.valueOf(eVar.f9186l));
        contentValues.put("upload_failed_reasons", eVar.f9187m);
        contentValues.put("upload_retry_distribution", eVar.f9188n);
        contentValues.put("uploaded_count", Long.valueOf(eVar.f9189o));
        contentValues.put("clear_reasons", eVar.f9190p);
        contentValues.put("sequence_id", eVar.f9191q);
        contentValues.put(ClientDataEntity.COL_CREATE_TIME, Long.valueOf(eVar.f9193s));
        contentValues.put(ClientDataEntity.COL_UPDATE_TIME, Long.valueOf(eVar.f9194t));
        contentValues.put("app_event_version", Integer.valueOf(eVar.f9195u));
        long j2 = eVar.f9177a;
        if (j2 > 0) {
            sQLiteDatabase.update("data_reconciliation", contentValues, "_id=?", new String[]{String.valueOf(j2)});
        } else {
            eVar.f9177a = sQLiteDatabase.insert("data_reconciliation", null, contentValues);
        }
    }

    @Override // io.protostuff.q
    public /* bridge */ /* synthetic */ void a(Object obj) {
    }

    @Override // io.protostuff.q
    public Class b() {
        return Map.Entry.class;
    }

    @Override // io.protostuff.q
    public void d(io.protostuff.b bVar, Object obj) throws ProtostuffException {
        l0 l0Var = (l0) ((Map.Entry) obj);
        int i9 = bVar.i();
        Object objC = null;
        Object objC2 = null;
        while (i9 != 0) {
            n0 n0Var = (n0) this.f8189a;
            if (i9 != 1) {
                if (i9 != 2) {
                    throw new ProtostuffException("The map was incorrectly serialized.");
                }
                if (objC2 != null) {
                    throw new ProtostuffException("The map was incorrectly serialized.");
                }
                objC2 = bVar.c(l0Var, n0Var.f10109i);
                if (l0Var == objC2) {
                    objC2 = l0Var.f10088b;
                    l0Var.f10088b = null;
                }
            } else {
                if (objC != null) {
                    throw new ProtostuffException("The map was incorrectly serialized.");
                }
                objC = bVar.c(l0Var, n0Var.f10109i);
                if (l0Var == objC) {
                    objC = l0Var.f10088b;
                    l0Var.f10088b = null;
                }
            }
            i9 = bVar.i();
        }
        l0Var.f10087a.put(objC, objC2);
    }

    @Override // io.protostuff.q
    public void f(io.protostuff.p pVar, Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        n0 n0Var = (n0) this.f8189a;
        if (key != null) {
            pVar.i(1, entry.getKey(), n0Var.f10109i);
        }
        if (entry.getValue() != null) {
            pVar.i(2, entry.getValue(), n0Var.f10109i);
        }
    }

    public void g(Serializable serializable) {
        ((ArrayList) this.f8189a).add(serializable);
    }

    @Override // lf.a
    public Object get() {
        Context context = (Context) ((com.google.android.datatransport.runtime.dagger.internal.c) this.f8189a).f4939a;
        v3.d.f13351a.get();
        Integer num = 4;
        return new v3.j(context, "com.google.android.datatransport.events", num.intValue());
    }

    public void h(Object obj) {
        if (obj == null) {
            return;
        }
        boolean z10 = obj instanceof Object[];
        ArrayList arrayList = (ArrayList) this.f8189a;
        if (z10) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(arrayList, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            arrayList.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        } else {
            if (!(obj instanceof Iterator)) {
                throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
            }
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        }
    }

    public void k(int i9, JSONArray jSONArray) {
        if (i9 == 5) {
            ic.f.f9938f.r(19, "update_state");
            n8.g.f(4, (OTAApplication) this.f8189a);
            y("INSTALL_SUCC", jSONArray);
            new ic.h((OTAApplication) this.f8189a, 0).m("upgrade_testing_notify_flag");
            new Thread(new n8.e((OTAApplication) this.f8189a, 1, false)).start();
        } else if (i9 != 6) {
            n8.l.c("SotaUpdateResultHelper", "sota feedbackUpdateResult default value!");
        } else {
            ic.f.f9938f.r(18, "update_state");
            n8.g.f(-2, (OTAApplication) this.f8189a);
            ic.i.f9941f.r(0, "ota_update_type");
            y("INSTALL_FAIL", jSONArray);
        }
        n8.g.B((OTAApplication) this.f8189a);
        OTAApplication oTAApplication = (OTAApplication) this.f8189a;
        n8.l.g("CommonUtil", "deleteRenamedFileDelay...");
        new Handler().postDelayed(new n8.c(oTAApplication, 1), 30000L);
        dd.a.n0((OTAApplication) this.f8189a);
        new Thread(new a2.k(this, 28)).start();
    }

    @Override // com.google.gson.internal.i
    public Object l() {
        Class cls = (Class) this.f8189a;
        try {
            return com.google.gson.internal.q.f7084a.a(cls);
        } catch (Exception e3) {
            throw new RuntimeException("Unable to create instance of " + cls + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e3);
        }
    }

    @Override // io.protostuff.q
    public Object newMessage() {
        throw new UnsupportedOperationException();
    }

    @Override // com.heytap.msp.okipc.client.Callback
    public void onFailure(ICall iCall, Throwable th) {
        ((cb.a) this.f8189a).h(0, "", th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.msp.okipc.client.Callback
    public void onResponse(ICall iCall, com.heytap.msp.okipc.client.Response response) {
        cb.a aVar = (cb.a) this.f8189a;
        String str = response != null ? (String) response.body : null;
        aVar.getClass();
        try {
            if (TextUtils.isEmpty(str)) {
                com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_SdkRuleManager", "sync rules: empty result, appId=%s, reason=%s", null, ((va.c) aVar.f2886a).f13420a, (String) aVar.c);
            } else {
                va.f fVar = (va.f) aVar.d;
                va.c cVar = (va.c) aVar.f2886a;
                String str2 = (String) aVar.f2887b;
                fVar.getClass();
                va.f.a(cVar, str2, str);
                int size = ((va.c) aVar.f2886a).f13427j.size();
                int iC = ((va.f) aVar.d).c();
                va.c cVar2 = (va.c) aVar.f2886a;
                com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_SdkRuleManager", "sync rules success, appId=%s, reason=%s, eventVersion=%s, sampleVersion=%s, prefilterEnabled=%s, debugMode=%s, ruleCount=%s, appStateCount=%s, totalRuleCount=%s, lastSyncedDuid=%s, requestDuid=%s", cVar2.f13420a, (String) aVar.c, Integer.valueOf(cVar2.d), Integer.valueOf(((va.c) aVar.f2886a).f13422e), Boolean.valueOf(((va.c) aVar.f2886a).f13423f), Boolean.valueOf(((va.c) aVar.f2886a).f13424g), Integer.valueOf(size), Integer.valueOf(((va.f) aVar.d).f13446a.size()), Integer.valueOf(iC), va.f.g(((va.c) aVar.f2886a).f13425h), va.f.g((String) aVar.f2887b));
            }
        } catch (Throwable th) {
            try {
                com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_SdkRuleManager", "apply rule snapshot failed, appId=%s, reason=%s", th, ((va.c) aVar.f2886a).f13420a, (String) aVar.c);
            } finally {
                ((va.f) aVar.d).h((va.c) aVar.f2886a);
            }
        }
    }

    @Override // j1.q
    public void r(j1.d dVar, boolean z10, float f3, float f10) {
        if (i1.E) {
            Log.d("PopupMenuAnimCtrl-S", "onAnimationEnd enter popupKit: canceled=" + z10);
        }
        ta.d dVar2 = ((i1) this.f8189a).f3948n;
        if (dVar2 != null) {
            if (z10) {
                dVar2.j();
            } else {
                dVar2.k();
            }
        }
    }

    public void s(String str, long j2, fa.g gVar) {
        if (gVar == null) {
            return;
        }
        SQLiteDatabase writableDatabase = ((com.oplus.nearx.track.internal.db.c) this.f8189a).getWritableDatabase();
        int iN = n();
        writableDatabase.beginTransaction();
        try {
            try {
                ga.e eVarU = u(writableDatabase, str, j2, o(j2), iN);
                int i9 = gVar.f8904a;
                if (i9 > 0) {
                    eVarU.f9179e += (long) i9;
                }
                int i10 = gVar.f8905b;
                if (i10 > 0) {
                    eVarU.f9182h += (long) i10;
                }
                for (Map.Entry entry : gVar.c.entrySet()) {
                    eVarU.f9180f = a.a.b(((Integer) entry.getKey()).intValue(), ((Integer) entry.getValue()).intValue(), eVarU.f9180f);
                }
                for (Map.Entry entry2 : gVar.d.entrySet()) {
                    eVarU.f9181g = a.a.b(((Integer) entry2.getKey()).intValue(), ((Integer) entry2.getValue()).intValue(), eVarU.f9181g);
                }
                for (Map.Entry entry3 : gVar.f8906e.entrySet()) {
                    eVarU.f9184j = a.a.b(((Integer) entry3.getKey()).intValue(), ((Integer) entry3.getValue()).intValue(), eVarU.f9184j);
                }
                eVarU.f9194t = System.currentTimeMillis();
                z(writableDatabase, eVarU);
                writableDatabase.setTransactionSuccessful();
            } catch (Exception e3) {
                v8.d.d(5, "DataReconciliationDaoImpl", "insertOrUpdateAllMetrics error: appId=" + str + ", " + e3.getMessage(), e3);
            }
        } finally {
            writableDatabase.endTransaction();
        }
    }

    public t1 t(ByteString byteString) throws GeneralSecurityException {
        c7.h hVar = (c7.h) this.f8189a;
        try {
            c7.g gVarO = hVar.o();
            w0 w0VarN = gVarO.n(byteString);
            gVarO.q(w0VarN);
            w0 w0Var = (w0) gVarO.i(w0VarN);
            s1 s1VarT = t1.t();
            String strL = hVar.l();
            s1VarT.d();
            t1.m((t1) s1VarT.f6817b, strL);
            com.google.crypto.tink.shaded.protobuf.a aVar = (com.google.crypto.tink.shaded.protobuf.a) w0Var;
            try {
                f0 f0Var = (f0) aVar;
                com.google.crypto.tink.shaded.protobuf.m mVarNewCodedBuilder = ByteString.newCodedBuilder(f0Var.f());
                f0Var.l(mVarNewCodedBuilder.f6839a);
                ByteString byteStringA = mVarNewCodedBuilder.a();
                s1VarT.d();
                t1.n((t1) s1VarT.f6817b, byteStringA);
                KeyData$KeyMaterialType keyData$KeyMaterialTypeP = hVar.p();
                s1VarT.d();
                t1.o((t1) s1VarT.f6817b, keyData$KeyMaterialTypeP);
                return (t1) s1VarT.b();
            } catch (IOException e3) {
                throw new RuntimeException(aVar.a("ByteString"), e3);
            }
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Unexpected proto", e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004e  */
    public DeviceTier v() {
        long jMax;
        String str;
        DeviceTier deviceTier;
        try {
            ActivityManager activityManager = (ActivityManager) ((Context) this.f8189a).getSystemService("activity");
            if (activityManager != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                long j2 = memoryInfo.totalMem;
                if (j2 > 0) {
                    jMax = Math.max(1L, j2 / 1073741824);
                    Log.d("DeviceTierResolver", "totalMem=" + memoryInfo.totalMem + " bytes, ramGb=" + jMax);
                } else {
                    Log.w("DeviceTierResolver", "Failed to get RAM, using default 4GB");
                    jMax = 4;
                }
            } else {
                Log.w("DeviceTierResolver", "Failed to get RAM, using default 4GB");
                jMax = 4;
            }
        } catch (Throwable th) {
            Log.w("DeviceTierResolver", "Failed to get totalMem", th);
        }
        String str2 = Build.HARDWARE;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = Build.BOARD;
        if (str3 == null) {
            str3 = "";
        }
        try {
            str = (String) Build.class.getField("SOC_MODEL").get(null);
        } catch (Throwable unused) {
            str = "";
        }
        String lowerCase = (str2 + " " + str3 + " " + (str != null ? str : "")).toLowerCase();
        boolean z10 = lowerCase.contains("mt6") || lowerCase.contains("mt67") || lowerCase.contains("msm8") || lowerCase.contains("sdm4");
        if (jMax > 4 || !z10) {
            deviceTier = jMax <= 8 ? DeviceTier.MID : DeviceTier.HIGH;
        } else {
            deviceTier = DeviceTier.LOW;
        }
        Log.i("DeviceTierResolver", "DeviceTier resolved: tier=" + deviceTier + ", totalRamGb=" + jMax + ", legacySoc=" + z10);
        return deviceTier;
    }

    public void y(String str, JSONArray jSONArray) {
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        String str2 = (String) ic.f.f9938f.l("unKnow", "install_entry");
        String strI = ic.f.f9938f.i("new_shelf_version_path_array");
        bd.a aVar = new bd.a((OTAApplication) this.f8189a, "", str2, str, jSONArray);
        aVar.f2650g = strI;
        executorServiceNewCachedThreadPool.execute(aVar);
    }

    public s(int i9) {
        this.f8189a = new ArrayList(i9);
    }

    public s() {
        this.f8189a = new ArrayMap();
        try {
            ArrayMap arrayMap = com.oplus.otaui.web.js.a.f8333b.f8334a;
            if (arrayMap.size() > 0) {
                for (String str : arrayMap.keySet()) {
                    Class cls = (Class) arrayMap.get(str);
                    if (!((ArrayMap) this.f8189a).containsKey(str) && cls != null) {
                        ((ArrayMap) this.f8189a).put(str, m(cls));
                    }
                }
            }
        } catch (Exception e3) {
            dc.a.o(e3, new StringBuilder("init js error: "), "JSCallJava");
        }
    }

    public s(c7.h hVar, Class cls) {
        if (!((Map) hVar.c).keySet().contains(cls) && !Void.class.equals(cls)) {
            throw new IllegalArgumentException(dc.a.f("Given internalKeyMananger ", hVar.toString(), " does not support primitive class ", cls.getName()));
        }
        this.f8189a = hVar;
    }

    public s(Context context, int i9) {
        switch (i9) {
            case 10:
                this.f8189a = context.getApplicationContext();
                break;
            default:
                Context context2 = q8.a.f12648b;
                this.f8189a = new com.oplus.nearx.track.internal.db.c(context2 != null ? context2 : context);
                break;
        }
    }
}

package com.coui.appcompat.progressbar;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.os.Parcel;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.common.collect.ImmutableMap;
import com.google.common.reflect.u;
import com.google.common.reflect.y;
import com.heytap.msp.okipc.client.Callback;
import com.heytap.msp.okipc.client.ICall;
import com.heytap.msp.okipc.client.Response;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.ota.shelf.s;
import io.protostuff.ProtostuffException;
import io.protostuff.p;
import io.protostuff.q;
import io.protostuff.runtime.l0;
import io.protostuff.runtime.n0;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import okio.Segment;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class o implements f2.c, q, g4.i, com.google.android.datatransport.runtime.dagger.internal.b, Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f4501b;

    public /* synthetic */ o(Object obj, int i9) {
        this.f4500a = i9;
        this.f4501b = obj;
    }

    public static o g(int i9, int i10, int i11, int i12, boolean z10) {
        return new o(AccessibilityNodeInfo.CollectionItemInfo.obtain(i9, i10, i11, i12, false, z10), 1);
    }

    public static void h(com.oplus.ota.opex.a aVar, JSONObject jSONObject) throws JSONException {
        if (jSONObject.getInt("cfgVer") >= 2) {
            aVar.f8035a = jSONObject.getString("businessCode");
            aVar.f8036b = jSONObject.getInt(Fields.VERSION_CODE);
            if ("software".equals(jSONObject.getString("versionType"))) {
                aVar.c = 1;
            } else {
                aVar.c = 0;
            }
            JSONArray jSONArray = jSONObject.getJSONArray("productLimits");
            String[] strArr = new String[jSONArray.length()];
            for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                strArr[i9] = jSONArray.getString(i9);
            }
            aVar.d = strArr;
            if ("reverse".equals(jSONObject.getString("productLimitsDirection"))) {
                aVar.f8037e = 1;
            } else {
                aVar.f8037e = 0;
            }
            JSONArray jSONArray2 = jSONObject.getJSONArray("nvNumLimits");
            String[] strArr2 = new String[jSONArray2.length()];
            for (int i10 = 0; i10 < jSONArray2.length(); i10++) {
                strArr2[i10] = jSONArray2.getString(i10);
            }
            aVar.f8038f = strArr2;
            if ("reverse".equals(jSONObject.getString("nvNumLimitsDirection"))) {
                aVar.f8039g = 1;
            } else {
                aVar.f8039g = 0;
            }
            JSONArray jSONArray3 = jSONObject.getJSONArray("otaPrefixLimits");
            String[] strArr3 = new String[jSONArray3.length()];
            for (int i11 = 0; i11 < jSONArray3.length(); i11++) {
                strArr3[i11] = jSONArray3.getString(i11);
            }
            aVar.f8040h = strArr3;
            if ("reverse".equals(jSONObject.getString("otaPrefixLimitsDirection"))) {
                aVar.f8041i = 1;
            } else {
                aVar.f8041i = 0;
            }
            JSONArray jSONArray4 = jSONObject.getJSONArray("otaVersionLimits");
            String[] strArr4 = new String[jSONArray4.length()];
            for (int i12 = 0; i12 < jSONArray4.length(); i12++) {
                strArr4[i12] = jSONArray4.getString(i12);
            }
            aVar.f8042j = strArr4;
            if ("reverse".equals(jSONObject.getString("otaVersionLimitsDirection"))) {
                aVar.f8043k = 1;
            } else {
                aVar.f8043k = 0;
            }
            JSONArray jSONArray5 = jSONObject.getJSONArray("brandLimits");
            String[] strArr5 = new String[jSONArray5.length()];
            for (int i13 = 0; i13 < jSONArray5.length(); i13++) {
                strArr5[i13] = jSONArray5.getString(i13);
            }
            aVar.f8044l = strArr5;
            JSONArray jSONArray6 = jSONObject.getJSONArray("androidVersionLimits");
            String[] strArr6 = new String[jSONArray6.length()];
            for (int i14 = 0; i14 < jSONArray6.length(); i14++) {
                strArr6[i14] = jSONArray6.getString(i14);
            }
            aVar.f8045m = strArr6;
            JSONArray jSONArray7 = jSONObject.getJSONArray("osVersionLimits");
            String[] strArr7 = new String[jSONArray7.length()];
            for (int i15 = 0; i15 < jSONArray7.length(); i15++) {
                strArr7[i15] = jSONArray7.getString(i15);
            }
            aVar.f8046n = strArr7;
        }
    }

    @Override // io.protostuff.q
    public /* bridge */ /* synthetic */ void a(Object obj) {
    }

    @Override // g4.i
    public void accept(Object obj, Object obj2) {
        a5.c cVar = (a5.c) obj2;
        k4.a aVar = (k4.a) ((k4.d) obj).q();
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(aVar.c);
        int i9 = v4.b.f13362a;
        TelemetryData telemetryData = (TelemetryData) this.f4501b;
        if (telemetryData == null) {
            parcelObtain.writeInt(0);
        } else {
            parcelObtain.writeInt(1);
            telemetryData.writeToParcel(parcelObtain, 0);
        }
        try {
            aVar.f5205b.transact(1, parcelObtain, null, 1);
            parcelObtain.recycle();
            cVar.b(null);
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    @Override // io.protostuff.q
    public Class b() {
        return Map.class;
    }

    public com.oplus.ota.opex.a c() {
        File file = (File) this.f4501b;
        if (file == null) {
            n8.l.d("OpexCfg.Builder", "opex zip file is null");
            return null;
        }
        if (!file.exists()) {
            n8.l.d("OpexCfg.Builder", "opex zip file not exists.");
            return null;
        }
        if (!((File) this.f4501b).canRead()) {
            n8.l.d("OpexCfg.Builder", "opex zip file can't access.");
            return null;
        }
        File file2 = (File) this.f4501b;
        String string = "";
        if (file2 == null) {
            n8.l.d("OpexCfg", "zip file is null");
        } else if (file2.exists()) {
            e9.a.g0();
            try {
                ZipFile zipFile = new ZipFile(file2);
                try {
                    Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                    while (enumerationEntries.hasMoreElements()) {
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        if (zipEntryNextElement.getName().equals("opex.cfg")) {
                            StringBuilder sb2 = new StringBuilder();
                            byte[] bArr = new byte[Segment.SHARE_MINIMUM];
                            InputStream inputStream = zipFile.getInputStream(zipEntryNextElement);
                            while (true) {
                                try {
                                    int i9 = inputStream.read(bArr);
                                    if (i9 == -1) {
                                        break;
                                    }
                                    sb2.append(new String(bArr, 0, i9));
                                } catch (Throwable th) {
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                        }
                                    }
                                    throw th;
                                }
                                try {
                                    zipFile.close();
                                } catch (Throwable th3) {
                                    th.addSuppressed(th3);
                                }
                                throw th;
                            }
                            inputStream.close();
                            string = sb2.toString();
                            break;
                        }
                        e.printStackTrace();
                        n8.l.d("OpexCfg", e.getMessage());
                    }
                    zipFile.close();
                } catch (Throwable th4) {
                    zipFile.close();
                    throw th4;
                }
            } catch (Exception e3) {
                e3.printStackTrace();
                n8.l.d("OpexCfg", e3.getMessage());
            }
        } else {
            n8.l.d("OpexCfg", "zip file not exists");
        }
        if (TextUtils.isEmpty(string)) {
            n8.l.d("OpexCfg.Builder", "cfg str is empty");
            return null;
        }
        try {
            com.oplus.ota.opex.a aVar = new com.oplus.ota.opex.a();
            JSONObject jSONObject = new JSONObject(string);
            n8.l.c("OpexCfg.Builder", "cfg ver: " + jSONObject.getInt("cfgVer"));
            h(aVar, jSONObject);
            return aVar;
        } catch (JSONException e10) {
            e10.printStackTrace();
            n8.l.d("OpexCfg.Builder", e10.getMessage());
            return null;
        }
    }

    @Override // io.protostuff.q
    public void d(io.protostuff.b bVar, Object obj) throws ProtostuffException {
        Map map = (Map) obj;
        int i9 = bVar.i();
        l0 l0Var = null;
        while (i9 != 0) {
            if (i9 != 1) {
                throw new ProtostuffException("The map was incorrectly serialized.");
            }
            if (l0Var == null) {
                l0Var = new l0(map);
            }
            if (l0Var != bVar.c(l0Var, ((n0) this.f4501b).f10113m)) {
                throw new IllegalStateException("A Map.Entry will always be unique, hence it cannot be a reference obtained from ".concat(io.protostuff.b.class.getName()));
            }
            i9 = bVar.i();
        }
    }

    public ArrayList e(String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = ((com.oplus.nearx.track.internal.db.c) this.f4501b).getReadableDatabase().query("rate_limit_quota", new String[]{"date_key", ClientDataEntity.COL_APP_ID, "quota_type", "used_bytes", "dropped_bytes", "dropped_count", "updated_at"}, "date_key=?", new String[]{str}, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                h9.g gVar = new h9.g();
                gVar.f9615a = cursorQuery.getString(0);
                gVar.f9616b = cursorQuery.getString(1);
                gVar.c = cursorQuery.getInt(2);
                gVar.d = cursorQuery.getLong(3);
                cursorQuery.getLong(4);
                cursorQuery.getInt(5);
                cursorQuery.getLong(6);
                arrayList.add(gVar);
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        return arrayList;
    }

    @Override // io.protostuff.q
    public void f(p pVar, Object obj) {
        Iterator it = ((Map) obj).entrySet().iterator();
        while (it.hasNext()) {
            pVar.i(1, (Map.Entry) it.next(), ((n0) this.f4501b).f10113m);
        }
    }

    @Override // lf.a
    public Object get() {
        switch (this.f4500a) {
            case 10:
                return new r3.d((Context) ((com.google.android.datatransport.runtime.dagger.internal.c) this.f4501b).f4939a, new w1.f(), new x3.b());
            default:
                return new v3.h(new w1.f(), new x3.b(), v3.a.f13345f, (v3.j) ((s) this.f4501b).get());
        }
    }

    public void i(String str, String str2, int i9, long j2, int i10) {
        SQLiteDatabase writableDatabase = ((com.oplus.nearx.track.internal.db.c) this.f4501b).getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            writableDatabase.execSQL("UPDATE rate_limit_quota SET dropped_bytes = dropped_bytes + ?, dropped_count = dropped_count + ?, updated_at = ? WHERE date_key=? AND app_id=? AND quota_type=?", new Object[]{Long.valueOf(j2), Integer.valueOf(i10), Long.valueOf(System.currentTimeMillis()), str, str2, Integer.valueOf(i9)});
            if (DatabaseUtils.longForQuery(writableDatabase, "SELECT changes()", null) == 0) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("date_key", str);
                contentValues.put(ClientDataEntity.COL_APP_ID, str2);
                contentValues.put("quota_type", Integer.valueOf(i9));
                contentValues.put("used_bytes", (Integer) 0);
                contentValues.put("dropped_bytes", Long.valueOf(j2));
                contentValues.put("dropped_count", Integer.valueOf(i10));
                contentValues.put("updated_at", Long.valueOf(System.currentTimeMillis()));
                writableDatabase.insert("rate_limit_quota", null, contentValues);
            }
            writableDatabase.setTransactionSuccessful();
        } finally {
            writableDatabase.endTransaction();
        }
    }

    public Type j(TypeVariable typeVariable, com.google.common.reflect.f fVar) {
        Type type = (Type) ((ImmutableMap) this.f4501b).get(new com.google.common.reflect.g(typeVariable));
        if (type != null) {
            return new com.google.common.reflect.j(fVar).b(type);
        }
        Type[] bounds = typeVariable.getBounds();
        if (bounds.length == 0) {
            return typeVariable;
        }
        Type[] typeArrC = new com.google.common.reflect.j(fVar).c(bounds);
        return (u.f6704a && Arrays.equals(bounds, typeArrC)) ? typeVariable : y.e(typeVariable.getGenericDeclaration(), typeVariable.getName(), typeArrC);
    }

    public void k(int i9, long j2, String str, String str2) {
        SQLiteDatabase writableDatabase = ((com.oplus.nearx.track.internal.db.c) this.f4501b).getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            writableDatabase.execSQL("UPDATE rate_limit_quota SET used_bytes = ?, updated_at = ? WHERE date_key=? AND app_id=? AND quota_type=?", new Object[]{Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()), str, str2, Integer.valueOf(i9)});
            if (DatabaseUtils.longForQuery(writableDatabase, "SELECT changes()", null) == 0) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("date_key", str);
                contentValues.put(ClientDataEntity.COL_APP_ID, str2);
                contentValues.put("quota_type", Integer.valueOf(i9));
                contentValues.put("used_bytes", Long.valueOf(j2));
                contentValues.put("dropped_bytes", (Integer) 0);
                contentValues.put("dropped_count", (Integer) 0);
                contentValues.put("updated_at", Long.valueOf(System.currentTimeMillis()));
                writableDatabase.insert("rate_limit_quota", null, contentValues);
            }
            writableDatabase.setTransactionSuccessful();
        } finally {
            writableDatabase.endTransaction();
        }
    }

    @Override // io.protostuff.q
    public Object newMessage() {
        throw new UnsupportedOperationException();
    }

    @Override // com.heytap.msp.okipc.client.Callback
    public void onFailure(ICall iCall, Throwable th) {
        ((sc.c) this.f4501b).s(0, "", th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.util.concurrent.atomic.AtomicBoolean] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, sc.c] */
    @Override // com.heytap.msp.okipc.client.Callback
    public void onResponse(ICall iCall, Response response) {
        ya.c cVar;
        sc.c cVar2 = (sc.c) this.f4501b;
        if (response == null) {
            cVar2.s(-1, "empty response", null);
            return;
        }
        Integer num = (Integer) response.body;
        cVar2.getClass();
        if (num != null) {
            try {
                if (num.intValue() <= 0) {
                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_UploadStrategyManager", "getIpcFreq onSuccess but ipcFreq invalid: %s, keep intervalMs=%s", null, num, Long.valueOf(((ya.c) cVar2.f13066a).f13663a));
                    cVar = (ya.c) cVar2.f13066a;
                } else {
                    long jIntValue = ((long) num.intValue()) * 1000;
                    if (jIntValue < 1000) {
                        com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_UploadStrategyManager", "getIpcFreq overflow/invalid, ipcFreq=%s, keep intervalMs=%s", null, num, Long.valueOf(((ya.c) cVar2.f13066a).f13663a));
                        cVar = (ya.c) cVar2.f13066a;
                    } else {
                        ((ya.c) cVar2.f13066a).f13663a = jIntValue;
                        ((ya.c) cVar2.f13066a).f13664b = true;
                        com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_UploadStrategyManager", "IPC schedule interval updated by ipcFreq=%ss -> intervalMs=%s", num, Long.valueOf(((ya.c) cVar2.f13066a).f13663a));
                        cVar = (ya.c) cVar2.f13066a;
                    }
                }
            } finally {
                ((ya.c) cVar2.f13066a).c.set(false);
            }
        } else {
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_UploadStrategyManager", "getIpcFreq onSuccess but ipcFreq invalid: %s, keep intervalMs=%s", null, num, Long.valueOf(((ya.c) cVar2.f13066a).f13663a));
            cVar = (ya.c) cVar2.f13066a;
        }
        AtomicBoolean atomicBoolean = cVar.c;
    }

    @Override // f2.c
    public void onScaleUpdate(float f3) {
        ImageView imageView;
        COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout = (COUILockScreenPwdInputLayout) this.f4501b;
        if (cOUILockScreenPwdInputLayout.f3749i == 1 && cOUILockScreenPwdInputLayout.f3747g.getVisibility() == 0 && b3.d.b(b3.d.f2616a) && (imageView = cOUILockScreenPwdInputLayout.f3747g) != null) {
            imageView.setOutlineProvider(new c2.a(cOUILockScreenPwdInputLayout, 1));
            cOUILockScreenPwdInputLayout.f3747g.setClipToOutline(true);
        }
        cOUILockScreenPwdInputLayout.invalidate();
    }

    public o(int i9) {
        this.f4500a = i9;
        switch (i9) {
            case 5:
                break;
            case 6:
                this.f4501b = Collections.synchronizedMap(new k.b());
                break;
            default:
                this.f4501b = ImmutableMap.of();
                break;
        }
    }
}

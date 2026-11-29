package ra;

import a0.r;
import a8.e;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.allawn.cryptography.entity.ExceptionCode;
import com.allawn.cryptography.util.KeyUtil;
import com.coui.appcompat.poplist.m;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.google.gson.JsonIOException;
import com.google.gson.internal.i;
import com.oplus.drs.core.net.util.SerializationMode$Mode;
import com.oplus.drs.core.upload.gate.k;
import com.oplus.drs.core.upload.upload.ChannelType;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.drs.rom.sdk.comm.exception.CleanExceptionType;
import com.oplus.drs.rom.sdk.comm.exception.StorageExceptionType;
import com.oplus.ota.shelf.s;
import com.oppo.obus.common.configmetadata.core.entity.common.MinCommonConfig;
import com.oppo.obus.common.configmetadata.core.entity.host.MinHostConfig;
import com.oppo.obus.common.configmetadata.core.enums.Area;
import com.oppo.obus.common.report.core.entity.v32.Message;
import com.support.poplist.R$integer;
import h9.d;
import io.protostuff.p;
import io.protostuff.q;
import io.protostuff.runtime.l0;
import io.protostuff.runtime.n0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.zip.GZIPOutputStream;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.KotlinNullPointerException;
import kotlin.Result;
import kotlin.jvm.internal.j;
import okhttp3.MediaType;
import okhttp3.i0;
import retrofit2.HttpException;
import retrofit2.f;
import retrofit2.k0;
import retrofit2.n;
import t5.h;
import ta.c;
import v8.b;

/* JADX INFO: loaded from: classes.dex */
public final class a implements r, i, q, com.coui.appcompat.checkbox.a, f, h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile a f12796b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f12797a;

    public /* synthetic */ a(Object obj) {
        this.f12797a = obj;
    }

    public static String c(int i9, String str) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(" IN (");
        for (int i10 = 0; i10 < i9; i10++) {
            if (i10 > 0) {
                sb2.append(',');
            }
            sb2.append('?');
        }
        sb2.append(')');
        return sb2.toString();
    }

    public static a m() {
        if (f12796b == null) {
            synchronized (a.class) {
                try {
                    if (f12796b == null) {
                        f12796b = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12796b;
    }

    public static String n(ChannelType channelType) {
        int i9 = k.f7601a[channelType.ordinal()];
        if (i9 == 1) {
            return "rt";
        }
        if (i9 == 2) {
            return "pseudo";
        }
        if (i9 == 3) {
            return "nr";
        }
        throw new IllegalArgumentException("Unknown channel type: " + channelType);
    }

    public static void q(SQLiteDatabase sQLiteDatabase, d dVar) {
        sQLiteDatabase.execSQL("UPDATE common_info_nr SET cache_flag=0, event_key_long=?, upload_type=?, network_type=?, head_switch=?, event_level=? WHERE cache_flag=1 AND common_appid=? AND common_logtag=? AND common_eventid=?", new Object[]{Long.valueOf(dVar.f9598b), Integer.valueOf(dVar.f9602h), Integer.valueOf(dVar.f9599e), Integer.valueOf(dVar.f9600f), Integer.valueOf(dVar.f9601g), dVar.f9597a, dVar.c, dVar.d});
        DatabaseUtils.longForQuery(sQLiteDatabase, "SELECT changes()", null);
    }

    public static void u(t9.a aVar) {
        try {
            String strB = aVar.b();
            if (strB != null && !strB.isEmpty()) {
                try {
                    if (c.e(e.s()).j(strB.getBytes(StandardCharsets.UTF_8))) {
                        return;
                    }
                } catch (Throwable th) {
                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_ExceptionCollector", "reportException via Provider failed: %s", null, th.getMessage());
                }
            }
            ScheduledExecutorService scheduledExecutorService = sa.d.f13051g;
            sa.c.f13050a.e(aVar);
        } catch (Exception e3) {
            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_ExceptionCollector", "Failed to send exception info", e3, new Object[0]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:84:0x0221  */
    public static x9.a v(Message message, h9.a aVar, int i9, String str, boolean z10) {
        byte[] byteArray;
        byte[] bArrB;
        byte[] bArrDoFinal;
        int i10;
        byte[] bArr;
        Area areaValueOf;
        i0 i0VarCreate;
        String str2;
        String string;
        SerializationMode$Mode serializationMode$ModeB = re.c.B();
        v8.d.j("DrsNetwork", "Upload using serialization mode: " + serializationMode$ModeB);
        try {
            if (serializationMode$ModeB == SerializationMode$Mode.JSON) {
                bArrB = z9.a.b(message);
                v8.d.j("DrsNetwork", "JSON serialization completed, body size: " + bArrB.length);
            } else {
                byte[] bArrP0 = o9.e.p0(message);
                if (bArrP0 == null || bArrP0.length == 0) {
                    byteArray = new byte[0];
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        gZIPOutputStream.write(bArrP0);
                        gZIPOutputStream.finish();
                        gZIPOutputStream.close();
                        byteArray = byteArrayOutputStream.toByteArray();
                    } catch (Throwable th) {
                        try {
                            gZIPOutputStream.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                }
                v8.d.j("DrsNetwork", "Protobuf serialization completed, body size: " + byteArray.length);
                bArrB = byteArray;
            }
            byte[] bArr2 = new byte[16];
            new SecureRandom().nextBytes(bArr2);
            String str3 = aVar.c;
            if (str3.length() <= 16) {
                for (int i11 = 0; i11 < 16; i11++) {
                    str3 = str3 + '=';
                }
            }
            if (str3.isEmpty() || bArrB.length == 0) {
                bArrDoFinal = new byte[0];
            } else {
                try {
                    Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                    byte[] bytes = str3.getBytes();
                    byte[] bArr3 = new byte[16];
                    for (int i12 = 0; i12 < bytes.length && i12 < 16; i12++) {
                        bArr3[i12] = bytes[i12];
                    }
                    cipher.init(1, new SecretKeySpec(bArr3, KeyUtil.AES), new IvParameterSpec(bArr2));
                    bArrDoFinal = cipher.doFinal(bArrB);
                } catch (Exception unused) {
                    bArrDoFinal = new byte[0];
                }
            }
            je.c commonHead = message.getCommonHead();
            String str4 = aVar.f9569b;
            SecureRandom secureRandom = new SecureRandom();
            secureRandom.nextBytes(new byte[20]);
            String strValueOf = String.valueOf(secureRandom.nextInt(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR) + 1000);
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sbV = androidx.view.e.v("app_key=", str4, "&brand=");
            sbV.append(b.b());
            sbV.append("&iv=");
            StringBuilder sb2 = new StringBuilder();
            int i13 = 0;
            while (true) {
                if (i13 >= 16) {
                    break;
                }
                int i14 = bArr2[i13];
                if (i14 < 0) {
                    i14 += 256;
                }
                if (i14 < 16) {
                    sb2.append("0");
                }
                sb2.append(Integer.toHexString(i14));
                i13++;
            }
            sbV.append(sb2.toString());
            sbV.append("&nonce=");
            sbV.append(strValueOf);
            sbV.append("&sdk_version=");
            sbV.append(commonHead.d());
            sbV.append("&timestamp=");
            sbV.append(jCurrentTimeMillis);
            String string2 = sbV.toString();
            String str5 = aVar.c;
            Charset charset = StandardCharsets.UTF_8;
            byte[] bytes2 = string2.getBytes(charset);
            byte[] bytes3 = str5.getBytes(charset);
            if (bArrDoFinal != null) {
                bArr = bArrDoFinal;
                i10 = 0;
            } else {
                i10 = 0;
                bArr = new byte[0];
            }
            int length = bytes2.length + bArr.length;
            byte[] bArr4 = new byte[length];
            System.arraycopy(bytes2, i10, bArr4, i10, bytes2.length);
            System.arraycopy(bArr, i10, bArr4, bytes2.length, bArr.length);
            byte[] bArr5 = new byte[bytes3.length + length];
            System.arraycopy(bArr4, i10, bArr5, i10, length);
            System.arraycopy(bytes3, i10, bArr5, length, bytes3.length);
            try {
                byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr5);
                StringBuilder sb3 = new StringBuilder();
                int length2 = bArrDigest.length;
                for (int i15 = i10; i15 < length2; i15++) {
                    String hexString = Integer.toHexString(bArrDigest[i15] & 255);
                    if (hexString.length() == 1) {
                        sb3.append('0');
                    }
                    sb3.append(hexString);
                }
                String string3 = sb3.toString();
                je.c commonHead2 = message.getCommonHead();
                MinCommonConfig minCommonConfig = x8.b.c.f2627g;
                int iIntValue = minCommonConfig.getV() == null ? i10 : minCommonConfig.getV().intValue();
                MinHostConfig minHostConfigH = x8.b.c.h(hg.k.r(hg.k.w()).toString());
                int iIntValue2 = minHostConfigH == null ? i10 : minHostConfigH.getV().intValue();
                int iJ = x8.b.c.j(commonHead2.a());
                a9.a aVar2 = (a9.a) x8.b.c.f2629i.get(commonHead2.a());
                int i16 = aVar2 != null ? aVar2.f173a : i10;
                ArrayList arrayListI = x8.b.c.i();
                a9.b bVarQ = o9.e.q(commonHead2.a());
                if (bVarQ == null) {
                    areaValueOf = null;
                } else {
                    String str6 = bVarQ.f176b;
                    if (TextUtils.isEmpty(str6)) {
                        areaValueOf = null;
                    } else {
                        try {
                            areaValueOf = Area.valueOf(str6);
                        } catch (Throwable unused2) {
                            areaValueOf = null;
                        }
                    }
                }
                if (areaValueOf == null) {
                    String strC = commonHead2.c();
                    areaValueOf = (strC == null || strC.isEmpty()) ? hg.k.r(hg.k.w()) : hg.k.r(strC);
                }
                StringBuilder sbT = androidx.view.e.t("cv=", iIntValue, "&hv=", iIntValue2, "&sv=");
                androidx.view.e.A(sbT, iJ, "&ev=", i16, "&duid=");
                sbT.append(commonHead2.b());
                sbT.append("&area=");
                sbT.append(areaValueOf);
                sbT.append("&model=");
                sbT.append(b.d);
                sbT.append("&osVersion=");
                sbT.append(b.a());
                sbT.append("&sdkVersion=");
                sbT.append(commonHead2.d());
                sbT.append("&source_sdk_type=");
                sbT.append(i9);
                sbT.append("&");
                sbT.append(string2);
                String string4 = sbT.toString();
                if (!arrayListI.isEmpty()) {
                    if (arrayListI.isEmpty()) {
                        string = "";
                    } else {
                        StringBuilder sb4 = new StringBuilder();
                        for (int i17 = 0; i17 < arrayListI.size(); i17++) {
                            if (i17 > 0) {
                                sb4.append(',');
                            }
                            sb4.append((String) arrayListI.get(i17));
                        }
                        string = sb4.toString();
                    }
                    string4 = dc.a.e(string4, "&otherAppIds=", string);
                }
                String str7 = str + string4 + "&sign=" + string3;
                v8.d.e("DrsNetwork", "Request body size: " + bArrDoFinal.length);
                v8.d.f("DrsNetwork", "Upload URL: " + str7);
                MediaType mediaType = MediaType.parse("application/octet-stream");
                try {
                    i0VarCreate = i0.create(mediaType, bArrDoFinal);
                } catch (NoSuchMethodError unused3) {
                    v8.d.e("OkHttpCompat", "Fallback to OkHttp 4.x API for RequestBody.create (byte[])");
                    try {
                        i0VarCreate = (i0) i0.class.getMethod("create", byte[].class, MediaType.class).invoke(null, bArrDoFinal, mediaType);
                    } catch (Exception e3) {
                        v8.d.d(5, "OkHttpCompat", "Failed to create RequestBody with reflection", e3);
                        throw new RuntimeException("Cannot create RequestBody with any known API", e3);
                    }
                }
                if (serializationMode$ModeB == SerializationMode$Mode.JSON) {
                    v8.d.j("DrsNetwork", "HTTP headers: X-Content-Format=json-gzip, X-Accept-Format=json-gzip");
                    str2 = "json-gzip";
                } else {
                    v8.d.j("DrsNetwork", "HTTP headers: X-Content-Format=pb-gzip, X-Accept-Format=pb-gzip");
                    str2 = "pb-gzip";
                }
                String str8 = str2;
                com.oplus.ota.enterprise.download.b bVar = new com.oplus.ota.enterprise.download.b();
                bVar.j(str7);
                bVar.e(i0VarCreate);
                bVar.c("X-Content-Format", str2);
                bVar.c("X-Accept-Format", str8);
                bVar.c("Obus-Test-Status", z10 ? "1" : "0");
                return v9.c.a(bVar.b());
            } catch (NoSuchAlgorithmException e10) {
                throw new RuntimeException("SHA-256 算法不可用", e10);
            }
        } catch (IOException e11) {
            v8.d.i("DrsNetwork", "Serialization failed: " + v8.c.a(e11));
            v8.d.g("DrsNetwork", "Serialization failed stack", e11);
            return x9.a.a(2);
        }
    }

    @Override // io.protostuff.q
    public void a(Object obj) {
    }

    @Override // io.protostuff.q
    public Class b() {
        return Object.class;
    }

    @Override // io.protostuff.q
    public void d(io.protostuff.b bVar, Object obj) {
        Class<?> cls = obj.getClass();
        n0 n0Var = (n0) this.f12797a;
        if (l0.class != cls) {
            ((Collection) obj).add(io.protostuff.runtime.b.j(bVar, this, obj, n0Var));
        } else {
            ((l0) obj).f10088b = io.protostuff.runtime.b.j(bVar, this, obj, n0Var);
        }
    }

    public void e(String str, int i9, String str2, long j2, int i10, long j3) {
        t(str, "drs_sdk", CleanExceptionType.CAPACITY_CLEAN.getCode(), j3, "client_capacity_clean|reason=" + str2 + ",count=" + i9 + ",currentSize=" + j2 + ",currentCount=" + i10);
    }

    @Override // io.protostuff.q
    public void f(p pVar, Object obj) {
        io.protostuff.runtime.b.m(pVar, obj, (n0) this.f12797a);
    }

    public void g(int i9, long j2, String str) {
        t(str, "drs_sdk", StorageExceptionType.DB_FULL.getCode(), System.currentTimeMillis(), "client_storage_full|currentSize=" + j2 + ",maxSize=10485760,currentCount=" + i9 + ",maxCount=10000");
    }

    public int h(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return 0;
        }
        SQLiteDatabase writableDatabase = ((com.oplus.nearx.track.internal.db.c) this.f12797a).getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            String strC = c(arrayList.size(), "_id");
            String[] strArr = new String[arrayList.size()];
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                strArr[i9] = String.valueOf(arrayList.get(i9));
            }
            int iDelete = writableDatabase.delete("common_info_nr", strC, strArr);
            writableDatabase.setTransactionSuccessful();
            return iDelete;
        } finally {
            writableDatabase.endTransaction();
        }
    }

    public HashMap i(long j2) {
        SQLiteDatabase writableDatabase = ((com.oplus.nearx.track.internal.db.c) this.f12797a).getWritableDatabase();
        HashMap map = new HashMap();
        String[] strArr = {String.valueOf(j2), String.valueOf(2)};
        Cursor cursorQuery = null;
        try {
            cursorQuery = writableDatabase.query("common_info_nr", new String[]{"common_appid", ClientDataEntity.COL_EVENT_TIME}, "event_time<? AND cache_flag<>?", strArr, null, null, null);
            while (cursorQuery.moveToNext()) {
                String string = cursorQuery.getString(0);
                long j3 = cursorQuery.getLong(1);
                List arrayList = (List) map.get(string);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(string, arrayList);
                }
                arrayList.add(Long.valueOf(j3));
            }
            cursorQuery.close();
            writableDatabase.delete("common_info_nr", "event_time<? AND cache_flag<>?", strArr);
            return map;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public Map j(int i9, int i10) {
        int i11;
        if (i10 <= 0) {
            return Collections.emptyMap();
        }
        SQLiteDatabase writableDatabase = ((com.oplus.nearx.track.internal.db.c) this.f12797a).getWritableDatabase();
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = writableDatabase.rawQuery("SELECT common_appid, event_time, _id FROM common_info_nr WHERE event_level = ? AND cache_flag<>2 ORDER BY event_time ASC LIMIT " + i10, new String[]{String.valueOf(i9)});
            while (true) {
                if (!cursorRawQuery.moveToNext()) {
                    break;
                }
                String string = cursorRawQuery.getString(0);
                long j2 = cursorRawQuery.getLong(1);
                arrayList.add(Long.valueOf(cursorRawQuery.getLong(2)));
                List arrayList2 = (List) map.get(string);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    map.put(string, arrayList2);
                }
                arrayList2.add(Long.valueOf(j2));
            }
            cursorRawQuery.close();
            if (!arrayList.isEmpty()) {
                String strC = c(arrayList.size(), "_id");
                String[] strArr = new String[arrayList.size()];
                for (i11 = 0; i11 < arrayList.size(); i11++) {
                    strArr[i11] = String.valueOf(arrayList.get(i11));
                }
                writableDatabase.delete("common_info_nr", strC, strArr);
            }
            return map;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public HashMap k(long j2) throws Throwable {
        SQLiteDatabase writableDatabase = ((com.oplus.nearx.track.internal.db.c) this.f12797a).getWritableDatabase();
        HashMap map = new HashMap();
        long jQueryNumEntries = DatabaseUtils.queryNumEntries(writableDatabase, "common_info_nr");
        if (jQueryNumEntries <= j2) {
            return map;
        }
        long j3 = jQueryNumEntries - j2;
        Cursor cursor = null;
        try {
            Cursor cursorRawQuery = writableDatabase.rawQuery("SELECT common_appid, event_time FROM common_info_nr WHERE cache_flag=1 ORDER BY event_time ASC LIMIT " + j3, null);
            while (cursorRawQuery.moveToNext()) {
                try {
                    String string = cursorRawQuery.getString(0);
                    long j4 = cursorRawQuery.getLong(1);
                    List arrayList = (List) map.get(string);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        map.put(string, arrayList);
                    }
                    arrayList.add(Long.valueOf(j4));
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorRawQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            cursorRawQuery.close();
            writableDatabase.delete("common_info_nr", "_id IN (SELECT _id FROM common_info_nr WHERE cache_flag=1 ORDER BY event_time ASC LIMIT " + j3 + ")", null);
            return map;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.google.gson.internal.i
    public Object l() {
        Type type = (Type) this.f12797a;
        if (!(type instanceof ParameterizedType)) {
            throw new JsonIOException("Invalid EnumMap type: " + type.toString());
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof Class) {
            return new EnumMap((Class) type2);
        }
        throw new JsonIOException("Invalid EnumMap type: " + type.toString());
    }

    @Override // io.protostuff.q
    public Object newMessage() {
        throw new UnsupportedOperationException();
    }

    public int o(ArrayList arrayList) {
        int i9 = 0;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        SQLiteDatabase writableDatabase = ((com.oplus.nearx.track.internal.db.c) this.f12797a).getWritableDatabase();
        j9.c.b(writableDatabase);
        SQLiteStatement sQLiteStatementCompileStatement = writableDatabase.compileStatement("INSERT INTO common_info_nr (event_key_long, header_index, common_header, body_blob, sequence_id, common_appid, common_logtag, common_eventid, head_switch, event_level, network_type, upload_type, event_time, cache_flag, event_source, raw_size, app_key) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
        writableDatabase.beginTransaction();
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                h9.c cVar = (h9.c) it.next();
                sQLiteStatementCompileStatement.clearBindings();
                sQLiteStatementCompileStatement.bindLong(1, cVar.f9577b);
                sQLiteStatementCompileStatement.bindLong(2, cVar.c);
                String str = cVar.f9578e;
                if (str != null) {
                    sQLiteStatementCompileStatement.bindString(3, str);
                } else {
                    sQLiteStatementCompileStatement.bindNull(3);
                }
                byte[] bArr = cVar.f9580g;
                if (bArr != null) {
                    sQLiteStatementCompileStatement.bindBlob(4, bArr);
                } else {
                    sQLiteStatementCompileStatement.bindNull(4);
                }
                String str2 = cVar.f9581h;
                if (str2 != null) {
                    sQLiteStatementCompileStatement.bindString(5, str2);
                } else {
                    sQLiteStatementCompileStatement.bindNull(5);
                }
                String str3 = cVar.f9582i;
                if (str3 != null) {
                    sQLiteStatementCompileStatement.bindString(6, str3);
                } else {
                    sQLiteStatementCompileStatement.bindNull(6);
                }
                String str4 = cVar.f9584k;
                if (str4 != null) {
                    sQLiteStatementCompileStatement.bindString(7, str4);
                } else {
                    sQLiteStatementCompileStatement.bindNull(7);
                }
                String str5 = cVar.f9585l;
                if (str5 != null) {
                    sQLiteStatementCompileStatement.bindString(8, str5);
                } else {
                    sQLiteStatementCompileStatement.bindNull(8);
                }
                sQLiteStatementCompileStatement.bindLong(9, cVar.f9586m);
                sQLiteStatementCompileStatement.bindLong(10, cVar.f9587n);
                sQLiteStatementCompileStatement.bindLong(11, cVar.f9588o);
                sQLiteStatementCompileStatement.bindLong(12, cVar.f9589p);
                sQLiteStatementCompileStatement.bindLong(13, cVar.f9590q);
                sQLiteStatementCompileStatement.bindLong(14, cVar.f9591r);
                sQLiteStatementCompileStatement.bindLong(15, cVar.f9595v);
                sQLiteStatementCompileStatement.bindLong(16, cVar.x);
                String str6 = cVar.f9583j;
                if (str6 != null) {
                    sQLiteStatementCompileStatement.bindString(17, str6);
                } else {
                    sQLiteStatementCompileStatement.bindNull(17);
                }
                if (sQLiteStatementCompileStatement.executeInsert() != -1) {
                    i9++;
                }
            }
            writableDatabase.setTransactionSuccessful();
            return i9;
        } finally {
            writableDatabase.endTransaction();
            sQLiteStatementCompileStatement.close();
        }
    }

    @Override // retrofit2.f
    public void onFailure(retrofit2.c call, Throwable th) {
        j.h(call, "call");
        ((kotlinx.coroutines.i) this.f12797a).resumeWith(Result.m48constructorimpl(kotlin.d.a(th)));
    }

    @Override // retrofit2.f
    public void onResponse(retrofit2.c call, k0 k0Var) {
        j.h(call, "call");
        boolean zD = k0Var.f12874a.d();
        kotlinx.coroutines.i iVar = (kotlinx.coroutines.i) this.f12797a;
        if (!zD) {
            iVar.resumeWith(Result.m48constructorimpl(kotlin.d.a(new HttpException(k0Var))));
            return;
        }
        Object obj = k0Var.f12875b;
        if (obj != null) {
            iVar.resumeWith(Result.m48constructorimpl(obj));
            return;
        }
        Object objCast = n.class.cast(call.request().f12104e.get(n.class));
        if (objCast == null) {
            KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException();
            j.l(kotlinNullPointerException, j.class.getName());
            throw kotlinNullPointerException;
        }
        StringBuilder sb2 = new StringBuilder("Response from ");
        Method method = ((n) objCast).f12885a;
        j.c(method, "method");
        Class<?> declaringClass = method.getDeclaringClass();
        j.c(declaringClass, "method.declaringClass");
        sb2.append(declaringClass.getName());
        sb2.append('.');
        sb2.append(method.getName());
        sb2.append(" was null but response body type was declared as non-null");
        iVar.resumeWith(Result.m48constructorimpl(kotlin.d.a(new KotlinNullPointerException(sb2.toString()))));
    }

    public void p(View view, int i9, int i10) {
        com.coui.appcompat.poplist.d dVar = (com.coui.appcompat.poplist.d) this.f12797a;
        dVar.getClass();
        InputMethodManager inputMethodManager = (InputMethodManager) dVar.f3968e;
        if (inputMethodManager != null && inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0)) {
            view.postDelayed(new com.coui.appcompat.poplist.c(this, view, i9, i10), view.getContext().getResources().getInteger(R$integer.support_menu_click_select_time));
        } else if (dVar.f3967b) {
            ((m) dVar.c).v(view, i9, i10);
        }
    }

    @Override // a0.r
    public boolean perform(View view, a0.j jVar) {
        int currentItem = ((COUIViewPager2) view).getCurrentItem() - 1;
        COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) ((ta.b) this.f12797a).f13183e;
        if (cOUIViewPager2.f4834y) {
            cOUIViewPager2.c(currentItem);
        }
        return true;
    }

    public int r(long j2) {
        SQLiteDatabase writableDatabase = ((com.oplus.nearx.track.internal.db.c) this.f12797a).getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("cache_flag", (Integer) 0);
        contentValues.putNull("upload_claim_id");
        contentValues.put("upload_claim_time", (Integer) 0);
        return writableDatabase.update("common_info_nr", contentValues, "cache_flag=? AND upload_claim_time>0 AND upload_claim_time<?", new String[]{String.valueOf(2), String.valueOf(j2)});
    }

    public boolean s() {
        fa.e eVar = (fa.e) this.f12797a;
        try {
            v8.d.j("DataReconciliationManager", "==== Start uploading reconciliation data (all appIds) ====");
            fa.e.b(eVar);
            s sVar = eVar.f8897b;
            sVar.getClass();
            List list = (List) s.w(new com.oplus.drs.core.db.service.q(sVar, 1));
            if (list != null && !list.isEmpty()) {
                v8.d.j("DataReconciliationManager", "Found " + list.size() + " reconciliation records to upload (all appIds)");
                ArrayList arrayListA = fa.e.a(eVar, list);
                if (arrayListA.isEmpty()) {
                    v8.d.k("DataReconciliationManager", "No valid records after conversion");
                    return true;
                }
                v8.d.j("DataReconciliationManager", "Converted " + arrayListA.size() + " records, writing to ingest...");
                n9.b bVar = x8.b.f13587g;
                if (bVar != null) {
                    bVar.e(arrayListA);
                    v8.d.j("DataReconciliationManager", "Successfully wrote " + arrayListA.size() + " reconciliation records to ingest");
                } else {
                    v8.d.i("DataReconciliationManager", "IngestPipeline not initialized, skip reconciliation ingest");
                }
                v8.d.j("DataReconciliationManager", "==== Upload reconciliation data completed (all appIds) ====");
                return true;
            }
            v8.d.j("DataReconciliationManager", "No reconciliation data to upload");
            return true;
        } catch (Throwable th) {
            v8.d.d(5, "DataReconciliationManager", "Error uploading reconciliation data", th);
            return false;
        }
    }

    public void t(String str, String str2, String str3, long j2, String str4) {
        if (str == null || str.isEmpty()) {
            str = (String) this.f12797a;
        }
        String str5 = str;
        if (str2 == null || str2.isEmpty()) {
            str2 = "drs_sdk";
        }
        String str6 = str2;
        if (str3 == null) {
            str3 = "";
        }
        String str7 = str3;
        if (j2 <= 0) {
            j2 = System.currentTimeMillis();
        }
        u(new t9.a(str5, str6, str7, j2, str4));
    }
}

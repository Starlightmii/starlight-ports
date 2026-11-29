package sc;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import android.os.Process;
import android.util.Base64;
import android.util.Log;
import androidx.view.e;
import com.coui.appcompat.poplist.o;
import com.customer.feedback.sdk.provider.UrlProvider;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.customer.feedback.sdk.util.LogUtil;
import com.google.gson.JsonIOException;
import com.google.gson.internal.i;
import com.heytap.mcssdk.mode.Message;
import com.heytap.msp.okipc.Constants;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.otaui.activity.EntryActivity;
import h9.d;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.internal.j;
import kotlin.reflect.w;
import okhttp3.t;
import okhttp3.v;
import org.json.JSONObject;
import retrofit2.f;
import retrofit2.k0;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements o, i, f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile c f13065b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f13066a;

    public /* synthetic */ c(Object obj) {
        this.f13066a = obj;
    }

    public static String f(int i9, String str) {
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

    public static String g(int i9) {
        StringBuilder sb2 = new StringBuilder("common_appid NOT IN (");
        for (int i10 = 0; i10 < i9; i10++) {
            if (i10 > 0) {
                sb2.append(',');
            }
            sb2.append('?');
        }
        sb2.append(')');
        return sb2.toString();
    }

    public static c q() {
        if (f13065b == null) {
            synchronized (c.class) {
                try {
                    if (f13065b == null) {
                        f13065b = new c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f13065b;
    }

    public static void t(SQLiteDatabase sQLiteDatabase, d dVar) {
        sQLiteDatabase.execSQL("UPDATE common_info_rt SET cache_flag=0, event_key_long=?, upload_type=?, network_type=?, head_switch=?, event_level=? WHERE cache_flag=1 AND common_appid=? AND common_logtag=? AND common_eventid=?", new Object[]{Long.valueOf(dVar.f9598b), Integer.valueOf(dVar.f9602h), Integer.valueOf(dVar.f9599e), Integer.valueOf(dVar.f9600f), Integer.valueOf(dVar.f9601g), dVar.f9597a, dVar.c, dVar.d});
        DatabaseUtils.longForQuery(sQLiteDatabase, "SELECT changes()", null);
    }

    public static ArrayList v(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        long length = 0;
        for (int i9 = 0; cursor.moveToNext() && i9 < 100; i9++) {
            try {
                byte[] blob = cursor.getBlob(4);
                String string = cursor.getString(3);
                length += (long) ((blob != null ? blob.length : 0) + (string != null ? string.length() : 0));
                if (length > 1048576 && i9 > 0) {
                    break;
                }
                h9.c cVar = new h9.c(cursor.getString(6), cursor.getString(7), cursor.getString(8), blob, cursor.getString(5), cursor.getLong(13), cursor.getInt(15));
                cVar.f9576a = cursor.getLong(0);
                cVar.f9577b = cursor.getLong(1);
                cVar.c = cursor.getLong(2);
                cVar.f9578e = string;
                cVar.f9586m = cursor.getInt(9);
                cVar.f9587n = cursor.getInt(10);
                cVar.f9588o = cursor.getInt(11);
                cVar.f9589p = cursor.getInt(12);
                cVar.f9591r = cursor.getInt(14);
                cVar.x = cursor.getInt(16);
                cVar.f9583j = cursor.getString(17);
                arrayList.add(cVar);
            } catch (Throwable th) {
                cursor.close();
                throw th;
            }
        }
        cursor.close();
        return arrayList;
    }

    public void a() {
        StringBuilder sb2 = new StringBuilder();
        be.d dVar = (be.d) this.f13066a;
        sb2.append(dVar.c);
        sb2.append(" upgrade later!");
        Log.d("SauJar", sb2.toString());
        dVar.f2653a.h();
    }

    public void b(String name, String value) {
        j.g(name, "name");
        j.g(value, "value");
        t.a(name);
        t.b(value, name);
        c(name, value);
    }

    public void c(String name, String value) {
        j.g(name, "name");
        j.g(value, "value");
        ArrayList arrayList = (ArrayList) this.f13066a;
        arrayList.add(name);
        arrayList.add(kotlin.text.o.w0(value).toString());
    }

    public void d() {
        StringBuilder sbA = w.a("Install Button clicked. install ");
        be.d dVar = (be.d) this.f13066a;
        sbA.append(dVar.c);
        sbA.append("now!");
        Log.d("SauJar", sbA.toString());
        Intent intentA = be.d.a(dVar, dVar.f2662l, new Intent(com.oplusos.sau.common.utils.a.f8396b));
        if (intentA != null) {
            intentA.putExtra(Message.TYPE, "appJar");
            intentA.putExtra("action", 1);
            intentA.putExtra("pkgName", dVar.c);
            dVar.f2662l.startService(intentA);
        }
        dVar.f2653a.h();
    }

    public v e() {
        return new v((String[]) ((ArrayList) this.f13066a).toArray(new String[0]));
    }

    public void h() {
        StringBuilder sb2 = new StringBuilder();
        be.d dVar = (be.d) this.f13066a;
        sb2.append(dVar.c);
        sb2.append(" exit upgrade!");
        Log.d("SauJar", sb2.toString());
        dVar.f2653a.h();
        dVar.getClass();
        Process.killProcess(Process.myPid());
    }

    public void i() {
        EntryActivity entryActivity;
        StringBuilder sbA = w.a("Upgrade Button clicked. Download ");
        be.d dVar = (be.d) this.f13066a;
        sbA.append(dVar.c);
        sbA.append("now!");
        Log.d("SauJar", sbA.toString());
        Intent intentA = be.d.a(dVar, dVar.f2662l, new Intent(com.oplusos.sau.common.utils.a.f8396b));
        if (intentA != null) {
            intentA.putExtra(Message.TYPE, "appJar");
            intentA.putExtra("action", 0);
            intentA.putExtra("pkgName", dVar.c);
            if (dVar.f2661k) {
                intentA.putExtra("fileDeleted", true);
            }
            dVar.f2662l.startService(intentA);
        }
        StringBuilder sbA2 = w.a("mpkg = ");
        sbA2.append(dVar.c);
        sbA2.append(",mContext.getPackageName = ");
        sbA2.append(dVar.f2662l.getPackageName());
        sbA2.append(",mCanUseOld = ");
        sbA2.append(dVar.f2658h);
        Log.d("SauJar", sbA2.toString());
        dVar.f2653a.h();
        if (dVar.f2658h || !dVar.c.equals(dVar.f2662l.getPackageName()) || (entryActivity = dVar.f2662l) == null || entryActivity.isFinishing()) {
            return;
        }
        dVar.f2654b.r();
    }

    public int j(String str, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return 0;
        }
        SQLiteDatabase writableDatabase = ((com.oplus.nearx.track.internal.db.c) this.f13066a).getWritableDatabase();
        int size = arrayList.size();
        StringBuilder sb2 = new StringBuilder("_id IN (");
        for (int i9 = 0; i9 < size; i9++) {
            if (i9 > 0) {
                sb2.append(',');
            }
            sb2.append('?');
        }
        sb2.append(')');
        String string = sb2.toString();
        String[] strArr = new String[arrayList.size()];
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            strArr[i10] = String.valueOf(arrayList.get(i10));
        }
        return writableDatabase.delete(str, string, strArr);
    }

    public int k(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return 0;
        }
        SQLiteDatabase writableDatabase = ((SQLiteOpenHelper) this.f13066a).getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            String strF = f(arrayList.size(), "_id");
            String[] strArr = new String[arrayList.size()];
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                strArr[i9] = String.valueOf(arrayList.get(i9));
            }
            int iDelete = writableDatabase.delete("common_info_rt", strF, strArr);
            writableDatabase.setTransactionSuccessful();
            return iDelete;
        } finally {
            writableDatabase.endTransaction();
        }
    }

    @Override // com.google.gson.internal.i
    public Object l() {
        throw new JsonIOException((String) this.f13066a);
    }

    public HashMap m(long j2) {
        SQLiteDatabase writableDatabase = ((SQLiteOpenHelper) this.f13066a).getWritableDatabase();
        HashMap map = new HashMap();
        String[] strArr = {String.valueOf(j2), String.valueOf(2)};
        Cursor cursorQuery = null;
        try {
            cursorQuery = writableDatabase.query("common_info_rt", new String[]{"common_appid", ClientDataEntity.COL_EVENT_TIME}, "event_time<? AND cache_flag<>?", strArr, null, null, null);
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
            writableDatabase.delete("common_info_rt", "event_time<? AND cache_flag<>?", strArr);
            return map;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public Map n(int i9) {
        int i10;
        if (i9 <= 0) {
            return Collections.emptyMap();
        }
        SQLiteDatabase writableDatabase = ((SQLiteOpenHelper) this.f13066a).getWritableDatabase();
        HashMap map = new HashMap();
        String strF = e.f(i9, "SELECT common_appid, event_time, _id FROM common_info_rt WHERE cache_flag<>2 ORDER BY event_time ASC LIMIT ");
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = writableDatabase.rawQuery(strF, null);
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
                String strF2 = f(arrayList.size(), "_id");
                String[] strArr = new String[arrayList.size()];
                for (i10 = 0; i10 < arrayList.size(); i10++) {
                    strArr[i10] = String.valueOf(arrayList.get(i10));
                }
                writableDatabase.delete("common_info_rt", strF2, strArr);
            }
            return map;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public HashMap o(long j2) throws Throwable {
        SQLiteDatabase writableDatabase = ((SQLiteOpenHelper) this.f13066a).getWritableDatabase();
        HashMap map = new HashMap();
        long jQueryNumEntries = DatabaseUtils.queryNumEntries(writableDatabase, "common_info_rt");
        if (jQueryNumEntries <= j2) {
            return map;
        }
        long j3 = jQueryNumEntries - j2;
        Cursor cursor = null;
        try {
            Cursor cursorRawQuery = writableDatabase.rawQuery("SELECT common_appid, event_time FROM common_info_rt WHERE cache_flag=1 ORDER BY event_time ASC LIMIT " + j3, null);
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
            writableDatabase.delete("common_info_rt", "_id IN (SELECT _id FROM common_info_rt WHERE cache_flag=1 ORDER BY event_time ASC LIMIT " + j3 + ")", null);
            return map;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // retrofit2.f
    public void onFailure(retrofit2.c call, Throwable th) {
        j.h(call, "call");
        ((kotlinx.coroutines.i) this.f13066a).resumeWith(Result.m48constructorimpl(kotlin.d.a(th)));
    }

    @Override // retrofit2.f
    public void onResponse(retrofit2.c call, k0 k0Var) {
        j.h(call, "call");
        ((kotlinx.coroutines.i) this.f13066a).resumeWith(Result.m48constructorimpl(k0Var));
    }

    public byte[] p(String str, String str2) {
        if (str != null && str.length() > 0) {
            String logInfoUrl = UrlProvider.getLogInfoUrl();
            File file = new File(str);
            try {
                if (!file.exists()) {
                    return null;
                }
                FileInputStream fileInputStream = new FileInputStream(file);
                int length = (int) file.length();
                byte[] bArr = new byte[length];
                LogUtil.d("feedbackc.feedbackh", "file buffer size is " + length);
                fileInputStream.read(bArr);
                fileInputStream.close();
                String strEncodeToString = Base64.encodeToString(bArr, 2);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", file.getName());
                jSONObject.put("file", strEncodeToString);
                jSONObject.put(Constants.ID, str2);
                jSONObject.put("pid", HeaderInfoHelper.getAppCode((Context) this.f13066a));
                return o9.e.o(logInfoUrl, jSONObject.toString());
            } catch (FileNotFoundException unused) {
                LogUtil.e("feedbackc.feedbackh", "FileNotFoundException");
            } catch (IOException unused2) {
                LogUtil.e("feedbackc.feedbackh", "IOException");
            } catch (Exception unused3) {
                LogUtil.e("feedbackc.feedbackh", "Exception");
            }
        }
        return null;
    }

    public int r(ArrayList arrayList) {
        int i9 = 0;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        SQLiteDatabase writableDatabase = ((SQLiteOpenHelper) this.f13066a).getWritableDatabase();
        j9.c.b(writableDatabase);
        SQLiteStatement sQLiteStatementCompileStatement = writableDatabase.compileStatement("INSERT INTO common_info_rt (event_key_long, header_index, common_header, body_blob, sequence_id, common_appid, common_logtag, common_eventid, head_switch, event_level, network_type, upload_type, event_time, cache_flag, event_source, raw_size, app_key) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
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

    public void s(int i9, String str, Throwable th) {
        com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_UploadStrategyManager", "getIpcFreq failed, code=%s, msg=%s", th, Integer.valueOf(i9), str);
        ((ya.c) this.f13066a).c.set(false);
    }

    public ArrayList u(int i9, String str) {
        Cursor cursorQuery = ((com.oplus.nearx.track.internal.db.c) this.f13066a).getReadableDatabase().query(str, new String[]{"_id", ClientDataEntity.COL_DATA, ClientDataEntity.COL_EVENT_TIME, "encrypt_type"}, "event_cache_status IN (?, ?)", new String[]{"0", "1"}, null, null, "event_time ASC", String.valueOf(i9));
        ArrayList arrayList = new ArrayList();
        while (cursorQuery.moveToNext()) {
            try {
                arrayList.add(new Object[]{Long.valueOf(cursorQuery.getLong(0)), cursorQuery.getString(1), Long.valueOf(cursorQuery.getLong(2)), Integer.valueOf(cursorQuery.getInt(3))});
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        return arrayList;
    }

    public int w(long j2) {
        SQLiteDatabase writableDatabase = ((SQLiteOpenHelper) this.f13066a).getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("cache_flag", (Integer) 0);
        contentValues.putNull("upload_claim_id");
        contentValues.put("upload_claim_time", (Integer) 0);
        return writableDatabase.update("common_info_rt", contentValues, "cache_flag=? AND upload_claim_time>0 AND upload_claim_time<?", new String[]{String.valueOf(2), String.valueOf(j2)});
    }

    public void x(String name) {
        j.g(name, "name");
        int i9 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) this.f13066a;
            if (i9 >= arrayList.size()) {
                return;
            }
            if (name.equalsIgnoreCase((String) arrayList.get(i9))) {
                arrayList.remove(i9);
                arrayList.remove(i9);
                i9 -= 2;
            }
            i9 += 2;
        }
    }

    public void y(String name, String value) {
        j.g(name, "name");
        j.g(value, "value");
        t.a(name);
        t.b(value, name);
        x(name);
        c(name, value);
    }

    public int z(long j2) {
        return ((SQLiteOpenHelper) this.f13066a).getWritableDatabase().delete("common_info_rt", "cache_flag=? AND upload_success_time>0 AND upload_success_time<?", new String[]{String.valueOf(3), String.valueOf(j2)});
    }

    public c() {
        this.f13066a = new ArrayList(20);
    }
}

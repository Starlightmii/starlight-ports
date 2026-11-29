package q8;

import a3.d;
import a3.i;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.operator.OplusOperatorManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.SparseArray;
import androidx.slidingpanelayout.widget.c;
import com.oplus.cota.CotaApplication;
import com.oplus.cota.main.activity.GuideActivity;
import com.oplus.cota.main.receiver.BootReceiver;
import com.oplus.cota.main.service.CotaService;
import f8.h;
import g3.n;
import g3.w;
import java.io.IOException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.Buffer;
import okio.ByteString;
import okio.Options;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r8.e0;
import r8.g0;
import r8.h0;
import r8.i0;
import r8.r;
import r8.s;
import r8.t;
import r8.v;
import r8.x;
import r8.y;
import w9.k;
import wa.e;
import wa.f;
import x1.b0;

/* JADX INFO: loaded from: classes.dex */
public class b implements e, n {
    public static volatile b d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f8473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f8474c;

    public /* synthetic */ b(int i7, Object obj, Object obj2) {
        this.f8472a = i7;
        this.f8473b = obj;
        this.f8474c = obj2;
    }

    public static b h(Context context) {
        if (d == null) {
            synchronized (b.class) {
                try {
                    if (d == null) {
                        b bVar = new b(0, false);
                        bVar.f8473b = new a(context, "cota.db", null, 1);
                        d = bVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a A[Catch: IOException -> 0x006b, TryCatch #0 {IOException -> 0x006b, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:21:0x0042, B:19:0x003a, B:20:0x003d, B:23:0x0047, B:24:0x004a, B:25:0x0059), top: B:30:0x0000 }] */
    public static b n(String... strArr) {
        String str;
        try {
            ByteString[] byteStringArr = new ByteString[strArr.length];
            Buffer buffer = new Buffer();
            for (int i7 = 0; i7 < strArr.length; i7++) {
                String str2 = strArr[i7];
                String[] strArr2 = p1.b.f8110e;
                buffer.writeByte(34);
                int length = str2.length();
                int i10 = 0;
                for (int i11 = 0; i11 < length; i11++) {
                    char cCharAt = str2.charAt(i11);
                    if (cCharAt < 128) {
                        str = strArr2[cCharAt];
                        if (str != null) {
                            if (i10 < i11) {
                                buffer.writeUtf8(str2, i10, i11);
                            }
                            buffer.writeUtf8(str);
                            i10 = i11 + 1;
                        }
                    } else {
                        if (cCharAt == 8232) {
                            str = "\\u2028";
                        } else if (cCharAt == 8233) {
                            str = "\\u2029";
                        }
                        if (i10 < i11) {
                            buffer.writeUtf8(str2, i10, i11);
                        }
                        buffer.writeUtf8(str);
                        i10 = i11 + 1;
                    }
                }
                if (i10 < length) {
                    buffer.writeUtf8(str2, i10, length);
                }
                buffer.writeByte(34);
                buffer.readByte();
                byteStringArr[i7] = buffer.readByteString();
            }
            return new b(11, (String[]) strArr.clone(), Options.of(byteStringArr));
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public synchronized void a(ArrayList arrayList) {
        try {
            if (arrayList.size() <= 0) {
                g0.a("DBUtil", "list.size <= 0");
                return;
            }
            try {
                try {
                    SQLiteDatabase writableDatabase = ((a) this.f8473b).getWritableDatabase();
                    this.f8474c = writableDatabase;
                    writableDatabase.beginTransaction();
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        int i10 = ((p8.a) obj).f8288a;
                        if (i10 >= 0) {
                            g0.a("DBUtil", "delete end ,id = " + i10);
                            ((SQLiteDatabase) this.f8474c).delete("statistics", "_id =?", new String[]{"" + i10});
                        }
                    }
                    ((SQLiteDatabase) this.f8474c).setTransactionSuccessful();
                    SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) this.f8474c;
                    if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                        ((SQLiteDatabase) this.f8474c).endTransaction();
                        ((SQLiteDatabase) this.f8474c).close();
                        this.f8474c = null;
                    }
                } catch (Exception e10) {
                    g0.d("DBUtil", e10.getMessage());
                    SQLiteDatabase sQLiteDatabase2 = (SQLiteDatabase) this.f8474c;
                    if (sQLiteDatabase2 == null || !sQLiteDatabase2.isOpen()) {
                        return;
                    }
                    ((SQLiteDatabase) this.f8474c).endTransaction();
                    ((SQLiteDatabase) this.f8474c).close();
                    this.f8474c = null;
                }
            } catch (Throwable th) {
                SQLiteDatabase sQLiteDatabase3 = (SQLiteDatabase) this.f8474c;
                if (sQLiteDatabase3 != null && sQLiteDatabase3.isOpen()) {
                    ((SQLiteDatabase) this.f8474c).endTransaction();
                    ((SQLiteDatabase) this.f8474c).close();
                    this.f8474c = null;
                }
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // g3.n
    public void b(a3.b bVar, Bitmap bitmap) throws IOException {
        IOException iOException = ((s3.e) this.f8474c).f8863b;
        if (iOException != null) {
            if (bitmap == null) {
                throw iOException;
            }
            bVar.i(bitmap);
            throw iOException;
        }
    }

    public void c(Context context) {
        if (!r8.a.o0() || r8.a.K0()) {
            return;
        }
        z7.e.k().s(-1, true);
        z7.e eVarK = z7.e.k();
        eVarK.getClass();
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, new z7.b(0));
        sparseArray.put(1, new z7.b(1));
        sparseArray.put(2, new r8.n(1, context));
        eVarK.h(context, -1, sparseArray);
    }

    @Override // wa.e
    public Object collect(f fVar, aa.f fVar2) {
        Object objCollect = ((e) this.f8473b).collect(new c(fVar, (androidx.slidingpanelayout.widget.e) this.f8474c), fVar2);
        return objCollect == ba.a.f2642a ? objCollect : k.f10214a;
    }

    public void d(Context context, int i7) {
        Context context2 = (Context) this.f8473b;
        a0.c.w("downloadPacImagesSilently, domainType=", i7, "QueryVersion");
        try {
            if (Settings.Secure.getInt(context2.getContentResolver(), r8.a.d0()) == 0) {
                if (!r8.a.P0(context)) {
                    if (i7 == 2) {
                        u(0);
                    }
                } else if (!r8.a.E0(context2)) {
                    g0.d("QueryVersion", "---------------oobe stage.");
                    z7.e.k().h(context, i7, null);
                } else {
                    g0.a("QueryVersion", "low battery, cancel silent download.");
                    if (i7 == 2) {
                        u(7);
                    }
                }
            }
        } catch (Settings.SettingNotFoundException unused) {
            g0.b("QueryVersion", "can not find user_setup_completed");
        }
    }

    public Object e(i iVar) {
        HashMap map = (HashMap) this.f8474c;
        d dVar = (d) map.get(iVar);
        if (dVar == null) {
            dVar = new d(iVar);
            map.put(iVar, dVar);
        } else {
            iVar.a();
        }
        d dVar2 = dVar.d;
        dVar2.f27c = dVar.f27c;
        dVar.f27c.d = dVar2;
        d dVar3 = (d) this.f8473b;
        dVar.d = dVar3;
        d dVar4 = dVar3.f27c;
        dVar.f27c = dVar4;
        dVar4.d = dVar;
        dVar.d.f27c = dVar;
        ArrayList arrayList = dVar.f26b;
        int size = arrayList != null ? arrayList.size() : 0;
        if (size > 0) {
            return dVar.f26b.remove(size - 1);
        }
        return null;
    }

    public synchronized ArrayList f() {
        ArrayList arrayList;
        Exception e10;
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabase;
        try {
            arrayList = new ArrayList();
            Cursor cursor = null;
            try {
                try {
                    try {
                        try {
                            SQLiteDatabase readableDatabase = ((a) this.f8473b).getReadableDatabase();
                            this.f8474c = readableDatabase;
                            cursorRawQuery = readableDatabase.rawQuery("select * from statistics", null);
                            while (cursorRawQuery.moveToNext()) {
                                try {
                                    int i7 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("_id"));
                                    String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("logTag"));
                                    String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("eventID"));
                                    String string3 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("map2JsonObject"));
                                    p8.a aVar = new p8.a();
                                    aVar.f8288a = i7;
                                    aVar.f8289b = string;
                                    aVar.f8290c = string2;
                                    aVar.d = string3;
                                    arrayList.add(aVar);
                                } catch (Exception e11) {
                                    e10 = e11;
                                    g0.d("DBUtil", e10.getMessage());
                                    sQLiteDatabase = (SQLiteDatabase) this.f8474c;
                                    if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                                        ((SQLiteDatabase) this.f8474c).close();
                                        this.f8474c = null;
                                    }
                                    if (cursorRawQuery != null) {
                                    }
                                    return arrayList;
                                }
                            }
                            g0.a("DBUtil", "getAllEvent end ,lists.size() = " + arrayList.size());
                            SQLiteDatabase sQLiteDatabase2 = (SQLiteDatabase) this.f8474c;
                            if (sQLiteDatabase2 != null && sQLiteDatabase2.isOpen()) {
                                ((SQLiteDatabase) this.f8474c).close();
                                this.f8474c = null;
                            }
                        } catch (Exception e12) {
                            e10 = e12;
                            cursorRawQuery = null;
                            g0.d("DBUtil", e10.getMessage());
                            sQLiteDatabase = (SQLiteDatabase) this.f8474c;
                            if (sQLiteDatabase != null) {
                                ((SQLiteDatabase) this.f8474c).close();
                                this.f8474c = null;
                            }
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            return arrayList;
                        }
                    } catch (Throwable th) {
                        th = th;
                        SQLiteDatabase sQLiteDatabase3 = (SQLiteDatabase) this.f8474c;
                        if (sQLiteDatabase3 != null && sQLiteDatabase3.isOpen()) {
                            ((SQLiteDatabase) this.f8474c).close();
                            this.f8474c = null;
                        }
                        if (0 != 0) {
                            cursor.close();
                        }
                        throw th;
                    }
                } catch (Exception e13) {
                    e10 = e13;
                }
                cursorRawQuery.close();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return arrayList;
    }

    @Override // g3.n
    public void g() {
        w wVar = (w) this.f8473b;
        synchronized (wVar) {
            wVar.f6047c = wVar.f6045a.length;
        }
    }

    public synchronized List i(String str) {
        List arrayList;
        if (!((ArrayList) this.f8473b).contains(str)) {
            ((ArrayList) this.f8473b).add(str);
        }
        arrayList = (List) ((HashMap) this.f8474c).get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            ((HashMap) this.f8474c).put(str, arrayList);
        }
        return arrayList;
    }

    public synchronized ArrayList j(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) this.f8473b;
        int size = arrayList2.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList2.get(i7);
            i7++;
            List<n3.c> list = (List) ((HashMap) this.f8474c).get((String) obj);
            if (list != null) {
                for (n3.c cVar : list) {
                    if ((cVar.f7230a.isAssignableFrom(cls) && cls2.isAssignableFrom(cVar.f7231b)) && !arrayList.contains(cVar.f7231b)) {
                        arrayList.add(cVar.f7231b);
                    }
                }
            }
        }
        return arrayList;
    }

    public Object k(r1.b bVar) {
        return (com.airbnb.lottie.g0) this.f8474c;
    }

    public Object l(r1.b bVar) {
        return (com.airbnb.lottie.g0) this.f8474c;
    }

    public Object m(float f2, float f10, Object obj, Object obj2, float f11, float f12, float f13) {
        switch (this.f8472a) {
            case 12:
                r1.b bVar = (r1.b) this.f8473b;
                bVar.f8491a = f2;
                bVar.f8492b = f10;
                bVar.f8493c = obj;
                bVar.d = obj2;
                bVar.f8494e = f11;
                bVar.f8495f = f12;
                bVar.f8496g = f13;
                return k(bVar);
            default:
                r1.b bVar2 = (r1.b) this.f8473b;
                bVar2.f8491a = f2;
                bVar2.f8492b = f10;
                bVar2.f8493c = obj;
                bVar2.d = obj2;
                bVar2.f8494e = f11;
                bVar2.f8495f = f12;
                bVar2.f8496g = f13;
                return l(bVar2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:87:0x018c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0194 A[SYNTHETIC] */
    public int o(Response response, boolean z10) {
        Integer numV;
        Context context = (Context) this.f8473b;
        String strString = null;
        try {
            strString = response.body().string();
            JSONObject jSONObject = new JSONObject(strString);
            int iOptInt = jSONObject.optInt(com.heytap.mcssdk.constant.b.f5054x);
            String strOptString = jSONObject.optString("msg", "");
            if (!TextUtils.isEmpty(strOptString)) {
                g0.a("QueryVersion", "the msg is " + strOptString);
            }
            if (iOptInt == -1) {
                g0.a("QueryVersion", "code is -1, no package.");
                HashMap map = r8.a.f8516f;
                f8.b bVar = f8.b.TYPE_COMPANY;
                if (((x) map.get(bVar)).S.contains("pref.query_result_json_data")) {
                    ((x) r8.a.f8516f.get(bVar)).c("pref.query_result_json_data");
                }
                return -1;
            }
            JSONArray jSONArray = jSONObject.getJSONArray("data");
            g0.a("QueryVersion", "data=" + jSONArray.toString());
            Boolean bool = Boolean.FALSE;
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                try {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i7);
                    String strOptString2 = jSONObject2.optString("cotaPackageName");
                    if (!TextUtils.isEmpty(strOptString2) && !strOptString2.equals("null") && !y.g(context).o(jSONObject2.toString())) {
                        bool = Boolean.TRUE;
                        g0.a("QueryVersion", "Illegal data source.");
                        break;
                    }
                } catch (JSONException unused) {
                    g0.a("QueryVersion", "array item is null.");
                }
            }
            if (bool.booleanValue()) {
                return -2;
            }
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                try {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                    g0.a("QueryVersion", jSONObject3.toString());
                    if (jSONObject3.isNull("domainType") && iOptInt == 0) {
                        g0.b("QueryVersion", "domainType is null, ignore it");
                    } else {
                        if (iOptInt == 200) {
                            r8.a.E1(context);
                            return -3;
                        }
                        r rVarG = s.g(jSONObject3);
                        g0.a("QueryVersion", " parse cota info " + rVarG);
                        if (iOptInt == 100) {
                            r(rVarG);
                            return 0;
                        }
                        v vVar = rVarG.I;
                        if (vVar != null) {
                            int i11 = vVar.f8648a;
                            f8.b bVar2 = f8.b.TYPE_PAC;
                            if (i11 != 2) {
                                q(rVarG);
                                r(rVarG);
                                p(rVarG, jSONObject3.toString());
                            } else if (r8.a.i0()) {
                                g0.a("QueryVersion", "already query success, do not process again.");
                            } else {
                                r8.a.x1(context, 1);
                                ((x) r8.a.f8516f.get(bVar2)).e(Integer.valueOf(rVarG.I.f8648a), "pref.query_result_domain_type");
                                ((x) r8.a.f8516f.get(bVar2)).e(Boolean.valueOf(rVarG.A), "pref.query_result_silent_download");
                                if (rVarG.A) {
                                    d(context, rVarG.I.f8648a);
                                } else {
                                    ((x) r8.a.f8516f.get(bVar2)).e(jSONObject3.toString(), "pref.query_result_json_data");
                                    c(context);
                                }
                            }
                            numV = v();
                            if (numV != null) {
                                return numV.intValue();
                            }
                        } else {
                            numV = v();
                            if (numV != null) {
                                return numV.intValue();
                            }
                        }
                    }
                } catch (JSONException unused2) {
                    g0.a("QueryVersion", "array item is null.");
                }
            }
            g0.c("QueryVersion", "QueryResultStr =" + strString);
            return 0;
        } catch (Exception e10) {
            g0.b("QueryVersion", "parseAndSaveUrl Exception:" + e10.getMessage());
            e10.printStackTrace();
            if (z10) {
                r8.a.o1(context, e10.getMessage());
            }
        }
    }

    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object, w9.c] */
    public void p(r rVar, String str) {
        int i7 = rVar.I.f8648a;
        if (i7 == 2) {
            return;
        }
        f8.b.f5722b.getClass();
        f8.b bVarV = w6.e.v(i7);
        x xVar = (x) r8.a.f8516f.get(bVarV);
        boolean zEquals = rVar.d.equals((String) xVar.b("pref.query_result_zip_md5"));
        ArrayMap arrayMap = (ArrayMap) this.f8474c;
        if (zEquals) {
            arrayMap.put(Integer.valueOf(i7), Boolean.FALSE);
        } else {
            arrayMap.put(Integer.valueOf(i7), Boolean.TRUE);
        }
        xVar.e(rVar.d, "pref.query_result_zip_md5");
        xVar.e(Integer.valueOf(rVar.I.f8648a), "pref.query_result_domain_type");
        xVar.e(str, "pref.query_result_json_data");
        t.b().f8645m = bVarV;
        if (i7 == 1) {
            r8.a.y1(true);
            int i10 = rVar.f8617l;
            if (i10 == 1 && rVar.f8615i != 1) {
                h0.k("2");
            } else if (i10 != 1 && rVar.f8615i != 1) {
                h0.k("1");
            }
            String str2 = (String) rVar.I.d.get("orderId");
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            xVar.e(str2, "pref.company_orderId");
            return;
        }
        if (i7 == 0) {
            xVar.e(Integer.valueOf(rVar.f8626u), "pref.query_result_query_cycle");
            xVar.e(Integer.valueOf(rVar.f8627v), "pref.query_result_hint_cycle");
            xVar.e(Long.valueOf(rVar.f8622q), "pref.query_result_query_cycle_offset");
            xVar.e(Integer.valueOf(rVar.f8625t), "pref.query_result_max_cancel_times");
            if (rVar.f8631z) {
                HashMap map = r8.a.f8515e.f8658a;
                Context context = (Context) this.f8473b;
                t.b().f8646n = (h) map.get(String.valueOf(r8.a.G(context)));
                ((e0) e0.f8543h.getValue()).getClass();
                e0.a(context);
            }
        }
    }

    public void q(r rVar) {
        if (rVar.F) {
            Context context = (Context) this.f8473b;
            if ("true".equals(h9.a.a(context.getContentResolver(), "pref.already_notify_client_id"))) {
                return;
            }
            h9.a.c(context.getContentResolver(), "pref.already_notify_client_id", "true");
            ArrayList<String> arrayList = rVar.G;
            ArrayMap arrayMap = h0.f8558a;
            Bundle bundle = new Bundle();
            bundle.putString("action", "updateClientID");
            bundle.putStringArrayList("clientIdList", arrayList);
            try {
                OplusOperatorManager.getInstance().handleCotaCmd(bundle);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            if (Settings.Global.getString(context.getContentResolver(), "rsa_version") != null) {
                com.bumptech.glide.d.r(context, false);
            }
        }
    }

    public void r(r rVar) {
        v vVar;
        if (TextUtils.isEmpty(rVar.D) || (vVar = rVar.I) == null || vVar.f8648a != 0) {
            return;
        }
        h9.a.c(((Context) this.f8473b).getContentResolver(), "pref.client_id", rVar.D);
        if ("".equals(rVar.D)) {
            return;
        }
        HashMap map = rVar.E;
        ArrayList<String> arrayList = rVar.H;
        ArrayMap arrayMap = h0.f8558a;
        Bundle bundle = new Bundle();
        bundle.putString("action", "switchCarrierChannel");
        for (Map.Entry entry : map.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        bundle.putStringArrayList("pipelineKeys", arrayList);
        g0.a("OplusOperatorInterface", "switchCarrierChannel: " + map);
        try {
            OplusOperatorManager.getInstance().handleCotaCmd(bundle);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void s(i iVar, Object obj) {
        HashMap map = (HashMap) this.f8474c;
        d dVar = (d) map.get(iVar);
        if (dVar == null) {
            dVar = new d(iVar);
            dVar.d = dVar;
            d dVar2 = (d) this.f8473b;
            dVar.d = dVar2.d;
            dVar.f27c = dVar2;
            dVar2.d = dVar;
            dVar.d.f27c = dVar;
            map.put(iVar, dVar);
        } else {
            iVar.a();
        }
        if (dVar.f26b == null) {
            dVar.f26b = new ArrayList();
        }
        dVar.f26b.add(obj);
    }

    public Object t() {
        d dVar = (d) this.f8473b;
        d dVar2 = dVar.d;
        while (true) {
            if (dVar2.equals(dVar)) {
                return null;
            }
            ArrayList arrayList = dVar2.f26b;
            int size = arrayList != null ? arrayList.size() : 0;
            Object objRemove = size > 0 ? dVar2.f26b.remove(size - 1) : null;
            if (objRemove != null) {
                return objRemove;
            }
            d dVar3 = dVar2.d;
            dVar3.f27c = dVar2.f27c;
            dVar2.f27c.d = dVar3;
            HashMap map = (HashMap) this.f8474c;
            i iVar = dVar2.f25a;
            map.remove(iVar);
            iVar.a();
            dVar2 = dVar2.d;
        }
    }

    public String toString() {
        switch (this.f8472a) {
            case 1:
                StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
                d dVar = (d) this.f8473b;
                d dVar2 = dVar.f27c;
                boolean z10 = false;
                while (!dVar2.equals(dVar)) {
                    sb.append('{');
                    sb.append(dVar2.f25a);
                    sb.append(':');
                    ArrayList arrayList = dVar2.f26b;
                    sb.append(arrayList != null ? arrayList.size() : 0);
                    sb.append("}, ");
                    dVar2 = dVar2.f27c;
                    z10 = true;
                }
                if (z10) {
                    sb.delete(sb.length() - 2, sb.length());
                }
                sb.append(" )");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void u(int i7) {
        ArrayList arrayListA = z7.e.k().m(2).a((Context) this.f8473b);
        if (arrayListA.isEmpty()) {
            return;
        }
        for (int i10 = 0; i10 < arrayListA.size(); i10++) {
            r8.a.j1((Context) this.f8473b, 0, 0, ((f8.d) arrayListA.get(i10)).f5736f, "", 0L, i7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0144  */
    /* JADX WARN: Code duplicated, block: B:46:0x0158  */
    public Integer v() {
        int i7;
        String[] strArrSplit;
        int length;
        ArrayMap arrayMap = s.f8633b;
        int i10 = 0;
        int i11 = 1;
        boolean z10 = arrayMap.containsKey(0) && arrayMap.containsKey(1);
        for (Integer num : arrayMap.keySet()) {
            if (num.intValue() != 2) {
                int iIntValue = num.intValue();
                f8.b.f5722b.getClass();
                f8.b bVarV = w6.e.v(iIntValue);
                r rVar = (r) arrayMap.get(num);
                boolean zBooleanValue = ((Boolean) ((ArrayMap) this.f8474c).get(num)).booleanValue();
                Context context = (Context) this.f8473b;
                if (zBooleanValue) {
                    if (context != null) {
                        h9.a.b(context.getContentResolver(), "cota_has_skipped_pom", i10);
                    }
                    ((x) r8.a.f8516f.get(bVarV)).e(Integer.valueOf(i10), "pref.cancel_update_times");
                    ((x) r8.a.f8516f.get(bVarV)).e(Integer.valueOf(i10), "pref.prompt_update_times");
                    ((x) r8.a.f8516f.get(bVarV)).e(Integer.valueOf(i11), "pref.cota_has_new_ver");
                    ((x) r8.a.f8516f.get(bVarV)).e(0L, "pref.downloaded_size");
                    z7.e.k().getClass();
                    z7.e.d(context);
                } else {
                    ((x) r8.a.f8516f.get(bVarV)).e(Integer.valueOf(i10), "pref.cota_has_new_ver");
                }
                int iIntValue2 = num.intValue();
                f8.b bVar = f8.b.TYPE_COMPANY;
                if (iIntValue2 == i11 && rVar.f8617l == 0) {
                    ((x) r8.a.f8516f.get(bVar)).e(Boolean.FALSE, "pref.company_force_upgrade");
                }
                String str = rVar.f8624s;
                if (TextUtils.isEmpty(str) || (length = (strArrSplit = str.split("_")).length) <= 5) {
                    if (!zBooleanValue || ((Integer) ((x) r8.a.f8516f.get(bVarV)).a(Integer.valueOf(i10), "pref.cancel_update_times")).intValue() < r8.a.M()) {
                        r8.a.x1(context, 1);
                        if (t.b().d && !t.b().f8636b) {
                            if (r8.a.K0()) {
                                g0.d("QueryVersion", "---------------background flow.");
                                if (r8.a.o0()) {
                                    g0.d("QueryVersion", "---------------3rd img.");
                                    if (Settings.Secure.getInt(context.getContentResolver(), r8.a.d0()) == 0) {
                                        g0.d("QueryVersion", "---------------oobe stage.");
                                        if (r8.a.O(context) == 1) {
                                            g0.d("QueryVersion", "---------------wifi environment, download.");
                                            Intent intent = new Intent(context, (Class<?>) CotaService.class);
                                            intent.setAction("com.oplus.cota.COTA_START_DOWNLOAD");
                                            context.startService(intent);
                                        } else {
                                            g0.d("QueryVersion", "---------------no wifi environment, cancel.");
                                        }
                                    } else {
                                        g0.d("QueryVersion", "---------------after oobe, can not update.");
                                    }
                                } else {
                                    g0.d("QueryVersion", "---------------other img.");
                                    Intent intent2 = new Intent(context, (Class<?>) CotaService.class);
                                    intent2.setAction("com.oplus.cota.COTA_START_DOWNLOAD");
                                    context.startService(intent2);
                                }
                            } else {
                                r8.a.z1(true);
                                if (z10 && num.intValue() == 0) {
                                    g0.a("QueryVersion", "carrir company both exist, carrier return");
                                    t.b().f8645m = bVar;
                                    i10 = 0;
                                    i11 = 1;
                                } else {
                                    g0.d("QueryVersion", "---------------common flow.");
                                    i7 = 1;
                                    if (rVar.f8615i == 1 && h0.e("my_company") == 1) {
                                        r8.a.E1(context);
                                        return -3;
                                    }
                                    if (rVar.f8615i == 1 || "need_rollback".equals(h0.b())) {
                                        g0.d("QueryVersion", "---------------company can rollback.");
                                        h9.a.b(context.getContentResolver(), "cota_has_update", 0);
                                        r8.a.y1(false);
                                        h0.k("3");
                                        return -3;
                                    }
                                    if (r8.a.O0(context) && rVar.f8617l == 1) {
                                        Intent intent3 = new Intent();
                                        intent3.setClass(context, GuideActivity.class);
                                        intent3.putExtra("fromCompany", true);
                                        intent3.setFlags(268468224);
                                        context.startActivity(intent3);
                                    } else if (!t.b().f8638e && !t.b().f8639f) {
                                        Intent intent4 = new Intent(context, (Class<?>) CotaService.class);
                                        intent4.setAction("com.oplus.cota.COTA_SHOW_UPDATE_DIALOG");
                                        context.startService(intent4);
                                    }
                                    i10 = 0;
                                    i11 = i7;
                                }
                            }
                        }
                    } else {
                        g0.d("QueryVersion", "---------------user have abandon to download.");
                    }
                    i10 = 0;
                    i7 = 1;
                    i11 = i7;
                } else {
                    int i12 = length - 2;
                    if ((strArrSplit[i12].equals("P") || strArrSplit[i12].equals("POM")) && r8.a.k0(context)) {
                        g0.d("QueryVersion", "---------------user has skipped to download POM.");
                        i10 = 0;
                        r8.a.x1(context, 0);
                        r8.a.z1(false);
                    } else {
                        i10 = 0;
                        if (zBooleanValue) {
                            r8.a.x1(context, 1);
                            if (t.b().d) {
                            }
                            i10 = 0;
                        } else {
                            r8.a.x1(context, 1);
                            if (t.b().d) {
                            }
                            i10 = 0;
                        }
                    }
                    i7 = 1;
                    i11 = i7;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x02a9 A[Catch: all -> 0x00e7, Exception -> 0x02a6, TryCatch #5 {all -> 0x00e7, blocks: (B:41:0x00c6, B:44:0x00ce, B:47:0x00d9, B:54:0x00fa, B:57:0x013a, B:59:0x014b, B:58:0x0142, B:53:0x00f0, B:60:0x016c, B:64:0x0197, B:66:0x01a7, B:68:0x01b1, B:70:0x01b7, B:73:0x01c2, B:76:0x01d0, B:78:0x01d9, B:80:0x0203, B:83:0x0224, B:85:0x0238, B:87:0x0240, B:89:0x0263, B:90:0x026b, B:92:0x0271, B:94:0x0277, B:96:0x0287, B:98:0x028f, B:100:0x0295, B:102:0x029d, B:105:0x02a9, B:129:0x03b3, B:109:0x02b6, B:111:0x02ee, B:112:0x0329, B:113:0x0342, B:115:0x0364, B:82:0x020d, B:77:0x01d4), top: B:205:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x02ee A[Catch: all -> 0x00e7, Exception -> 0x02a6, LOOP:4: B:110:0x02ec->B:111:0x02ee, LOOP_END, TryCatch #5 {all -> 0x00e7, blocks: (B:41:0x00c6, B:44:0x00ce, B:47:0x00d9, B:54:0x00fa, B:57:0x013a, B:59:0x014b, B:58:0x0142, B:53:0x00f0, B:60:0x016c, B:64:0x0197, B:66:0x01a7, B:68:0x01b1, B:70:0x01b7, B:73:0x01c2, B:76:0x01d0, B:78:0x01d9, B:80:0x0203, B:83:0x0224, B:85:0x0238, B:87:0x0240, B:89:0x0263, B:90:0x026b, B:92:0x0271, B:94:0x0277, B:96:0x0287, B:98:0x028f, B:100:0x0295, B:102:0x029d, B:105:0x02a9, B:129:0x03b3, B:109:0x02b6, B:111:0x02ee, B:112:0x0329, B:113:0x0342, B:115:0x0364, B:82:0x020d, B:77:0x01d4), top: B:205:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0360  */
    /* JADX WARN: Code duplicated, block: B:135:0x0417 A[Catch: Exception -> 0x042d, LOOP:3: B:133:0x0411->B:135:0x0417, LOOP_END, TryCatch #1 {Exception -> 0x042d, blocks: (B:132:0x03d3, B:133:0x0411, B:135:0x0417, B:138:0x042f), top: B:203:0x03d3 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0457 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x045f A[Catch: Exception -> 0x045d, IOException -> 0x0485, TryCatch #18 {IOException -> 0x0485, Exception -> 0x045d, blocks: (B:144:0x0459, B:147:0x045f, B:149:0x046b, B:150:0x0471), top: B:225:0x0459 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x046b A[Catch: Exception -> 0x045d, IOException -> 0x0485, TryCatch #18 {IOException -> 0x0485, Exception -> 0x045d, blocks: (B:144:0x0459, B:147:0x045f, B:149:0x046b, B:150:0x0471), top: B:225:0x0459 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0471 A[Catch: Exception -> 0x045d, IOException -> 0x0485, TRY_LEAVE, TryCatch #18 {IOException -> 0x0485, Exception -> 0x045d, blocks: (B:144:0x0459, B:147:0x045f, B:149:0x046b, B:150:0x0471), top: B:225:0x0459 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x048d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:157:0x048f  */
    /* JADX WARN: Code duplicated, block: B:159:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:161:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:163:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:172:0x04db  */
    /* JADX WARN: Code duplicated, block: B:174:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:176:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:17:0x005f  */
    /* JADX WARN: Code duplicated, block: B:185:0x0532  */
    /* JADX WARN: Code duplicated, block: B:190:0x0552 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:225:0x0459 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ce A[Catch: all -> 0x00e7, Exception -> 0x00eb, TRY_LEAVE, TryCatch #2 {Exception -> 0x00eb, blocks: (B:41:0x00c6, B:44:0x00ce, B:47:0x00d9, B:54:0x00fa, B:57:0x013a, B:59:0x014b, B:58:0x0142, B:53:0x00f0, B:60:0x016c, B:64:0x0197, B:66:0x01a7, B:68:0x01b1, B:70:0x01b7, B:73:0x01c2, B:76:0x01d0, B:78:0x01d9, B:80:0x0203, B:83:0x0224, B:85:0x0238, B:87:0x0240, B:89:0x0263, B:90:0x026b, B:92:0x0271, B:82:0x020d, B:77:0x01d4), top: B:205:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d9 A[Catch: all -> 0x00e7, Exception -> 0x00eb, TRY_ENTER, TryCatch #2 {Exception -> 0x00eb, blocks: (B:41:0x00c6, B:44:0x00ce, B:47:0x00d9, B:54:0x00fa, B:57:0x013a, B:59:0x014b, B:58:0x0142, B:53:0x00f0, B:60:0x016c, B:64:0x0197, B:66:0x01a7, B:68:0x01b1, B:70:0x01b7, B:73:0x01c2, B:76:0x01d0, B:78:0x01d9, B:80:0x0203, B:83:0x0224, B:85:0x0238, B:87:0x0240, B:89:0x0263, B:90:0x026b, B:92:0x0271, B:82:0x020d, B:77:0x01d4), top: B:205:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00f0 A[Catch: all -> 0x00e7, Exception -> 0x00eb, TryCatch #2 {Exception -> 0x00eb, blocks: (B:41:0x00c6, B:44:0x00ce, B:47:0x00d9, B:54:0x00fa, B:57:0x013a, B:59:0x014b, B:58:0x0142, B:53:0x00f0, B:60:0x016c, B:64:0x0197, B:66:0x01a7, B:68:0x01b1, B:70:0x01b7, B:73:0x01c2, B:76:0x01d0, B:78:0x01d9, B:80:0x0203, B:83:0x0224, B:85:0x0238, B:87:0x0240, B:89:0x0263, B:90:0x026b, B:92:0x0271, B:82:0x020d, B:77:0x01d4), top: B:205:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x013a A[Catch: all -> 0x00e7, Exception -> 0x00eb, TRY_ENTER, TryCatch #2 {Exception -> 0x00eb, blocks: (B:41:0x00c6, B:44:0x00ce, B:47:0x00d9, B:54:0x00fa, B:57:0x013a, B:59:0x014b, B:58:0x0142, B:53:0x00f0, B:60:0x016c, B:64:0x0197, B:66:0x01a7, B:68:0x01b1, B:70:0x01b7, B:73:0x01c2, B:76:0x01d0, B:78:0x01d9, B:80:0x0203, B:83:0x0224, B:85:0x0238, B:87:0x0240, B:89:0x0263, B:90:0x026b, B:92:0x0271, B:82:0x020d, B:77:0x01d4), top: B:205:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0142 A[Catch: all -> 0x00e7, Exception -> 0x00eb, TryCatch #2 {Exception -> 0x00eb, blocks: (B:41:0x00c6, B:44:0x00ce, B:47:0x00d9, B:54:0x00fa, B:57:0x013a, B:59:0x014b, B:58:0x0142, B:53:0x00f0, B:60:0x016c, B:64:0x0197, B:66:0x01a7, B:68:0x01b1, B:70:0x01b7, B:73:0x01c2, B:76:0x01d0, B:78:0x01d9, B:80:0x0203, B:83:0x0224, B:85:0x0238, B:87:0x0240, B:89:0x0263, B:90:0x026b, B:92:0x0271, B:82:0x020d, B:77:0x01d4), top: B:205:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0193  */
    /* JADX WARN: Code duplicated, block: B:63:0x0195  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a7 A[Catch: all -> 0x00e7, Exception -> 0x00eb, TryCatch #2 {Exception -> 0x00eb, blocks: (B:41:0x00c6, B:44:0x00ce, B:47:0x00d9, B:54:0x00fa, B:57:0x013a, B:59:0x014b, B:58:0x0142, B:53:0x00f0, B:60:0x016c, B:64:0x0197, B:66:0x01a7, B:68:0x01b1, B:70:0x01b7, B:73:0x01c2, B:76:0x01d0, B:78:0x01d9, B:80:0x0203, B:83:0x0224, B:85:0x0238, B:87:0x0240, B:89:0x0263, B:90:0x026b, B:92:0x0271, B:82:0x020d, B:77:0x01d4), top: B:205:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c2 A[Catch: all -> 0x00e7, Exception -> 0x00eb, TRY_ENTER, TryCatch #2 {Exception -> 0x00eb, blocks: (B:41:0x00c6, B:44:0x00ce, B:47:0x00d9, B:54:0x00fa, B:57:0x013a, B:59:0x014b, B:58:0x0142, B:53:0x00f0, B:60:0x016c, B:64:0x0197, B:66:0x01a7, B:68:0x01b1, B:70:0x01b7, B:73:0x01c2, B:76:0x01d0, B:78:0x01d9, B:80:0x0203, B:83:0x0224, B:85:0x0238, B:87:0x0240, B:89:0x0263, B:90:0x026b, B:92:0x0271, B:82:0x020d, B:77:0x01d4), top: B:205:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d4 A[Catch: all -> 0x00e7, Exception -> 0x00eb, TryCatch #2 {Exception -> 0x00eb, blocks: (B:41:0x00c6, B:44:0x00ce, B:47:0x00d9, B:54:0x00fa, B:57:0x013a, B:59:0x014b, B:58:0x0142, B:53:0x00f0, B:60:0x016c, B:64:0x0197, B:66:0x01a7, B:68:0x01b1, B:70:0x01b7, B:73:0x01c2, B:76:0x01d0, B:78:0x01d9, B:80:0x0203, B:83:0x0224, B:85:0x0238, B:87:0x0240, B:89:0x0263, B:90:0x026b, B:92:0x0271, B:82:0x020d, B:77:0x01d4), top: B:205:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0203 A[Catch: all -> 0x00e7, Exception -> 0x00eb, TryCatch #2 {Exception -> 0x00eb, blocks: (B:41:0x00c6, B:44:0x00ce, B:47:0x00d9, B:54:0x00fa, B:57:0x013a, B:59:0x014b, B:58:0x0142, B:53:0x00f0, B:60:0x016c, B:64:0x0197, B:66:0x01a7, B:68:0x01b1, B:70:0x01b7, B:73:0x01c2, B:76:0x01d0, B:78:0x01d9, B:80:0x0203, B:83:0x0224, B:85:0x0238, B:87:0x0240, B:89:0x0263, B:90:0x026b, B:92:0x0271, B:82:0x020d, B:77:0x01d4), top: B:205:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x020d A[Catch: all -> 0x00e7, Exception -> 0x00eb, TryCatch #2 {Exception -> 0x00eb, blocks: (B:41:0x00c6, B:44:0x00ce, B:47:0x00d9, B:54:0x00fa, B:57:0x013a, B:59:0x014b, B:58:0x0142, B:53:0x00f0, B:60:0x016c, B:64:0x0197, B:66:0x01a7, B:68:0x01b1, B:70:0x01b7, B:73:0x01c2, B:76:0x01d0, B:78:0x01d9, B:80:0x0203, B:83:0x0224, B:85:0x0238, B:87:0x0240, B:89:0x0263, B:90:0x026b, B:92:0x0271, B:82:0x020d, B:77:0x01d4), top: B:205:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0238 A[Catch: all -> 0x00e7, Exception -> 0x00eb, TryCatch #2 {Exception -> 0x00eb, blocks: (B:41:0x00c6, B:44:0x00ce, B:47:0x00d9, B:54:0x00fa, B:57:0x013a, B:59:0x014b, B:58:0x0142, B:53:0x00f0, B:60:0x016c, B:64:0x0197, B:66:0x01a7, B:68:0x01b1, B:70:0x01b7, B:73:0x01c2, B:76:0x01d0, B:78:0x01d9, B:80:0x0203, B:83:0x0224, B:85:0x0238, B:87:0x0240, B:89:0x0263, B:90:0x026b, B:92:0x0271, B:82:0x020d, B:77:0x01d4), top: B:205:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0240 A[Catch: all -> 0x00e7, Exception -> 0x00eb, TRY_LEAVE, TryCatch #2 {Exception -> 0x00eb, blocks: (B:41:0x00c6, B:44:0x00ce, B:47:0x00d9, B:54:0x00fa, B:57:0x013a, B:59:0x014b, B:58:0x0142, B:53:0x00f0, B:60:0x016c, B:64:0x0197, B:66:0x01a7, B:68:0x01b1, B:70:0x01b7, B:73:0x01c2, B:76:0x01d0, B:78:0x01d9, B:80:0x0203, B:83:0x0224, B:85:0x0238, B:87:0x0240, B:89:0x0263, B:90:0x026b, B:92:0x0271, B:82:0x020d, B:77:0x01d4), top: B:205:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0271 A[Catch: all -> 0x00e7, Exception -> 0x00eb, TRY_LEAVE, TryCatch #2 {Exception -> 0x00eb, blocks: (B:41:0x00c6, B:44:0x00ce, B:47:0x00d9, B:54:0x00fa, B:57:0x013a, B:59:0x014b, B:58:0x0142, B:53:0x00f0, B:60:0x016c, B:64:0x0197, B:66:0x01a7, B:68:0x01b1, B:70:0x01b7, B:73:0x01c2, B:76:0x01d0, B:78:0x01d9, B:80:0x0203, B:83:0x0224, B:85:0x0238, B:87:0x0240, B:89:0x0263, B:90:0x026b, B:92:0x0271, B:82:0x020d, B:77:0x01d4), top: B:205:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x028f A[Catch: all -> 0x00e7, Exception -> 0x02a6, TryCatch #5 {all -> 0x00e7, blocks: (B:41:0x00c6, B:44:0x00ce, B:47:0x00d9, B:54:0x00fa, B:57:0x013a, B:59:0x014b, B:58:0x0142, B:53:0x00f0, B:60:0x016c, B:64:0x0197, B:66:0x01a7, B:68:0x01b1, B:70:0x01b7, B:73:0x01c2, B:76:0x01d0, B:78:0x01d9, B:80:0x0203, B:83:0x0224, B:85:0x0238, B:87:0x0240, B:89:0x0263, B:90:0x026b, B:92:0x0271, B:94:0x0277, B:96:0x0287, B:98:0x028f, B:100:0x0295, B:102:0x029d, B:105:0x02a9, B:129:0x03b3, B:109:0x02b6, B:111:0x02ee, B:112:0x0329, B:113:0x0342, B:115:0x0364, B:82:0x020d, B:77:0x01d4), top: B:205:0x00c6 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:159:0x04a7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:82:0x020d, please report this as an issue */
    public int w() throws Throwable {
        Context context;
        String str;
        String str2;
        t tVarB;
        HashMap map;
        Response responseExecute;
        Request requestBuild;
        String str3;
        boolean zContains;
        int iO;
        Context context2;
        int iCode;
        PackageManager packageManager;
        ComponentName componentName;
        int i7;
        OkHttpClient okHttpClientB;
        Request.Builder builder;
        String strA;
        int i10;
        int i11;
        Object objE;
        String str4;
        String strA2;
        JSONArray jSONArray;
        ArrayList arrayListD;
        int size;
        int i12;
        JSONObject jSONObject;
        HashMap map2;
        JSONArray jSONArray2;
        ArrayList arrayList;
        int size2;
        int i13;
        String str5;
        Object objA;
        JSONObject jSONObject2;
        int i14;
        h hVar;
        h hVar2;
        String str6;
        String str7 = "0";
        Context context3 = (Context) this.f8473b;
        String strConcat = r8.a.Z(context3).concat("/cota/v2/checkPackage");
        String str8 = "cotaVersionName";
        String str9 = "1";
        HashMap map3 = r8.a.f8515e.f8658a;
        JSONObject jSONObject3 = new JSONObject();
        JSONArray jSONArray3 = new JSONArray();
        try {
            try {
                jSONObject3.put("mode", "1");
                try {
                    if (h0.a() != null) {
                        try {
                            try {
                                if ("".equals(h0.a())) {
                                    strA = "0";
                                } else {
                                    strA = h0.a();
                                }
                                try {
                                    try {
                                        try {
                                            context = context3;
                                            try {
                                                int iIntValue = ((Integer) ((x) r8.a.f8516f.get(t.b().f8645m)).a(0, "pref.pkg_verity_failed_times")).intValue();
                                                if (r8.a.w0() || iIntValue >= 3 || (!TextUtils.isEmpty((String) ((x) r8.a.f8516f.get(t.b().f8645m)).a("", "pref.pending_verity_version")) && iIntValue == 2)) {
                                                    str2 = strA;
                                                } else {
                                                    try {
                                                        g0.d("QueryUpdateBody", "last download pkg verification failed. notify user to update again");
                                                        str2 = "0";
                                                    } catch (Exception e10) {
                                                        e = e10;
                                                        str2 = "0";
                                                        str7 = str2;
                                                        str = strConcat;
                                                        g0.b("QueryUpdateBody", "buildQueryUpdateBody JSONException." + e.getMessage());
                                                        map = r8.a.f8516f;
                                                        tVarB = t.b();
                                                        ((x) map.get(tVarB.f8645m)).e(str2, "pref.last_cota_ver");
                                                        responseExecute = null;
                                                        MediaType mediaType = MediaType.parse("application/json; charset=utf-8");
                                                        y yVarG = y.g(context);
                                                        String string = jSONObject3.toString();
                                                        yVarG.getClass();
                                                        String strB = y.b(string);
                                                        g0.a("RequestBuilder", "buildQueryUpdateRq encryptbody=" + strB);
                                                        RequestBody requestBodyCreate = RequestBody.create(mediaType, strB);
                                                        builder = new Request.Builder();
                                                        for (Map.Entry entry : j8.a.a(context).entrySet()) {
                                                            builder.addHeader((String) entry.getKey(), (String) entry.getValue());
                                                        }
                                                        requestBuild = builder.url(str).post(requestBodyCreate).build();
                                                        str3 = str7;
                                                        zContains = v1.h.e(context).contains(str3);
                                                        if (requestBuild != null) {
                                                            if (zContains) {
                                                                try {
                                                                    r8.a.n1(context);
                                                                    okHttpClientB = ((CotaApplication) context.getApplicationContext()).b();
                                                                    if (okHttpClientB == null) {
                                                                        g0.b("QueryVersion", "getQueryResult.OkHttpClient is null");
                                                                    } else {
                                                                        responseExecute = okHttpClientB.newCall(requestBuild).execute();
                                                                    }
                                                                } catch (IOException unused) {
                                                                    g0.b("QueryVersion", "getQueryResult IOException");
                                                                } catch (Exception e11) {
                                                                    z2.i.a(e11, new StringBuilder("getQueryResult Exception:"), "QueryVersion");
                                                                }
                                                            } else {
                                                                okHttpClientB = ((CotaApplication) context.getApplicationContext()).b();
                                                                if (okHttpClientB == null) {
                                                                    g0.b("QueryVersion", "getQueryResult.OkHttpClient is null");
                                                                } else {
                                                                    responseExecute = okHttpClientB.newCall(requestBuild).execute();
                                                                }
                                                            }
                                                        }
                                                        iO = -1;
                                                        if (responseExecute == null) {
                                                            if (zContains) {
                                                                r8.a.o1(context, "response == null");
                                                            }
                                                            g0.d("QueryVersion", " response is null");
                                                            Object obj = i0.f8561b;
                                                            r8.a.K().a(-2);
                                                            return -1;
                                                        }
                                                        context2 = context;
                                                        iCode = responseExecute.code();
                                                        g0.d("QueryVersion", " responseCode is " + iCode);
                                                        try {
                                                            if (iCode != 200) {
                                                                if (iCode != 204) {
                                                                    switch (iCode) {
                                                                    }
                                                                    if (i7 != 0) {
                                                                        r8.a.o1(context2, Integer.toString(iCode));
                                                                    }
                                                                    Object obj2 = i0.f8561b;
                                                                    r8.a.K().a(i7);
                                                                    responseExecute.close();
                                                                    return i7;
                                                                }
                                                                i7 = 1;
                                                                if (i7 != 0) {
                                                                    r8.a.o1(context2, Integer.toString(iCode));
                                                                }
                                                                Object obj3 = i0.f8561b;
                                                                r8.a.K().a(i7);
                                                                responseExecute.close();
                                                                return i7;
                                                            }
                                                            iO = o(responseExecute, zContains);
                                                            if (!r8.a.i0()) {
                                                                packageManager = context2.getPackageManager();
                                                                componentName = new ComponentName(context2, (Class<?>) BootReceiver.class);
                                                                if (b0.v(context2.getContentResolver(), "com.oplus.cota.disable_bootreceiver")) {
                                                                    packageManager.setComponentEnabledSetting(componentName, 2, 1);
                                                                    r8.a.g(0, context2, "BootReceiver");
                                                                    h0.k(str3);
                                                                    h9.a.b(context2.getContentResolver(), "cota_has_update", 0);
                                                                }
                                                            }
                                                            if (!t.b().f8640g) {
                                                                h8.b.a(context2.getApplicationContext());
                                                                t.b().f8640g = true;
                                                            }
                                                            r8.a.f8515e.d(Boolean.TRUE, "pref.query_sucess");
                                                            responseExecute.close();
                                                        } catch (Exception e12) {
                                                            z2.i.a(e12, new StringBuilder("getQueryResult response close exception:"), "QueryVersion");
                                                        }
                                                        i7 = iO;
                                                        if (i7 != 0) {
                                                            r8.a.o1(context2, Integer.toString(iCode));
                                                        }
                                                        Object obj4 = i0.f8561b;
                                                        r8.a.K().a(i7);
                                                        return i7;
                                                    }
                                                }
                                                try {
                                                    try {
                                                        jSONObject3.put("cotaVersion", str2);
                                                        i10 = 0;
                                                        while (i10 < 2) {
                                                            jSONObject2 = new JSONObject();
                                                            i14 = i10;
                                                            if (i14 == 0) {
                                                                hVar = (h) map3.get("0");
                                                                jSONObject2.put("cardNum", "0");
                                                            } else {
                                                                hVar = (h) map3.get(str9);
                                                                jSONObject2.put("cardNum", str9);
                                                            }
                                                            hVar2 = hVar;
                                                            String str10 = str9;
                                                            HashMap map4 = map3;
                                                            jSONObject2.put("mcc", r8.a.n(hVar2.f5755a));
                                                            jSONObject2.put("mnc", r8.a.n(hVar2.f5756b));
                                                            jSONObject2.put("spn", hVar2.f5757c);
                                                            jSONObject2.put("gid", hVar2.d);
                                                            jSONObject2.put("gid1", hVar2.d);
                                                            jSONObject2.put("gid2", hVar2.f5758e);
                                                            str6 = hVar2.f5760g;
                                                            if (TextUtils.isEmpty(str6)) {
                                                                jSONObject2.put("imsi", r8.a.n(hVar2.f5759f));
                                                            } else {
                                                                jSONObject2.put("imsi", r8.a.n(str6));
                                                            }
                                                            jSONObject2.put("cdmaImsi", r8.a.n(hVar2.f5760g));
                                                            jSONObject2.put("lteImsi", r8.a.n(hVar2.f5759f));
                                                            jSONArray3.put(jSONObject2);
                                                            i10 = i14 + 1;
                                                            str9 = str10;
                                                            map3 = map4;
                                                        }
                                                        jSONObject3.put("simcardList", jSONArray3);
                                                        jSONObject3.put("mainNetworkCard", "" + r8.a.G(context));
                                                        if (r8.a.O(context) == 1) {
                                                            i11 = 1;
                                                        } else {
                                                            i11 = 0;
                                                        }
                                                        jSONObject3.put("wifiStatus", i11);
                                                        jSONObject3.put("buildType", Build.TYPE);
                                                        if (r8.a.E() != null || "".equals(r8.a.E())) {
                                                            objE = "";
                                                        } else {
                                                            objE = r8.a.E();
                                                        }
                                                        jSONObject3.put("cotaVersionName", objE);
                                                        str4 = "reqCotaType";
                                                        if (r8.a.t()) {
                                                            objA = h9.a.a(context.getContentResolver(), "pref.query_Cota_Type");
                                                            if (objA == null) {
                                                                objA = "diff";
                                                            }
                                                            jSONObject3.put("reqCotaType", objA);
                                                        } else {
                                                            jSONObject3.put("reqCotaType", "full");
                                                        }
                                                        strA2 = h9.a.a(context.getContentResolver(), "pref.client_id");
                                                        g0.b("QueryUpdateBody", "getChannelInfo:" + t2.d.i() + ";channel:" + strA2);
                                                        if (strA2 != null || "".equals(t2.d.i())) {
                                                            g0.a("QueryUpdateBody", "getChannelInfo:" + t2.d.i());
                                                            strA2 = "";
                                                        }
                                                        jSONObject3.put("channel", strA2);
                                                        jSONArray = new JSONArray();
                                                        arrayListD = s.d();
                                                        if (arrayListD.isEmpty()) {
                                                            str7 = "0";
                                                            str = strConcat;
                                                        } else {
                                                            size = arrayListD.size();
                                                            i12 = 0;
                                                            while (i12 < size) {
                                                                Object obj5 = arrayListD.get(i12);
                                                                int i15 = i12 + 1;
                                                                v vVar = (v) obj5;
                                                                ArrayList arrayList2 = arrayListD;
                                                                JSONObject jSONObject4 = new JSONObject();
                                                                int i16 = size;
                                                                jSONObject4.put("domainType", vVar.f8648a);
                                                                jSONObject = new JSONObject();
                                                                map2 = vVar.d;
                                                                for (String str11 : map2.keySet()) {
                                                                    str7 = str7;
                                                                    try {
                                                                        HashMap map5 = map2;
                                                                        str5 = (String) map2.get(str11);
                                                                        str = strConcat;
                                                                        try {
                                                                            if (str11.equals("operators") || TextUtils.isEmpty(str5) || "null".equals(str5)) {
                                                                                jSONObject.put(str11, str5);
                                                                            } else {
                                                                                jSONObject.put(str11, new JSONArray(str5));
                                                                            }
                                                                            strConcat = str;
                                                                            str7 = str7;
                                                                            map2 = map5;
                                                                        } catch (Exception e13) {
                                                                            e = e13;
                                                                            g0.b("QueryUpdateBody", "buildQueryUpdateBody JSONException." + e.getMessage());
                                                                            map = r8.a.f8516f;
                                                                            tVarB = t.b();
                                                                            ((x) map.get(tVarB.f8645m)).e(str2, "pref.last_cota_ver");
                                                                            responseExecute = null;
                                                                            MediaType mediaType2 = MediaType.parse("application/json; charset=utf-8");
                                                                            y yVarG2 = y.g(context);
                                                                            String string2 = jSONObject3.toString();
                                                                            yVarG2.getClass();
                                                                            String strB2 = y.b(string2);
                                                                            g0.a("RequestBuilder", "buildQueryUpdateRq encryptbody=" + strB2);
                                                                            RequestBody requestBodyCreate2 = RequestBody.create(mediaType2, strB2);
                                                                            builder = new Request.Builder();
                                                                            while (r3.hasNext()) {
                                                                                builder.addHeader((String) entry.getKey(), (String) entry.getValue());
                                                                            }
                                                                            requestBuild = builder.url(str).post(requestBodyCreate2).build();
                                                                            str3 = str7;
                                                                            zContains = v1.h.e(context).contains(str3);
                                                                            if (requestBuild != null) {
                                                                                if (zContains) {
                                                                                    r8.a.n1(context);
                                                                                    okHttpClientB = ((CotaApplication) context.getApplicationContext()).b();
                                                                                    if (okHttpClientB == null) {
                                                                                        g0.b("QueryVersion", "getQueryResult.OkHttpClient is null");
                                                                                    } else {
                                                                                        responseExecute = okHttpClientB.newCall(requestBuild).execute();
                                                                                    }
                                                                                } else {
                                                                                    okHttpClientB = ((CotaApplication) context.getApplicationContext()).b();
                                                                                    if (okHttpClientB == null) {
                                                                                        g0.b("QueryVersion", "getQueryResult.OkHttpClient is null");
                                                                                    } else {
                                                                                        responseExecute = okHttpClientB.newCall(requestBuild).execute();
                                                                                    }
                                                                                }
                                                                            }
                                                                            iO = -1;
                                                                            if (responseExecute == null) {
                                                                                if (zContains) {
                                                                                    r8.a.o1(context, "response == null");
                                                                                }
                                                                                g0.d("QueryVersion", " response is null");
                                                                                Object obj6 = i0.f8561b;
                                                                                r8.a.K().a(-2);
                                                                                return -1;
                                                                            }
                                                                            context2 = context;
                                                                            iCode = responseExecute.code();
                                                                            g0.d("QueryVersion", " responseCode is " + iCode);
                                                                            if (iCode != 200) {
                                                                                if (iCode != 204) {
                                                                                    switch (iCode) {
                                                                                    }
                                                                                    if (i7 != 0) {
                                                                                        r8.a.o1(context2, Integer.toString(iCode));
                                                                                    }
                                                                                    Object obj7 = i0.f8561b;
                                                                                    r8.a.K().a(i7);
                                                                                    responseExecute.close();
                                                                                    return i7;
                                                                                }
                                                                                i7 = 1;
                                                                                if (i7 != 0) {
                                                                                    r8.a.o1(context2, Integer.toString(iCode));
                                                                                }
                                                                                Object obj8 = i0.f8561b;
                                                                                r8.a.K().a(i7);
                                                                                responseExecute.close();
                                                                                return i7;
                                                                            }
                                                                            iO = o(responseExecute, zContains);
                                                                            if (!r8.a.i0()) {
                                                                                packageManager = context2.getPackageManager();
                                                                                componentName = new ComponentName(context2, (Class<?>) BootReceiver.class);
                                                                                if (b0.v(context2.getContentResolver(), "com.oplus.cota.disable_bootreceiver")) {
                                                                                    packageManager.setComponentEnabledSetting(componentName, 2, 1);
                                                                                    r8.a.g(0, context2, "BootReceiver");
                                                                                    h0.k(str3);
                                                                                    h9.a.b(context2.getContentResolver(), "cota_has_update", 0);
                                                                                }
                                                                            }
                                                                            if (!t.b().f8640g) {
                                                                                h8.b.a(context2.getApplicationContext());
                                                                                t.b().f8640g = true;
                                                                            }
                                                                            r8.a.f8515e.d(Boolean.TRUE, "pref.query_sucess");
                                                                            i7 = iO;
                                                                            if (i7 != 0) {
                                                                                r8.a.o1(context2, Integer.toString(iCode));
                                                                            }
                                                                            Object obj9 = i0.f8561b;
                                                                            r8.a.K().a(i7);
                                                                            responseExecute.close();
                                                                            return i7;
                                                                        }
                                                                    } catch (Exception e14) {
                                                                        e = e14;
                                                                        str = strConcat;
                                                                        g0.b("QueryUpdateBody", "buildQueryUpdateBody JSONException." + e.getMessage());
                                                                        map = r8.a.f8516f;
                                                                        tVarB = t.b();
                                                                        ((x) map.get(tVarB.f8645m)).e(str2, "pref.last_cota_ver");
                                                                        responseExecute = null;
                                                                        MediaType mediaType3 = MediaType.parse("application/json; charset=utf-8");
                                                                        y yVarG3 = y.g(context);
                                                                        String string3 = jSONObject3.toString();
                                                                        yVarG3.getClass();
                                                                        String strB3 = y.b(string3);
                                                                        g0.a("RequestBuilder", "buildQueryUpdateRq encryptbody=" + strB3);
                                                                        RequestBody requestBodyCreate3 = RequestBody.create(mediaType3, strB3);
                                                                        builder = new Request.Builder();
                                                                        while (r3.hasNext()) {
                                                                            builder.addHeader((String) entry.getKey(), (String) entry.getValue());
                                                                        }
                                                                        requestBuild = builder.url(str).post(requestBodyCreate3).build();
                                                                        str3 = str7;
                                                                        zContains = v1.h.e(context).contains(str3);
                                                                        if (requestBuild != null) {
                                                                            if (zContains) {
                                                                                r8.a.n1(context);
                                                                                okHttpClientB = ((CotaApplication) context.getApplicationContext()).b();
                                                                                if (okHttpClientB == null) {
                                                                                    g0.b("QueryVersion", "getQueryResult.OkHttpClient is null");
                                                                                } else {
                                                                                    responseExecute = okHttpClientB.newCall(requestBuild).execute();
                                                                                }
                                                                            } else {
                                                                                okHttpClientB = ((CotaApplication) context.getApplicationContext()).b();
                                                                                if (okHttpClientB == null) {
                                                                                    g0.b("QueryVersion", "getQueryResult.OkHttpClient is null");
                                                                                } else {
                                                                                    responseExecute = okHttpClientB.newCall(requestBuild).execute();
                                                                                }
                                                                            }
                                                                        }
                                                                        iO = -1;
                                                                        if (responseExecute == null) {
                                                                            if (zContains) {
                                                                                r8.a.o1(context, "response == null");
                                                                            }
                                                                            g0.d("QueryVersion", " response is null");
                                                                            Object obj10 = i0.f8561b;
                                                                            r8.a.K().a(-2);
                                                                            return -1;
                                                                        }
                                                                        context2 = context;
                                                                        iCode = responseExecute.code();
                                                                        g0.d("QueryVersion", " responseCode is " + iCode);
                                                                        if (iCode != 200) {
                                                                            if (iCode != 204) {
                                                                                switch (iCode) {
                                                                                }
                                                                                if (i7 != 0) {
                                                                                    r8.a.o1(context2, Integer.toString(iCode));
                                                                                }
                                                                                Object obj11 = i0.f8561b;
                                                                                r8.a.K().a(i7);
                                                                                responseExecute.close();
                                                                                return i7;
                                                                            }
                                                                            i7 = 1;
                                                                            if (i7 != 0) {
                                                                                r8.a.o1(context2, Integer.toString(iCode));
                                                                            }
                                                                            Object obj12 = i0.f8561b;
                                                                            r8.a.K().a(i7);
                                                                            responseExecute.close();
                                                                            return i7;
                                                                        }
                                                                        iO = o(responseExecute, zContains);
                                                                        if (!r8.a.i0()) {
                                                                            packageManager = context2.getPackageManager();
                                                                            componentName = new ComponentName(context2, (Class<?>) BootReceiver.class);
                                                                            if (b0.v(context2.getContentResolver(), "com.oplus.cota.disable_bootreceiver")) {
                                                                                packageManager.setComponentEnabledSetting(componentName, 2, 1);
                                                                                r8.a.g(0, context2, "BootReceiver");
                                                                                h0.k(str3);
                                                                                h9.a.b(context2.getContentResolver(), "cota_has_update", 0);
                                                                            }
                                                                        }
                                                                        if (!t.b().f8640g) {
                                                                            h8.b.a(context2.getApplicationContext());
                                                                            t.b().f8640g = true;
                                                                        }
                                                                        r8.a.f8515e.d(Boolean.TRUE, "pref.query_sucess");
                                                                        i7 = iO;
                                                                        if (i7 != 0) {
                                                                            r8.a.o1(context2, Integer.toString(iCode));
                                                                        }
                                                                        Object obj13 = i0.f8561b;
                                                                        r8.a.K().a(i7);
                                                                        responseExecute.close();
                                                                        return i7;
                                                                    }
                                                                }
                                                                String str12 = str7;
                                                                String str13 = strConcat;
                                                                jSONObject4.put("channelInfo", jSONObject);
                                                                jSONObject4.put("cotaVersion", vVar.f8652f);
                                                                jSONObject4.put(str8, vVar.f8653g);
                                                                jSONObject4.put(str4, vVar.f8654h);
                                                                jSONObject4.put("androidApi", vVar.f8655i);
                                                                jSONObject4.put("colorosApi", vVar.j);
                                                                jSONArray.put(jSONObject4);
                                                                jSONArray2 = new JSONArray();
                                                                arrayList = vVar.f8657l;
                                                                size2 = arrayList.size();
                                                                i13 = 0;
                                                                while (i13 < size2) {
                                                                    Object obj14 = arrayList.get(i13);
                                                                    i13++;
                                                                    f8.d dVar = (f8.d) obj14;
                                                                    String str14 = str4;
                                                                    JSONObject jSONObject5 = new JSONObject();
                                                                    jSONObject5.put("moduleName", dVar.f5735e);
                                                                    jSONObject5.put("moduleType", dVar.d);
                                                                    jSONObject5.put("moduleVersion", dVar.f5737g);
                                                                    jSONObject5.put("moduleVersionName", dVar.f5738h);
                                                                    jSONArray2.put(jSONObject5);
                                                                    str4 = str14;
                                                                    arrayList = arrayList;
                                                                    str8 = str8;
                                                                }
                                                                jSONObject4.put("moduleList", jSONArray2);
                                                                arrayListD = arrayList2;
                                                                size = i16;
                                                                i12 = i15;
                                                                str4 = str4;
                                                                strConcat = str13;
                                                                str7 = str12;
                                                                str8 = str8;
                                                            }
                                                            str7 = str7;
                                                            str = strConcat;
                                                            g0.a("QueryUpdateBody", "domainInfosArray:" + jSONArray);
                                                            jSONObject3.put("domainInfos", jSONArray);
                                                        }
                                                        jSONObject3.put("ts", "" + System.currentTimeMillis());
                                                        map = r8.a.f8516f;
                                                        tVarB = t.b();
                                                    } catch (Exception e15) {
                                                        e = e15;
                                                        str7 = str7;
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    str7 = str2;
                                                    ((x) r8.a.f8516f.get(t.b().f8645m)).e(str7, "pref.last_cota_ver");
                                                    throw th;
                                                }
                                            } catch (Exception e16) {
                                                e = e16;
                                                str = strConcat;
                                                str2 = strA;
                                                g0.b("QueryUpdateBody", "buildQueryUpdateBody JSONException." + e.getMessage());
                                                map = r8.a.f8516f;
                                                tVarB = t.b();
                                                ((x) map.get(tVarB.f8645m)).e(str2, "pref.last_cota_ver");
                                                responseExecute = null;
                                                MediaType mediaType4 = MediaType.parse("application/json; charset=utf-8");
                                                y yVarG4 = y.g(context);
                                                String string4 = jSONObject3.toString();
                                                yVarG4.getClass();
                                                String strB4 = y.b(string4);
                                                g0.a("RequestBuilder", "buildQueryUpdateRq encryptbody=" + strB4);
                                                RequestBody requestBodyCreate4 = RequestBody.create(mediaType4, strB4);
                                                builder = new Request.Builder();
                                                while (r3.hasNext()) {
                                                    builder.addHeader((String) entry.getKey(), (String) entry.getValue());
                                                }
                                                requestBuild = builder.url(str).post(requestBodyCreate4).build();
                                                str3 = str7;
                                                zContains = v1.h.e(context).contains(str3);
                                                if (requestBuild != null) {
                                                    if (zContains) {
                                                        r8.a.n1(context);
                                                        okHttpClientB = ((CotaApplication) context.getApplicationContext()).b();
                                                        if (okHttpClientB == null) {
                                                            g0.b("QueryVersion", "getQueryResult.OkHttpClient is null");
                                                        } else {
                                                            responseExecute = okHttpClientB.newCall(requestBuild).execute();
                                                        }
                                                    } else {
                                                        okHttpClientB = ((CotaApplication) context.getApplicationContext()).b();
                                                        if (okHttpClientB == null) {
                                                            g0.b("QueryVersion", "getQueryResult.OkHttpClient is null");
                                                        } else {
                                                            responseExecute = okHttpClientB.newCall(requestBuild).execute();
                                                        }
                                                    }
                                                }
                                                iO = -1;
                                                if (responseExecute == null) {
                                                    if (zContains) {
                                                        r8.a.o1(context, "response == null");
                                                    }
                                                    g0.d("QueryVersion", " response is null");
                                                    Object obj15 = i0.f8561b;
                                                    r8.a.K().a(-2);
                                                    return -1;
                                                }
                                                context2 = context;
                                                iCode = responseExecute.code();
                                                g0.d("QueryVersion", " responseCode is " + iCode);
                                                if (iCode != 200) {
                                                    if (iCode != 204) {
                                                        switch (iCode) {
                                                        }
                                                        if (i7 != 0) {
                                                            r8.a.o1(context2, Integer.toString(iCode));
                                                        }
                                                        Object obj16 = i0.f8561b;
                                                        r8.a.K().a(i7);
                                                        responseExecute.close();
                                                        return i7;
                                                    }
                                                    i7 = 1;
                                                    if (i7 != 0) {
                                                        r8.a.o1(context2, Integer.toString(iCode));
                                                    }
                                                    Object obj17 = i0.f8561b;
                                                    r8.a.K().a(i7);
                                                    responseExecute.close();
                                                    return i7;
                                                }
                                                iO = o(responseExecute, zContains);
                                                if (!r8.a.i0()) {
                                                    packageManager = context2.getPackageManager();
                                                    componentName = new ComponentName(context2, (Class<?>) BootReceiver.class);
                                                    if (b0.v(context2.getContentResolver(), "com.oplus.cota.disable_bootreceiver")) {
                                                        packageManager.setComponentEnabledSetting(componentName, 2, 1);
                                                        r8.a.g(0, context2, "BootReceiver");
                                                        h0.k(str3);
                                                        h9.a.b(context2.getContentResolver(), "cota_has_update", 0);
                                                    }
                                                }
                                                if (!t.b().f8640g) {
                                                    h8.b.a(context2.getApplicationContext());
                                                    t.b().f8640g = true;
                                                }
                                                r8.a.f8515e.d(Boolean.TRUE, "pref.query_sucess");
                                                i7 = iO;
                                                if (i7 != 0) {
                                                    r8.a.o1(context2, Integer.toString(iCode));
                                                }
                                                Object obj18 = i0.f8561b;
                                                r8.a.K().a(i7);
                                                responseExecute.close();
                                                return i7;
                                            }
                                        } catch (Exception e17) {
                                            e = e17;
                                            context = context3;
                                        }
                                    } catch (Exception e18) {
                                        e = e18;
                                        context = context3;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    str7 = strA;
                                }
                            } catch (Exception e19) {
                                e = e19;
                                str2 = "0";
                                str7 = str2;
                                context = context3;
                                str = strConcat;
                                g0.b("QueryUpdateBody", "buildQueryUpdateBody JSONException." + e.getMessage());
                                map = r8.a.f8516f;
                                tVarB = t.b();
                                ((x) map.get(tVarB.f8645m)).e(str2, "pref.last_cota_ver");
                                responseExecute = null;
                                MediaType mediaType5 = MediaType.parse("application/json; charset=utf-8");
                                y yVarG5 = y.g(context);
                                String string5 = jSONObject3.toString();
                                yVarG5.getClass();
                                String strB5 = y.b(string5);
                                g0.a("RequestBuilder", "buildQueryUpdateRq encryptbody=" + strB5);
                                RequestBody requestBodyCreate5 = RequestBody.create(mediaType5, strB5);
                                builder = new Request.Builder();
                                while (r3.hasNext()) {
                                    builder.addHeader((String) entry.getKey(), (String) entry.getValue());
                                }
                                requestBuild = builder.url(str).post(requestBodyCreate5).build();
                                str3 = str7;
                                zContains = v1.h.e(context).contains(str3);
                                if (requestBuild != null) {
                                    if (zContains) {
                                        r8.a.n1(context);
                                        okHttpClientB = ((CotaApplication) context.getApplicationContext()).b();
                                        if (okHttpClientB == null) {
                                            g0.b("QueryVersion", "getQueryResult.OkHttpClient is null");
                                        } else {
                                            responseExecute = okHttpClientB.newCall(requestBuild).execute();
                                        }
                                    } else {
                                        okHttpClientB = ((CotaApplication) context.getApplicationContext()).b();
                                        if (okHttpClientB == null) {
                                            g0.b("QueryVersion", "getQueryResult.OkHttpClient is null");
                                        } else {
                                            responseExecute = okHttpClientB.newCall(requestBuild).execute();
                                        }
                                    }
                                }
                                iO = -1;
                                if (responseExecute == null) {
                                    if (zContains) {
                                        r8.a.o1(context, "response == null");
                                    }
                                    g0.d("QueryVersion", " response is null");
                                    Object obj19 = i0.f8561b;
                                    r8.a.K().a(-2);
                                    return -1;
                                }
                                context2 = context;
                                iCode = responseExecute.code();
                                g0.d("QueryVersion", " responseCode is " + iCode);
                                if (iCode != 200) {
                                    if (iCode != 204) {
                                        switch (iCode) {
                                        }
                                        if (i7 != 0) {
                                            r8.a.o1(context2, Integer.toString(iCode));
                                        }
                                        Object obj110 = i0.f8561b;
                                        r8.a.K().a(i7);
                                        responseExecute.close();
                                        return i7;
                                    }
                                    i7 = 1;
                                    if (i7 != 0) {
                                        r8.a.o1(context2, Integer.toString(iCode));
                                    }
                                    Object obj111 = i0.f8561b;
                                    r8.a.K().a(i7);
                                    responseExecute.close();
                                    return i7;
                                }
                                iO = o(responseExecute, zContains);
                                if (!r8.a.i0()) {
                                    packageManager = context2.getPackageManager();
                                    componentName = new ComponentName(context2, (Class<?>) BootReceiver.class);
                                    if (b0.v(context2.getContentResolver(), "com.oplus.cota.disable_bootreceiver")) {
                                        packageManager.setComponentEnabledSetting(componentName, 2, 1);
                                        r8.a.g(0, context2, "BootReceiver");
                                        h0.k(str3);
                                        h9.a.b(context2.getContentResolver(), "cota_has_update", 0);
                                    }
                                }
                                if (!t.b().f8640g) {
                                    h8.b.a(context2.getApplicationContext());
                                    t.b().f8640g = true;
                                }
                                r8.a.f8515e.d(Boolean.TRUE, "pref.query_sucess");
                                i7 = iO;
                                if (i7 != 0) {
                                    r8.a.o1(context2, Integer.toString(iCode));
                                }
                                Object obj112 = i0.f8561b;
                                r8.a.K().a(i7);
                                responseExecute.close();
                                return i7;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            ((x) r8.a.f8516f.get(t.b().f8645m)).e(str7, "pref.last_cota_ver");
                            throw th;
                        }
                    } else {
                        strA = "0";
                        context = context3;
                        int iIntValue2 = ((Integer) ((x) r8.a.f8516f.get(t.b().f8645m)).a(0, "pref.pkg_verity_failed_times")).intValue();
                        if (r8.a.w0()) {
                            str2 = strA;
                            jSONObject3.put("cotaVersion", str2);
                            i10 = 0;
                            while (i10 < 2) {
                                jSONObject2 = new JSONObject();
                                i14 = i10;
                                if (i14 == 0) {
                                    hVar = (h) map3.get("0");
                                    jSONObject2.put("cardNum", "0");
                                } else {
                                    hVar = (h) map3.get(str9);
                                    jSONObject2.put("cardNum", str9);
                                }
                                hVar2 = hVar;
                                String str15 = str9;
                                HashMap map6 = map3;
                                jSONObject2.put("mcc", r8.a.n(hVar2.f5755a));
                                jSONObject2.put("mnc", r8.a.n(hVar2.f5756b));
                                jSONObject2.put("spn", hVar2.f5757c);
                                jSONObject2.put("gid", hVar2.d);
                                jSONObject2.put("gid1", hVar2.d);
                                jSONObject2.put("gid2", hVar2.f5758e);
                                str6 = hVar2.f5760g;
                                if (TextUtils.isEmpty(str6)) {
                                    jSONObject2.put("imsi", r8.a.n(str6));
                                } else {
                                    jSONObject2.put("imsi", r8.a.n(hVar2.f5759f));
                                }
                                jSONObject2.put("cdmaImsi", r8.a.n(hVar2.f5760g));
                                jSONObject2.put("lteImsi", r8.a.n(hVar2.f5759f));
                                jSONArray3.put(jSONObject2);
                                i10 = i14 + 1;
                                str9 = str15;
                                map3 = map6;
                            }
                            jSONObject3.put("simcardList", jSONArray3);
                            jSONObject3.put("mainNetworkCard", "" + r8.a.G(context));
                            if (r8.a.O(context) == 1) {
                                i11 = 1;
                            } else {
                                i11 = 0;
                            }
                            jSONObject3.put("wifiStatus", i11);
                            jSONObject3.put("buildType", Build.TYPE);
                            if (r8.a.E() != null) {
                                objE = "";
                            } else {
                                objE = "";
                            }
                            jSONObject3.put("cotaVersionName", objE);
                            str4 = "reqCotaType";
                            if (r8.a.t()) {
                                objA = h9.a.a(context.getContentResolver(), "pref.query_Cota_Type");
                                if (objA == null) {
                                    objA = "diff";
                                }
                                jSONObject3.put("reqCotaType", objA);
                            } else {
                                jSONObject3.put("reqCotaType", "full");
                            }
                            strA2 = h9.a.a(context.getContentResolver(), "pref.client_id");
                            g0.b("QueryUpdateBody", "getChannelInfo:" + t2.d.i() + ";channel:" + strA2);
                            if (strA2 != null) {
                                g0.a("QueryUpdateBody", "getChannelInfo:" + t2.d.i());
                                strA2 = "";
                            } else {
                                g0.a("QueryUpdateBody", "getChannelInfo:" + t2.d.i());
                                strA2 = "";
                            }
                            jSONObject3.put("channel", strA2);
                            jSONArray = new JSONArray();
                            arrayListD = s.d();
                            if (arrayListD.isEmpty()) {
                                size = arrayListD.size();
                                i12 = 0;
                                while (i12 < size) {
                                    Object obj20 = arrayListD.get(i12);
                                    int i17 = i12 + 1;
                                    v vVar2 = (v) obj20;
                                    ArrayList arrayList3 = arrayListD;
                                    JSONObject jSONObject6 = new JSONObject();
                                    int i18 = size;
                                    jSONObject6.put("domainType", vVar2.f8648a);
                                    jSONObject = new JSONObject();
                                    map2 = vVar2.d;
                                    while (r22.hasNext()) {
                                        str7 = str7;
                                        HashMap map7 = map2;
                                        str5 = (String) map2.get(str11);
                                        str = strConcat;
                                        if (str11.equals("operators")) {
                                            jSONObject.put(str11, str5);
                                        } else {
                                            jSONObject.put(str11, str5);
                                        }
                                        strConcat = str;
                                        str7 = str7;
                                        map2 = map7;
                                    }
                                    String str16 = str7;
                                    String str17 = strConcat;
                                    jSONObject6.put("channelInfo", jSONObject);
                                    jSONObject6.put("cotaVersion", vVar2.f8652f);
                                    jSONObject6.put(str8, vVar2.f8653g);
                                    jSONObject6.put(str4, vVar2.f8654h);
                                    jSONObject6.put("androidApi", vVar2.f8655i);
                                    jSONObject6.put("colorosApi", vVar2.j);
                                    jSONArray.put(jSONObject6);
                                    jSONArray2 = new JSONArray();
                                    arrayList = vVar2.f8657l;
                                    size2 = arrayList.size();
                                    i13 = 0;
                                    while (i13 < size2) {
                                        Object obj113 = arrayList.get(i13);
                                        i13++;
                                        f8.d dVar2 = (f8.d) obj113;
                                        String str18 = str4;
                                        JSONObject jSONObject7 = new JSONObject();
                                        jSONObject7.put("moduleName", dVar2.f5735e);
                                        jSONObject7.put("moduleType", dVar2.d);
                                        jSONObject7.put("moduleVersion", dVar2.f5737g);
                                        jSONObject7.put("moduleVersionName", dVar2.f5738h);
                                        jSONArray2.put(jSONObject7);
                                        str4 = str18;
                                        arrayList = arrayList;
                                        str8 = str8;
                                    }
                                    jSONObject6.put("moduleList", jSONArray2);
                                    arrayListD = arrayList3;
                                    size = i18;
                                    i12 = i17;
                                    str4 = str4;
                                    strConcat = str17;
                                    str7 = str16;
                                    str8 = str8;
                                }
                                str7 = str7;
                                str = strConcat;
                                g0.a("QueryUpdateBody", "domainInfosArray:" + jSONArray);
                                jSONObject3.put("domainInfos", jSONArray);
                            } else {
                                str7 = "0";
                                str = strConcat;
                            }
                            jSONObject3.put("ts", "" + System.currentTimeMillis());
                            map = r8.a.f8516f;
                            tVarB = t.b();
                        } else {
                            str2 = strA;
                            jSONObject3.put("cotaVersion", str2);
                            i10 = 0;
                            while (i10 < 2) {
                                jSONObject2 = new JSONObject();
                                i14 = i10;
                                if (i14 == 0) {
                                    hVar = (h) map3.get("0");
                                    jSONObject2.put("cardNum", "0");
                                } else {
                                    hVar = (h) map3.get(str9);
                                    jSONObject2.put("cardNum", str9);
                                }
                                hVar2 = hVar;
                                String str19 = str9;
                                HashMap map8 = map3;
                                jSONObject2.put("mcc", r8.a.n(hVar2.f5755a));
                                jSONObject2.put("mnc", r8.a.n(hVar2.f5756b));
                                jSONObject2.put("spn", hVar2.f5757c);
                                jSONObject2.put("gid", hVar2.d);
                                jSONObject2.put("gid1", hVar2.d);
                                jSONObject2.put("gid2", hVar2.f5758e);
                                str6 = hVar2.f5760g;
                                if (TextUtils.isEmpty(str6)) {
                                    jSONObject2.put("imsi", r8.a.n(str6));
                                } else {
                                    jSONObject2.put("imsi", r8.a.n(hVar2.f5759f));
                                }
                                jSONObject2.put("cdmaImsi", r8.a.n(hVar2.f5760g));
                                jSONObject2.put("lteImsi", r8.a.n(hVar2.f5759f));
                                jSONArray3.put(jSONObject2);
                                i10 = i14 + 1;
                                str9 = str19;
                                map3 = map8;
                            }
                            jSONObject3.put("simcardList", jSONArray3);
                            jSONObject3.put("mainNetworkCard", "" + r8.a.G(context));
                            if (r8.a.O(context) == 1) {
                                i11 = 1;
                            } else {
                                i11 = 0;
                            }
                            jSONObject3.put("wifiStatus", i11);
                            jSONObject3.put("buildType", Build.TYPE);
                            if (r8.a.E() != null) {
                                objE = "";
                            } else {
                                objE = "";
                            }
                            jSONObject3.put("cotaVersionName", objE);
                            str4 = "reqCotaType";
                            if (r8.a.t()) {
                                objA = h9.a.a(context.getContentResolver(), "pref.query_Cota_Type");
                                if (objA == null) {
                                    objA = "diff";
                                }
                                jSONObject3.put("reqCotaType", objA);
                            } else {
                                jSONObject3.put("reqCotaType", "full");
                            }
                            strA2 = h9.a.a(context.getContentResolver(), "pref.client_id");
                            g0.b("QueryUpdateBody", "getChannelInfo:" + t2.d.i() + ";channel:" + strA2);
                            if (strA2 != null) {
                                g0.a("QueryUpdateBody", "getChannelInfo:" + t2.d.i());
                                strA2 = "";
                            } else {
                                g0.a("QueryUpdateBody", "getChannelInfo:" + t2.d.i());
                                strA2 = "";
                            }
                            jSONObject3.put("channel", strA2);
                            jSONArray = new JSONArray();
                            arrayListD = s.d();
                            if (arrayListD.isEmpty()) {
                                size = arrayListD.size();
                                i12 = 0;
                                while (i12 < size) {
                                    Object obj21 = arrayListD.get(i12);
                                    int i19 = i12 + 1;
                                    v vVar3 = (v) obj21;
                                    ArrayList arrayList4 = arrayListD;
                                    JSONObject jSONObject8 = new JSONObject();
                                    int i110 = size;
                                    jSONObject8.put("domainType", vVar3.f8648a);
                                    jSONObject = new JSONObject();
                                    map2 = vVar3.d;
                                    while (r22.hasNext()) {
                                        str7 = str7;
                                        HashMap map9 = map2;
                                        str5 = (String) map2.get(str11);
                                        str = strConcat;
                                        if (str11.equals("operators")) {
                                            jSONObject.put(str11, str5);
                                        } else {
                                            jSONObject.put(str11, str5);
                                        }
                                        strConcat = str;
                                        str7 = str7;
                                        map2 = map9;
                                    }
                                    String str110 = str7;
                                    String str111 = strConcat;
                                    jSONObject8.put("channelInfo", jSONObject);
                                    jSONObject8.put("cotaVersion", vVar3.f8652f);
                                    jSONObject8.put(str8, vVar3.f8653g);
                                    jSONObject8.put(str4, vVar3.f8654h);
                                    jSONObject8.put("androidApi", vVar3.f8655i);
                                    jSONObject8.put("colorosApi", vVar3.j);
                                    jSONArray.put(jSONObject8);
                                    jSONArray2 = new JSONArray();
                                    arrayList = vVar3.f8657l;
                                    size2 = arrayList.size();
                                    i13 = 0;
                                    while (i13 < size2) {
                                        Object obj114 = arrayList.get(i13);
                                        i13++;
                                        f8.d dVar3 = (f8.d) obj114;
                                        String str112 = str4;
                                        JSONObject jSONObject9 = new JSONObject();
                                        jSONObject9.put("moduleName", dVar3.f5735e);
                                        jSONObject9.put("moduleType", dVar3.d);
                                        jSONObject9.put("moduleVersion", dVar3.f5737g);
                                        jSONObject9.put("moduleVersionName", dVar3.f5738h);
                                        jSONArray2.put(jSONObject9);
                                        str4 = str112;
                                        arrayList = arrayList;
                                        str8 = str8;
                                    }
                                    jSONObject8.put("moduleList", jSONArray2);
                                    arrayListD = arrayList4;
                                    size = i110;
                                    i12 = i19;
                                    str4 = str4;
                                    strConcat = str111;
                                    str7 = str110;
                                    str8 = str8;
                                }
                                str7 = str7;
                                str = strConcat;
                                g0.a("QueryUpdateBody", "domainInfosArray:" + jSONArray);
                                jSONObject3.put("domainInfos", jSONArray);
                            } else {
                                str7 = "0";
                                str = strConcat;
                            }
                            jSONObject3.put("ts", "" + System.currentTimeMillis());
                            map = r8.a.f8516f;
                            tVarB = t.b();
                        }
                    }
                    ((x) map.get(tVarB.f8645m)).e(str2, "pref.last_cota_ver");
                    responseExecute = null;
                    try {
                        MediaType mediaType6 = MediaType.parse("application/json; charset=utf-8");
                        y yVarG6 = y.g(context);
                        String string6 = jSONObject3.toString();
                        yVarG6.getClass();
                        String strB6 = y.b(string6);
                        g0.a("RequestBuilder", "buildQueryUpdateRq encryptbody=" + strB6);
                        RequestBody requestBodyCreate6 = RequestBody.create(mediaType6, strB6);
                        builder = new Request.Builder();
                        while (r3.hasNext()) {
                            builder.addHeader((String) entry.getKey(), (String) entry.getValue());
                        }
                        requestBuild = builder.url(str).post(requestBodyCreate6).build();
                    } catch (Exception e20) {
                        z2.i.a(e20, new StringBuilder("buildQueryUpdateRq "), "RequestBuilder");
                        requestBuild = null;
                    }
                    str3 = str7;
                    zContains = v1.h.e(context).contains(str3);
                    if (requestBuild != null) {
                        if (zContains) {
                            r8.a.n1(context);
                            okHttpClientB = ((CotaApplication) context.getApplicationContext()).b();
                            if (okHttpClientB == null) {
                                g0.b("QueryVersion", "getQueryResult.OkHttpClient is null");
                            } else {
                                responseExecute = okHttpClientB.newCall(requestBuild).execute();
                            }
                        } else {
                            okHttpClientB = ((CotaApplication) context.getApplicationContext()).b();
                            if (okHttpClientB == null) {
                                g0.b("QueryVersion", "getQueryResult.OkHttpClient is null");
                            } else {
                                responseExecute = okHttpClientB.newCall(requestBuild).execute();
                            }
                        }
                    }
                    iO = -1;
                    if (responseExecute == null) {
                        if (zContains) {
                            r8.a.o1(context, "response == null");
                        }
                        g0.d("QueryVersion", " response is null");
                        Object obj115 = i0.f8561b;
                        r8.a.K().a(-2);
                        return -1;
                    }
                    context2 = context;
                    iCode = responseExecute.code();
                    g0.d("QueryVersion", " responseCode is " + iCode);
                    if (iCode != 200) {
                        if (iCode != 204 && iCode != 304 && iCode != 403 && iCode != 404) {
                            switch (iCode) {
                            }
                            if (i7 != 0 && zContains) {
                                r8.a.o1(context2, Integer.toString(iCode));
                            }
                            Object obj116 = i0.f8561b;
                            r8.a.K().a(i7);
                            responseExecute.close();
                            return i7;
                        }
                        i7 = 1;
                        if (i7 != 0) {
                            r8.a.o1(context2, Integer.toString(iCode));
                        }
                        Object obj117 = i0.f8561b;
                        r8.a.K().a(i7);
                        responseExecute.close();
                        return i7;
                    }
                    iO = o(responseExecute, zContains);
                    if (!r8.a.i0()) {
                        packageManager = context2.getPackageManager();
                        componentName = new ComponentName(context2, (Class<?>) BootReceiver.class);
                        if (b0.v(context2.getContentResolver(), "com.oplus.cota.disable_bootreceiver") && packageManager.getComponentEnabledSetting(componentName) != 2 && h0.e("my_company") != 1 && !r8.a.f0()) {
                            packageManager.setComponentEnabledSetting(componentName, 2, 1);
                            r8.a.g(0, context2, "BootReceiver");
                            h0.k(str3);
                            h9.a.b(context2.getContentResolver(), "cota_has_update", 0);
                        }
                    }
                    if (!t.b().f8640g && r8.a.f0()) {
                        h8.b.a(context2.getApplicationContext());
                        t.b().f8640g = true;
                    }
                    r8.a.f8515e.d(Boolean.TRUE, "pref.query_sucess");
                    i7 = iO;
                    if (i7 != 0) {
                        r8.a.o1(context2, Integer.toString(iCode));
                    }
                    Object obj118 = i0.f8561b;
                    r8.a.K().a(i7);
                    responseExecute.close();
                    return i7;
                } catch (Throwable th4) {
                    th = th4;
                    str7 = "0";
                }
            } catch (Exception e21) {
                e = e21;
                str7 = "0";
                context = context3;
                str = strConcat;
                str2 = str7;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public synchronized void x(f8.d dVar) {
        try {
            try {
                this.f8474c = ((a) this.f8473b).getWritableDatabase();
                ContentValues contentValues = new ContentValues();
                contentValues.put("id", dVar.f5733b);
                contentValues.put("moduleType", dVar.d);
                contentValues.put("pkgName", dVar.f5736f);
                contentValues.put("zipDownloadUrl", dVar.f5739i);
                contentValues.put("zipSize", Long.valueOf(dVar.f5741l));
                contentValues.put("imgMd5", dVar.f5744o);
                contentValues.put("zipMd5", dVar.f5743n);
                contentValues.put("iconDownloadUrl", dVar.f5740k);
                contentValues.put("iconSize", Long.valueOf(dVar.f5742m));
                contentValues.put("iconMd5", dVar.f5745p);
                contentValues.put("multiLangAppNames", dVar.f5747r);
                contentValues.put("choose", Boolean.toString(dVar.f5748s));
                ((SQLiteDatabase) this.f8474c).update("module_infos", contentValues, "id=?", new String[]{String.valueOf(dVar.f5733b)});
                g0.a("DBUtil", "update moduleInfo success.");
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) this.f8474c;
                if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                    ((SQLiteDatabase) this.f8474c).close();
                    this.f8474c = null;
                }
            } catch (Exception e10) {
                g0.d("DBUtil", e10.getMessage());
                SQLiteDatabase sQLiteDatabase2 = (SQLiteDatabase) this.f8474c;
                if (sQLiteDatabase2 == null || !sQLiteDatabase2.isOpen()) {
                    return;
                }
                ((SQLiteDatabase) this.f8474c).close();
                this.f8474c = null;
            }
        } catch (Throwable th) {
            SQLiteDatabase sQLiteDatabase3 = (SQLiteDatabase) this.f8474c;
            if (sQLiteDatabase3 != null && sQLiteDatabase3.isOpen()) {
                ((SQLiteDatabase) this.f8474c).close();
                this.f8474c = null;
            }
            throw th;
        }
    }

    public /* synthetic */ b(int i7, boolean z10) {
        this.f8472a = i7;
    }

    public b(int i7) {
        this.f8472a = i7;
        switch (i7) {
            case 4:
                this.f8473b = new b4.d();
                this.f8474c = new b4.d();
                break;
            case 5:
                this.f8473b = new y(5);
                this.f8474c = new Handler(Looper.getMainLooper());
                break;
            case 10:
                this.f8473b = new ArrayList();
                this.f8474c = new HashMap();
                break;
            case 12:
                this.f8473b = new r1.b();
                this.f8474c = null;
                break;
            case 13:
                this.f8473b = new r1.b();
                this.f8474c = null;
                break;
            case 15:
                this.f8473b = new ConcurrentHashMap();
                this.f8474c = new ConcurrentHashMap();
                new ConcurrentHashMap();
                break;
            default:
                this.f8473b = new d(null);
                this.f8474c = new HashMap();
                break;
        }
    }

    public b(com.airbnb.lottie.g0 g0Var, byte b10) {
        this.f8472a = 13;
        this.f8473b = new r1.b();
        this.f8474c = g0Var;
    }

    public b(com.airbnb.lottie.g0 g0Var) {
        this.f8472a = 12;
        this.f8473b = new r1.b();
        this.f8474c = g0Var;
    }

    public b(x1.i iVar) {
        this.f8472a = 8;
        this.f8473b = (Context) iVar.f10276b;
        this.f8474c = (X509Certificate) iVar.f10277c;
        HashMap map = new HashMap();
        map.put("CN", null);
        map.put("O", null);
        map.put("L", null);
        map.put("ST", null);
        map.put("C", null);
        map.put("OU", null);
        HashMap map2 = new HashMap();
        map2.put("CN", null);
        map2.put("O", null);
        map2.put("L", null);
        map2.put("ST", null);
        map2.put("C", null);
        map2.put("OU", null);
    }

    public b(Context context) {
        this.f8472a = 7;
        this.f8474c = new ArrayMap();
        this.f8473b = context;
    }
}

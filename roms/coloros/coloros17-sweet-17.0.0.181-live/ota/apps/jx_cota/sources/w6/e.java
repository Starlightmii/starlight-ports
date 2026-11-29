package w6;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import android.util.TypedValue;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.preference.EditTextPreference;
import androidx.preference.Preference;
import androidx.preference.R$string;
import g3.d0;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.Clob;
import java.sql.Time;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import r8.g0;

/* JADX INFO: loaded from: classes.dex */
public class e implements a3.b, androidx.preference.e, b2.e, b3.a, com.bumptech.glide.manager.i, d0, h1.b, l7.b, y0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static e f10045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static e f10046c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10047a;

    public /* synthetic */ e(int i7) {
        this.f10047a = i7;
    }

    public static void A(Context context) {
        ka.i.e(context, "context");
        if (r8.a.f8517g) {
            return;
        }
        r8.w wVar = new r8.w();
        HashMap map = new HashMap();
        wVar.f8658a = map;
        wVar.f8664h = "";
        e eVar = r8.a.f8514c;
        SharedPreferences sharedPreferencesU = eVar.u(context);
        wVar.f8665i = sharedPreferencesU;
        Map<String, ?> all = sharedPreferencesU.getAll();
        map.put("0", new f8.h());
        map.put("1", new f8.h());
        ka.i.b(all);
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            ka.i.b(key);
            wVar.c(value, key);
        }
        r8.a.f8515e = wVar;
        if (r8.a.f8516f == null) {
            r8.a.f8516f = new HashMap();
        }
        for (f8.b bVar : f8.b.values()) {
            ka.i.e(bVar, com.heytap.mcssdk.constant.b.f5034b);
            r8.x xVar = new r8.x();
            xVar.f8666a = new HashMap();
            xVar.f8667b = new HashMap();
            xVar.f8674k = "";
            xVar.f8675l = "";
            xVar.f8681r = "";
            xVar.f8682s = "";
            xVar.f8686w = "";
            xVar.f8688y = "";
            xVar.f8689z = "";
            xVar.F = new HashMap();
            xVar.I = "";
            xVar.N = 3;
            xVar.O = "";
            xVar.P = "";
            xVar.Q = "";
            SharedPreferences sharedPreferencesZ = eVar.z(context, bVar.f5727a);
            xVar.S = sharedPreferencesZ;
            Map<String, ?> all2 = sharedPreferencesZ.getAll();
            ka.i.b(all2);
            for (Map.Entry<String, ?> entry2 : all2.entrySet()) {
                String key2 = entry2.getKey();
                Object value2 = entry2.getValue();
                ka.i.b(key2);
                xVar.d(value2, key2);
            }
            HashMap map2 = r8.a.f8516f;
            if (map2 == null) {
                ka.i.h("domainPrefValueMap");
                throw null;
            }
            map2.put(bVar, xVar);
        }
        if (context.isDeviceProtectedStorage()) {
            return;
        }
        r8.a.f8517g = true;
        r8.a.H1(context, null);
    }

    public static void C(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2) {
        Map<String, ?> all = sharedPreferences.getAll();
        SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
        ka.i.b(all);
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Integer) {
                editorEdit.putInt(key, ((Number) value).intValue());
            } else if (value instanceof Long) {
                editorEdit.putLong(key, ((Number) value).longValue());
            } else if (value instanceof String) {
                editorEdit.putString(key, (String) value);
            } else if (value instanceof Boolean) {
                editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
            }
        }
        editorEdit.apply();
        sharedPreferences.edit().clear().apply();
    }

    private final void E(Object obj) {
    }

    public static int r(Context context, float f2) {
        ka.i.e(context, "context");
        return (int) Math.rint(TypedValue.applyDimension(1, f2, context.getResources().getDisplayMetrics()));
    }

    public static n1.a s(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return new n1.a(httpURLConnection, 0);
    }

    public static f8.b v(int i7) {
        f8.b bVar = f8.b.TYPE_APP_ICON;
        if (i7 == -1) {
            return bVar;
        }
        f8.b bVar2 = f8.b.TYPE_PAC;
        if (i7 == 2) {
            return bVar2;
        }
        f8.b bVar3 = f8.b.TYPE_CARRIER;
        if (i7 != 0) {
            f8.b bVar4 = f8.b.TYPE_COMPANY;
            if (i7 == 1) {
                return bVar4;
            }
        }
        return bVar3;
    }

    public static int x(Context context) {
        ka.i.e(context, "context");
        if (b4.x.f2617b == 0) {
            b4.x.f2617b = r(context, 68.0f) * r(context, 328.0f);
        }
        return b4.x.f2617b;
    }

    public static int y(Context context) {
        ka.i.e(context, "context");
        if (b4.x.f2616a == 0) {
            b4.x.f2616a = r(context, 56.0f) * r(context, 56.0f);
        }
        return b4.x.f2616a;
    }

    public void B(Context context) {
        Context contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
        ka.i.d(contextCreateDeviceProtectedStorageContext, "createDeviceProtectedStorageContext(...)");
        SharedPreferences sharedPreferencesZ = z(contextCreateDeviceProtectedStorageContext, 0);
        SharedPreferences sharedPreferencesZ2 = z(context, 0);
        SharedPreferences sharedPreferencesU = u(context);
        g0.a("DomainTypePrefUtil", "trying to move DeviceProtectedStorageData");
        if (sharedPreferencesU.contains("pref.is_already_copy")) {
            C(sharedPreferencesZ, sharedPreferencesU);
            return;
        }
        C(sharedPreferencesZ, sharedPreferencesZ2);
        Map<String, ?> all = sharedPreferencesZ2.getAll();
        SharedPreferences.Editor editorEdit = sharedPreferencesU.edit();
        ka.i.b(all);
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Integer) {
                editorEdit.putInt(key, ((Number) value).intValue());
            } else if (value instanceof Long) {
                editorEdit.putLong(key, ((Number) value).longValue());
            } else if (value instanceof String) {
                editorEdit.putString(key, (String) value);
            } else if (value instanceof Boolean) {
                editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
            }
        }
        editorEdit.putBoolean("pref.is_already_copy", true);
        editorEdit.apply();
    }

    public void D(Context context) {
        ka.i.e(context, "context");
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("oplus_cota", 0);
        g0.a("DomainTypePrefUtil", "trying to move sharedPref: oplus_cota");
        Context applicationContext = context.getApplicationContext();
        ka.i.d(applicationContext, "getApplicationContext(...)");
        SharedPreferences sharedPreferencesZ = z(applicationContext, 0);
        ka.i.b(sharedPreferences);
        C(sharedPreferences, sharedPreferencesZ);
        g0.a("DomainTypePrefUtil", "trying to move sharedPref: com.oplus.cota_preferences");
        SharedPreferences sharedPreferences2 = context.getApplicationContext().getSharedPreferences("com.oplus.cota_preferences", 0);
        Context applicationContext2 = context.getApplicationContext();
        ka.i.d(applicationContext2, "getApplicationContext(...)");
        SharedPreferences sharedPreferencesZ2 = z(applicationContext2, 0);
        ka.i.b(sharedPreferences2);
        C(sharedPreferences2, sharedPreferencesZ2);
    }

    @Override // h1.b, l7.b
    public float a() {
        switch (this.f10047a) {
        }
        return 1.0f;
    }

    @Override // b2.e
    public Object apply(Object obj) {
        long jLongValue;
        switch (this.f10047a) {
            case 4:
                return Boolean.valueOf(Clob.class.isAssignableFrom((Class) obj));
            default:
                if (obj == null) {
                    return null;
                }
                if (obj instanceof Time) {
                    return (Time) obj;
                }
                if (obj instanceof Date) {
                    return new Time(((Date) obj).getTime());
                }
                if (obj instanceof Calendar) {
                    return new Time(((Calendar) obj).getTimeInMillis());
                }
                if (obj instanceof BigDecimal) {
                    jLongValue = b2.q.a0((BigDecimal) obj);
                } else {
                    jLongValue = obj instanceof Number ? ((Number) obj).longValue() : 0L;
                }
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.length() == 0 || "null".equalsIgnoreCase(str)) {
                        return null;
                    }
                    if (b2.q.U(str)) {
                        jLongValue = Long.parseLong(str);
                    } else {
                        if (str.length() == 8 && str.charAt(2) == ':' && str.charAt(5) == ':') {
                            return Time.valueOf(str);
                        }
                        v1.g gVar = new v1.g(str);
                        if (!gVar.B0(false)) {
                            throw new s1.d("can not cast to Timestamp, value : ".concat(str));
                        }
                        jLongValue = gVar.j.getTime().getTime();
                    }
                }
                if (jLongValue > 0) {
                    return new Time(jLongValue);
                }
                throw new s1.d(okio.a.g(obj, "can not cast to Date, value : "));
        }
    }

    @Override // h1.b, l7.b
    public boolean b(float f2) {
        switch (this.f10047a) {
            case 17:
                throw new IllegalStateException("not implemented");
            default:
                throw new IllegalStateException("not implemented");
        }
    }

    @Override // h1.b, l7.b
    public float c() {
        switch (this.f10047a) {
        }
        return 0.0f;
    }

    @Override // l7.b
    /* JADX INFO: renamed from: d */
    public v7.a mo1d() {
        throw new IllegalStateException("not implemented");
    }

    @Override // h1.b, l7.b
    public boolean e(float f2) {
        switch (this.f10047a) {
        }
        return false;
    }

    @Override // androidx.lifecycle.y0
    public v0 f(Class cls) {
        return new x0.b();
    }

    @Override // a3.b
    public Bitmap g(int i7, int i10, Bitmap.Config config) {
        return Bitmap.createBitmap(i7, i10, config);
    }

    @Override // a3.b
    public Bitmap h(int i7, int i10, Bitmap.Config config) {
        return Bitmap.createBitmap(i7, i10, config);
    }

    @Override // a3.b
    public void i(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // h1.b, l7.b
    public boolean isEmpty() {
        switch (this.f10047a) {
        }
        return true;
    }

    @Override // b3.a
    public File j(x2.f fVar) {
        return null;
    }

    @Override // androidx.preference.e
    public CharSequence k(Preference preference) {
        EditTextPreference editTextPreference = (EditTextPreference) preference;
        editTextPreference.getClass();
        if (!TextUtils.isEmpty(null)) {
            return null;
        }
        return editTextPreference.f1771a.getString(R$string.not_set);
    }

    @Override // a3.b
    public void l(int i7) {
    }

    @Override // g3.d0
    public void m(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }

    @Override // b3.a
    public void n(x2.f fVar, t8.a aVar) {
    }

    @Override // a3.b
    public void p() {
    }

    @Override // g3.d0
    public void q(MediaExtractor mediaExtractor, Object obj) throws IOException {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }

    public boolean t() {
        return this instanceof f;
    }

    public synchronized SharedPreferences u(Context context) {
        SharedPreferences sharedPreferences;
        try {
            ka.i.e(context, "context");
            if (context.isDeviceProtectedStorage()) {
                sharedPreferences = context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
                ka.i.b(sharedPreferences);
            } else {
                if (r8.a.d) {
                    r8.a.d = false;
                    D(context);
                    B(context);
                }
                sharedPreferences = context.getSharedPreferences("com.oplus.cota_common", 0);
                ka.i.b(sharedPreferences);
            }
        } catch (Throwable th) {
            throw th;
        }
        return sharedPreferences;
    }

    public void w(float f2, float f10, float f11, w wVar) {
        wVar.d(f2, 0.0f);
    }

    public synchronized SharedPreferences z(Context context, int i7) {
        SharedPreferences sharedPreferences;
        try {
            ka.i.e(context, "context");
            if (context.isDeviceProtectedStorage()) {
                sharedPreferences = context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
                ka.i.b(sharedPreferences);
            } else {
                if (r8.a.d) {
                    r8.a.d = false;
                    D(context);
                    B(context);
                }
                sharedPreferences = context.getSharedPreferences("com.oplus.cota_domainType_" + i7, 0);
                ka.i.b(sharedPreferences);
            }
        } catch (Throwable th) {
            throw th;
        }
        return sharedPreferences;
    }

    @Override // h1.b
    public r1.a d() {
        throw new IllegalStateException("not implemented");
    }
}

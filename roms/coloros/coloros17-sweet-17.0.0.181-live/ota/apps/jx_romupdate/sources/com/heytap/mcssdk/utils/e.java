package com.heytap.mcssdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.heytap.mcssdk.PushService;

/* JADX INFO: loaded from: classes.dex */
public class e {
    private static final String a = "shared_msg_sdk";
    private static final String b = "hasDefaultChannelCreated";
    private static final String c = "lastUpLoadInfoSDKVersionName";
    private static final String d = "lastUploadInfoUniqueID";
    private static final String e = "decryptTag";
    private Context f;
    private SharedPreferences g;
    private Object h;

    public static class a {
        static e a = new e();

        private a() {
        }
    }

    private e() {
        this.h = new Object();
        Context context = PushService.getInstance().getContext();
        if (context != null) {
            this.f = a(context);
        }
        Context context2 = this.f;
        if (context2 != null) {
            this.g = context2.getSharedPreferences(a, 0);
        }
    }

    private Context a(Context context) {
        boolean zA = com.heytap.mcssdk.utils.a.a();
        d.b("fbeVersion is " + zA);
        return zA ? context.createDeviceProtectedStorageContext() : context.getApplicationContext();
    }

    public static e f() {
        return a.a;
    }

    private SharedPreferences g() {
        SharedPreferences sharedPreferences;
        Context context;
        SharedPreferences sharedPreferences2 = this.g;
        if (sharedPreferences2 != null) {
            return sharedPreferences2;
        }
        synchronized (this.h) {
            sharedPreferences = this.g;
            if (sharedPreferences == null && (context = this.f) != null) {
                sharedPreferences = context.getSharedPreferences(a, 0);
                this.g = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public void b() {
        SharedPreferences sharedPreferencesG = g();
        if (sharedPreferencesG != null) {
            sharedPreferencesG.edit().putString(c, "3.0.0").commit();
        }
    }

    public String c() {
        SharedPreferences sharedPreferencesG = g();
        return sharedPreferencesG != null ? sharedPreferencesG.getString(d, "") : "";
    }

    public long d(String str) {
        SharedPreferences sharedPreferencesG = g();
        return sharedPreferencesG != null ? sharedPreferencesG.getLong(str, com.heytap.mcssdk.constant.a.b.longValue()) : com.heytap.mcssdk.constant.a.b.longValue();
    }

    public String e() {
        SharedPreferences sharedPreferencesG = g();
        return sharedPreferencesG != null ? sharedPreferencesG.getString(e, "DES") : "DES";
    }

    public int c(String str) {
        SharedPreferences sharedPreferencesG = g();
        if (sharedPreferencesG != null) {
            return sharedPreferencesG.getInt(str, 0);
        }
        return 0;
    }

    public void b(String str) {
        SharedPreferences sharedPreferencesG = g();
        if (sharedPreferencesG != null) {
            sharedPreferencesG.edit().putString(e, str).commit();
        }
    }

    public void b(String str, int i) {
        SharedPreferences sharedPreferencesG = g();
        if (sharedPreferencesG != null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesG.edit();
            editorEdit.putInt(str, i);
            editorEdit.apply();
        }
    }

    public void b(String str, long j) {
        SharedPreferences sharedPreferencesG = g();
        if (sharedPreferencesG != null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesG.edit();
            editorEdit.putLong(str, j);
            editorEdit.apply();
        }
    }

    public String d() {
        SharedPreferences sharedPreferencesG = g();
        return sharedPreferencesG != null ? sharedPreferencesG.getString(c, "") : "";
    }

    public long a(String str, long j) {
        SharedPreferences sharedPreferencesG = g();
        return sharedPreferencesG != null ? sharedPreferencesG.getLong(str, j) : j;
    }

    public int a(String str, int i) {
        SharedPreferences sharedPreferencesG = g();
        return sharedPreferencesG != null ? sharedPreferencesG.getInt(str, i) : i;
    }

    public void a(String str) {
        SharedPreferences sharedPreferencesG = g();
        if (sharedPreferencesG != null) {
            sharedPreferencesG.edit().putString(d, str).commit();
        }
    }

    public void a(boolean z) {
        SharedPreferences sharedPreferencesG = g();
        if (sharedPreferencesG != null) {
            sharedPreferencesG.edit().putBoolean(b, z).commit();
        }
    }

    public boolean a() {
        SharedPreferences sharedPreferencesG = g();
        if (sharedPreferencesG != null) {
            return sharedPreferencesG.getBoolean(b, false);
        }
        return false;
    }
}

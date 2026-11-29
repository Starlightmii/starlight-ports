package com.heytap.mcssdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.heytap.mcssdk.PushService;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5098a = "shared_msg_sdk";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f5099b = "hasDefaultChannelCreated";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f5100c = "decryptTag";
    private Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SharedPreferences f5101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Object f5102f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static e f5103a = new e();

        private a() {
        }
    }

    private e() {
        this.f5102f = new Object();
        Context context = PushService.getInstance().getContext();
        if (context != null) {
            this.d = a(context);
        }
        Context context2 = this.d;
        if (context2 != null) {
            this.f5101e = context2.getSharedPreferences(f5098a, 0);
        }
    }

    private Context a(Context context) {
        boolean zA = com.heytap.mcssdk.utils.a.a();
        d.b("fbeVersion is " + zA);
        return zA ? context.createDeviceProtectedStorageContext() : context.getApplicationContext();
    }

    public static e c() {
        return a.f5103a;
    }

    private SharedPreferences d() {
        SharedPreferences sharedPreferences;
        Context context;
        SharedPreferences sharedPreferences2 = this.f5101e;
        if (sharedPreferences2 != null) {
            return sharedPreferences2;
        }
        synchronized (this.f5102f) {
            sharedPreferences = this.f5101e;
            if (sharedPreferences == null && (context = this.d) != null) {
                sharedPreferences = context.getSharedPreferences(f5098a, 0);
                this.f5101e = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public String b() {
        SharedPreferences sharedPreferencesD = d();
        return sharedPreferencesD != null ? sharedPreferencesD.getString(f5100c, "DES") : "DES";
    }

    public void a(String str) {
        SharedPreferences sharedPreferencesD = d();
        if (sharedPreferencesD != null) {
            sharedPreferencesD.edit().putString(f5100c, str).commit();
        }
    }

    public void a(boolean z10) {
        SharedPreferences sharedPreferencesD = d();
        if (sharedPreferencesD != null) {
            sharedPreferencesD.edit().putBoolean(f5099b, z10).commit();
        }
    }

    public boolean a() {
        SharedPreferences sharedPreferencesD = d();
        if (sharedPreferencesD != null) {
            return sharedPreferencesD.getBoolean(f5099b, false);
        }
        return false;
    }
}

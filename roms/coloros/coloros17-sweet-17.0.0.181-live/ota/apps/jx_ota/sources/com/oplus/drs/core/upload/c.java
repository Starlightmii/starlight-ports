package com.oplus.drs.core.upload;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static volatile c d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w8.b f7549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k9.a f7550b;
    public volatile boolean c;

    static {
        new HashSet(Arrays.asList("com.android.launcher", "com.android.settings", "com.android.contacts", "com.oplus.logkit", "com.android.phone", "com.oplus.trafficmonitor", "com.oplus.screenshot", "com.oplus.upgradeguide"));
    }

    public c(Context context) {
        Context applicationContext = q8.a.f12648b;
        if (applicationContext == null) {
            applicationContext = context != null ? context.getApplicationContext() : null;
        }
        this.f7549a = w8.b.a(applicationContext, "drs_app_storage");
        this.f7550b = new k9.a(12);
    }

    public final boolean a() {
        boolean z10;
        if (!this.c) {
            SharedPreferences sharedPreferences = this.f7549a.f13530a.f13531a;
            if (sharedPreferences == null) {
                z10 = false;
            } else {
                try {
                    z10 = sharedPreferences.getBoolean("sales_restriction_released", false);
                } catch (Throwable unused) {
                    z10 = false;
                }
            }
            if (!z10) {
                long jD = d();
                boolean z11 = jD < 900000;
                if (z11) {
                    v8.d.j("NewDeviceSalesGuard", "inNoBreakWindow=TRUE, remainMs=" + (900000 - jD));
                }
                return z11;
            }
        }
        this.c = true;
        return false;
    }

    public final boolean b(boolean z10, boolean z11) {
        boolean z12;
        if (!z10 || this.c) {
            return true;
        }
        SharedPreferences sharedPreferences = this.f7549a.f13530a.f13531a;
        if (sharedPreferences == null) {
            z12 = false;
        } else {
            try {
                z12 = sharedPreferences.getBoolean("sales_restriction_released", false);
            } catch (Throwable unused) {
                z12 = false;
            }
        }
        if (z12) {
            this.c = true;
            return true;
        }
        long jD = d();
        long jD2 = d();
        try {
            long jB = this.f7549a.b("sales_last_seen_elapsed", -1L);
            this.f7549a.e("sales_last_seen_elapsed", jD2);
            if (jB >= 0 && jD2 < jB) {
                v8.d.k("NewDeviceSalesGuard", "elapsedRealtime rollback detected, lastSeen=" + jB + ", nowElapsed=" + jD2 + ", markReleased(REBOOT)");
                c("REBOOT");
                this.c = true;
            }
        } catch (Throwable unused2) {
        }
        if (jD < 900000) {
            return false;
        }
        if (z11) {
            v8.d.j("NewDeviceSalesGuard", "NewDeviceGuard RELEASED by WLAN");
            c("WLAN");
            this.c = true;
            return true;
        }
        if (jD > 86400000) {
            v8.d.j("NewDeviceSalesGuard", "NewDeviceGuard RELEASED by OVER_24H");
            c("OVER_24H");
            this.c = true;
            return true;
        }
        v8.d.j("NewDeviceSalesGuard", "NewDeviceGuard blocked: firstDayWindow, elapsedMs=" + jD + ", isWifi=" + z11);
        return false;
    }

    public final void c(String str) {
        w8.b bVar = this.f7549a;
        try {
            SharedPreferences sharedPreferences = bVar.f13530a.f13531a;
            if (sharedPreferences != null) {
                try {
                    sharedPreferences.edit().putBoolean("sales_restriction_released", true).apply();
                } catch (Throwable unused) {
                }
            }
            bVar.f("sales_release_reason", str);
            StringBuilder sb2 = new StringBuilder("markReleased: reason=");
            sb2.append(str);
            sb2.append(", nowElapsedMs=");
            sb2.append(d());
            sb2.append(", lastSeenElapsedMs=");
            long jB = -1;
            try {
                jB = bVar.b("sales_last_seen_elapsed", -1L);
            } catch (Throwable unused2) {
            }
            sb2.append(jB);
            v8.d.j("NewDeviceSalesGuard", sb2.toString());
        } catch (Throwable unused3) {
        }
    }

    public final long d() {
        try {
            this.f7550b.getClass();
            return SystemClock.elapsedRealtime();
        } catch (Throwable unused) {
            return SystemClock.elapsedRealtime();
        }
    }
}

package com.oplus.drs.core.upload.gate;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import com.oplus.drs.base.ChannelMode;
import com.oplus.drs.rom.sdk.comm.DrsSdkCore;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.oplus.drs.core.upload.c f7570b;
    public volatile boolean c = false;
    public volatile int d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile int f7571e = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f7572f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b9.d f7573g = new b9.d(this, new Handler(Looper.getMainLooper()), 2);

    public a(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f7569a = applicationContext;
        if (com.oplus.drs.core.upload.c.d == null) {
            synchronized (com.oplus.drs.core.upload.c.class) {
                try {
                    if (com.oplus.drs.core.upload.c.d == null) {
                        com.oplus.drs.core.upload.c.d = new com.oplus.drs.core.upload.c(applicationContext);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f7570b = com.oplus.drs.core.upload.c.d;
    }

    public static boolean d() {
        try {
            Object objInvoke = DrsSdkCore.class.getMethod("isEnableNetRequest", null).invoke(null, null);
            if (objInvoke instanceof Boolean) {
                return ((Boolean) objInvoke).booleanValue();
            }
            return false;
        } catch (Throwable th) {
            v8.d.k("BusinessRuleGate", "isStandaloneNetRequestEnabled: reflection failed: " + th.getMessage());
            return false;
        }
    }

    public final h a() {
        boolean zD;
        ChannelMode channelMode = q8.a.c;
        ChannelMode channelMode2 = ChannelMode.STANDALONE;
        h hVar = h.d;
        if (channelMode == channelMode2) {
            return !d() ? h.a("BusinessRule", "enableNetRequest=false") : hVar;
        }
        com.oplus.drs.core.upload.c cVar = this.f7570b;
        if (cVar.a()) {
            return h.a("BusinessRule", "newDeviceProtection(noBreakWindow=900000ms)");
        }
        boolean zF = v8.i.f();
        try {
            zD = v8.k.d();
        } catch (Throwable unused) {
            zD = false;
        }
        if (cVar.b(zD, zF)) {
            return hVar;
        }
        return h.a("BusinessRule", "firstDayMobileDataRestriction(isWifi=" + zF + ")");
    }

    public final void b() {
        if (this.c) {
            return;
        }
        synchronized (this.f7572f) {
            try {
                if (this.c) {
                    return;
                }
                this.c = true;
                try {
                    ContentResolver contentResolver = this.f7569a.getContentResolver();
                    contentResolver.registerContentObserver(Settings.System.getUriFor("oplus_customize_cta_user_experience"), false, this.f7573g);
                    contentResolver.registerContentObserver(Settings.System.getUriFor("oplus_customize_cta_update_service"), false, this.f7573g);
                } catch (Throwable th) {
                    v8.d.k("BusinessRuleGate", "ensureSettingsObserver register failed: " + th);
                }
                f();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    public final boolean c() {
        boolean zD;
        boolean z10;
        b();
        int iE = this.d;
        if (iE == Integer.MIN_VALUE) {
            iE = e(-1, "oplus_customize_cta_user_experience");
            this.d = iE;
        }
        if (iE != 1) {
            return false;
        }
        try {
            zD = v8.k.d();
        } catch (Throwable unused) {
            zD = false;
        }
        if (zD) {
            b();
            int iE2 = this.f7571e;
            if (iE2 == Integer.MIN_VALUE) {
                iE2 = e(0, "oplus_customize_cta_update_service");
                this.f7571e = iE2;
            }
            if (iE2 == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = true;
        }
        return z10;
    }

    public final int e(int i9, String str) {
        try {
            return Settings.System.getInt(this.f7569a.getContentResolver(), str, i9);
        } catch (Throwable unused) {
            return i9;
        }
    }

    public final void f() {
        try {
            this.d = e(-1, "oplus_customize_cta_user_experience");
        } catch (Throwable unused) {
        }
        try {
            this.f7571e = e(0, "oplus_customize_cta_update_service");
        } catch (Throwable unused2) {
        }
    }
}

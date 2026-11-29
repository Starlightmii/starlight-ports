package t8;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import com.oplus.drs.base.ChannelMode;
import dd.c;
import java.util.concurrent.atomic.AtomicBoolean;
import r8.e;
import v8.d;
import x3.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static volatile b c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f13150a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile String f13151b = "none";
    public static final AtomicBoolean d = new AtomicBoolean(false);

    public static boolean a() {
        if (q8.a.c != ChannelMode.DRS) {
            return true;
        }
        return f13150a.get();
    }

    public static boolean b(Context context) {
        if (context == null) {
            context = q8.a.f12647a;
        }
        if (context == null) {
            return false;
        }
        try {
            return Settings.System.getInt(context.getContentResolver(), "oplus_customize_cta_user_experience", -1) == 1;
        } catch (Throwable th) {
            d.k("DrsNetPermissionGate", "read UE setting failed: " + th.getMessage());
            return false;
        }
    }

    public static void c(Context context) {
        if (q8.a.c != ChannelMode.DRS) {
            return;
        }
        AtomicBoolean atomicBoolean = d;
        if (atomicBoolean.compareAndSet(false, true)) {
            Context applicationContext = context != null ? context.getApplicationContext() : q8.a.f12647a;
            if (applicationContext == null) {
                atomicBoolean.set(false);
                d.k("DrsNetPermissionGate", "registerUeObserverIfNeeded skipped: context null");
                return;
            }
            try {
                applicationContext.getContentResolver().registerContentObserver(Settings.System.getUriFor("oplus_customize_cta_user_experience"), false, new c(applicationContext, new Handler(Looper.getMainLooper())));
                d.j("DrsNetPermissionGate", "UE observer registered");
            } catch (Throwable th) {
                atomicBoolean.set(false);
                d.k("DrsNetPermissionGate", "registerUeObserverIfNeeded failed: " + th.getMessage());
            }
        }
    }

    public static void d(String str, String str2) {
        if (f13150a.compareAndSet(false, true)) {
            f13151b = str;
            d.j("DrsNetPermissionGate", "granted, reason=" + str + ", appId=" + str2);
            if (c == null) {
                return;
            }
            try {
                if (TextUtils.isEmpty(str2)) {
                    str2 = null;
                }
                e.f().submit(new com.oplus.drs.core.rt.a(str2, 1));
            } catch (Throwable th) {
                d.d(4, "DrsNetPermissionGate", "onFirstGranted callback failed", th);
            }
        }
    }

    public static void e(Context context, String str) {
        if (q8.a.c == ChannelMode.DRS && b(context)) {
            d("l2_dcs_ue", str);
        }
    }

    public static void f(String str) {
        if (q8.a.c != ChannelMode.DRS) {
            return;
        }
        d("l1_obus", str);
    }
}

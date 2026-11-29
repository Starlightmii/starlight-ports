package v8;

import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.drs.base.ChannelMode;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Context f13389e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicInteger f13387a = new AtomicInteger(6);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f13388b = new AtomicBoolean(false);
    public static final u8.a c = u8.a.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f13390f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile int f13391g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile long f13392h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile int f13393i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile long f13394j = 0;

    /* JADX WARN: Code duplicated, block: B:11:0x0036 A[Catch: all -> 0x0046, TryCatch #0 {all -> 0x0046, blocks: (B:6:0x000f, B:8:0x0013, B:10:0x001f, B:11:0x0036, B:13:0x003c, B:14:0x0041), top: B:27:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c A[Catch: all -> 0x0046, TryCatch #0 {all -> 0x0046, blocks: (B:6:0x000f, B:8:0x0013, B:10:0x001f, B:11:0x0036, B:13:0x003c, B:14:0x0041), top: B:27:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:14:0x0041 A[Catch: all -> 0x0046, TRY_LEAVE, TryCatch #0 {all -> 0x0046, blocks: (B:6:0x000f, B:8:0x0013, B:10:0x001f, B:11:0x0036, B:13:0x003c, B:14:0x0041), top: B:27:0x000f }] */
    public static void a(Context context) {
        if (context != null) {
            f13389e = context.getApplicationContext();
        }
        d = true;
        try {
            Context context2 = f13389e;
            if (context2 != null) {
                String packageName = context2.getPackageName();
                if ("com.oplus.track.demo".equals(packageName)) {
                    f13390f = true;
                    Log.i("DRS-LogUtils", "ALLOW_SENSITIVE_LOG=true for remote-maven-demo (package: " + packageName + ")");
                } else if (q8.a.c == ChannelMode.DRS) {
                    f13390f = d;
                } else {
                    f13390f = d;
                }
            } else if (q8.a.c == ChannelMode.DRS) {
                f13390f = d;
            } else {
                f13390f = d;
            }
        } catch (Throwable unused) {
            f13390f = d;
        }
        l();
        if (f13389e != null) {
            try {
                Uri uriFor = Settings.System.getUriFor("log_switch_type");
                if (uriFor != null) {
                    f13389e.getContentResolver().registerContentObserver(uriFor, true, new com.coui.appcompat.f(null, 4));
                }
            } catch (Throwable th) {
                Log.e("DRS-LogUtils", "observe *#800# failed. ", th);
            }
        }
    }

    public static boolean b() {
        int i9;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (f13391g == -1 || jCurrentTimeMillis - f13392h > 60000) {
            f13392h = jCurrentTimeMillis;
            try {
                Context context = f13389e;
                i9 = context != null ? Settings.Global.getInt(context.getContentResolver(), "drs_debug_domain_log", 0) : 0;
            } catch (Exception unused) {
            }
            f13391g = i9;
        }
        return f13391g == 1;
    }

    public static boolean c() {
        int i9;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (f13393i == -1 || jCurrentTimeMillis - f13394j > 60000) {
            f13394j = jCurrentTimeMillis;
            try {
                Context context = f13389e;
                i9 = context != null ? Settings.Global.getInt(context.getContentResolver(), "drs_debug_openid_log", 0) : 0;
            } catch (Exception unused) {
            }
            f13393i = i9;
        }
        return f13393i == 1;
    }

    public static void d(int i9, String str, String str2, Throwable th) {
        String strD;
        if (i9 >= f13387a.get()) {
            AtomicBoolean atomicBoolean = f13388b;
            if (i9 < 4 || atomicBoolean.get()) {
                if (str2 == null) {
                    str2 = "";
                }
                try {
                    strD = String.format("DRS_LOG_%s[%s]", TextUtils.isEmpty(str) ? "UNKNOWN" : str, atomicBoolean.get() ? Thread.currentThread().getName() : Long.valueOf(Thread.currentThread().getId()));
                } catch (Throwable unused) {
                    strD = TextUtils.isEmpty(str) ? "DRS_LOG" : androidx.view.e.D("DRS_LOG_", str);
                }
                if (th != null) {
                    str2 = str2 + '\n' + Log.getStackTraceString(th);
                }
                u8.a aVar = c;
                if (aVar != null) {
                    if (i9 == 1) {
                        aVar.d(1, strD, str2);
                        return;
                    }
                    if (i9 == 2) {
                        aVar.d(2, strD, str2);
                        return;
                    }
                    if (i9 == 3) {
                        aVar.d(3, strD, str2);
                    } else if (i9 == 4) {
                        aVar.d(4, strD, str2);
                    } else {
                        if (i9 != 5) {
                            return;
                        }
                        aVar.d(5, strD, str2);
                    }
                }
            }
        }
    }

    public static void e(String str, String str2) {
        d(2, str, str2, null);
    }

    public static void f(String str, String str2) {
        if (b()) {
            d(2, str, str2, null);
        }
    }

    public static void g(String str, String str2, Throwable th) {
        if (b()) {
            d(5, str, str2, th);
        }
    }

    public static void h(String str, String str2) {
        if (b()) {
            d(3, str, str2, null);
        }
    }

    public static void i(String str, String str2) {
        d(5, str, str2, null);
    }

    public static void j(String str, String str2) {
        d(3, str, str2, null);
    }

    public static void k(String str, String str2) {
        d(4, str, str2, null);
    }

    public static void l() {
        Context context = f13389e;
        if (context == null || !"com.oplus.track.demo".equals(context.getPackageName())) {
            m(d ? 1 : 3);
        } else {
            m(1);
        }
    }

    public static void m(int i9) {
        if (i9 != 1 && i9 != 2 && i9 != 3 && i9 != 4 && i9 != 5 && i9 != 6) {
            Log.w("DRS-LogUtils", "updateLogLevel: invalid level=" + i9);
            return;
        }
        Context context = f13389e;
        AtomicBoolean atomicBoolean = f13388b;
        AtomicInteger atomicInteger = f13387a;
        if (context != null && "com.oplus.track.demo".equals(context.getPackageName())) {
            atomicBoolean.set(true);
            atomicInteger.set(1);
            return;
        }
        if (d) {
            atomicBoolean.set(true);
            atomicInteger.set(i9);
            return;
        }
        boolean zC = l.c("persist.sys.assert.panic");
        atomicBoolean.set(zC);
        if (!zC) {
            atomicInteger.set(i9);
        } else {
            atomicBoolean.set(true);
            atomicInteger.set(2);
        }
    }
}

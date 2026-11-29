package u9;

import android.content.Context;
import android.os.Bundle;
import com.oplus.drs.core.monitor.IMonitor$RestrictionLevel;
import com.oplus.osense.OsenseResEventClient;
import com.oplus.osense.eventinfo.EventConfig;
import com.oplus.osense.eventinfo.OsenseConfig;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f13300a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile w9.a f13305h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile int f13301b = 0;
    public volatile int c = 0;
    public volatile int d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile int f13302e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile int f13303f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile long f13304g = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile IMonitor$RestrictionLevel f13306i = IMonitor$RestrictionLevel.LOW;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d f13307j = new d(this);

    public e(Context context) {
        context.getApplicationContext();
    }

    public static String a(Bundle bundle) {
        if (bundle == null) {
            return "null";
        }
        try {
            return String.valueOf(bundle.keySet());
        } catch (Throwable unused) {
            return "err";
        }
    }

    public static int b(Bundle bundle, String str, int i9) {
        if (bundle == null) {
            return i9;
        }
        try {
            return bundle.getInt(str, i9);
        } catch (Throwable unused) {
            return i9;
        }
    }

    public static int f() {
        try {
            if (x8.b.d != null) {
                return z8.f.f13809a.e();
            }
            return 3;
        } catch (Throwable unused) {
            return 3;
        }
    }

    public static int g() {
        try {
            if (x8.b.d != null) {
                return z8.f.f13809a.f();
            }
            return 3;
        } catch (Throwable unused) {
            return 3;
        }
    }

    public static String i(int i9) {
        if (i9 == 1) {
            return "L1(~33C)";
        }
        if (i9 == 2) {
            return "L2(~37C)";
        }
        if (i9 == 3) {
            return "L3(~40C)";
        }
        if (i9 != 4) {
            return i9 != 5 ? "UNKNOWN" : "L5(~47C)";
        }
        return "L4(~43C)";
    }

    public final String c() {
        String str;
        if (!this.f13300a) {
            return "Osense not started";
        }
        StringBuilder sb2 = new StringBuilder("cpu=");
        sb2.append(this.f13301b);
        sb2.append("(");
        int i9 = this.f13301b;
        if (i9 == 1) {
            str = "L1(load<80%)";
        } else if (i9 != 2) {
            str = i9 != 3 ? "UNKNOWN" : "L3(load>95%)";
        } else {
            str = "L2(80%<load<95%)";
        }
        sb2.append(str);
        sb2.append("), load=");
        sb2.append(this.d);
        sb2.append(", thermal=");
        sb2.append(this.c);
        sb2.append("(");
        sb2.append(i(this.c));
        sb2.append("), temp=");
        sb2.append(this.f13303f);
        return sb2.toString();
    }

    public final IMonitor$RestrictionLevel d() {
        if (!this.f13300a) {
            return IMonitor$RestrictionLevel.LOW;
        }
        int iF = f();
        int iG = g();
        if (this.f13301b < iF && this.c < iG) {
            return IMonitor$RestrictionLevel.LOW;
        }
        return IMonitor$RestrictionLevel.HIGH;
    }

    public final void e(IMonitor$RestrictionLevel iMonitor$RestrictionLevel) {
        if (iMonitor$RestrictionLevel == null || this.f13306i == iMonitor$RestrictionLevel) {
            return;
        }
        this.f13306i = iMonitor$RestrictionLevel;
        w9.a aVar = this.f13305h;
        if (aVar != null) {
            try {
                c cVar = (c) aVar.f13533a;
                cVar.f(cVar.e());
            } catch (Throwable unused) {
            }
        }
    }

    public final void h() {
        if (this.f13300a) {
            return;
        }
        try {
            EventConfig eventConfig = new EventConfig(new HashSet());
            HashSet hashSet = new HashSet();
            Bundle bundle = new Bundle();
            boolean z10 = true;
            bundle.putBoolean("firstNotifyFlag", true);
            bundle.putBoolean("first_notify_flag", true);
            hashSet.add(new OsenseConfig(103, bundle));
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("firstNotifyFlag", true);
            bundle2.putBoolean("first_notify_flag", true);
            hashSet.add(new OsenseConfig(110, bundle2));
            eventConfig.setOsenseConfigSet(hashSet);
            int iRegisterEventCallback = OsenseResEventClient.getInstance().registerEventCallback(this.f13307j, eventConfig);
            if (iRegisterEventCallback != 1) {
                z10 = false;
            }
            this.f13300a = z10;
            v8.d.j("OsensePressureMonitor", "startMonitoring ret=" + iRegisterEventCallback + ", started=" + this.f13300a + ", thresholds={cpuLevel>=" + f() + ", thermalLevel>=" + g() + "}, events=" + hashSet);
        } catch (Throwable th) {
            this.f13300a = false;
            v8.d.k("OsensePressureMonitor", "startMonitoring failed, fallback to LOW. err=" + th);
        }
    }
}

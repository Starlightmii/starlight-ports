package u9;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import androidx.appcompat.app.z;
import androidx.core.view.h;
import com.oplus.drs.core.monitor.IMonitor$RestrictionLevel;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BatteryManager f13287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f13288b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile h f13291g;
    public volatile boolean c = false;
    public volatile boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile int f13289e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile long f13290f = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile IMonitor$RestrictionLevel f13292h = IMonitor$RestrictionLevel.LOW;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final z f13293i = new z(this, 4);

    public a(Context context) {
        this.f13287a = (BatteryManager) context.getSystemService("batterymanager");
        this.f13288b = context.getApplicationContext();
    }

    public static int f() {
        try {
            if (x8.b.d != null) {
                return z8.f.f13809a.c();
            }
            return 20;
        } catch (Throwable unused) {
            return 20;
        }
    }

    public static boolean g(int i9, boolean z10) {
        return !z10 && h(i9) && i9 < f();
    }

    public static boolean h(int i9) {
        return i9 > 0 && i9 <= 100;
    }

    public final void a() {
        if (this.c) {
            return;
        }
        try {
            this.f13288b.registerReceiver(this.f13293i, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            this.c = true;
            v8.d.e("BatteryMonitor", "ensureReceiverRegistered ok");
        } catch (Throwable th) {
            this.c = false;
            v8.d.k("BatteryMonitor", "ensureReceiverRegistered failed: " + th);
        }
    }

    public final void b() {
        if (this.c) {
            try {
                this.f13288b.unregisterReceiver(this.f13293i);
            } catch (Throwable unused) {
            }
            this.c = false;
            v8.d.e("BatteryMonitor", "ensureReceiverUnregistered ok");
        }
    }

    public final IMonitor$RestrictionLevel c() {
        boolean z10 = this.d;
        int i9 = this.f13289e;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.c && !g(i9, z10) && h(i9) && i9 >= f() * 2 && jCurrentTimeMillis < this.f13290f) {
            return IMonitor$RestrictionLevel.LOW;
        }
        if (!h(i9) || jCurrentTimeMillis >= this.f13290f) {
            e();
            z10 = this.d;
            i9 = this.f13289e;
        }
        v8.d.e("BatteryMonitor", "getRestrictionLevel() isCharging:" + z10 + " percent:" + i9);
        if (g(i9, z10)) {
            a();
            IMonitor$RestrictionLevel iMonitor$RestrictionLevel = IMonitor$RestrictionLevel.HIGH;
            d(iMonitor$RestrictionLevel);
            return iMonitor$RestrictionLevel;
        }
        b();
        IMonitor$RestrictionLevel iMonitor$RestrictionLevel2 = IMonitor$RestrictionLevel.LOW;
        d(iMonitor$RestrictionLevel2);
        return iMonitor$RestrictionLevel2;
    }

    public final void d(IMonitor$RestrictionLevel iMonitor$RestrictionLevel) {
        if (iMonitor$RestrictionLevel == null || this.f13292h == iMonitor$RestrictionLevel) {
            return;
        }
        this.f13292h = iMonitor$RestrictionLevel;
        h hVar = this.f13291g;
        if (hVar != null) {
            try {
                c cVar = (c) hVar.f1387a;
                cVar.f(cVar.e());
            } catch (Throwable unused) {
            }
        }
    }

    public final void e() {
        try {
            Intent intentRegisterReceiver = this.f13288b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                this.f13293i.onReceive(this.f13288b, intentRegisterReceiver);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i9 = this.f13289e;
            if (this.d || !h(i9) || i9 < f() * 2) {
                this.f13290f = jCurrentTimeMillis;
            } else {
                this.f13290f = jCurrentTimeMillis + 1200000;
            }
        } catch (Throwable unused) {
        }
    }
}

package androidx.appcompat.app;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class y extends a0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f538e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f540g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(f0 f0Var, com.google.common.reflect.w wVar) {
        super(f0Var);
        this.f539f = f0Var;
        this.f540g = wVar;
    }

    @Override // androidx.appcompat.app.a0
    public final IntentFilter c() {
        switch (this.f538e) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override // androidx.appcompat.app.a0
    public final int d() {
        Location location;
        boolean z10;
        long j2;
        Location lastKnownLocation;
        switch (this.f538e) {
            case 0:
                return ((PowerManager) this.f540g).isPowerSaveMode() ? 2 : 1;
            default:
                com.google.common.reflect.w wVar = (com.google.common.reflect.w) this.f540g;
                s0 s0Var = (s0) wVar.d;
                if (s0Var.f513b <= System.currentTimeMillis()) {
                    Context context = (Context) wVar.f6708b;
                    int iA = r.g.a(context, "android.permission.ACCESS_COARSE_LOCATION");
                    Location lastKnownLocation2 = null;
                    LocationManager locationManager = (LocationManager) wVar.c;
                    if (iA == 0) {
                        try {
                            lastKnownLocation = locationManager.isProviderEnabled("network") ? locationManager.getLastKnownLocation("network") : null;
                        } catch (Exception e3) {
                            Log.d("TwilightManager", "Failed to get last known location", e3);
                        }
                        location = lastKnownLocation;
                    } else {
                        location = null;
                    }
                    if (r.g.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e10) {
                            Log.d("TwilightManager", "Failed to get last known location", e10);
                        }
                    }
                    if (lastKnownLocation2 == null || location == null ? lastKnownLocation2 != null : lastKnownLocation2.getTime() > location.getTime()) {
                        location = lastKnownLocation2;
                    }
                    z10 = false;
                    if (location != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (r0.d == null) {
                            r0.d = new r0();
                        }
                        r0 r0Var = r0.d;
                        r0Var.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis - 86400000);
                        r0Var.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis);
                        z10 = r0Var.c == 1;
                        long j3 = r0Var.f509b;
                        long j4 = r0Var.f508a;
                        r0Var.a(location.getLatitude(), location.getLongitude(), 86400000 + jCurrentTimeMillis);
                        long j10 = r0Var.f509b;
                        if (j3 == -1 || j4 == -1) {
                            j2 = jCurrentTimeMillis + 43200000;
                        } else {
                            if (jCurrentTimeMillis <= j4) {
                                j10 = jCurrentTimeMillis > j3 ? j4 : j3;
                            }
                            j2 = j10 + 60000;
                        }
                        s0Var.f512a = z10;
                        s0Var.f513b = j2;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i9 = Calendar.getInstance().get(11);
                        if (i9 < 6 || i9 >= 22) {
                            z10 = true;
                        }
                    }
                    break;
                } else {
                    z10 = s0Var.f512a;
                }
                return z10 ? 2 : 1;
        }
    }

    @Override // androidx.appcompat.app.a0
    public final void g() {
        switch (this.f538e) {
            case 0:
                this.f539f.l(true);
                break;
            default:
                this.f539f.l(true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(f0 f0Var, Context context) {
        super(f0Var);
        this.f539f = f0Var;
        this.f540g = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}

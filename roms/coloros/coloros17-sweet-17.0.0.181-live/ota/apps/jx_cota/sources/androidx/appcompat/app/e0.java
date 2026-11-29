package androidx.appcompat.app;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends g0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f296e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0 f297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f298g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(l0 l0Var, t8.a aVar) {
        super(l0Var);
        this.f297f = l0Var;
        this.f298g = aVar;
    }

    @Override // androidx.appcompat.app.g0
    public final IntentFilter b() {
        switch (this.f296e) {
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

    @Override // androidx.appcompat.app.g0
    public final int c() {
        Location location;
        boolean z10;
        long j;
        Location lastKnownLocation;
        switch (this.f296e) {
            case 0:
                return a0.a((PowerManager) this.f298g) ? 2 : 1;
            default:
                t8.a aVar = (t8.a) this.f298g;
                t0 t0Var = (t0) aVar.d;
                if (t0Var.f417b <= System.currentTimeMillis()) {
                    Context context = (Context) aVar.f9424b;
                    int iA = x1.j.a(context, "android.permission.ACCESS_COARSE_LOCATION");
                    Location lastKnownLocation2 = null;
                    LocationManager locationManager = (LocationManager) aVar.f9425c;
                    if (iA == 0) {
                        try {
                            lastKnownLocation = locationManager.isProviderEnabled("network") ? locationManager.getLastKnownLocation("network") : null;
                        } catch (Exception e10) {
                            Log.d("TwilightManager", "Failed to get last known location", e10);
                        }
                        location = lastKnownLocation;
                    } else {
                        location = null;
                    }
                    if (x1.j.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e11) {
                            Log.d("TwilightManager", "Failed to get last known location", e11);
                        }
                    }
                    if (lastKnownLocation2 == null || location == null ? lastKnownLocation2 != null : lastKnownLocation2.getTime() > location.getTime()) {
                        location = lastKnownLocation2;
                    }
                    z10 = false;
                    if (location != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (s0.d == null) {
                            s0.d = new s0();
                        }
                        s0 s0Var = s0.d;
                        s0Var.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis - 86400000);
                        s0Var.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis);
                        z10 = s0Var.f412c == 1;
                        long j3 = s0Var.f411b;
                        long j4 = s0Var.f410a;
                        s0Var.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis + 86400000);
                        long j6 = s0Var.f411b;
                        if (j3 == -1 || j4 == -1) {
                            j = jCurrentTimeMillis + com.heytap.mcssdk.constant.a.f5005g;
                        } else {
                            if (jCurrentTimeMillis <= j4) {
                                j6 = jCurrentTimeMillis > j3 ? j4 : j3;
                            }
                            j = j6 + 60000;
                        }
                        t0Var.f416a = z10;
                        t0Var.f417b = j;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i7 = Calendar.getInstance().get(11);
                        if (i7 < 6 || i7 >= 22) {
                            z10 = true;
                        }
                    }
                    break;
                } else {
                    z10 = t0Var.f416a;
                }
                return z10 ? 2 : 1;
        }
    }

    @Override // androidx.appcompat.app.g0
    public final void f() {
        switch (this.f296e) {
            case 0:
                this.f297f.k(true);
                break;
            default:
                this.f297f.k(true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(l0 l0Var, Context context) {
        super(l0Var);
        this.f297f = l0Var;
        this.f298g = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}

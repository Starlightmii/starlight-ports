package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import com.heytap.mcssdk.constant.a;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class c2 extends e2 {
    public final /* synthetic */ int c = 0;
    public final /* synthetic */ h2 d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(h2 h2Var, Context context) {
        super(h2Var);
        this.d = h2Var;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // defpackage.e2
    public final IntentFilter b() {
        switch (this.c) {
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

    @Override // defpackage.e2
    public final int c() {
        Location location;
        boolean z;
        long j;
        Location lastKnownLocation;
        int i = this.c;
        Object obj = this.e;
        switch (i) {
            case 0:
                return ((PowerManager) obj).isPowerSaveMode() ? 2 : 1;
            default:
                hf hfVar = (hf) obj;
                gf gfVar = hfVar.c;
                LocationManager locationManager = hfVar.b;
                if (gfVar.b <= System.currentTimeMillis()) {
                    Context context = hfVar.a;
                    Location lastKnownLocation2 = null;
                    if (yb.f(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        try {
                            lastKnownLocation = locationManager.isProviderEnabled("network") ? locationManager.getLastKnownLocation("network") : null;
                        } catch (Exception e) {
                            Log.d("TwilightManager", "Failed to get last known location", e);
                        }
                        location = lastKnownLocation;
                    } else {
                        location = null;
                    }
                    if (yb.f(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e2) {
                            Log.d("TwilightManager", "Failed to get last known location", e2);
                        }
                    }
                    if (lastKnownLocation2 == null || location == null ? lastKnownLocation2 != null : lastKnownLocation2.getTime() > location.getTime()) {
                        location = lastKnownLocation2;
                    }
                    z = false;
                    if (location != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (ff.d == null) {
                            ff.d = new ff();
                        }
                        ff ffVar = ff.d;
                        ffVar.a(jCurrentTimeMillis - a.f, location.getLatitude(), location.getLongitude());
                        ffVar.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
                        z = ffVar.c == 1;
                        long j2 = ffVar.b;
                        long j3 = ffVar.a;
                        ffVar.a(a.f + jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
                        long j4 = ffVar.b;
                        if (j2 == -1 || j3 == -1) {
                            j = jCurrentTimeMillis + a.g;
                        } else {
                            if (jCurrentTimeMillis > j3) {
                                j2 = j4;
                            } else if (jCurrentTimeMillis > j2) {
                                j2 = j3;
                            }
                            j = j2 + a.d;
                        }
                        gfVar.a = z;
                        gfVar.b = j;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i2 = Calendar.getInstance().get(11);
                        if (i2 < 6 || i2 >= 22) {
                            z = true;
                        }
                    }
                    break;
                } else {
                    z = gfVar.a;
                }
                return z ? 2 : 1;
        }
    }

    @Override // defpackage.e2
    public final void d() {
        int i = this.c;
        h2 h2Var = this.d;
        switch (i) {
            case 0:
                h2Var.i(true);
                break;
            default:
                h2Var.i(true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(h2 h2Var, hf hfVar) {
        super(h2Var);
        this.d = h2Var;
        this.e = hfVar;
    }
}

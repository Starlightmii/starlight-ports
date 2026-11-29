package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import com.oplus.utrace.lib.ConstValuesKt;
import java.util.Calendar;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.h1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0221h1 extends AbstractC0249i1 {
    public final /* synthetic */ int c = 0;
    public final /* synthetic */ LayoutInflaterFactory2C0332l1 d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0221h1(LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1, C0222h2 c0222h2) {
        super(layoutInflaterFactory2C0332l1);
        this.d = layoutInflaterFactory2C0332l1;
        this.e = c0222h2;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0249i1
    public final IntentFilter d() {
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

    @Override // com.oplus.systemui.plugins.r8.AbstractC0249i1
    public final int e() {
        Location location;
        boolean z;
        long j;
        Location lastKnownLocation;
        switch (this.c) {
            case 0:
                return ((PowerManager) this.e).isPowerSaveMode() ? 2 : 1;
            default:
                C0222h2 c0222h2 = (C0222h2) this.e;
                C0718yo c0718yo = (C0718yo) c0222h2.c;
                if (c0718yo.b <= System.currentTimeMillis()) {
                    Context context = (Context) c0222h2.a;
                    int iC = AbstractC0594uc.c(context, "android.permission.ACCESS_COARSE_LOCATION");
                    Location lastKnownLocation2 = null;
                    LocationManager locationManager = (LocationManager) c0222h2.b;
                    if (iC == 0) {
                        try {
                            lastKnownLocation = locationManager.isProviderEnabled("network") ? locationManager.getLastKnownLocation("network") : null;
                        } catch (Exception e) {
                            Log.d("TwilightManager", "Failed to get last known location", e);
                        }
                        location = lastKnownLocation;
                    } else {
                        location = null;
                    }
                    if (AbstractC0594uc.c(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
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
                        if (C0690xo.d == null) {
                            C0690xo.d = new C0690xo();
                        }
                        C0690xo c0690xo = C0690xo.d;
                        c0690xo.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis - ConstValuesKt.DAY);
                        c0690xo.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis);
                        z = c0690xo.c == 1;
                        long j2 = c0690xo.b;
                        long j3 = c0690xo.a;
                        c0690xo.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis + ConstValuesKt.DAY);
                        long j4 = c0690xo.b;
                        if (j2 == -1 || j3 == -1) {
                            j = jCurrentTimeMillis + 43200000;
                        } else {
                            if (jCurrentTimeMillis <= j3) {
                                j4 = jCurrentTimeMillis > j2 ? j3 : j2;
                            }
                            j = j4 + 60000;
                        }
                        c0718yo.a = z;
                        c0718yo.b = j;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i = Calendar.getInstance().get(11);
                        if (i < 6 || i >= 22) {
                            z = true;
                        }
                    }
                    break;
                } else {
                    z = c0718yo.a;
                }
                return z ? 2 : 1;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0249i1
    public final void j() {
        switch (this.c) {
            case 0:
                this.d.e(true);
                break;
            default:
                this.d.e(true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0221h1(LayoutInflaterFactory2C0332l1 layoutInflaterFactory2C0332l1, Context context) {
        super(layoutInflaterFactory2C0332l1);
        this.d = layoutInflaterFactory2C0332l1;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}
